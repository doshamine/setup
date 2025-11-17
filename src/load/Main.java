package load;
import game.GameProgress;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class Main {
    public static void openZip(String archivePath, String resultPath) {
        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(archivePath))) {
            ZipEntry entry = zis.getNextEntry();
            assert entry != null;
            File file = new File(entry.getName());
            String filename = file.getName();
            try (OutputStream fos = new FileOutputStream(resultPath + filename)) {
                for (int c = zis.read(); c != -1; c = zis.read()) {
                    fos.write(c);
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
            zis.closeEntry();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static GameProgress openProgress(String path) {
        GameProgress gameProgress = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            gameProgress = (GameProgress) ois.readObject();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return gameProgress;
    }

    public static void main(String[] args) {
        String dirname = "/home/doshamine/Games/savegames/";
        openZip(dirname + "archive.zip", dirname);
        GameProgress gameProgress = openProgress(dirname + "save1.dat");
        System.out.println(gameProgress);
    }
}
