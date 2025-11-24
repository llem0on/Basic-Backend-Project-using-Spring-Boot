How to run the project:

1. Prepare the databasenya
   - run the database table located in the micro_db folder in MySQL Workbench
   - make sure to use the username ("appfuxion") and password ("appfuxion") and grant the user all privileges
2. Run the services
   - run authservice and userservice in the IDE (I'm using IntelliJ IDEA)
   - once running, a success message will appear on port 8081 for userservice and 8081 for authservice
3. Test the functions (using postman)
   - you can use the manual method in a web browser (chrome, opera, etc.) but I recommend using postman software to simplify the process
   - test creating a new user (register)
       - select POST method with url (http://localhost:8082/users/register) then fill in the body (JSON) select RAW type then copy paste the JSON below
       - for verification, you can check in MySQL Workbench in the micro_db schema, right-click users and select "Select Rows"
{
  "username": "budi123",
  "password": "rahasia",
  "email": "budi@email.com",
  "fullName": "Budi Santoso",
  "age": 25
}

  - test Login (to get a token)
      - select POST method with url (http://localhost:8081/auth/login) then fill in the body (JSON) RAW type and copy paste the JSON below
      - you will get a JWT token as an output, REMEMBER TO COPY IT

{
  "username": "budi123",
  "password": "rahasia"
}  

  - check profile according to the token
      - select GET method with url (http://localhost:8082/users/me) in the Authorization section select token type "Bearer Token" then paste the token you copied earlier
      - click send and there will be output data for Budi that we registered the first time

  - update data using the token you copied earlier as well
      - select PUT method with url (http://localhost:8082/users/me) in authorization select the token type "Bearer Token" then paste the token
      - after that fill in the body (JSON) with RAW type according to the JSON data below
      - after that click send and the data has been updated
      - to make sure it's updated, you can check in MySQL Workbench. in the micro_db schema, right-click users then select "Select Rows - limit 1000"
{
  "fullName": "Budi Santoso Sarjana Komputer",
  "age": 26
}
  
  - if everything is correct and there are no errors, then the functions are running smoothly
  - if there are any questions or errors, feel free to contact email "leondong2205@gmail.com" for assistance
