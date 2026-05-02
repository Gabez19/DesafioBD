package Data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface UsuarioDao {
    @Insert
    suspend fun salvar(valor: Usuario)
    @Query("SELECT * FROM Usuario ORDER BY id DESC LIMIT 1")
    suspend fun buscarUltimo(): Usuario?
    @Update
    suspend fun atualizar(valor: Usuario)
    @Delete
    suspend fun deletar(valor: Usuario)
}