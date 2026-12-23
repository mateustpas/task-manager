package dev.mateustpas.task_manager.business;

import dev.mateustpas.task_manager.business.dto.TarefasDTO;
import dev.mateustpas.task_manager.business.dto.UsuarioDTO;
import dev.mateustpas.task_manager.business.mapper.TarefaUpdateConverter;
import dev.mateustpas.task_manager.business.mapper.TarefasConverter;
import dev.mateustpas.task_manager.infrastructure.entity.TarefasEntity;
import dev.mateustpas.task_manager.infrastructure.enums.StatusNotificacaoEnum;
import dev.mateustpas.task_manager.infrastructure.exceptions.ResourceNotFoundException;
import dev.mateustpas.task_manager.infrastructure.repository.TarefasRepository;
import dev.mateustpas.task_manager.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {
    private final TarefasRepository tarefasRepository;
    private final TarefasConverter tarefasConverter;
    private final TarefaUpdateConverter tarefaUpdateConverter;
    private final JwtUtil jwtUtil;

    public TarefasDTO gravarTarefa(String token, TarefasDTO dto) {
        String email = jwtUtil.extractUsername(token.substring(7));
        dto.setDataCriacao(LocalDateTime.now());
        dto.setStatusNotificacaoEnum(StatusNotificacaoEnum.PENDENTE);
        dto.setEmailUsuario(email);
        TarefasEntity entity = tarefasConverter.paraTarefasEntity(dto);

        return tarefasConverter.paraTarefasDTO(tarefasRepository.save(entity));
    }

    public List<TarefasDTO> buscaTarefasAgendadasPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal) {

        return tarefasConverter.paraListTarefasDTO(
                tarefasRepository.findByDataEventoBetweenAndStatusNotificacaoEnum(dataInicial, dataFinal, StatusNotificacaoEnum.PENDENTE));
    }

    public List<TarefasDTO> buscaTarefasPorEmail(String token) {
        String email = jwtUtil.extractUsername(token.substring(7));
        List<TarefasEntity> listaTarefas = tarefasRepository.findByEmailUsuario(email);

        return tarefasConverter.paraListTarefasDTO(listaTarefas);
    }

    public void deletaTarefaPorId(String id) {
        try
        {
            tarefasRepository.deleteById(id);
        }
        catch(ResourceNotFoundException e)
        {
            throw new ResourceNotFoundException("Erro ao deletar tarefa por id inexistente" + id, e.getCause());
        }
    }

    public TarefasDTO alteraStatus(StatusNotificacaoEnum status, String id) {
        try
        {
            TarefasEntity entity = tarefasRepository.findById(id).
                    orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada " + id));

            entity.setStatusNotificacaoEnum(status);
            return tarefasConverter.paraTarefasDTO(tarefasRepository.save(entity));
        }
        catch(ResourceNotFoundException e)
        {
            throw new ResourceNotFoundException("Erro ao alterar status da tarefa" + e.getCause());
        }
    }

    public TarefasDTO atualizaTarefa(TarefasDTO dto, String id) {
        try
        {
            TarefasEntity entity = tarefasRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Tarefa não encontrada" + id));

            tarefaUpdateConverter.updateTarefas(dto, entity);
            return tarefasConverter.paraTarefasDTO(tarefasRepository.save(entity));

        }
        catch(ResourceNotFoundException e)
        {
            throw new ResourceNotFoundException("Id de tarefa inexistente" + id + e.getCause());
        }
    }





}
