package br.com.aluguel.ferramentasaluguel.dao;

import br.com.aluguel.ferramentasaluguel.model.Clientes;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import java.util.List;

import br.com.aluguel.ferramentasaluguel.persistencia.JPAUtil;

/**
 * Classe DAO (Data Access Object) para a entidade Clientes. Esta classe foi
 * refatorada para seguir o Princípio da Responsabilidade Única (SRP), herdando
 * a lógica de gerenciamento de transações da JPA da classe GenericDAO.
 *
 * @author danie
 */
public class ClienteDAO extends GenericDAO<Clientes, Integer> {

    /**
     * Cadastra um novo cliente no banco de dados. A lógica de persistência e
     * gerenciamento de transação é delegada ao método `salvar` da classe pai,
     * GenericDAO.
     *
     * @param c O objeto Clientes a ser cadastrado.
     */
    public void cadastrarCliente(Clientes c) {
        this.salvar(c);
    }

    /**
     * Exclui um cliente do banco de dados. A lógica de exclusão e gerenciamento
     * de transação é delegada ao método `excluir` da classe pai, GenericDAO.
     *
     * @param c O objeto Clientes a ser excluído.
     */
    public void excluirClientes(Clientes c) {
        this.excluir(c);
    }

    /**
     * Atualiza as informações de um cliente no banco de dados. A lógica de
     * atualização e gerenciamento de transação é delegada ao método `atualizar`
     * da classe pai, GenericDAO.
     *
     * @param c O objeto Clientes com as informações atualizadas.
     */
    public void atualizarClientes(Clientes c) {
        this.atualizar(c);
    }

    /**
     * Busca um cliente no banco de dados pelo seu ID. O gerenciamento do
     * EntityManager é agora tratado pelo método `getEntityManager` da classe
     * pai, garantindo que o recurso seja sempre fechado.
     *
     * @param id O ID do cliente a ser buscado.
     * @return O objeto cliente correspondente ao ID, ou null se não for
     * encontrado.
     */
    public Clientes buscarPorId(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Clientes.class, id);
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    /**
     * Lista todos os clientes cadastrados no banco de dados, com opção de
     * filtrar por nome. O gerenciamento do EntityManager é tratado pelo método
     * `getEntityManager` da classe pai, eliminando a duplicação de código.
     *
     * @param nome String usada para filtrar os clientes pelo nome. Se vazia,
     * retorna todos os clientes.
     * @return Uma lista de objetos Clientes que correspondem ao filtro (ou
     * todos, se nenhum filtro for aplicado).
     */
    public List<Clientes> listar(String nome) {
        EntityManager em = getEntityManager();
        try {
            String textoQuery = "SELECT c FROM Clientes c";
            if (!nome.isEmpty()) {
                textoQuery += " WHERE c.nome LIKE :nome";
            }
            Query consulta = em.createQuery(textoQuery);
            if (!nome.isEmpty()) {
                consulta.setParameter("nome", "%" + nome + "%");
            }
            return consulta.getResultList();
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    /**
     * Busca o ID de um cliente no banco de dados pelo seu CPF. O gerenciamento
     * do EntityManager é tratado pelo método `getEntityManager` da classe pai,
     * eliminando a duplicação de código.
     *
     * @param cpf O CPF do cliente a ser buscado.
     * @return O ID do cliente correspondente ao CPF, ou null se não for
     * encontrado.
     */
    public Integer getIdClientePorCPF(String cpf) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT c.id FROM Clientes c WHERE c.cpf = :cpf", Integer.class)
                    .setParameter("cpf", cpf)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }
}
