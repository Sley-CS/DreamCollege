

HOW TO RUN DREAMCOLLEGE 
=========================================


1. Open DreamCollege folder in VS Code.
   It should contain the src folder

2. Open Terminal > New Terminal in VS Code.
   Make sure the terminal is in DreamCollege
   (the folder containing src).

3. Compile all Java source files:

   javac -d out src/*.java

4. Start the normal application:

   java -cp out DreamCollege

5. To create the FIRST administrator, exit the program and run:

   java -cp out DreamCollege --setup-admin

   Enter test account details. Then start normally again:

   java -cp out DreamCollege

6. Use the main menu to register, log in, or list courses.
   Choose 0 to exit or log out as indicated by the menu.

Note:
- Always run the program from DreamCollege so that
  its data folder ca be  found 
- The data folder stores records between program runs.
- Do not delete the data folder n orderto keep records.

