package com.transportista.operaciones.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import com.transportista.operaciones.dto.request.ViajeRequestDTO;
import com.transportista.operaciones.dto.response.ViajeResponseDTO;
import com.transportista.operaciones.entity.Camion;
import com.transportista.operaciones.entity.Camionero;
import com.transportista.operaciones.entity.EstadoViaje;
import com.transportista.operaciones.entity.Viaje;
import com.transportista.operaciones.mapper.ViajeMapper;
import com.transportista.operaciones.repository.CamionRepository;
import com.transportista.operaciones.repository.CamioneroRepository;
import com.transportista.operaciones.repository.ViajeRepository;

@Service
@RequiredArgsConstructor
public class ViajeService {

    private final ViajeRepository viajeRepository;
    private final ViajeMapper viajeMapper;
    private final CamioneroRepository camioneroRepository;
    private final CamionRepository camionRepository;

    // Crear viaje
    public ViajeResponseDTO crearViaje(ViajeRequestDTO request) {
    Camionero camionero = camioneroRepository.findById(request.getCamioneroId())
            .orElseThrow(() -> new IllegalArgumentException("Camionero no encontrado con ID: " + request.getCamioneroId()));

    Camion camion = camionRepository.findById(request.getCamionId())
            .orElseThrow(() -> new IllegalArgumentException("Camion no encontrado con ID: " + request.getCamionId()));

    Viaje viaje = viajeMapper.toEntity(request);
    viaje.setCamionero(camionero);
    viaje.setCamion(camion);

    if (viaje.getEstado() == null) {
        viaje.setEstado(EstadoViaje.PENDIENTE);
    }

    return viajeMapper.toDto(viajeRepository.save(viaje));
    }

    // Obtener por ID
    public ViajeResponseDTO obtenerViajePorId(Long id) {
        Viaje viaje = viajeRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Viaje no encontrado con ID: " + id));

        return viajeMapper.toDto(viaje);
    }
    // Obtener viajes por camionero
    public List<ViajeResponseDTO> obtenerViajesPorCamioneroId(Long camioneroId) {
        List<Viaje> viajes = viajeRepository.findByCamioneroId(camioneroId);
        return viajes.stream()
                .map(viajeMapper::toDto)
                .toList();
    }

    // Listar todos
    public List<ViajeResponseDTO> listarViajes() {
        List<Viaje> viajes = viajeRepository.findAll();
        return viajes.stream()
                .map(viajeMapper::toDto)
                .toList();
    }

    // Actualizar viaje
    public ViajeResponseDTO actualizarViaje(Long id, ViajeRequestDTO request) {
        Viaje viaje = viajeRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Viaje no encontrado con ID: " + id));

        viaje.setOrigen(request.getOrigen());
        viaje.setDestino(request.getDestino());
        viaje.setDistanciaKm(request.getDistanciaKm());
        viaje.setFechaSalida(request.getFechaSalida());
        viaje.setMontoFlete(request.getMontoFlete());
        viaje.setEstado(request.getEstado());

        // Si el estado pasa a FINALIZADO y aún no tiene fecha de llegada
        if (request.getEstado() == EstadoViaje.FINALIZADO
                && viaje.getFechaLlegada() == null) {
            viaje.setFechaLlegada(LocalDate.now());
        }

        Viaje viajeActualizado = viajeRepository.save(viaje);
        return viajeMapper.toDto(viajeActualizado);
    }

    // Eliminar viaje
    public void eliminarViaje(Long id) {
        if (!viajeRepository.existsById(id)) {
            throw new IllegalArgumentException("Viaje no encontrado con ID: " + id);
        }

        viajeRepository.deleteById(id);
    }
}