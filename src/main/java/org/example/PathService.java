package org.example;

public class PathService {
    public String getFullFilePath(String folder, String filename) {
        // LỖI: Sử dụng dấu \ cứng của Windows
        return folder + "\\" + filename;
    }
}