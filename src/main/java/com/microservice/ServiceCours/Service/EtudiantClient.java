package com.microservice.ServiceCours.Service;
import com.microservice.ServiceCours.EtudiantDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class EtudiantClient {

    private final RestTemplate rest = new RestTemplate();
    private final String baseUrl = "http://etudiants:8081/etudiants";

    public EtudiantDTO getEtudiantById(int id) {

        try {
            return rest.getForObject(baseUrl + "/" + id, EtudiantDTO.class);
        }
        catch (org.springframework.web.client.HttpClientErrorException.NotFound ex) {
            throw new RuntimeException("NOT_FOUND");
        }
        catch (Exception ex) {
            throw new RuntimeException("SERVICE_DOWN");
        }
    }
}
