package pe.edu.cibertec.elcortijo.gestionventas.controller;

        import org.springframework.beans.factory.annotation.Autowired;
        import org.springframework.stereotype.Controller;
        import org.springframework.ui.Model;
        import org.springframework.web.bind.annotation.GetMapping;
        import pe.edu.cibertec.elcortijo.gestionventas.entity.PedidoEntity;
        import pe.edu.cibertec.elcortijo.gestionventas.repository.PedidoRepository;

        import java.util.List;

        @Controller
        public class HomeController {

            @Autowired
            private PedidoRepository pedidoRepository;

            @GetMapping("/reporte-pedidos")
            public String reportePedidos(Model model) {
                // Obtener la lista de pedidos desde la base de datos
                List<PedidoEntity> pedidos = pedidoRepository.findAll();

                // Pasar los pedidos al modelo
                model.addAttribute("pedidos", pedidos);
                return "reporte-pedidos"; // Carga el archivo templates/reporte-pedidos.html
            }
        }