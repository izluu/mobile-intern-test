package com.example.mobileinterntest.data.model

import com.google.gson.annotations.SerializedName

/*
    place_id:"8953615"
    licence:"https://locationiq.com/attribution"
    osm_type:"node"
    osm_id:"4922664269"
    boundingbox: [ "-23.6400111", "-23.6300111", "-46.646295", ... ]
    lat:"-23.6350111"
    lon:"-46.641295"
    display_name:"Conceição, Ciclovia Av. Dr. Hugo Beolchi, Vila Guarani, Jabaquara, São Paulo, Região Imediata de São Paulo, Região Metropolitana de São Paulo, Região Geográfica Intermediária de São Paulo, São Paulo, Southeast Region, 04310-040, Brazil"
    class:"railway"
    type:"station"
    importance:0.37667467544470085
    icon:"https://locationiq.org/static/images/mapicons/transport_train_station2.p.20.png"
 */
data class LocationDetail(
    @SerializedName("place_id") val placeId: Long,
    @SerializedName("licence") val licence: String,
    @SerializedName("osm_type") val osmType: String,
    @SerializedName("osm_id") val osmId: Long,
    @SerializedName("boundingbox") val boundingBox: List<String>,
    @SerializedName("lat") val lat: String,
    @SerializedName("lon") val lon: String,
    @SerializedName("display_name") val displayName: String,
    @SerializedName("class") val classLocation: String,
    @SerializedName("type") val type: String,
    @SerializedName("importance") val importance: Double,
    @SerializedName("icon") val icon: String
)
