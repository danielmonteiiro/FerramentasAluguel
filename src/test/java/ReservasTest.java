import br.com.aluguel.ferramentasaluguel.model.Clientes;
import br.com.aluguel.ferramentasaluguel.model.Ferramentas;
import br.com.aluguel.ferramentasaluguel.model.Reservas;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import java.util.List;

public class ReservasTest {

    @Test
    public void testCalcularDuracaoDias() {
        Reservas reserva = new Reservas();
        reserva.setData_locacao(LocalDate.of(2025, 1, 1));
        reserva.setData_prevista(LocalDate.of(2025, 1, 10));

        long dias = reserva.calcularDuracaoDias();

        assertEquals(9, dias, "A duração da reserva deveria ser 9 dias");
    }

    @Test
    public void testCalcularDuracaoSemDatas() {
        Reservas reserva = new Reservas();
        long dias = reserva.calcularDuracaoDias();
        assertEquals(0, dias, "Sem datas definidas a duração deve ser 0");
    }

    @Test
    public void testToStringComClienteEFerramentas() {
        Reservas reserva = new Reservas();
        Clientes cliente = new Clientes();
        cliente.setNome("Daniel Monteiro");

        Ferramentas f1 = new Ferramentas();
        f1.setNome("Furadeira");
        Ferramentas f2 = new Ferramentas();
        f2.setNome("Martelo");

        reserva.setCliente(cliente);
        reserva.setFerramentas(List.of(f1, f2));
        reserva.setData_locacao(LocalDate.of(2025, 3, 1));
        reserva.setData_prevista(LocalDate.of(2025, 3, 5));
        reserva.setPreco_total(150.0);

        String texto = reserva.toString();

        assertTrue(texto.contains("Daniel Monteiro"), "Deve exibir o nome do cliente");
        assertTrue(texto.contains("Furadeira") && texto.contains("Martelo"), "Deve exibir os nomes das ferramentas");
        assertTrue(texto.contains("150.0"), "Deve exibir o preço total");
    }
}
