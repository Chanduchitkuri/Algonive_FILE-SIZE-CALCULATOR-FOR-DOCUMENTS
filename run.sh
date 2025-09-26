#!/bin/bash

echo "File Size Calculator for Documents"
echo "=================================="
echo ""
echo "Compiling Java application..."
javac FileSizeCalculator.java

if [ $? -ne 0 ]; then
    echo "Compilation failed! Please check your Java installation."
    exit 1
fi

echo ""
echo "Compilation successful!"
echo ""
echo "Starting the application..."
echo ""
java -cp . FileSizeCalculator
