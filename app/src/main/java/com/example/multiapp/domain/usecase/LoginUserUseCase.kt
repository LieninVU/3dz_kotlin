package com.example.multiapp.domain.usecase

import com.example.multiapp.data.database.dao.UserDao
import java.security.MessageDigest

class LoginUserUseCase(private val userDao: UserDao) {

    suspend operator fun invoke(email: String, password: String): Result<Unit> {
        return try {
            val user = userDao.findUserByEmail(email)
            if (user == null) {
                Result.failure(Exception("User not found"))
            } else {
                val passwordHash = hashPassword(password)
                if (passwordHash == user.passwordHash) {
                    Result.success(Unit)
                } else {
                    Result.failure(Exception("Invalid password"))
                }
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun hashPassword(password: String): String {
        val bytes = password.toByteArray()
        val md = MessageDigest.getInstance("SHA-256")
        val digest = md.digest(bytes)
        return digest.fold("") { str, it -> str + "%02x".format(it) }
    }
}