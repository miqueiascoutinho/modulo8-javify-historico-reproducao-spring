package br.com.unipds.javify.historicoreproducao.repository;

import br.com.unipds.javify.historicoreproducao.domain.HistoricoReproducao;
import br.com.unipds.javify.historicoreproducao.domain.HistoricoReproducaoChave;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoricoReproducaoRepository extends CassandraRepository<HistoricoReproducao, HistoricoReproducaoChave> {
    Slice<HistoricoReproducao> findByChaveUsuarioId(Long usuarioId, Pageable pageable);
}
