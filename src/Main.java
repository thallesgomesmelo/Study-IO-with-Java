import br.com.dio.persistence.FilePersistence;
import br.com.dio.persistence.IOFilePersistence;
import br.com.dio.persistence.NIO2FilePersistence;
import br.com.dio.persistence.NIOFilePersistence;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
//        FilePersistence persistence = new IOFilePersistence("user.csv");
//        FilePersistence persistence = new NIOFilePersistence("user.csv");
        FilePersistence persistence = new NIO2FilePersistence("user.csv");

        persistence.write("Teste_1;teste_1@tes.com;15/01/1099");
        persistence.write("Teste_2;teste_2@tes.com;15/01/1098");
        persistence.write("Teste_3;teste_3@tes.com;15/01/1097");

        persistence.findAll();
        persistence.findBy("Teste_1;");
        persistence.remove("Teste_3;");
        persistence.replace("Teste_1", "Teste_0");
    }
}