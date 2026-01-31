kushal:
Create the database from the attached .sql file.

After creating the database it asks for a which query to execute. mine are query numbers (3,4,5).

use case 3:Give vaccination details of family members of a person.
Input : Patient ID( we are giving a unique id to each patient to differentiate the common names)

OutPut: vaccination status(what are the doses they have taken) of their family member's.

use case 4: Give list of people whose age is greater than a specific value and have not taken vaccine yet.
Input : Age
Output : Patient ID of the person whose age is greater than a specific value(that provided as input) and have not taken vaccine yet.

use case 5:Give the details if you are going to add new vaccine in a particular hospital.(i.e if hospital does not have a particular type of vaccine 
)
Input:1) Hospital ID
2) VaccineName
3)count
Output : If we enter a incorrect Hospital Id it prints the error message(The given Hospital Id does not exist) if we enter incorrect vaccine name it prints the error message (The given vaccine does not exist).else it add new row to vavilability table.


