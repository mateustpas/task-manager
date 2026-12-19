package dev.mateustpas.task_manager.business.mapper;

import dev.mateustpas.task_manager.business.dto.TarefasDTO;
import dev.mateustpas.task_manager.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TarefasConverter {

    TarefasEntity paraTarefasEntity(TarefasDTO dto);
    TarefasDTO paraTarefasDTO(TarefasEntity entity);

    List<TarefasEntity> paraListTarefasEntity(List<TarefasDTO> dtos);
    List<TarefasDTO> paraListTarefasDTO(List<TarefasEntity> entities);
}
