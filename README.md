🔹 What is this project in simple words?

This project is a real API automation framework used to test secured backend APIs.

It:

Calls APIs that need a Bearer token

Automatically handles token expiry

Tests the complete payment flow

Get payment summary

Create a payment

Update that payment

Delete that payment

Shares data (like paymentId) between tests

Is ready to run in CI/CD pipelines

👉 This is not a demo project, it matches how real companies automate APIs.

🔹 Why is the folder structure like this?

Each folder has only one responsibility:

Auth → handles authentication (token)

Base → common setup for tests

Config → reads values from config file

Constants → stores API endpoints

Pojo → request & response models

Specs → builds common request setup

Utils → shares data between tests

Service → makes API calls

Test → validates responses

👉 This is called Clean Architecture
👉 Rule followed: One class = one job

🔹 Why do we use config.properties?

The config file stores things like:

Base URL

Token

Credentials

Why?

No hardcoding in code

Same code works for QA / staging / prod

Easy to use in CI/CD

More secure

🔹 What does ConfigReader do?

It:

Reads values from config.properties

Provides them using keys like:

ConfigReader.get("auth.base.uri")


👉 Other classes don’t care where the value comes from, they just use it.

🔹 What is BaseTest used for?

It:

Runs once before tests

Sets the base URL for all APIs

So instead of writing full URLs everywhere, we write only:

/payment/registerPayment

🔹 What is TokenManager?

This is the brain of authentication.

It:

Gives a valid token to APIs

Reuses token if it’s still valid

Automatically refreshes when expired

👉 This prevents test failures after 30 minutes.

🔹 What is SpecFactory?

It creates a common request setup that includes:

Base URI

Authorization header

Content-Type

So every API call automatically gets these values.

🔹 Why EndPoints class?

All API paths are stored in one place.

If an endpoint changes:

Update it once

All tests work again

🔹 Why POJO classes?

POJOs represent request and response bodies.

They:

Make code clean

Avoid writing raw JSON strings

Help with auto-mapping

Instead of messy JSON, we pass Java objects.

🔹 What is TestDataSource?

It:

Stores shared data like paymentId

Allows one test to use data from another

This is required for end-to-end flow testing.

🔹 What is PaymentService?

This is the business layer.

It:

Makes actual API calls

Keeps test classes clean

Allows reuse of API logic

Tests only validate, they don’t build requests.

🔹 What is PaymentTest?

This is where validation happens.

It:

Executes APIs in correct order

Verifies responses

Uses real data flow:

Create → Update → Delete

This is called End-to-End API Lifecycle Testing.

🔹 Why is this framework strong?

Because it:

Handles authentication properly

Manages token expiry

Follows clean architecture

Is reusable and maintainable

Works in CI/CD

Is interview-ready

🎯 One-line interview answer

“This is a layered API automation framework with centralized configuration, token management, reusable request setup, POJO-based data handling, and full end-to-end API validation.”
