package br.com.aluguel.ferramentasaluguel.dao;

import br.com.aluguel.ferramentasaluguel.model.Reservas;
import br.com.aluguel.ferramentasaluguel.persistencia.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * Classe DAO (Data Access Object) para a entidade Reservas. Esta classe foi
 * refatorada para seguir o Princípio da Responsabilidade Única (SRP), herdando
 * a lógica de gerenciamento de transações da JPA da classe GenericDAO.
 *
 * @author danie
 */
public class ReservasDAO extends GenericDAO<Reservas, Integer> {

    /**
     * Cadastra uma nova reserva no banco de dados. A lógica de persistência e
     * gerenciamento de transação é delegada ao método `salvar` da classe pai,
     * GenericDAO, eliminando a duplicação de código.
     *
     * @param reserva O objeto Reservas a ser cadastrado.
     */
    public void cadastrarReserva(Reservas reserva) {
        this.salvar(reserva);
    }

    /**
     * Lista todas as reservas cadastradas no banco de dados. O gerenciamento do
     * EntityManager é tratado pelo método `getEntityManager` da classe pai,
     * garantindo que o recurso seja sempre fechado.
     *
     * @return Uma lista de todos os objetos Reservas.
     */
    public List<Reservas> listarTodas() {
        EntityManager em = getEntityManager();
        try {
            String textoQuery = "SELECT r FROM Reservas r";
            TypedQuery<Reservas> consulta = em.createQuery(textoQuery, Reservas.class);
            return consulta.getResultList();
        } finally {
            JPAUtil.closeEntityManager();
        }
    }
    
    
}

