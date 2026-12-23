package storage;

import exception.StorageException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class FileStorageService {
    private final String filePath;

    public FileStorageService(String filePath) {
        this.filePath = filePath;
    }

    public void save(PlannerData data) throws StorageException {
        if (data == null) {
            throw new StorageException("Cannot save null planner data.");
        }
        File file = new File(filePath);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw new StorageException("Failed to create storage directory: " + parent.getPath());
        }

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
            out.writeObject(data);
        } catch (IOException e) {
            throw new StorageException("Failed to save planner data to " + filePath, e);
        }
    }

    public PlannerData load() throws StorageException {
        File file = new File(filePath);
        if (!file.exists()) {
            return new PlannerData();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = in.readObject();
            if (!(obj instanceof PlannerData)) {
                throw new StorageException("Save file format is invalid: " + filePath);
            }
            return (PlannerData) obj;
        } catch (IOException | ClassNotFoundException e) {
            throw new StorageException("Failed to load planner data from " + filePath, e);
        }
    }
}
