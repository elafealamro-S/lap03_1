# File Concatenator & Letter Counter (Lap 03 - Problem 1)

A Java application that demonstrates File Input/Output (I/O) operations by merging data from two separate text files and analyzing letter frequencies.

## 📋 Problem Description
The program reads first names from `file1.txt` and last names from `file2.txt` simultaneously. It combines them into a full name and writes the output to a new file, while tracking and displaying the case-insensitive count of each character from 'A' to 'Z' in alphabetical order.

### 📁 File Setup:
* **`file1.txt`:** Contains a list of first names (e.g., Arwa, Amal, Ali).
* **`file2.txt`:** Contains a list of last names (e.g., AlGhamdi, AlOmari, AlHarbi).
* **Output File:** Generates a merged file containing full names.

---

## 💻 Code Structure & Logic
* **`File` & `Scanner`:** Used to verify file existence via `.exists()` and `.getAbsolutePath()`, and to safely read input streams.
* **`PrintWriter`:** Efficiently writes the formatted full names into the output file using `.println()`.
* **Frequency Array (`int[26]`):** Uses a fixed-size array to map uppercase characters dynamically. Spaces are ignored, and indices are mapped using ASCII math: 
  $$\text{Index} = \text{char} - 'A'$$

---

## 🚀 Example of Execution Output
### File Content Output:
```text
Arwa AlGhamdi
Amal AlOmari
Ali AlHarbi
