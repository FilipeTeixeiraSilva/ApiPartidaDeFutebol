package br.com.partidasfutebol.apipartidadefutebol.repository;

import br.com.partidasfutebol.apipartidadefutebol.model.PartidaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartidaRepository extends JpaRepository<PartidaModel, Long> {
}
