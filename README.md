# Take-Home Challenge: “Campaign Play Processor”

---
## Description
- This application simulates a simplified RTB play log ingestion pipeline — the kind of async processing a DOOH company does.
Screens send play events, which are queued, processed, and aggregated for dashboards. 

- DOOH platform receives play events from digital screens — each time an ad plays, the screen sends a small message like this: 

{ "screen_id": "screen-102", "campaign_id": "cmp-2025-123", "timestamp": "2025-10-16T09:21:13Z"}

---

## Tech choices:

- Language: Java v.21 < Latest stable version which I worked with. Additionally, I learned programming in Java (currently most comfortable with)

- Framework: Spring < To make life easier, most versatile framework for Java ( in my opinion), have had the most exposure to it.

- Dependency Manager : Gradle <- >Similar to Maven, which I have used in the past more frequently, decided to try new things.

- FrontEnd : React <- First impulse was to use Thymeleaf, but wanted to access the tech stack Blindspot works with and additionally the ease of statefulness which React provides, which makes it easier for the autorefresh part of the challenge.

- Database : MongoDB <- It was listed as one of the options in the challenge rules and I have also used in the past.

- Testing: manual testing via PostMan + browser (Chrome) - I am familiar with PostMan and usually use Chrome as web browser.

---

## Setup:

- Spring Profile for dev / prod for db connection
- CORS for local web requests ( to test frontend+backend connectivity)

- Start local DB with MongoDB Compass (important to be done before starting the Backend App as otherwise it will fail to start)
- Start Backend Application on port 8080 default.
- Start Frontend Application on port 3000 default. ( Reason for needing CORS)
- Optional : make a few PostMan requests on the following:
```declarative
curl --location 'http://localhost:8080/events' \
--header 'Content-Type: application/json' \
--data '{
    "screen_id": "screen-102",
    "campaign_id": "campaign-1396",
    "timestamp": "2025-10-16T09:21:13Z"
}'
```
- Or press the "Simulate Event" button a few times. Note: On click, a random play event will be generated as opposed to the Postman approach, which increments on the same campaign, so Play Count can be more easily observed.

---

## Improvements: 

- Switch from in memory Queue solution to Redis, as it decouples from the Application and it more effective at handling large volumes of requests. Using an in memory solution was the most easiest approach for me, as I have yet to fully integrate a Redis solution in such a manner and I was worried about time constraint limit on the challenge.
- MongoDB - I decided to go with an external DB to show that I am familiar with the approach of using external resources.
- Implement additional visibility in the Frontend for when the state of the application is processing or not processing via the "ToggleProcess" button.
- The method for toggling process does not literally stop the execution of the async schedule, it simply exits earlier. I assume there must be a better and more proper way of disabling the scheduler.
- Minimal validation/testing has been provided. Adding more tests would make the application more error resistant/more reliable, which could be done through the addition of extra error handling.
- When multiple campaigns are generated, they start to overlap in the web browser in the bar chart, not display each campaign name properly, making visibility unsatisfactory. Additional tweaking of spacing and configuration of the Bar chart could be done.
- Additional beautifying for UI.
- Add option / form for the user to add a specific campaign, instead of simply random generating a play event. 
- Add feature to be able to clear the in-memory Campaign Stats Store from the UI, currently the only way to reset the Stats is by restarting the application.
- Add a way to clear the DB of records, currently the only way to clear the DB of records is manually.

## Time Spent:

- It is a bit difficult to track all the effective time used in setting up all the app, but in a ballpark ratio:
- Approximately 4 hours for researching and multiple readings of the requirements, spread up at multiple steps through the development.
- Around 2 hours for backend
- Approximately the same, maybe a bit more, for frontend.
- Around the same amount for actually making the deployment in AWS ( Struggled a bit with CORS configuration/ FE-BE-DB connectivity configurations / environment variable syntax)
- I kept returning and modifying/ changing aspects at each level multiple times, so I am inclined to believe / quantify as more hours than the time constraint mentioned.




