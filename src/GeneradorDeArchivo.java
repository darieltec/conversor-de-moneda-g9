import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GeneradorDeArchivo {
    private List<Conversion> historialConversiones = new ArrayList<>();

    public void guardarConversion(Conversion conversion) throws IOException {
        historialConversiones.add(conversion);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        FileWriter escritura = new FileWriter("historial_conversiones.json");
        gson.toJson(historialConversiones, escritura);
        escritura.close();
    }
}
