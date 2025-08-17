package styp.com.lab04requestmapping.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import styp.com.lab04requestmapping.models.Empleados;

import java.util.HashMap;
import java.util.Map;

@RestController // Sus metodos van manejar metodos  de Rest, en este caso te muestra JSON
@RequestMapping("/api")
public class EjemploRestController {



    @RequestMapping(path="/detalles_info2")



    public Map<String, Object> detalles_info2(){
        Empleados empleado1 = new Empleados("Juan", "Rodriguez", "Calle 1 No 2", "Gerente",
                35, 95959595, 001);



        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("Empleado", "Datos empleado");
        respuesta.put("Informacion",empleado1);

        return respuesta;
    }


}
