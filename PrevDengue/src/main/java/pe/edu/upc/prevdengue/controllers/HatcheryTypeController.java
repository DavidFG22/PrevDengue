package pe.edu.upc.prevdengue.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.upc.prevdengue.dtos.HatcheryTypeDTO;
import pe.edu.upc.prevdengue.servicesinterfaces.IHatcheryTypeService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tiposcriaderos")
public class HatcheryTypeController {
    @Autowired
    private IHatcheryTypeService cS;
    @GetMapping

    public ResponseEntity<List<HatcheryTypeDTO>>listar(){
        ModelMapper m=new ModelMapper();
        List<HatcheryTypeDTO> listaCriaderos=cS.list().stream()
                .map(x->m.map(x, HatcheryTypeDTO.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(listaCriaderos);
    }
}
