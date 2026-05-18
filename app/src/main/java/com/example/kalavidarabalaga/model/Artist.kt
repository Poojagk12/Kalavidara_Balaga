package com.example.kalavidarabalaga.model

import java.util.UUID

data class Review(
    val id: String = UUID.randomUUID().toString(),
    val reviewerName: String,
    val rating: Int, // 1 to 5
    val comment: String,
    val date: String
)

data class Artist(
    val id: Int,
    val name: String,
    val artForm: String,
    val district: String,
    val description: String,
    val leadName: String,
    val leadContact: String,
    val memberCount: Int,
    val experienceYears: Int,
    val equipment: List<String>,
    val imageUrl: String,
    val galleryImages: List<String> = emptyList(),
    val videoUrl: String? = null,
    val isFavorite: Boolean = false,
    val latitude: Double = 12.9716,
    val longitude: Double = 77.5946,
    val pricePerDay: String,
    val availability: String,
    val rating: Double = 4.5,
    val reviewCount: Int = 0,
    val reviews: List<Review> = emptyList()
)
