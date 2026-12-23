package dev.mateustpas.task_manager.infrastructure.repository;

import dev.mateustpas.task_manager.business.dto.TarefasDTO;
import dev.mateustpas.task_manager.infrastructure.entity.TarefasEntity;
import dev.mateustpas.task_manager.infrastructure.enums.StatusNotificacaoEnum;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TarefasRepository extends MongoRepository<TarefasEntity, String> {

    List<TarefasEntity> findByDataEventoBetweenAndStatusNotificacaoEnum(LocalDateTime dataInicial,
                                                                         LocalDateTime dataFinal,
                                                                         StatusNotificacaoEnum status);

    List<TarefasEntity> findByEmailUsuario(String email);
}
