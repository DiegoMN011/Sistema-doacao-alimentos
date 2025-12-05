package data;

import model.Usuario;
import model.Alimento;
import java.util.ArrayList;

public class BancoSimulado {

    public static ArrayList<Usuario> usuarios = new ArrayList<>();
    public static ArrayList<Alimento> alimentos = new ArrayList<>();

    // Bloco estático executado ao iniciar o sistema
    static {

        // ADMIN padrão
        usuarios.add(new Usuario(
                "Administrador",
                "admin@ifsp.com",
                "123",
                "ADMIN"
        ));
    }
}
