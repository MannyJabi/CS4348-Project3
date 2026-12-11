# CS4348 - Project 3

Name: Mansukh Singh

Programming Language: Java

## Compilation

`javac src/*.java`

## Execution

`./project3 <command> <arguments>`

Alternatively:

`java -cp src Main <command> <arguments>`

## Supported Commands

- `./project3 create test.idx`
- `./project3 insert test.idx 15 100`
- `./project3 search test.idx 15`
- `./project3 load test.idx input.csv`
- `./project3 print test.idx`
- `./project3 extract test.idx output.csv`

## Description

This project implements a file-based B-Tree index with a minimum degree of 10. Each node is stored in a 512-byte block using big-endian integers. The program supports creating, inserting, searching, loading, printing, and extracting key/value pairs.

The implementation is designed to maintain no more than three active B-Tree nodes at a time.