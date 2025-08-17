package styp.com.lab04requestmapping.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller // Manejará acceso tipo HTTP
public class EjemploController {

    @GetMapping("/detalles_info")
    public String info(Map<String, Object> modelo){
        // Crear un modelo con atributos
        modelo.put("titulo", "Detalles de la Informacion");
        modelo.put("descripcion", "Esta es una pagina de detalles de información");
        modelo.put("autor", "Styp Canto");

        // Spring buscará un archivo detalles_info.html en /templates
        return "detalles_info";
    }
}
