# Student directory browser checks

Run the README setup against a fresh lab database with 12 sample records. Use a browser profile that accepts first-party cookies. These checks passed in Chromium 131 using Tomcat 10.1 and MySQL 8.4.

| Step | Expected result |
| --- | --- |
| Open the directory | The 12 seed records include Imran N. |
| Search for AI & DS, then reopen the home URL | The search field retains the ampersand. Three rows remain, including Iniya A. |
| Click Clear | The directory returns to the full set of rows. |
| Add Test Name, demo@example.org, Test, GPA 8, semester 4, Karur | The new row appears first. |
| Edit the first row, change semester to 6 and save | Semester 6 is visible in the directory. |
| Delete the test record and confirm | Test Name disappears. The sample records remain. |

For additional validation, try a duplicate email and a semester outside 1–8. Check that both attempts leave the original records intact. These extra cases are suggested manual exercises.
