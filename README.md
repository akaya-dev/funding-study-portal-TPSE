To run the code:

1. Install JDK 25
2. set java environment to JDK 25
3. install the jar at: ??
4. open the download location via cmd and run this command: java -jar student-funding-portal-0.0.1-SNAPSHOT.jar
5. go to localhost:8080/form
6. done

## Database setup
1. Install PostgreSQL and start it.
2. Create a database named `funding_portal`.
3. Set the environment variable `DB_PASSWORD` to Postgres password.
   (Optional: `DB_USERNAME` but, it is default to `postgres` and `DB_URL`)
4. Start the app, tables are created automatically)