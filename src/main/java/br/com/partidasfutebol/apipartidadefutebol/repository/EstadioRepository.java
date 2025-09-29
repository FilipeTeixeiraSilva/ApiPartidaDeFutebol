package br.com.partidasfutebol.apipartidadefutebol.repository;

import br.com.partidasfutebol.apipartidadefutebol.model.EstadioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadioRepository extends JpaRepository<EstadioModel, Long> {
    boolean existsByNome_do_estadioIgnoreCase(String nome_do_estadio);
    boolean existsByNome_do_estadioIgnoreCaseAndIdNot(String nome_do_estadio, Long id);
}
