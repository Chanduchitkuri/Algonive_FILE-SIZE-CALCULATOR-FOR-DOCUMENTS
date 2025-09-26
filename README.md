# File Size Calculator for Documents

A comprehensive Java Swing application that analyzes documents and provides detailed statistics including file size, word count, character count, and advanced text analysis features.

## 🚀 Features

### Core Functionality
- **File Selection**: Upload text documents (.txt, .pdf, .doc, .docx) from your system
- **File Size Calculation**: Display file size in appropriate units (B, KB, MB)
- **Word & Character Count**: Automatic counting of words and characters
- **Advanced Statistics**: Longest word, average word length, and more

### Advanced Analysis
- **Text Statistics**: Line count, sentence count, paragraph count
- **Word Frequency Analysis**: Top 10 most common words
- **Clean UI**: Intuitive graphical interface using Java Swing
- **Error Handling**: Robust error handling for various file types

## 📋 Requirements

- Java 8 or higher
- Java Swing (included with Java)
- No external dependencies required

## 🛠️ Installation & Setup

1. **Clone the repository**:
   ```bash
   git clone https://github.com/Chanduchitkuri/Algonive_File_Size_Calculator.git
   cd Algonive_File_Size_Calculator
   ```

2. **Compile the Java file**:
   ```bash
   javac FileSizeCalculator.java
   ```

3. **Run the application**:
   ```bash
   java FileSizeCalculator
   ```

## 🎯 How to Use

1. **Launch the Application**: Run the compiled Java file
2. **Select a Document**: Click "Select Document" to choose a file
3. **View Statistics**: The application will automatically display:
   - File size in appropriate units
   - Word count and character count
   - Longest word and average word length
   - Detailed analysis report
4. **Clear Results**: Use "Clear Results" to start over

## 📊 Supported File Types

- **Text Files (.txt)**: Full text analysis with all features
- **PDF Files (.pdf)**: File size calculation (text analysis limited)
- **Word Documents (.doc, .docx)**: File size calculation (text analysis limited)

## 🔧 Technical Details

### Key Components

- **FileSizeCalculator.java**: Main application class with Swing GUI
- **File Selection**: JFileChooser with custom file filters
- **Text Analysis**: Comprehensive word and character counting algorithms
- **Statistics Engine**: Advanced text analysis including frequency analysis

### Algorithm Features

- **Word Counting**: Splits text by whitespace and filters empty strings
- **Character Counting**: Includes all characters in the document
- **Longest Word Detection**: Finds the longest word after removing punctuation
- **Average Word Length**: Calculates mean word length excluding punctuation
- **Frequency Analysis**: Identifies most common words in the document

## 📈 Sample Output

```
=== DOCUMENT ANALYSIS REPORT ===

File Information:
• File Name: sample.txt
• File Path: C:\Users\Documents\sample.txt
• File Size: 2.45 KB

Text Statistics:
• Total Characters: 1,234
• Total Words: 187
• Longest Word: "comprehensive"
• Average Word Length: 4.32

Additional Statistics:
• Number of Lines: 15
• Number of Sentences: 8
• Number of Paragraphs: 3

Top 10 Most Common Words:
1. the (15 times)
2. and (12 times)
3. of (10 times)
...
```

## 🎨 User Interface

The application features a clean, intuitive interface with:

- **File Selection Panel**: Easy file browsing with supported format filtering
- **Statistics Panel**: Real-time display of key metrics
- **Detailed Analysis Panel**: Comprehensive text analysis report
- **Action Buttons**: Clear and select file functionality

## 🚀 Future Enhancements

- [ ] Support for more file formats (RTF, HTML)
- [ ] Export analysis results to file
- [ ] Batch processing of multiple files
- [ ] Advanced text analysis (readability scores)
- [ ] Dark mode theme support
- [ ] Multi-language support

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request. For major changes, please open an issue first to discuss what you would like to change.

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

**Chandu Chitkuri**
- GitHub: [@Chanduchitkuri](https://github.com/Chanduchitkuri)
- LinkedIn: [chitkuri-chandu-0548321a9](https://www.linkedin.com/in/chitkuri-chandu-0548321a9)
- Instagram: [@_chandu_chitkuri](https://www.instagram.com/_chandu_chitkuri)

## 🏆 Project Highlights

- ✅ **Beginner-Friendly**: Perfect for learning Java Swing and file I/O
- ✅ **Real-World Application**: Practical tool for document analysis
- ✅ **Comprehensive Features**: Goes beyond basic requirements
- ✅ **Clean Code**: Well-documented and maintainable codebase
- ✅ **Error Handling**: Robust error handling for various scenarios

## 📚 Learning Outcomes

This project demonstrates:
- Java Swing GUI development
- File I/O operations
- String manipulation and text analysis
- Algorithm implementation
- User interface design
- Error handling and validation

---

**Note**: This project is part of the Algonive project series and showcases practical Java application development skills.
