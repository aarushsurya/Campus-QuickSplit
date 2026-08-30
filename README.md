# Campus QuickSplit

Campus QuickSplit is a simple Android application designed to make splitting everyday expenses among students easier. It can be used for common shared expenses such as food, travel, printouts, subscriptions, and other group payments.

The app was developed using Kotlin and Jetpack Compose in Android Studio.

## Phase 1

This repository currently contains the Phase 1 implementation of Campus QuickSplit.

The main focus of Phase 1 is to build the core expense-splitting functionality and a simple, usable interface.

## Features

### Add Expense

Users can enter:

- Expense title
- Amount
- Person who paid
- Participants involved in the expense
- Expense category

The application divides the expense equally among all participants.

### Dashboard

The Dashboard provides a summary of the group's expenses.

It displays:

- Total group spending
- Individual balances
- Amount a person should receive
- Amount a person owes
- Whether a person's balance is settled

Balances are calculated across all expenses added during the session.

### Activity Log

The Activity section maintains a record of expenses added during the session.

Each transaction displays:

- Expense title
- Category
- Amount
- Person who paid
- Participants
- Date and time of the transaction

### Input Validation

Basic validation has been implemented to prevent invalid expenses.

The application checks for:

- Empty fields
- Invalid amounts
- Zero or negative amounts
- Missing participants
- A payer who is not included among the participants

## Example

Consider a dinner expense of ₹600 shared between Aarush, Rahul and Adithya.

Aarush pays the entire ₹600.

Each person's share is:

₹600 / 3 = ₹200

Therefore, after the transaction:

- Aarush should receive ₹400
- Rahul owes ₹200
- Adithya owes ₹200

If more expenses are added, Campus QuickSplit automatically combines them to calculate the updated net balance of every participant.

## App Screenshots

### Dashboard

![Dashboard](screenshots/dashboard.png)

### Add Expense

![Add Expense](screenshots/add_expense.png)

### Activity

![Activity](screenshots/activity.png)
## Tech Stack

- Kotlin
- Jetpack Compose
- Android Studio
- Material 3

## Project Structure

The project separates the application UI from the expense and balance calculation logic.

`MainActivity.kt`
- Contains the Jetpack Compose UI
- Handles Dashboard, Add Expense and Activity screens

`Expense.kt`
- Defines the data model for an expense

`QuickSplitManager.kt`
- Stores expenses during the current session
- Calculates total spending
- Calculates aggregated balances

## Current Scope

Phase 1 currently supports equal expense splitting and session-based expense tracking.

Data is currently stored in memory and resets when the application is restarted. Persistent local storage is not part of the current Phase 1 implementation.

## Future Improvements

Possible future additions include:

- Local database persistence
- Unequal and percentage-based splitting
- Group creation and management
- Expense editing and deletion
- Search and filtering
- Improved settlement tracking
- Exporting expense reports

## Running the Project

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Allow Gradle to finish syncing.
4. Select an Android emulator or connected Android device.
5. Run the `app` configuration.

## Author

Aarush Suryanarayanan