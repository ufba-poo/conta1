package br.ufba.poo.lista2;

import static br.ufba.designjudge.DesignJudge.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;
import br.ufba.designjudge.elems.ClassElement;
import br.ufba.designjudge.elems.ConstructorElement;

public class ContaTest {

    private String pkg = getClass().getPackageName();

    private ClassElement contaClass = klass(pkg + ".Conta");

    private ConstructorElement contaCtor1 = contaClass.get(constructor().withParameters(String.class)).asConstructor();

    private ConstructorElement contaCtor2 = contaClass.get(constructor().withParameters(String.class, double.class)).asConstructor();

    @Test
    public void testExisteConstrutorComCodigo() throws NoSuchMethodException, SecurityException {
        contaCtor1.mustExist();
    }

    @Test
    public void testExisteConstrutorComCodigoESaldo() throws NoSuchMethodException, SecurityException {
        contaCtor2.mustExist();
    }

    @Test
    public void testAoConstruirSemSaldoOSaldoEhZero() {
        Conta conta = (Conta) contaCtor1.call("123");
        assertEquals("123", conta.getCodigo());
        assertEquals(0.0, conta.getSaldo(), 0.001);
    }

    @Test
    public void testChecaAtributosDoConstrutorComDoisParametros() {
        Conta conta = (Conta) contaCtor2.call("123", 3.14);
        assertEquals("123", conta.getCodigo());
        assertEquals(3.14, conta.getSaldo(), 0.001);
    }

    @Test
    public void testRetiraQuandoTemSaldo() {
        Conta conta = (Conta) contaCtor2.call("123", 100.0);
        assertTrue(conta.retira(60.0));
        assertEquals(40.0, conta.getSaldo(), 0.001);
    }

    @Test
    public void testRetiraQuandoNaoTemSaldo() {
        Conta conta = (Conta) contaCtor2.call("123", 50.0);
        assertFalse(conta.retira(60.0));
        assertEquals(50.0, conta.getSaldo(), 0.001);
    }

    @Test
    public void testDeposita() {
        Conta conta = (Conta) contaCtor2.call("123", 50.0);
        conta.deposita(60.0);
        conta.deposita(10.0);
        assertEquals(120.0, conta.getSaldo(), 0.001);
    }

    @Test
    public void testTransfereSaldoSuficiente() {
        Conta conta = (Conta) contaCtor2.call("123", 50.0);
        Conta beneficiario = (Conta) contaCtor2.call("999", 10.0);
        assertTrue(conta.transfere(30.0, beneficiario));
        assertEquals(40.0, beneficiario.getSaldo(), 0.001);
        assertEquals(20.0, conta.getSaldo(), 0.001);
    }

    @Test
    public void testTransfereSaldoInsuficiente() {
        Conta conta = new Conta("123", 5.0);
        Conta beneficiario = new Conta("999", 10.0);
        assertFalse(conta.transfere(30.0, beneficiario));
        assertEquals(10.0, beneficiario.getSaldo(), 0.001);
        assertEquals(5.0, conta.getSaldo(), 0.001);
    }

    @Test
    public void testTransfereBeneficiarioNull() {
        Conta conta = new Conta("123", 5.0);
        Conta beneficiario = null;
        assertFalse(conta.transfere(2.0, beneficiario));
        assertEquals(5.0, conta.getSaldo(), 0.001);
    }
}

