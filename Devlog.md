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