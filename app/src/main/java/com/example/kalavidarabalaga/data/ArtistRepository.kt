package com.example.kalavidarabalaga.data

import com.example.kalavidarabalaga.model.Artist
import com.example.kalavidarabalaga.model.Review
import java.text.SimpleDateFormat
import java.util.*
import kotlin.random.Random

object ArtistRepository {

    fun getArtists(): List<Artist> {

        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

        val districts = listOf(
            "Shimoga", "Mandya", "Udupi",
            "Mysore", "Dharwad", "Bangalore", "Mangalore"
        )

        // 🎭 CLEAN TROUPE NAME BASES (NO CODES, NO DISTRICT INSIDE NAME)
        val troupeNames = listOf(
            "Rudra Troupe",
            "Navarasa Troupe",
            "Sannidhi Troupe",
            "Chaitanya Troupe",
            "Shrishti Troupe",
            "Taranga Troupe",
            "Nrithya Vedha Troupe",
            "Kala Vaibhava Troupe",
            "Samskara Troupe",
            "Aarohana Troupe",
            "Bhavya Troupe",
            "Vibha Troupe"
        )

        val leadNames = listOf(
            "Raghavendra Hegde", "Shiva Kumar", "Mahesh Rao",
            "Naveen Shetty", "Kiran Gowda", "Arun Bhat",
            "Suresh Nayak", "Vishwanath Rao", "Manjunath Gowda"
        )

        val reviewerNames = listOf(
            "Arjun Rao", "Sneha Shetty", "Rahul Kumar",
            "Divya Hegde", "Megha Prasad", "Vikram Shetty",
            "Ananya Rao", "Suresh Bhat", "Pooja Kulkarni"
        )

        val artFormsData = listOf(

            ArtFormData(
                name = "Dollu Kunitha",
                videoId = "bqT6jqrLeKU",
                description = "Powerful drum dance of Karnataka with synchronized rhythm.",
                minPrice = 12000,
                maxPrice = 25000,
                leadTitle = "Leader",
                minMembers = 10,
                maxMembers = 16,
                equipment = listOf("Drums", "Cymbals", "Costume"),
                image = "https://images.pexels.com/photos/10901817/pexels-photo-10901817.jpeg",
                gallery = listOf(
                    "https://images.pexels.com/photos/5562271/pexels-photo-5562271.jpeg",
                    "https://images.pexels.com/photos/10901811/pexels-photo-10901811.jpeg",
                    "https://images.pexels.com/photos/33953250/pexels-photo-33953250.jpeg"
                )
            ),

            ArtFormData(
                name = "Karadi Majalu",
                videoId = "hCRt2wRvQHU",
                description = "Traditional percussion ensemble of North Karnataka.",
                minPrice = 7000,
                maxPrice = 12000,
                leadTitle = "Leader",
                minMembers = 8,
                maxMembers = 14,
                equipment = listOf("Karadi Drum", "Shehnai", "Duff"),
                image = "https://images.pexels.com/photos/13724726/pexels-photo-13724726.jpeg",
                gallery = listOf(
                    "https://images.pexels.com/photos/16426064/pexels-photo-16426064.jpeg",
                    "https://images.pexels.com/photos/37364467/pexels-photo-37364467.jpeg",
                    "https://images.pexels.com/photos/37364468/pexels-photo-37364468.jpeg"
                )
            ),

            ArtFormData(
                name = "Yakshagana",
                videoId = "KMmAdlSk6R4",
                description = "Traditional theatre combining dance, music and storytelling.",
                minPrice = 25000,
                maxPrice = 60000,
                leadTitle = "Leader",
                minMembers = 15,
                maxMembers = 25,
                equipment = listOf("Chande", "Maddale", "Costume"),
                image = "https://images.pexels.com/photos/29345538/pexels-photo-29345538.jpeg",
                gallery = listOf(
                    "https://images.pexels.com/photos/19101247/pexels-photo-19101247.jpeg",
                    "https://images.pexels.com/photos/33953259/pexels-photo-33953259.jpeg",
                    "https://images.pexels.com/photos/29345529/pexels-photo-29345529.jpeg"
                )
            ),

            ArtFormData(
                name = "Veeragase",
                videoId = "N3aw8bHFgx4",
                description = "Devotional Shiva dance with intense energy.",
                minPrice = 8000,
                maxPrice = 15000,
                leadTitle = "Leader",
                minMembers = 6,
                maxMembers = 12,
                equipment = listOf("Sword", "Trishula", "Costume"),
                image = "https://images.pexels.com/photos/32819595/pexels-photo-32819595.jpeg",
                gallery = listOf(
                    "https://images.pexels.com/photos/28304870/pexels-photo-28304870.jpeg",
                    "https://images.pexels.com/photos/32819588/pexels-photo-32819588.jpeg",
                    "https://images.pexels.com/photos/36849624/pexels-photo-36849624.jpeg"
                )
            ),

            ArtFormData(
                name = "Pooja Kunitha",
                videoId = "z7rpH5C0FfA",
                description = "Ritual dance balancing sacred bamboo structures.",
                minPrice = 10000,
                maxPrice = 20000,
                leadTitle = "Leader",
                minMembers = 8,
                maxMembers = 12,
                equipment = listOf("Bamboo Structure", "Temple Items", "Silk Dress"),
                image = "https://bangaloreinternationalcentre.org/wp-content/uploads/Header-jaanapada-1216x456.png",
                gallery = listOf(
                    "https://gallery.mapunity.com/uploads/image/image_upload/478/PUJA-KUNITA.JPG",
                    "https://pbs.twimg.com/media/DPZbxa7VAAAihYV.jpg",
                    "https://bangaloreinternationalcentre.org/wp-content/uploads/Thumbnail-jaanapada.jpg"
                )
            ),

            ArtFormData(
                name = "Kamsale",
                videoId = "hrQe1ElSnyg",
                description = "Devotional folk art using brass cymbals.",
                minPrice = 9000,
                maxPrice = 18000,
                leadTitle = "Leader",
                minMembers = 10,
                maxMembers = 18,
                equipment = listOf("Brass Cymbals", "Beads", "Traditional Dress"),
                image = "https://wtsindiamedia.s3.amazonaws.com/sitemedia/2013/04/DSC_01763.jpg",
                gallery = listOf(
                    "https://gallery.mapunity.com/uploads/image/image_upload/477/beesu-kamsale.JPG",
                    "https://www.kahibati.com/media/catalog/product/cache/1/image/8ffa1e7eabdca2825fc9e574d2f1afaf/t/a/taal_front.jpg",
                    "https://bangaloreinternationalcentre.org/wp-content/uploads/Header_POSTER-77-1216x456.png"
                )
            )
        )

        return List(60) { i ->

            val data = artFormsData[i % artFormsData.size]

            val troupeName = troupeNames[i % troupeNames.size]

            val district = districts[i % districts.size]

            val leadName = leadNames[i % leadNames.size]

            val reviews = List(Random.nextInt(3, 6)) {
                Review(
                    reviewerName = reviewerNames.random(),
                    rating = Random.nextInt(4, 6),
                    comment = listOf(
                        "Amazing cultural performance!",
                        "Very energetic and professional!",
                        "Authentic folk tradition!",
                        "Beautiful coordination!",
                        "Mesmerizing experience!"
                    ).random(),
                    date = sdf.format(Date())
                )
            }

            val priceRounded =
                (Random.nextInt(data.minPrice, data.maxPrice) / 500) * 500

            Artist(
                id = i + 1,
                name = troupeName,   // ✅ CLEAN NAME ONLY
                artForm = data.name,
                district = district, // ✅ RESTORED PROPERLY
                description = data.description,
                leadName = leadName,
                leadContact = "9${Random.nextLong(100000000, 999999999)}",
                memberCount = Random.nextInt(data.minMembers, data.maxMembers + 1),
                experienceYears = 10 + (i % 20),
                equipment = data.equipment,
                imageUrl = data.image,
                galleryImages = data.gallery,
                videoUrl = "https://www.youtube.com/watch?v=${data.videoId}",
                pricePerDay = "₹${"%,d".format(priceRounded)}",
                availability = "Open for Bookings",
                rating = 4.2 + Random.nextDouble(0.6),
                reviewCount = reviews.size,
                reviews = reviews
            )
        }
    }

    data class ArtFormData(
        val name: String,
        val videoId: String,
        val description: String,
        val minPrice: Int,
        val maxPrice: Int,
        val leadTitle: String,
        val minMembers: Int,
        val maxMembers: Int,
        val equipment: List<String>,
        val image: String,
        val gallery: List<String>
    )
}