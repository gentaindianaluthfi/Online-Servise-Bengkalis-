# Implementation Plan - Online Service App (Modul 12: CRUD Lanjutan)

Implementasi fitur lanjutan aplikasi "Online Service App" sesuai dengan Modul 12 (Manajemen Profil Pengguna: Edit & Hapus Akun, serta CRUD Jasa Pengguna dengan RecyclerView, Adapter, Tambah, Edit, dan Hapus Jasa).

## User Review Required

- **Modul 12 Features**:
  1. Manajemen Profil: `ProfileFragment` dengan data user lengkap, tombol Ubah Profil (`EditProfileActivity`), dan Hapus Akun.
  2. Manajemen Jasa (Services CRUD): `ServiceFragment` dengan `RecyclerView` dan `JasaAdapter`, Tambah Jasa (`AddJasaActivity`), Edit/Hapus Jasa (`EditJasaActivity`).

## Proposed Changes

### 1. Resources & Strings
#### [MODIFY] [strings.xml](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/res/values/strings.xml)
- Menambahkan string untuk form edit profile, tambah jasa, edit jasa, dll.

### 2. Profile Management
#### [MODIFY] [fragment_profile.xml](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/res/layout/fragment_profile.xml)
#### [NEW] [activity_edit_profile.xml](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/res/layout/activity_edit_profile.xml)
#### [NEW] [EditProfileActivity.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/activities/EditProfileActivity.kt)
#### [MODIFY] [ProfileFragment.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/fragments/ProfileFragment.kt)
#### [MODIFY] [UserService.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/services/UserService.kt) (tambah `updateUser` dan `deleteUser`)

### 3. Services (Jasa) CRUD Management
#### [NEW] [Jasa.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/models/Jasa.kt)
#### [NEW] [JasaResponse.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/models/JasaResponse.kt)
#### [NEW] [JasaService.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/services/JasaService.kt)
#### [NEW] [JasaAdapter.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/adapters/JasaAdapter.kt)
#### [MODIFY] [fragment_service.xml](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/res/layout/fragment_service.xml)
#### [NEW] [jasa_list.xml](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/res/layout/jasa_list.xml)
#### [MODIFY] [ServiceFragment.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/fragments/ServiceFragment.kt)
#### [NEW] [activity_add_jasa.xml](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/res/layout/activity_add_jasa.xml)
#### [NEW] [AddJasaActivity.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/activities/AddJasaActivity.kt)
#### [NEW] [activity_edit_jasa.xml](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/res/layout/activity_edit_jasa.xml)
#### [NEW] [EditJasaActivity.kt](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/java/id/ac/polbeng/gentaindianaluthfi/onlineservice/activities/EditJasaActivity.kt)
#### [MODIFY] [AndroidManifest.xml](file:///C:/Users/genta/AndroidStudioProjects/OnlineService/app/src/main/AndroidManifest.xml)

## Verification Plan

### Automated Tests
- Build project via `gradle_build("app:assembleDebug")` to verify compilation.
