package com.chicagojoker.pawrtner.data.dto

import com.google.gson.annotations.SerializedName

data class DogDto(
    @SerializedName("image_link") val imageLink: String?,
    @SerializedName("good_with_children") val goodWithChildren: Int?,
    @SerializedName("good_with_other_dogs") val goodWithOtherDogs: Int?,
    @SerializedName("shedding") val shedding: Int?,
    @SerializedName("grooming") val grooming: Int?,
    @SerializedName("drooling") val drooling: Int?,
    @SerializedName("coat_length") val coatLength: Int?,
    @SerializedName("good_with_strangers") val goodWithStrangers: Int?,
    @SerializedName("playfulness") val playfulness: Int?,
    @SerializedName("protectiveness") val protectiveness: Int?,
    @SerializedName("trainability") val trainability: Int?,
    @SerializedName("energy") val energy: Int?,
    @SerializedName("barking") val barking: Int?,
    @SerializedName("min_life_expectancy") val minLifeExpectancy: Double?,
    @SerializedName("max_life_expectancy") val maxLifeExpectancy: Double?,
    @SerializedName("max_height_male") val maxHeightMale: Double?,
    @SerializedName("max_height_female") val maxHeightFemale: Double?,
    @SerializedName("min_height_male") val minHeightMale: Double?,
    @SerializedName("min_height_female") val minHeightFemale: Double?,
    @SerializedName("max_weight_male") val maxWeightMale: Double?,
    @SerializedName("max_weight_female") val maxWeightFemale: Double?,
    @SerializedName("min_weight_male") val minWeightMale: Double?,
    @SerializedName("min_weight_female") val minWeightFemale: Double?,
    @SerializedName("name") val name: String?
)