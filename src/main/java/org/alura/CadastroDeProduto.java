package org.alura;

import jakarta.persistence.EntityManager;
import org.alura.dao.CategoriaDao;
import org.alura.dao.ProdutoDao;
import org.alura.modelo.Categoria;
import org.alura.modelo.Produto;
import org.alura.util.JPAUtil;

import java.math.BigDecimal;
import java.util.List;

public class CadastroDeProduto {

    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManager();
        ProdutoDao produtoDao = new ProdutoDao(em);

        cadastrarProduto();

        buscarPorId(produtoDao);

        buscarPorTodos(produtoDao);

        buscarPorNome(produtoDao);

        buscarPorNomeDaCategoria(produtoDao);

        buscarPrecoDoProdutoComNome(produtoDao);
    }

    private static void buscarPrecoDoProdutoComNome(ProdutoDao produtoDao) {
        BigDecimal preco = produtoDao.buscarPrecoDoProdutoComNome("Xiaomi Redmi");
        System.out.println("Preco do Produto: "+ preco);
    }

    private static void buscarPorNomeDaCategoria(ProdutoDao produtoDao) {
        List<Produto> todos = produtoDao.buscarPorNomeDaCategoria("CELULARES");
        todos.forEach(p2 -> System.out.println(p2.getNome()));
    }

    private static void buscarPorNome(ProdutoDao produtoDao) {
        List<Produto> todos = produtoDao.buscarPorNome("Xiaomi Redmi");
        todos.forEach(p2 -> System.out.println(p2.getNome()));
    }

    private static void buscarPorTodos(ProdutoDao produtoDao) {
        List<Produto> todos = produtoDao.buscarTodos();
        todos.forEach(p2 -> System.out.println(p2.getNome()));
    }

    private static void buscarPorId(ProdutoDao produtoDao) {
        Produto p = produtoDao.buscarPorId(1L);
        System.out.println(p.getPreco());
    }

    private static void cadastrarProduto() {
        Categoria celulares = new Categoria("celulares");
        Produto celular = new Produto("Xiomi Redmi", "Muito Legal", new BigDecimal("800"), celulares );

        EntityManager em = JPAUtil.getEntityManager();
        ProdutoDao produtoDao = new ProdutoDao(em);
        CategoriaDao categoriaDao = new CategoriaDao(em);

        em.getTransaction().begin();

        categoriaDao.cadastrar(celulares);
        produtoDao.cadastrar(celular);
        em.getTransaction().commit();
        em.close();
    }
}
