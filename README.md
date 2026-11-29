# Campsite Reservation System - Pinedraw App
## CMPUT 301 Fall 2026 - Group Name: Mbappe

This is a CMPUT 301 group project at the University of Alberta.

Welcome to Pinedraw, our Android application that allows users to discover campsites and participate in a lottery-based reservation system. Instead of relying on the traditional first-come, first-served system, where popular campsites can fill up within seconds, Pinedraw gives everyone an equal chance to secure a reservation through a lottery. Users can enter lotteries for their preferred campsites, and those selected as winners can choose from the available dates and confirm their bookings.

Campsite owners can register and manage their campsites, create lotteries, and manage reservations. Administrators can also manage campsites and users through the admin dashboard.

The application is developed using Kotlin, Firebase Authentication, Cloud Firestore, Google Cloud Scheduler, OpenStreetMap, Android Studio, and GitHub.

## Features
The application currently has the following functionality:

### User Accounts
- Sign in as a guest
- View and update user profile information
- Add or change profile pictures
- Delete user accounts
- Access campsite browsing and owner features
- Manage lottery notifications and preferences
- Access the application's Policy & Guidelines
  
### Campsite Browsing
- Browse a list of published campsites
- Search campsites by name or location
- Filter campsites by price, rating, amenities, and location
- View campsite summaries, including location, maximum occupancy, and average rating.
- View detailed campsite descriptions, amenities, rules, pricing, and availability.
- View campsite photos
- View campsite QR codes and scan them to access campsite information

### Interactive Campsite Map (WOW Factor)
- View campsites on an interactive map
- Find campsites near your current location
- Search for locations such as Jasper
- View distances to campsites
- Explore campsite locations using OpenStreetMap
The map makes it easier for users to find campsites based on where they want to camp instead of only searching through a list. It uses OpenStreetMap to run.
  
### Campsite Management
- Register new campsites
- Add campsite information, including location, description, amenities, pricing and maximum occupancy
- Upload campsite images
- Set campsite rules and cancellation policies
- Manage campsite availability
- Edit existing campsites
- Create and manage lotteries
- View active, past and cancelled reservations
- Generate campsite QR codes
- Review and reject campsite reservations
  
### Lottery System
- Create lotteries for registered campsites
- Set lottery registration periods, booking dates, and number of winners
- Join a lottery while registration is open
- Prevent duplicate lottery entries
- Set waiting-list capacity limits
- Leave a lottery before registration closes
- Randomly select lottery winners
- Automatically run lottery draws using Google Cloud Scheduler
- Allow winners to book available campsite dates
- Allow winners to decline their reservation opportunity
- Select replacement winners when applicable
- Support lotteries with multiple campsites

### Reservations
- Book campsites after winning a lottery
- Choose check-in and check-out dates from an availability calendar
- Display booked dates as unavailable
- Prevent overlapping reservations
- Accept campsite rules before confirming a booking when required
- View reservation details
- View upcoming and past reservations
- Cancel reservations before the check-in date
- Review cancellation policies
- Update availability when reservations are cancelled

### Admin Features
- Access the admin dashboard through the profile screen
- View all registered campsites
- View campsite names, locations, owners, and publication status
- Open campsite details
- Remove campsites
- Close active lotteries and clear waiting lists when campsites are removed
- Manage campsite owners and other application content

### Lottery Notifications
- Notify users when lottery results are available
- Inform users whether they won or lost
- Show winners their booking deadlines
- Open lotteries directly from notifications
- Enable or disable lottery notifications through Settings

### Ratings and Reviews
- Rate campsites after completing a stay
- Submit ratings from 1 to 5 stars
- Leave feedback about campsite experiences
- Display average campsite ratings

### QR Codes
- Generate QR codes for published campsites
- Allow owners and entrants to view campsite QR codes
- Scan QR codes through the Discover screen
- Open the corresponding campsite information after scanning

### User Profile and Settings
- View and edit personal information
- Update full name, email, phone number, and city
- Add or change profile pictures
- Manage lottery notifications
- Access Policy & Guidelines

### Policy & Guidelines
- View application policies through Profile Settings
- Read campsite rules and reservation guidelines
- Review lottery participation rules and booking deadlines
- View information about cancellations, ratings, accounts, and notifications

### How the Lottery System Works
Pinedraw uses a lottery system instead of allowing users to book popular campsites on a first-come, first-served basis.
1) A campsite owner registers a campsite and creates a lottery
2) The owner sets the registration period, number of winners, and booking dates
3) Users enter the lottery while registration is open.
4) Once registration closes, winners are randomly selected through an automated draw
5) Winners are notified and given a deadline to book.
6) Selected users choose available dates and confirm their reservations.
7) The campsite's availability is updated after a reservation is confirmed.

### Testing
All tests are present in directories:
There are both Android and Unit tests in these respective folders.
app/src/androidTest/java/com/example/campsitereservationapp and app/src/test/java/com/example/campsitereservationapp
- To run tests, right-click the relevant test class in Android Studio and select Run.

### Project Documentation
Additional project documentation is available through the GitHub wiki.
- UI Mockups
- Storyboard Sequences
- CRC Cards
- Team Meeting Summaries
- Addressing TA feedback (PP2 and PP3)
- UML Class Diagrams
- Sprint, Work Planning and Work Distribution
  
### Group members:
- Ritesh Kumar Jena, CCID: rkjena
- Kavin Kumaran, CCID: kavinvas
- Robin Liu, CCID: robin9
- Siddh Patel, CCID: siddh1
- Abhishek Shah, CCID: arshah2
- Hasan Farhan Zia, CCID: hasanfar

### Project Status
Pinedraw was developed for CMPUT 301 Fall 2026 at the University of Alberta. The application has reached its final checkpoint, with the required user stories completed and main features ready for demonstration.

## License

This project is licensed under the Apache License 2.0.
See the [LICENSE.md](LICENSE.md) file for details
