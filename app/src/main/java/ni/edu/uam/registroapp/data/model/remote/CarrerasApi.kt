package ni.edu.uam.registroapp.data.model.remote

import ni.edu.uam.registroapp.data.model.model.Carrera
import retrofit2.http.GET

interface CarrerasApi {

    @GET("api/carreras")
    suspend fun listar(): List<Carrera>
}