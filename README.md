# SplatCheck (CS 19300 Final Project)

This project is meant to be a simple tool to keep track of Splatoon match and tournament result data.



## The Problem

While most people use sendou.ink for accessing data about Splatoon 3 like this, it can be a bit of a hassle to use (ie. needing a discord account, difficult to navigate UI, etc.).
The point of this program is to just be an easier to navigate interface for interacting with this data.



## How It Works

This is really simple program! After running the file in the terminal, the user is prompted with a list of options:
1. Display Data: The user can either display full lists of data or search through them individually
2. Add Data: Lets the user adds data.
3. Edit Data: Lets the user edit already existing data.
4. Remove Data: Lets the user remove specific data, as long as it exists.
5. Save & Exit: Saves any new data and exits the programs. The user need to do this before closing the terminal or else the new data doesn't save!

![System diagram](<System diagram-1.png>)



## Tech Stack

Language: Java  
Libraries:
- java.io.FileInputStream
- java.io.FileOutputStream
- java.io.IOException
- java.io.ObjectInputStream
- java.io.ObjectOutputStream
- java.util.ArrayList  
Data is stored in .data files in /src (files are created upon running the program)



## Step-by-Step Installation Guide

Make sure you have both git and (at least) Java 25 installed!  
(I specifically have Java 27 installed, if you're having issues with that)
1. Create a new folder
2. Open your terminal and change the directory to the new folder
3. Run "git clone https://github.com/bkhagedorn/cs19300_final_project"
4. Once the repo has finished cloning, change the directory to the cs19300_final_project/src folder
5. Run "java SplatCheck.java" to run the program



## Roadmap

- Saving and loading data [x]
- Adding and editing data [x]
- Displaying data [x]
- Searching through data [x]
- Removing data [x]
- Tag system []
- Viewing data in groups through tags []



## Video Walkthrough
[Video](https://youtu.be/XyD9XpuZpcc)
