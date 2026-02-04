# Implementation Plan: Tenant_Lord_App

## Phase 0: Discovery & Validation (1-2 weeks)
- Interview 5-10 landlords and 10-15 tenants.
- Validate required listing fields, pricing ranges, and preferred contact methods.
- Confirm most requested filters (price, bedrooms, distance, amenities).

## Phase 1: Foundation (2-3 weeks)
### Architecture
- Android app (Kotlin + Jetpack Compose)
- Firebase Auth (email/phone), Firestore (data), Storage (images), FCM (notifications)
- Google Maps SDK for listing discovery

### Core Screens
1. Onboarding (role selection)
2. Authentication (sign up / login)
3. Tenant Home (map + list)
4. Listing Details
5. Favorites
6. Landlord Dashboard
7. Create/Edit Listing
8. Messages

### Data Model (Draft)
**User**
- id, role (landlord|tenant), name, phone, email, photoUrl, createdAt

**Listing**
- id, landlordId, title, description, price, bedrooms, bathrooms
- location (lat, lng, address), amenities, photos[]
- status (vacant|occupied), availableFrom, createdAt, updatedAt

**MessageThread**
- id, listingId, landlordId, tenantId, lastMessageAt

**Message**
- id, threadId, senderId, body, createdAt

**Favorite**
- tenantId, listingId, createdAt

## Phase 2: MVP Build (4-6 weeks)
- Auth flows with role-based onboarding.
- Listing CRUD + image upload.
- Map + list browsing with filters.
- Listing details + inquiry flow.
- Favorites.
- Messaging (basic).

## Phase 3: Quality & Trust (2-3 weeks)
- Report listing flow.
- Profile verification prompts.
- Usage analytics dashboards.

## Phase 4: Pilot & Iterate (2-4 weeks)
- Invite pilot landlords.
- Collect feedback and iterate on search UX.
- Add pricing guidance and listing templates.

## Milestones
1. **M1**: Auth + role-based routing complete.
2. **M2**: Listing CRUD + media upload complete.
3. **M3**: Tenant search (map + list + filters) complete.
4. **M4**: Messaging + favorites complete.
5. **M5**: Pilot launch.
