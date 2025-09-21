# Java Coding Questions – Solutions with JUnit Tests

## Language & Version
- **Java 21**
- **JUnit 5** for testing

## Questions & Solutions

### **Q1. Longest Valid String**
- **Problem:** Return the longest string that has no consecutive duplicate characters and only contains valid characters.  
- **Solution:** Iterate through each string, validate it, and track the longest valid one.

### **Q2. First Unique Product**
- **Problem:** Find the first product in an array that occurs only once; return `null` if none.  
- **Solution:** Count product frequencies using a `LinkedHashMap` to preserve order, then return the first with count `1`.

### **Q3. Nearest Minimum Distance**
- **Problem:** Find the smallest distance between two closest occurrences of the minimum element in an array.  
- **Solution:** Track indices of the minimum value and update the shortest gap between them.

### **Q4. Top Three Most Common Words**
- **Problem:** Return the three most common words in a sentence, sorted alphabeticalgit ly.  
- **Solution:** Count word frequencies, sort by frequency (desc) + word (asc), then return top 3 sorted alphabetically.

### **Q5. Rotate Linked List**
- **Problem:** Rotate a singly linked list `n` times to the right.  
- **Solution:** Find the length, connect tail to head (circular list), compute effective rotation, find new head, then break the circle.

## How to Run

1. **Running the Tests**
Compile all Java files
From the project root, run:
```
javac -cp ".;lib\junit-platform-console-standalone-1.13.0-M3.jar" ./src/*.java

Run the JUnit 5 tests
After compilation, run:
```
java -cp ".;lib\junit-platform-console-standalone-1.13.0-M3.jar" org.junit.platform.console.ConsoleLauncher --scan-classpath

2. **Running in VS Code**
This was the method used during the assessment due to simplicity.
- Install the Extension Pack for Java (includes Java Test Runner).
- Open any test file
- Click on the Run Test link above a test method or class.
