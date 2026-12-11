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