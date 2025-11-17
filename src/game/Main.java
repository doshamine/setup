package game;

import java.io.*;
import java.util.Arrays;
import java.util.Collection;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {
    public static void saveGame(String path, GameProgress game) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(game);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void zipFiles(String path, Collection<String> filePaths) {
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(path))) {
            for (String filePath : filePaths) {
                try (InputStream fis = new FileInputStream(filePath)) {
                    ZipEntry zipEntry = new ZipEntry(filePath);
                    zos.putNextEntry(zipEntry);
                    byte[] buffer = new byte[fis.available()];
                    fis.read(buffer);
                    zos.write(buffer);
                    zos.closeEntry();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void deleteFile(String path) {
        File file = new File(path);
        if (file.delete()) {
            System.out.println("Файл удалён");
        } else {
            System.out.println("Не удалось удалить файл");
        }
    }

    public static void main(String[] args) {
        String dirname = System.getProperty("user.home") + "/Games/savegames/";
        String filename1 = dirname + "save1.dat";
        String filename2 = dirname + "save2.dat";
        String filename3 = dirname + "save3.dat";

        saveGame(
                filename1,
                new GameProgress(1, 1, 1, 1.0)
        );
        saveGame(
                filename2,
                new GameProgress(2, 2, 2, 2.0)
        );
        saveGame(
                filename3,
                new GameProgress(3, 3, 3, 3.0)
        );

        Collection<String> filenames = Arrays.asList(filename1, filename2, filename3);
        zipFiles(dirname + "archive.zip", filenames);
        for (String filename : filenames) {
            deleteFile(filename);
        }
    }
}
