# Purdue-Meal-Scanner
An application that pulls data and shows information about current meals available at Purdue Dining halls.

Problem: 
Make a better organized system that shows everything available at the time rather than needing to move through menus. Also allow for viewing specific meals and knowing when they are available.

How It Works:
1. The program asks for input about a dining hall, date, and type of food
2. The program uses JSON parsing and HttpClient connections to access data on Purdue Dining servers.
3. Outputs information about meals for the specified input. 

Project Roadmap:
-[x] Set up repo and workspace
-[x] Access Purdue Dining data and output list of meals
-[x] Output list of meals based on dining courts and times
-[x] Set up selection to view specific meals
-[x] Output selected meals that are available alongside general information.
-[x] Set up better organization and viewing for user.
-[-]Final bug fixes

Step-by-Step:
1. Clone Repo

Project MVP:
Parse and sort JSON data from Purdue Dining API. Sort data and output into a list for selected times and dining courts.

Project Tech Stack:
Java
java.net.http, java.time
VS Code
Purdue Dining API
