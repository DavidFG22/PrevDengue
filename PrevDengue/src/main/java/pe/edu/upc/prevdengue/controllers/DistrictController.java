package pe.edu.upc.prevdengue.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.upc.prevdengue.dtos.DistrictDTO;
import pe.edu.upc.prevdengue.servicesinterfaces.IDistrictService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/distritos")
public class DistrictController {
    @Autowired
    private IDistrictService dS;

    @GetMapping()
    public ResponseEntity<List<DistrictDTO>>listar(){
        ModelMapper m=new ModelMapper();
        List<DistrictDTO> listaDistritos=dS.list().stream()
                .map(x->m.map(x,DistrictDTO.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(listaDistritos);

    }
}
