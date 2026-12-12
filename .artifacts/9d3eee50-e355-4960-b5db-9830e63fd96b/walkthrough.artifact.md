# Walkthrough - Online Service App (Modul 12: CRUD Lanjutan)

Fitur lanjutan aplikasi **Online Service App** sesuai dengan **Modul 12** telah berhasil diimplementasikan dan dikonfigurasi.

## Changes Made

### 1. Profile Management
- Updated `ProfileFragment` to display user profile details from session and added buttons for editing profile and deleting account.
- Created [EditProfileActivity.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/activities/EditProfileActivity.kt) and [activity_edit_profile.xml](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/res/layout/activity_edit_profile.xml) to update user data via Retrofit (`PUT /users`).
- Added `updateUser` and `deleteUser` methods in `UserService.kt`.

### 2. Services (Jasa) CRUD Management
- Created data models [Jasa.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/models/Jasa.kt) and [JasaResponse.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/models/JasaResponse.kt).
- Created [JasaService.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/services/JasaService.kt) interface for service listing, adding (`POST /services`), editing (`PUT /services`), and deleting (`DELETE /services/{id}`).
- Created [JasaAdapter.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/adapters/JasaAdapter.kt) and [jasa_list.xml](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/res/layout/jasa_list.xml) for displaying user services in a RecyclerView.
- Updated `ServiceFragment` to load user services and handle FloatingActionButton clicks (`AddJasaActivity`) and item clicks (`EditJasaActivity`).
- Created [AddJasaActivity.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/activities/AddJasaActivity.kt) and [EditJasaActivity.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/activities/EditJasaActivity.kt) along with their XML layouts.
- Registered new activities in `AndroidManifest.xml`.

## Verification Results

### Automated Tests
- Project built successfully (`gradle_build("app:assembleDebug")` passed with exit code 0).
