# Decisions

<<<<<<< HEAD
**Name: PRIYA M**

**Date started: 24-06-2025**

**Date submitted:25-06-2025**
=======
**Name:**

**Date started:**

**Date submitted:**
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

In two or three sentences, describe your overall approach before getting into specifics.
What did you read first? What did you prioritise, and why?

<<<<<<< HEAD
    I started by reading the controller, service, repository, DTO, and utility classes to understand how transaction data flows through the application. Since the assessment specifically mentioned issues with the monthly spend report, I prioritized understanding the spending calculation logic and identifying any incomplete implementations before making changes.

=======
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1
---

## 1. Code & Design Decisions

**The codebase includes an `Auditable` abstract class that is not currently used by any
entity. What did you do with it, if anything? Walk through your reasoning — what is the
purpose of the Auditable pattern, what are the tradeoffs of using it versus not, and why
did you make the choice you did?**

<<<<<<< HEAD
    I noticed the Auditable class but chose not to integrate it into the existing entities. The purpose of an Auditable pattern is to automatically track information such as creation and update timestamps across multiple entities without repeating code. While it would be useful in a real-world application, integrating it would require entity changes and additional testing. Since it was not related to the broken functionality mentioned in the assessment, I decided not to make unnecessary changes and focused on the transaction module instead.
=======
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1


**`TransactionResponse` is used as the outbound DTO for the API. What changes did you
make to it, if any? Why does the shape of a response DTO matter — and what is the risk
of returning an entity directly from a controller?**

<<<<<<< HEAD
    I added accountId and category to TransactionResponse and updated the mapping method to include those values. These fields are part of the transaction data and are useful for API consumers.

    I prefer using DTOs rather than returning entities directly because DTOs allow the API response to be controlled independently from the database model. Returning entities directly can expose internal fields unintentionally and can make future database changes affect API consumers.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**The `BudgetCalculator` requires grouping and sorting data. What data structure or
approach did you choose to implement it? Walk through the alternatives you considered
and why you landed where you did.**

<<<<<<< HEAD
    I used Java Streams along with grouping and aggregation operations. Transactions are grouped by category, their amounts are summed, and the results are sorted in descending order before being collected into a LinkedHashMap.

    I considered using traditional loops and manually maintaining maps, but the Stream API made the implementation more concise and easier to read. LinkedHashMap was chosen because it preserves insertion order after sorting.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**Were there any decisions you made that are not covered by the questions above? Describe
the most significant one and your reasoning.**

<<<<<<< HEAD
    The most significant additional decision was implementing the date range filtering functionality through the repository layer. The service method existed but always returned an empty list. Using a repository query keeps the filtering logic simple and allows the database to handle the date filtering efficiently.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

---

## 2. Bug Fixes & Issues Found

**Describe each problem you found in the codebase. For each one: where was it, how did
you identify it, what did it cause, and how did you fix it?**

<<<<<<< HEAD
1. Date range filtering was incomplete

    Location: TransactionServiceImpl

    The getTransactionsByDateRange() method always returned an empty list. I identified this while reviewing the service implementation and comparing it with the available API functionality.
    
    Impact: Date range filtering did not work at all.

    Fix: Added a repository method and implemented the service method using findByTransactionDateBetween().

2. BudgetCalculator was incomplete

    Location: BudgetCalculator

    The method returned an empty map instead of calculating category totals.

    Impact: Top spending category functionality could not work correctly.

    Fix: Implemented grouping, aggregation, sorting, and limiting logic.

3. TransactionResponse was missing fields

    Location: TransactionResponse

    The response object did not include accountId and category.

    Impact: API consumers received incomplete transaction information.

    Fix: Added the missing fields and updated the mapper.

4. Monthly spend boundary bug

    Location: TransactionServiceImpl

    The monthly spend calculation excluded transactions that occurred on the first day of the month because it used strict date comparisons.

    Impact: Monthly spend totals could be incorrect.

    Fix: Updated the date comparison logic to include transactions that occur on the boundary dates.

**Were there any problems you noticed but chose not to fix? If so, explain why.**

    I noticed the unused Auditable class. I chose not to integrate it because it was unrelated to the identified issues and would require broader changes that were outside the scope of the assessment.
=======


**Were there any problems you noticed but chose not to fix? If so, explain why.**

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1


---

## 3. Testing Decisions

**What tests did you write in `TransactionCandidateTest.java`? For each test, explain
what behaviour it validates and why you chose to cover that behaviour.**
<<<<<<< HEAD
    
    I added tests for:

    Date range transaction retrieval to verify that transactions are correctly returned within a specified date range.
    Empty date range results to verify correct behaviour when no transactions match.
    Delete transaction functionality to verify that the service delegates deletion to the repository.
    Monthly spend boundary scenarios to verify that transactions on the first and last day of the month are included.
    Top spending category calculations to verify grouping and sorting behaviour.
    Top N category limits to verify that only the requested number of categories are returned.
    These tests were chosen because they directly cover the incomplete implementations and bugs I identified while reviewing the code.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1


**What did you deliberately not test, and why? If you had more time, what would be the
next most important test to add?**

<<<<<<< HEAD
    I did not add controller-level tests because the main issues were located in the service and utility layers. I focused on testing the business logic where the bugs actually existed.
    If I had more time, I would add integration tests covering the full API flow from controller to database.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**What is the difference between what `TransactionServiceTest` covers and what your
`TransactionCandidateTest` covers? Are they testing the same things?**

<<<<<<< HEAD
    They are related but not identical.

    TransactionServiceTest focuses on existing service functionality such as retrieval, creation, and aggregation behaviour.

    TransactionCandidateTest focuses on the functionality I implemented or fixed, including regression tests for date range filtering and month-boundary calculations. Its purpose is to ensure that the identified issues do not reappear in future changes.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

---

## 4. AI Tool Usage

AI tool usage is expected and encouraged. Using AI is not cheating — it is a core skill
of modern engineering. What we are evaluating is whether you used it thoughtfully:
whether you understood and verified what it produced, and whether you can recognise
when its output should not be trusted.

**Which AI tools did you use? (e.g. ChatGPT, Claude, GitHub Copilot, Cursor, other)**

<<<<<<< HEAD
    I used ChatGPT during this assessment.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**Give two or three specific examples of how you used AI on this project. For each:
what did you prompt it with, what did it return, and what did you accept, change, or
reject?**

<<<<<<< HEAD
    1. I used ChatGPT to review the project structure and identify incomplete implementations. It helped point out areas such as the date range filtering method and BudgetCalculator implementation. I verified the suggestions against the code before applying any changes.
    2. I used ChatGPT to discuss possible approaches for implementing category aggregation and sorting. I used the general approach but reviewed and adjusted the implementation to fit the project structure.
    3. I used ChatGPT to review potential test cases for the identified bugs and used those suggestions as a starting point when writing tests.
=======

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1

**Describe a moment where AI gave you something wrong, incomplete, or subtly misleading.
How did you catch it, and what did you do?**

<<<<<<< HEAD
    One example was when AI suggested additional validation changes that were not directly related to the assessment requirements. After reviewing the codebase and project scope, I decided not to prioritize those changes and instead focused on fixing the incomplete functionality and business-critical bugs.

**What is your general philosophy on using AI when writing backend code? Where does it
help, and where do you not trust it?**
    
    I see AI as a productivity tool rather than a source of truth. It is useful for understanding unfamiliar code, exploring implementation ideas, and generating test scenarios. However, I do not trust AI-generated code without reviewing it carefully because it can make incorrect assumptions about the project structure or requirements.
=======


**What is your general philosophy on using AI when writing backend code? Where does it
help, and where do you not trust it?**

>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1


---

## 5. What You'd Do Next

**If you had two more days on this project, what would you build or fix first?
List in priority order, with one sentence of justification for each.**

<<<<<<< HEAD
    Add integration tests covering the complete API flow to improve confidence in the application.
    Integrate the existing Auditable pattern to support automatic audit tracking.
    Add pagination and additional filtering options for transaction retrieval endpoints.
    Improve validation and error handling for invalid requests.

**What is the biggest remaining risk or weakness in the code you have submitted?**

    The biggest remaining weakness is limited automated test coverage. The critical business logic is covered, but additional integration and end-to-end tests would provide stronger protection against future regressions.    
=======


**What is the biggest remaining risk or weakness in the code you have submitted?**
>>>>>>> 5e00c1d10cfc540618f38a799c694eca111b2bd1
