package com.enesmut.earthquake.data
import retrofit2.http.GET
import retrofit2.http.Query
import com.enesmut.earthquake.data.USGSResponseDto
// data/remote/USGSService.kt
interface USGSService {

    // --- TÜRKİYE BBOX (mevcut fonksiyonun) ---
    @GET("query")
    suspend fun getEarthquakesTR(
        @Query("format") format: String = "geojson",
        @Query("starttime") startTime: String,
        @Query("endtime") endTime: String,

        // merkez + yarıçap (km)
        @Query("minlatitude") minLat: Double = 34.0,
        @Query("maxlatitude") maxLat: Double = 43.5,
        @Query("minlongitude") minLon: Double = 24.0,
        @Query("maxlongitude") maxLon: Double = 47.0,


        // isteğe bağlı server-side daraltma (payload küçülür)
        @Query("minmagnitude") minMag: Int? = 5,

        // sıralama + kayıt sayısı
        @Query("orderby") orderBy: String = "time",
        @Query("limit") limit: Int = 5000,

        // sadece deprem olayları
        // @Query("eventtype") eventType: String = "earthquake"
    ): USGSResponseDto


    // --- ÇEMBER (İL MERKEZİ + RADIUS) ---
    @GET("query")
    suspend fun getEarthquakesCircle(
        @Query("format") format: String = "geojson",
        @Query("starttime") startTime: String,
        @Query("endtime") endTime: String,

        // merkez + yarıçap (km)
        @Query("minlatitude") minLat: Double = 34.0,
        @Query("maxlatitude") maxLat: Double = 43.5,
        @Query("minlongitude") minLon: Double = 24.0,
        @Query("maxlongitude") maxLon: Double = 47.0,


        // isteğe bağlı server-side daraltma (payload küçülür)
        @Query("minmagnitude") minMag: Int? = 5,

        // sıralama + kayıt sayısı
        @Query("orderby") orderBy: String = "time",
        @Query("limit") limit: Int = 5000,

        // sadece deprem olayları
       // @Query("eventtype") eventType: String = "earthquake"
    ): USGSResponseDto
}