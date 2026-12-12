package id.ac.polbeng.gentaindianaluthfi.onlineservice.models

data class LoginResponse(
    val message: String,
    val error: Boolean,
    val data: User
)
