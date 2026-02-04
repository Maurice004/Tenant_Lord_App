# Tenant_Lord_App

Connecting tenants with landlords through a location-aware rental marketplace.

## Overview
Tenant_Lord_App is an Android-first application that helps landlords advertise available rental units and helps tenants quickly discover nearby vacancies. The goal is to reduce the time and friction of searching for housing by combining verified listings, smart filtering, and direct communication between landlords and tenants.

## Core Roles
- **Landlords** create profiles, publish listings, and manage availability.
- **Tenants** create profiles, search listings, save favorites, and request viewings.

## MVP Features
### Landlord
- Account creation and profile management
- Create, edit, and remove listings
- Add photos, pricing, and availability
- Mark units as occupied/vacant
- Respond to tenant inquiries

### Tenant
- Account creation and profile management
- Search by location, price, and bedrooms
- Map + list view of nearby listings
- Save favorites and request viewings
- In-app messaging with landlords

### Shared
- Verified phone/email
- Notifications for new messages and listing updates
- Basic reporting for inappropriate listings

## Suggested Tech Stack
- **Android:** Kotlin + Jetpack Compose
- **Backend:** Firebase (Auth, Firestore, Storage, FCM)
- **Maps:** Google Maps SDK
- **Analytics:** Firebase Analytics + Crashlytics

## Next Steps
1. Validate the MVP with a small group of landlords and tenants.
2. Sketch user flows and wireframes.
3. Define the data model, screen list, and API contracts (see docs).
4. Create an Android project skeleton and connect Firebase.
5. Implement authentication, listings CRUD, and search.

## Repo Structure (planned)
```
app/
  src/
    main/
      java/
      res/
```

## Documentation
- Product brief: `docs/PRODUCT_BRIEF.md`
- Implementation plan: `docs/IMPLEMENTATION_PLAN.md`

## Development
1. Install Android Studio and the Android SDK (API 34).
2. Open the project and let Gradle sync dependencies.
3. Run the `app` configuration on an emulator or device.

## Contributing
Open an issue with ideas or feedback.
