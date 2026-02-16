import java.io.*;


public class PersonalDiary {


    public void writeNote(String fileName, String note) {

        File diaryFile = new File(fileName);

        try {

            if (!diaryFile.exists()) {
                diaryFile.createNewFile();
                System.out.println("New diary created: " + fileName);
            }

            // Open the file in append mode so old entries stay safe
            try (FileWriter fileWriter = new FileWriter(diaryFile, true);
                 BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                 PrintWriter printWriter = new PrintWriter(bufferedWriter)) {

                printWriter.println(note);
                System.out.println("Entry saved successfully.");
            }

        } catch (IOException e) {
            System.out.println("Something went wrong while saving your entry.");
        }
    }


    public void createBackup(String sourceFile, String backupFile) {

        try (BufferedReader reader = new BufferedReader(new FileReader(sourceFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(backupFile))) {

            String currentLine;

            while ((currentLine = reader.readLine()) != null) {
                writer.write(currentLine);
                writer.newLine();
            }

            System.out.println("Backup created successfully: " + backupFile);

        } catch (IOException e) {
            System.out.println(" Unable to create backup.");
        }
    }


    public static void main(String[] args) {

        PersonalDiary myDiary = new PersonalDiary();
        String diaryFileName = "my_diary.txt";



        // Writing sample entries
        myDiary.writeNote(diaryFileName, "Entry 1: Today I started learning Java File I/O.");
        myDiary.writeNote(diaryFileName, "Entry 2: It felt confusing at first, but practice helps!");
        myDiary.writeNote(diaryFileName, "Entry 3: I successfully created and copied a file. Feeling proud!");

        myDiary.createBackup(diaryFileName, "diary_backup.txt");

        System.out.println("All done!");
    }
}
