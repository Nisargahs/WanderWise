package com.myproject.wanderWise.service;

import org.springframework.stereotype.Service;
import com.myproject.wanderWise.repository.DestinationRepo;
import com.myproject.wanderWise.exception.DestinationNotFoundException;
import com.myproject.wanderWise.entity.Destination;
import com.myproject.wanderWise.dto.DestinationRequest;
import com.myproject.wanderWise.dto.DestinationResponse;
import java.util.List;
import java.util.Map;

@Service
public class DestinationService {
    private final DestinationRepo destinationRepo;

    public DestinationService(DestinationRepo destinationRepo) {
        this.destinationRepo = destinationRepo;
    }

    public Destination createDestination(DestinationRequest request) {
        Destination destination = new Destination();
        destination.setName(request.getName());
        destination.setCountry(request.getCountry());
        destination.setState(request.getState());
        destination.setDescription(request.getDescription());
        destination.setBestSeason(request.getBestSeason());
        destination.setAverageBudget(request.getAverageBudget());
        destination.setCurrency(request.getCurrency());
        destination.setVisaRequired(request.getVisaRequired());
        return destinationRepo.save(destination);
    }

    public List<DestinationResponse> getAllDestinations() {
        return destinationRepo.findAll().stream()
                .map(destination -> new DestinationResponse(
                        destination.getId(),
                        destination.getName(),
                        destination.getCountry(),
                        destination.getState(),
                        destination.getDescription(),
                        destination.getBestSeason(),
                        destination.getAverageBudget(),
                        destination.getCurrency(),
                        destination.getVisaRequired()
                ))
                .toList();
    }

    public List<DestinationResponse> getDestinationsByCountry(String country){
        return destinationRepo.findByCountry(country).stream()
                .map(destination -> new DestinationResponse(
                        destination.getId(),
                        destination.getName(),
                        destination.getCountry(),
                        destination.getState(),
                        destination.getDescription(),
                        destination.getBestSeason(),
                        destination.getAverageBudget(),
                        destination.getCurrency(),
                        destination.getVisaRequired()
                ))
                .toList();
    }

    // public Destination getDestinationById(Long id) {
    //     Destination destination = destinationRepo.findById(id).orElseThrow(()-> new DestinationNotFoundException("Destination not found with id: " + id));
    //     return destination ;
    // }

    private Destination findDestinationById(Long id) {
    return destinationRepo.findById(id)
            .orElseThrow(() ->
                    new DestinationNotFoundException(
                            "Destination not found with id: " + id));
    }

    public DestinationResponse getDestinationById(Long id){
        Destination destination = destinationRepo.findById(id).orElseThrow(()-> new DestinationNotFoundException("Destination not found with id: " + id));
        return new DestinationResponse(
                    destination.getId(),
                        destination.getName(),
                        destination.getCountry(),
                        destination.getState(),
                        destination.getDescription(),
                        destination.getBestSeason(),
                        destination.getAverageBudget(),
                        destination.getCurrency(),
                        destination.getVisaRequired()) ; 
    }



    public DestinationResponse updateDestination(Long id,DestinationRequest request){
        Destination existingDestination = findDestinationById(id);
        existingDestination.setName(request.getName());
        existingDestination.setCountry(request.getCountry());
        existingDestination.setState(request.getState());
        existingDestination.setDescription(request.getDescription());
        existingDestination.setBestSeason(request.getBestSeason());
        existingDestination.setAverageBudget(request.getAverageBudget());
        existingDestination.setCurrency(request.getCurrency());
        existingDestination.setVisaRequired(request.getVisaRequired());
        Destination savedDestination = destinationRepo.save(existingDestination);
        return new DestinationResponse(
                savedDestination.getId(),
                savedDestination.getName(),
                savedDestination.getCountry(),
                savedDestination.getState(),
                savedDestination.getDescription(),
                savedDestination.getBestSeason(),
                savedDestination.getAverageBudget(),
                savedDestination.getCurrency(),
                savedDestination.getVisaRequired()
        );
    }

    public void deleteDestination(Long id) {
        Destination destination = findDestinationById(id);
        destinationRepo.delete(destination);
    }

    public DestinationResponse patchDestination(Long id, Map<String, Object> updates) {
        Destination existingDestination = findDestinationById(id);

        if (updates.containsKey("name")) {
            existingDestination.setName((String) updates.get("name"));
        }
        if (updates.containsKey("country")) {
            existingDestination.setCountry((String) updates.get("country"));
        }
        if (updates.containsKey("state")) {
            existingDestination.setState((String) updates.get("state"));
        }
        if (updates.containsKey("description")) {
            existingDestination.setDescription((String) updates.get("description"));
        }
        if (updates.containsKey("bestSeason")) {
            existingDestination.setBestSeason((String) updates.get("bestSeason"));
        }
        if (updates.containsKey("averageBudget")) {
            existingDestination.setAverageBudget((Double) updates.get("averageBudget"));
        }
        if (updates.containsKey("currency")) {
            existingDestination.setCurrency((String) updates.get("currency"));
        }
        if (updates.containsKey("visaRequired")) {
            existingDestination.setVisaRequired((Boolean) updates.get("visaRequired"));
        }

        Destination savedDestination = destinationRepo.save(existingDestination);

        return new DestinationResponse(
                savedDestination.getId(),
                savedDestination.getName(),
                savedDestination.getCountry(),
                savedDestination.getState(),
                savedDestination.getDescription(),
                savedDestination.getBestSeason(),
                savedDestination.getAverageBudget(),
                savedDestination.getCurrency(),
                savedDestination.getVisaRequired());
    }

}
