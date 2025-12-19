package com.cfs.bms.service;


import com.cfs.bms.dto.TheatreDto;
import com.cfs.bms.exception.ResourceNotFoundException;
import com.cfs.bms.model.Theatre;
import com.cfs.bms.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TheatreService {

    private TheatreRepository theatreRepository;

    public TheatreDto createTheatre(TheatreDto theatreDto)
    {
        Theatre theatre=mapToEntity(theatreDto);
        Theatre savedTheatre=theatreRepository.save(theatre);
        return mapToDto(savedTheatre);
    }


    private TheatreDto getTheatreById(Long id)
    {
        Theatre theatre=theatreRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("not found"));
        return mapToDto(theatre);
    }

    private List<TheatreDto> getAllTheatresByCity(String city)
    {
        List<Theatre> theatres=theatreRepository.findByCity(city);
        return theatres.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    //update theatre
    //delete theatre


    private TheatreDto mapToDto(Theatre theatre)
    {
        TheatreDto theatreDto=new TheatreDto();
        theatreDto.setId(theatre.getId());
        theatreDto.setName(theatre.getName());
        theatreDto.setCity(theatre.getCity());
        theatreDto.setAddress(theatre.getAddress());
        theatreDto.setTotalScreens(theatre.getTotalscreen());
        return theatreDto;

    }

    private Theatre mapToEntity(TheatreDto theatreDto)
    {
        Theatre theatre=new Theatre();
        theatre.setName(theatreDto.getName());
        theatre.setAddress(theatreDto.getAddress());
        theatre.setCity(theatreDto.getCity());
        theatre.setTotalscreen(theatreDto.getTotalScreens());
        return theatre;
    }
}
