import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * File Size Calculator for Documents
 * A Java Swing application that calculates file size, word count, and character
 * count
 * for uploaded documents with additional statistics.
 * 
 * @author Chandu Chitkuri
 * @version 1.0
 */
public class FileSizeCalculator extends JFrame {
    private JTextArea resultArea;
    private JLabel filePathLabel;
    private JLabel fileSizeLabel;
    private JLabel wordCountLabel;
    private JLabel charCountLabel;
    private JLabel longestWordLabel;
    private JLabel avgWordLengthLabel;
    private JButton selectFileButton;
    private JButton clearButton;
    private File selectedFile;

    public FileSizeCalculator() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("File Size Calculator for Documents");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void initializeComponents() {
        // Initialize components
        resultArea = new JTextArea(15, 50);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        resultArea.setBackground(new Color(248, 248, 248));

        filePathLabel = new JLabel("No file selected");
        filePathLabel.setForeground(Color.BLUE);

        fileSizeLabel = new JLabel("File Size: --");
        wordCountLabel = new JLabel("Word Count: --");
        charCountLabel = new JLabel("Character Count: --");
        longestWordLabel = new JLabel("Longest Word: --");
        avgWordLengthLabel = new JLabel("Average Word Length: --");

        selectFileButton = new JButton("Select Document");
        selectFileButton.setBackground(new Color(70, 130, 180));
        selectFileButton.setForeground(Color.WHITE);
        selectFileButton.setFont(new Font("Arial", Font.BOLD, 12));

        clearButton = new JButton("Clear Results");
        clearButton.setBackground(new Color(220, 20, 60));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFont(new Font("Arial", Font.BOLD, 12));
    }

    private void setupLayout() {
        setLayout(new BorderLayout());

        // Top panel for file selection
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(new TitledBorder("File Selection"));
        topPanel.setBackground(Color.WHITE);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(selectFileButton);
        buttonPanel.add(clearButton);
        buttonPanel.setBackground(Color.WHITE);

        topPanel.add(filePathLabel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Center panel for statistics
        JPanel centerPanel = new JPanel(new GridLayout(5, 1, 5, 5));
        centerPanel.setBorder(new TitledBorder("Document Statistics"));
        centerPanel.setBackground(Color.WHITE);

        centerPanel.add(fileSizeLabel);
        centerPanel.add(wordCountLabel);
        centerPanel.add(charCountLabel);
        centerPanel.add(longestWordLabel);
        centerPanel.add(avgWordLengthLabel);

        // Bottom panel for detailed results
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(new TitledBorder("Detailed Analysis"));
        bottomPanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        // Add panels to main frame
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void setupEventHandlers() {
        selectFileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectFile();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearResults();
            }
        });
    }

    private void selectFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select a Document");

        // Set file filter for text and PDF files
        fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
            @Override
            public boolean accept(File f) {
                if (f.isDirectory()) {
                    return true;
                }
                String fileName = f.getName().toLowerCase();
                return fileName.endsWith(".txt") || fileName.endsWith(".pdf") ||
                        fileName.endsWith(".doc") || fileName.endsWith(".docx");
            }

            @Override
            public String getDescription() {
                return "Document Files (*.txt, *.pdf, *.doc, *.docx)";
            }
        });

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFile = fileChooser.getSelectedFile();
            analyzeFile();
        }
    }

    private void analyzeFile() {
        if (selectedFile == null) {
            return;
        }

        try {
            // Update file path label
            filePathLabel.setText("Selected: " + selectedFile.getName());
            filePathLabel.setForeground(Color.GREEN);

            // Calculate file size
            long fileSizeBytes = selectedFile.length();
            String fileSizeFormatted = formatFileSize(fileSizeBytes);
            fileSizeLabel.setText("File Size: " + fileSizeFormatted);

            // Read file content for text analysis
            String content = readFileContent(selectedFile);

            if (content != null) {
                // Calculate statistics
                int wordCount = countWords(content);
                int charCount = content.length();
                String longestWord = findLongestWord(content);
                double avgWordLength = calculateAverageWordLength(content);

                // Update labels
                wordCountLabel.setText("Word Count: " + wordCount);
                charCountLabel.setText("Character Count: " + charCount);
                longestWordLabel.setText("Longest Word: \"" + longestWord + "\"");
                avgWordLengthLabel.setText(String.format("Average Word Length: %.2f", avgWordLength));

                // Display detailed analysis
                displayDetailedAnalysis(content, fileSizeFormatted, wordCount, charCount, longestWord, avgWordLength);
            } else {
                showErrorMessage(
                        "Error reading file content. The file might be corrupted or in an unsupported format.");
            }

        } catch (Exception e) {
            showErrorMessage("Error analyzing file: " + e.getMessage());
        }
    }

    private String readFileContent(File file) {
        try {
            String fileName = file.getName().toLowerCase();

            if (fileName.endsWith(".txt")) {
                return new String(Files.readAllBytes(Paths.get(file.getAbsolutePath())));
            } else if (fileName.endsWith(".pdf")) {
                return "PDF content analysis not implemented. Please use a .txt file for detailed text analysis.";
            } else if (fileName.endsWith(".doc") || fileName.endsWith(".docx")) {
                return "Word document content analysis not implemented. Please use a .txt file for detailed text analysis.";
            } else {
                return new String(Files.readAllBytes(Paths.get(file.getAbsolutePath())));
            }
        } catch (IOException e) {
            return null;
        }
    }

    private String formatFileSize(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        } else if (bytes < 1024 * 1024) {
            return String.format("%.2f KB", bytes / 1024.0);
        } else {
            return String.format("%.2f MB", bytes / (1024.0 * 1024.0));
        }
    }

    private int countWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }

        // Split by whitespace and filter out empty strings
        String[] words = text.trim().split("\\s+");
        return words.length;
    }

    private String findLongestWord(String text) {
        if (text == null || text.trim().isEmpty()) {
            return "";
        }

        String[] words = text.trim().split("\\s+");
        String longest = "";

        for (String word : words) {
            // Remove punctuation for word length comparison
            String cleanWord = word.replaceAll("[^a-zA-Z0-9]", "");
            if (cleanWord.length() > longest.length()) {
                longest = cleanWord;
            }
        }

        return longest.isEmpty() ? "N/A" : longest;
    }

    private double calculateAverageWordLength(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0.0;
        }

        String[] words = text.trim().split("\\s+");
        int totalLength = 0;
        int validWords = 0;

        for (String word : words) {
            String cleanWord = word.replaceAll("[^a-zA-Z0-9]", "");
            if (!cleanWord.isEmpty()) {
                totalLength += cleanWord.length();
                validWords++;
            }
        }

        return validWords > 0 ? (double) totalLength / validWords : 0.0;
    }

    private void displayDetailedAnalysis(String content, String fileSize, int wordCount,
            int charCount, String longestWord, double avgWordLength) {
        StringBuilder analysis = new StringBuilder();
        analysis.append("=== DOCUMENT ANALYSIS REPORT ===\n\n");
        analysis.append("File Information:\n");
        analysis.append("• File Name: ").append(selectedFile.getName()).append("\n");
        analysis.append("• File Path: ").append(selectedFile.getAbsolutePath()).append("\n");
        analysis.append("• File Size: ").append(fileSize).append("\n\n");

        analysis.append("Text Statistics:\n");
        analysis.append("• Total Characters: ").append(charCount).append("\n");
        analysis.append("• Total Words: ").append(wordCount).append("\n");
        analysis.append("• Longest Word: \"").append(longestWord).append("\"\n");
        analysis.append("• Average Word Length: ").append(String.format("%.2f", avgWordLength)).append("\n\n");

        // Additional statistics
        String[] lines = content.split("\n");
        analysis.append("Additional Statistics:\n");
        analysis.append("• Number of Lines: ").append(lines.length).append("\n");
        analysis.append("• Number of Sentences: ").append(countSentences(content)).append("\n");
        analysis.append("• Number of Paragraphs: ").append(countParagraphs(content)).append("\n\n");

        // Word frequency analysis (top 10 most common words)
        analysis.append("Top 10 Most Common Words:\n");
        String[] topWords = getTopWords(content, 10);
        for (int i = 0; i < topWords.length; i++) {
            if (topWords[i] != null) {
                analysis.append(String.format("%d. %s\n", i + 1, topWords[i]));
            }
        }

        resultArea.setText(analysis.toString());
    }

    private int countSentences(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }

        // Simple sentence counting based on periods, exclamation marks, and question
        // marks
        String[] sentences = text.split("[.!?]+");
        return sentences.length;
    }

    private int countParagraphs(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }

        // Count paragraphs by splitting on double newlines
        String[] paragraphs = text.split("\n\\s*\n");
        return paragraphs.length;
    }

    private String[] getTopWords(String text, int count) {
        if (text == null || text.trim().isEmpty()) {
            return new String[0];
        }

        // Simple word frequency analysis
        String[] words = text.toLowerCase().split("\\s+");
        java.util.Map<String, Integer> wordCount = new java.util.HashMap<>();

        for (String word : words) {
            String cleanWord = word.replaceAll("[^a-zA-Z0-9]", "");
            if (cleanWord.length() > 2) { // Only consider words longer than 2 characters
                wordCount.put(cleanWord, wordCount.getOrDefault(cleanWord, 0) + 1);
            }
        }

        // Sort by frequency and return top words
        return wordCount.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .limit(count)
                .map(entry -> entry.getKey() + " (" + entry.getValue() + " times)")
                .toArray(String[]::new);
    }

    private void clearResults() {
        selectedFile = null;
        filePathLabel.setText("No file selected");
        filePathLabel.setForeground(Color.BLUE);
        fileSizeLabel.setText("File Size: --");
        wordCountLabel.setText("Word Count: --");
        charCountLabel.setText("Character Count: --");
        longestWordLabel.setText("Longest Word: --");
        avgWordLengthLabel.setText("Average Word Length: --");
        resultArea.setText("");
    }

    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        // Use default look and feel

        // Create and show the application
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FileSizeCalculator().setVisible(true);
            }
        });
    }
}
