import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class apiController {

    

    @ResponseBody
    @GetMapping( "/Ga")
    public String listarProductos(){
        return "template/Ga";
    }

}
