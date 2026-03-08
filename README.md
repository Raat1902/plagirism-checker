# Plagiarism Checker (Java)

A simple command-line **plagiarism checker** written in **Java**.

## How it works
- Reads two text files
- Tokenizes words (lowercase, removes punctuation)
- Computes **Jaccard similarity** on **unique words**
- Prints a similarity score (%)

> This is a learning project, not a professional plagiarism detector.

## Project Structure
```text
plagiarism-checker-java/
├─ src/
│  └─ Main.java
├─ file1.txt
├─ file2.txt
├─ .gitignore
├─ LICENSE
└─ README.md