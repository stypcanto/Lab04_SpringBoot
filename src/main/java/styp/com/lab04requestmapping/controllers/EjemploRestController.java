package styp.com.lab04requestmapping.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController // Sus metodos van manejar metodos  de Rest, en este caso te muestra JSON
@RequestMapping("/api")
public class EjemploRestController {



    @RequestMapping(path="/detalles_info2")

    public Map<String, Object> detalles_info2(){
        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("titulo","Detalles de la Informacion");
        respuesta.put("servidor","Informaticonfig");
        respuesta.put("IP","192.168.1.1");
        return respuesta;
    }
}
