package br.com.aula5.sistema_produtos.service;

import br.com.aula5.sistema_produtos.dto.CategoriaRequest;
import br.com.aula5.sistema_produtos.dto.CategoriaResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CategoriaService {

    // APAGUE ESTA LINHA: @Autowired private CategoriaRepository repository;

    private final List<CategoriaResponse> categorias = new ArrayList<>();
    private final AtomicLong contadorId = new AtomicLong(0);

    public CategoriaService() {
        // Seus dados "fake" para teste
        categorias.add(new CategoriaResponse(contadorId.incrementAndGet(), "Categoria1", "teste"));
        categorias.add(new CategoriaResponse(contadorId.incrementAndGet(), "Categoria2", "teste2"));
    }

    public List<CategoriaResponse> getAll(){
        return categorias;
    }

    public CategoriaResponse buscarPorId(Long id){
        return categorias.stream()
                .filter(c -> c.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada: " + id));
    }

    public CategoriaResponse criar(CategoriaRequest request){
        CategoriaResponse novaCategoria = new CategoriaResponse(
                contadorId.incrementAndGet(),
                request.nome(),
                request.descricao()
        );
        categorias.add(novaCategoria);
        return novaCategoria;
    }
}
