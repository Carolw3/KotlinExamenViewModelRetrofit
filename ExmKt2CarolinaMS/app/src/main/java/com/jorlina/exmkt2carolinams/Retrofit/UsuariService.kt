package com.jorlina.exmkt2carolinams.Retrofit

import com.jorlina.exmkt2carolinams.Model.Reserves
import com.jorlina.exmkt2carolinams.Model.Usuari
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface UsuariService {

    @POST("/login/")
    suspend fun enviaUsuari(
        @Body nom : String,
        @Body password : String
    ): retrofit2.Response<Usuari>


    @GET("/reserves/usuari/{idusuari}")
    suspend fun getReservesUsusari(
        @Path("idusuari") idusuari: Int
    ): retrofit2.Response<List<Reserves>>

}