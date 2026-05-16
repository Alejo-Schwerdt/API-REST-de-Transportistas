package com.transportista.operaciones.service;
import org.springframework.stereotype.Service;
import com.transportista.operaciones.dto.request.CamionRequestDTO;
import com.transportista.operaciones.dto.response.CamionResponseDTO;
import com.transportista.operaciones.entity.Camion;
import lombok.RequiredArgsConstructor;
import com.transportista.operaciones.mapper.CamionMapper;
import com.transportista.operaciones.repository.CamionRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CamionService {
    private final CamionMapper camionMapper;
    private final CamionRepository camionRepository;

    public CamionResponseDTO crearCamion(CamionRequestDTO dto) {
        Camion camion = camionMapper.toEntity(dto);
        camion = camionRepository.save(camion);
        return camionMapper.toDto(camion);
    }
    public CamionResponseDTO obtenerCamionPorId(Long id) {
        Camion camion = camionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Camion no encontrado con ID: " + id));
        return camionMapper.toDto(camion);
    }
    public List<CamionResponseDTO> listarTodosLosCamiones() {
        return camionRepository.findAll().stream()
                .map(camionMapper::toDto)
                .collect(Collectors.toList());
    }
    public CamionResponseDTO actualizarCamion(Long id, CamionRequestDTO dto) {
    Camion camion = camionRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Camion no encontrado con ID: " + id));
    camion.setPatente(dto.getPatente());
    camion.setMarca(dto.getMarca());
    camion.setModelo(dto.getModelo());
    camion.setAnio(dto.getAnio());
    camion.setCapacidadToneladas(dto.getCapacidadToneladas());
    camion.setDisponible(dto.getDisponible());
    return camionMapper.toDto(camionRepository.save(camion));
    }
    public void eliminarCamion(Long id) {
    if (!camionRepository.existsById(id)) {
        throw new IllegalArgumentException("Camion no encontrado con ID: " + id);
    }
    camionRepository.deleteById(id);
    }
}

