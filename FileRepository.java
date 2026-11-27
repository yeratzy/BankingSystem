package repository;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class FileRepository<T> implements Repository<T> {
    private final Path path;
    private final Function<T, String> serializer;
    private final Function<String, T> parser;

    public FileRepository(String fileName, Function<T, String> serializer,
                          Function<String, T> parser) {
        this.path = Paths.get(fileName);
        this.serializer = serializer;
        this.parser = parser;
    }

    @Override
    public List<T> findAll() {
        List<T> result = new ArrayList<>();
        if (!Files.exists(path)) return result;

        try {
            for (String line : Files.readAllLines(path)) {
                if (!line.trim().isEmpty()) {
                    try {
                        result.add(parser.apply(line));
                    } catch (RuntimeException ex) {
                        System.out.println("Skipping invalid row in " + path + ": " + line);
                    }
                }
            }
        } catch (IOException ex) {
            System.out.println("Could not read " + path + ": " + ex.getMessage());
        }
        return result;
    }

    @Override
    public void saveAll(List<T> items) {
        List<String> lines = new ArrayList<>();
        for (T item : items) lines.add(serializer.apply(item));

        try {
            Path parent = path.getParent();
            if (parent != null) Files.createDirectories(parent);
            Files.write(path, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException ex) {
            System.out.println("Could not save " + path + ": " + ex.getMessage());
        }
    }
}
