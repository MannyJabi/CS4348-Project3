# CS4348 - Project 3 Development Log

Name: Mansukh Singh

## Session 1

### Beginning of Session

Date: December 10, 2026  
Time: 7:05 PM

My goal for this session is to understand the project requirements and set up the Java project using VS Code. I plan to implement the commandline structure and prepare the classes needed for the B-Tree.

### End of Session

Date: December 10, 2026  
Time: 7:42 PM

I successfully set up my Java project in VS Code and created the four Java files needed for the project. I implemented a switch statement in Main.java to recognize all six required commands.

One issue I encountered was that I accidentally initialized Git in my home directory instead of my Project3 folder. I fixed this by backing up the incorrect repository and initializing Git in the correct folder.

I also encountered a compilation error caused by invalid formatting tags in my Java code. After removing them, I was able to compile and run the program successfully. I tested the create command and received the expected output.

I completed my first Git commit and verified that my working tree was clean. In the next session, I plan to implement the create command and the binary index file header.

## Session 2

### Beginning of Session

Date: December 10, 2026  
Time: 7:44 PM

My goal for this session is to implement the create command and the binary index file header. I plan to use RandomAccessFile in Java to create a 512-byte index file and store the magic number, root ID, and next available block ID.

### End Of Session
Date: December 10, 2026
Time: 10:18 PM
During this session, I implemented the create command in Main.java and the binary index file header in IndexFile.java. I used RandomAccessFile to create a 512-byte file containing the magic number, root ID, and next available block ID.

One issue I encountered was using the java command instead of javac to compile the source files. This caused an error, and the program continued running the previous compiled version. I fixed this by using javac to compile all the Java files.

I tested the create command, verified that the file was exactly 512 bytes, and confirmed that the program correctly handled duplicate files and missing arguments. I also used the od command to inspect the binary header and confirmed that all the values were stored correctly.

During this session, I learned how Java handles binary files and stores 8-byte integers in big-endian format. All my tests passed successfully.

For the next session, I plan to implement the B-Tree node structure and understand how keys, values, and child pointers are stored within each node.

## Session 3

### Beginning of Session

Date: December 10, 2026  
Time: 10:20 PM

My goal for this session is to implement the B-Tree node structure. Each node will contain a block ID, parent ID, number of keys, 19 keys, 19 values, and 20 child pointers.

I also plan to implement methods for reading and writing nodes to the index file. I will make sure each node fits within a 512-byte block and follows the binary format required by the project specifications.

### End of Session

Date: December 10, 2026  
Time: 10:30 PM

During this session, I implemented the BTreeNode class with fields for the block ID, parent ID, number of keys, keys, values, and child pointers. I also implemented methods to determine whether a node is full or a leaf.

I expanded the IndexFile class to support opening existing index files, validating headers, allocating new blocks, reading and writing nodes, and updating the header.

I created a temporary TestNode class to test these methods. One issue I encountered was trying to execute the Java filename directly in Git Bash. I resolved this by compiling the source files and running the compiled class.

I successfully stored and retrieved three key/value pairs. I also verified that the file size increased from 512 bytes to 1024 bytes and used the od command to confirm that the header and node metadata were correct.

I learned how to use file offsets to access individual nodes without loading the entire B Tree into memory. All the tests for this session passed.

In the next session, I plan to implement B-Tree insertion, root creation, and node splitting while following the three-node memory restriction.

## Session 4

### Beginning of Session

Date: December 10, 2026  
Time: 10: 32 PM

My goal for this session is to implement the B-Tree insertion algorithm in BTree.java. I plan to implement root creation, sorted key insertion, and node splitting when a node reaches its maximum capacity of 19 keys.

I will also connect the insert command in Main.java to the B-Tree implementation. I plan to test insertion with multiple keys and verify that the tree maintains its correct structure without exceeding the three-node memory restriction.

### End of Session

Date: December 10, 2026  
Time: 10:45 PM

During this session, I implemented the B-Tree insertion algorithm in BTree.java and connected the insert command to Main.java.

I implemented root creation, sorted key insertion, node splitting, middle key promotion, and updating parent pointers. I used an iterative approach to follow the three-node memory restriction.

One of the challenges was understanding how to split a full node containing 19 keys into two nodes containing nine keys each while promoting the middle key to the parent node.

I tested basic insertion using three unsorted keys and verified that they were stored in sorted order. I then inserted 25 keys to test root splitting and verified the keys, values, and parent IDs.

I also used a Bash loop to insert 250 keys into a larger index file. I redirected the output into a log file and used grep to verify that all 250 insertions were successful. I verified the binary header, node structure, key count, values, and parent pointers.

I tested invalid inputs, missing arguments, and nonexistent index files. The program handled these errors correctly.

In the next session, I plan to implement the search command to retrieve individual key/value pairs from the B-Tree.

## Session 5

### Beginning of Session

Date: December 10, 2026  
Time: 10:45 PM
My goal for this session is to implement the B-Tree search algorithm. I plan to start at the root node and compare the requested key with the stored keys to determine which child node to visit.

I will use an iterative approach to avoid keeping unnecessary nodes in memory. I also plan to test existing keys, nonexistent keys, empty index files, and invalid user inputs.

### End of Session

Date: December 10, 2026
Time: 10:54 PM

During this session, I implemented the search method in BTree.java and connected the search command to Main.java.

The search algorithm starts at the root node and compares the requested key with the keys stored in the current node. If the key is not found, the algorithm follows the appropriate child pointer.

I used an iterative approach that only requires one node at a time, which helps satisfy the three-node memory restriction.

I reused the index files from the previous session to test searching through different levels of the B-Tree. I also tested searching for keys in the larger index file containing 250 key/value pairs.

I tested nonexistent keys, missing files, invalid integers, missing arguments, and empty index files. All the search tests passed successfully.

During this session, I learned how to navigate a B-Tree using child pointers without loading the entire tree into memory.

In the next session, I plan to implement the load command to read key/value pairs from a CSV file and insert them into the B-Tree.

## Session 6

### Beginning of Session

Date: December 10, 2026
Time: 10:55 PM

My goal for this session is to implement the load command, which will read key/value pairs from a CSV file and insert them into an existing B-Tree index file.

I plan to use BufferedReader to read the CSV file line by line and reuse the existing insertion method. This will allow the program to process large CSV files without loading the entire file into memory.

I also plan to test valid CSV files, missing files, invalid data, and loading multiple key/value pairs into an index file.

### End of Session

Date: December 10, 2026
Time: 11:02 PM

During this session, I implemented the load command in Main.java. I used BufferedReader and FileReader to read CSV files one line at a time.

I reused the existing B-Tree insertion method to insert each key/value pair instead of creating a separate insertion algorithm.

I implemented error handling for missing CSV files, missing index files, invalid CSV formats, invalid integers, and missing command-line arguments.

I used the printf command to generate a small CSV file containing five unsorted key/value pairs. I successfully loaded the file and verified all five values using the search command.

I also used a Bash loop to generate a CSV file containing 1,000 key/value pairs. I used output redirection to save the data and the wc command to verify the number of lines.

The program successfully loaded all 1,000 pairs, and I verified several keys throughout the B-Tree using the search command.

During this session, I learned how to process large CSV files efficiently without loading the entire file into memory. All the load tests passed successfully.

In the next session, I plan to implement the print and extract commands.

## Session 7

### Beginning of Session

Date: December 10, 2026
Time: 11:03 PM

My goal for this session is to implement the print and extract commands.

I plan to implement an in-order traversal of the B-Tree to retrieve all key/value pairs in sorted order while following the three-node memory restriction.

The print command will display all key/value pairs in the terminal, and the extract command will save them to a CSV file.

I also plan to test empty index files, large index files, missing files, and prevent the extract command from overwriting existing files.

### End of Session

Date: December 10, 2026
Time: 11:09PM

During this session, I implemented the print and extract commands using an in-order B-Tree traversal.

The traversal uses parent and child pointers instead of recursion to avoid keeping multiple unnecessary nodes in memory.

I tested the print command using small and large index files. I also tested the extract command and implemented protection against overwriting existing files.

I used output redirection to save the printed results into a CSV file. I used the wc command to verify the number of extracted records and the diff command to compare the original and generated files.

During testing, I encountered an issue where the diff command reported differences even though the key/value pairs were identical. The issue was related to Windows and Unix line endings.

I also tested missing files, missing arguments, and empty B-Trees.

All six required commands have now been implemented. In the next session, I plan to perform final testing, review the project requirements, and prepare the repository for submission.

## Session 8

### Beginning of Session

Date: December 10, 2026
Time: 11:10PM

My goal for this session is to perform final testing and prepare the project for submission.

I plan to review the project specifications and grading rubric, run the provided testing scripts, verify the binary index file structure, and review the Git commit history.

I will also ensure that all required source files and development log entries are committed before creating the final ZIP file for submission.

### End of Session

Date: December 10, 2026
Time: 11:14 PM

During this session, I performed final testing of the project. I removed the previously compiled class files and successfully compiled all the Java source files again.

I created a Bash launcher to simplify running the Java program from the command line. I encountered a warning related to Windows and Unix line endings, which I addressed by creating a .gitattributes file.

I also created a README file containing instructions for compiling and executing the program.

I performed integration testing by creating a new index file, inserting unsorted key/value pairs, searching for a key, printing the records, and extracting the records into a CSV file. All these manual tests passed.

I also tested all five commands that require an existing index file against an invalid index file. Each command correctly displayed an error message.

I could not locate the official testing script or C reference implementation in my project directory, so the official tests have not been performed.

All six required commands have been implemented and manually tested. I am now preparing the Git repository for submission.