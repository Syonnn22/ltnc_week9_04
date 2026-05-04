package org.example;
import java.nio.file.Paths;
public class PathService {

    public String getFullFilePath(String folder, String filename) {
        // Tự động xử lý separator một cách thông minh
        return Paths.get(folder, filename).toString();
    }
}