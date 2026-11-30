
package com.fbstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fbstore.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
