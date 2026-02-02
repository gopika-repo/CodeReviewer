#!/bin/bash
echo "Compiling Java files..."
find . -name "*.java" > sources.txt
javac -cp ".:lib/*" @sources.txt
rm sources.txt
echo "Compilation complete!"
