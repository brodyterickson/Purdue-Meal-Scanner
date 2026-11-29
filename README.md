# Purdue-Meal-Scanner
An application that pulls data and shows information about current meals available at Purdue Dining halls.

Problem: 
Make a better organized system that shows meals available at the specified date rather than needing to move through menus. Also allow for viewing specific meals and knowing when they are available.

How It Works:
1. The program asks for input about a dining hall, date, and type of food
2. The program uses JSON parsing and HttpClient connections to access data on Purdue Dining API servers.
3. Creates a list of meals based on JSON data and specified inputs.
4. Outputs information about meals for the specified input. 

Project Tech Stack:  
- Java  
- java.net.http, java.time  
- VS Code  
- Purdue Dining API  

Project Roadmap:
- [x] Set up repo and workspace
- [x] Access Purdue Dining data and output list of meals
- [x] Output list of meals based on dining courts and times
- [x] Set up selection to view specific meals
- [x] Output selected meals that are available
- [x] Set up better organization and viewing for user
- [x] Initial Release 
- [ ] Allow favoriting selected meals
- [ ] Output a list of available favorite meals for specified times
- [x] Create a .Bat file to allow for easy usage.
- [ ] Final bug fixes
- [ ] Final Release

Step-by-Step:
1. Download the latest release from GitHub.
2. Extract the Source Code folder and navigate to the Scripts folder
3. Run the Application.bat file.
4. Follow prompts and input your choices for Location, Date, and Food.
5. View Outputted meals/information.

Example:  
User Inputs: 
Blank, 2026-12-03, Sausage  
Output:  
Windsor (12/3/2026)  
Period: Lunch  
Period: Dinner  
Wiley (12/3/2026)  
Period: Breakfast  
 - Sausage Links  
Period: Lunch  
 - Pepperoni Sausage Pizza  
Period: Dinner  
 - Pepperoni Sausage Pizza  
Ford (12/3/2026)  
Period: Breakfast  
 - Sausage  
Period: Lunch  
 - Sausage & Queso Dip  
Period: Dinner  
 - Sausage & Queso Dip  
Earhart (12/3/2026)  
Period: Breakfast  
 - Sausage Links  
Period: Lunch  
 - Polish Kielbasa Sausage  
Period: Dinner  
Hillenbrand (12/3/2026)  
Period: Brunch  
Period: Lunch  
 - Sweet Potato and Sausage Hash  
 - Sweet Potato and Sausage Hash  
 - Sweet Potato and Sausage Hash  
 - Sweet Potato and Sausage Hash  
Period: Dinner  
 - Sweet Potato and Sausage Hash  
 - Sweet Potato and Sausage Hash  

Video Walkthrough Link:
https://youtu.be/epsdMjZ_7CM

Project MVP:  
Parse and sort JSON data from Purdue Dining API. Sort data and output into a list for selected times and dining courts.
