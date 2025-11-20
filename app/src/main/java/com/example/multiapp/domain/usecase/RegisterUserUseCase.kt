package com.example.multiapp.domain.usecase

import com.example.multiapp.data.database.dao.UserDao
import com.example.multiapp.data.database.entity.UserEntity
import java.security.MessageDigest

class RegisterUserUseCase(private val userDao: UserDao) {

    suspend operator fun invoke(email: String, password: String): Result<Unit> {
        return try {
            if (userDao.findUserByEmail(email) != null) {
                Result.failure(Exception("User with this email already exists"))
            } else {
                val passwordHash = hashPassword(password)
                val user = UserEntity(email = email, passwordHash = passwordHash)
                userDao.insertUser(user)
                Result.success(Unit)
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