package br.com.unipds.javify.historicoreproducao.repository;

import br.com.unipds.javify.historicoreproducao.domain.HistoricoReproducao;
import br.com.unipds.javify.historicoreproducao.domain.HistoricoReproducaoChave;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoricoReproducaoRepository extends CassandraRepository<HistoricoReproducao, HistoricoReproducaoChave> {
}
