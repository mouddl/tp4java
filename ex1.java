import java.io.*;

class FileInfo {
    String name;
    String type;
    String permissions;

    FileInfo(String name, String type, String permissions) {
        this.name = name;
        this.type = type;
        this.permissions = permissions;
    }

    @Override
    public String toString() {
        return name + " " + type + " " + permissions;
    }
}

class LsSimulator {
    public void listDirectory(String path) {
        File dir = new File(path);

        if (!dir.exists()) {
            System.out.println("Directory not found: " + path);
            return;
        }

        if (!dir.isDirectory()) {
            System.out.println("Not a directory: " + path);
            return;
        }

        File[] files = dir.listFiles();
        if (files == null) {
            System.out.println("Cannot read directory");
            return;
        }

        for (File file : files) {
            String type = file.isDirectory() ? "<DIR>" : "<FILE>";
            String permissions = getPermissions(file);
            System.out.println(file.getAbsolutePath() + " " + type + " " + permissions);
        }
    }

    private String getPermissions(File file) {
        StringBuilder sb = new StringBuilder();
        sb.append(file.canRead() ? "r" : "-");
        sb.append(file.canWrite() ? "w" : "-");
        sb.append(file.isHidden() ? "h" : "-");
        return sb.toString();
    }
}

public class ex1 {
    public static void main(String[] args) {
        LsSimulator simulator = new LsSimulator();

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter directory path: ");
        String path = scanner.nextLine();

        simulator.listDirectory(path);

        scanner.close();
    }
}