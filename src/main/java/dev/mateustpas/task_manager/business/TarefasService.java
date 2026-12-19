package dev.mateustpas.task_manager.business;

import dev.mateustpas.task_manager.business.dto.TarefasDTO;
import dev.mateustpas.task_manager.business.mapper.TarefasConverter;
import dev.mateustpas.task_manager.infrastructure.entity.TarefasEntity;
import dev.mateustpas.task_manager.infrastructure.enums.StatusNotificacaoEnum;
import dev.mateustpas.task_manager.infrastructure.repository.TarefasRepository;
import dev.mateustpas.task_manager.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TarefasService {
    private final TarefasRepository tarefasRepository;
    private final TarefasConverter tarefasConverter;
    private final JwtUtil jwtUtil;

    public TarefasDTO gravarTarefa(String token, TarefasDTO dto) {
        String email = jwtUtil.extractUsername(token.substring(7));
        dto.setDataCriacao(LocalDateTime.now());
        dto.setStatusNotificacaoEnum(StatusNotificacaoEnum.PENDENTE);
        dto.setEmailUsuario(email);
        TarefasEntity entity = tarefasConverter.paraTarefasEntity(dto);

        return tarefasConverter.paraTarefasDTO(tarefasRepository.save(entity));
    }
}
