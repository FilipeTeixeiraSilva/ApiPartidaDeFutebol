package br.com.partidasfutebol.apipartidadefutebol.repository;

import br.com.partidasfutebol.apipartidadefutebol.model.ClubeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClubeRepository extends JpaRepository<ClubeModel, Long> {
    boolean existsByNome_do_clubeIgnoreCase(String nome_do_clube);
    boolean existsByNome_do_clubeIgnoreCaseAndIdNot(String nome_do_clube, Long id);
}
