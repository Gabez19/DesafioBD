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
    @Query("SELECT * FROM Usuario WHERE id = :id")
    suspend fun buscarPorId(id: Int): Usuario?
    @Update
    suspend fun atualizar(usuario: Usuario)
    @Delete
    suspend fun deletar(usuario: Usuario)
}