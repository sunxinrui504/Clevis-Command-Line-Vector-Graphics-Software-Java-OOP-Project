package hk.edu.polyu.comp.comp2021.clevis.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Logger {
    private String htmlFile;
    private String txtFile;
    private List<String> commands;
    private int commandIndex;

    public Logger(String htmlFile, String txtFile) {
        this.htmlFile = htmlFile;
        this.txtFile = txtFile;
        this.commands = new ArrayList<>();
        this.commandIndex = 1;
    }

    public void logCommand(String command) {
        commands.add(command);
        writeToTxtFile(command);
        writeToHtmlFile();
        commandIndex++;
    }

    private void writeToTxtFile(String command) {
        try (PrintWriter out = new PrintWriter(new FileWriter(txtFile, true))) {
            out.println(command);
        } catch (IOException e) {
            System.err.println("Error writing to TXT log file: " + e.getMessage());
        }
    }

    private void writeToHtmlFile() {
        try (PrintWriter out = new PrintWriter(new FileWriter(htmlFile))) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Clevis Command Log</title>");
            out.println("<style>");
            out.println("table { border-collapse: collapse; width: 100%; }");
            out.println("th, td { border: 1px solid black; padding: 8px; text-align: left; }");
            out.println("th { background-color: #f2f2f2; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Clevis Command Log</h1>");
            out.println("<table>");
            out.println("<tr><th>Index</th><th>Command</th></tr>");

            for (int i = 0; i < commands.size(); i++) {
                out.printf("<tr><td>%d</td><td>%s</td></tr>%n", i + 1, commands.get(i));
            }

            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
        } catch (IOException e) {
            System.err.println("Error writing to HTML log file: " + e.getMessage());
        }
    }
}