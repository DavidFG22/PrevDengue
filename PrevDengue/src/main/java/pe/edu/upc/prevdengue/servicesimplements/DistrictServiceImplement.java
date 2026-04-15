package pe.edu.upc.prevdengue.servicesimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.prevdengue.entities.District;
import pe.edu.upc.prevdengue.repositories.IDistrictRepository;
import pe.edu.upc.prevdengue.servicesinterfaces.IDistrictService;

import java.util.List;

@Service
public class DistrictServiceImplement implements IDistrictService {

    @Autowired
    private IDistrictRepository dR;


    @Override
    public List<District> list() {
        return dR.findAll();
    }
}
