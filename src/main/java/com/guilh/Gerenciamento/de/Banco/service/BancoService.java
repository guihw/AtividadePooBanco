package com.guilh.Gerenciamento.de.Banco.service;

import com.guilh.Gerenciamento.de.Banco.model.*;
import com.guilh.Gerenciamento.de.Banco.repository.ClienteRepository;
import com.guilh.Gerenciamento.de.Banco.repository.ContaRepository;
import com.guilh.Gerenciamento.de.Banco.repository.ExtratoRepository;
import com.guilh.Gerenciamento.de.Banco.repository.OperacaoRepository;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@NoArgsConstructor
@Service
public class BancoService {
    @Autowired
    private ClienteRepository clienteRepository;
    @Autowired
    private ContaRepository contaRepository;
    @Autowired
    private OperacaoRepository operacaoRepository;
    @Autowired
    private ExtratoRepository extratoRepository;

    BigDecimal limiteCreditoPF = new BigDecimal(50000);
    BigDecimal limiteCreditoPJ = new BigDecimal(13000000);


    public Cliente cadastroClientes(Cliente cliente){
        return clienteRepository.save(cliente);
    }

    public boolean criarConta(Cliente cliente, Conta conta){
        if (!contaRepository.existsByClienteIdAndTipoConta(cliente.getId(), conta.getTipoConta())){
            if (conta.getTipoConta().equals(TipoConta.PF)){
                conta.setLimiteCredito(limiteCreditoPF);
                conta.setJurosPorcentagem(9.5);
            }
            else if (conta.getTipoConta().equals(TipoConta.PJ)){
                conta.setLimiteCredito(limiteCreditoPJ);
                conta.setJurosPorcentagem(17.5);
            }
            else {
                //conta.setJurosPorcentagem(null);
                conta.setLimiteCredito(null);
            }
            contaRepository.save(conta);
            return true;
        } return false;
    }

    public boolean deposito(Conta conta, Operacao operacao){
        // mock de autenticacao
        if(contaRepository.existsById(conta.getId())){
            // se o cliente ja pegou credito antes
            // e o pagamento automatico não vai deixar ele negativo
            if(conta.getTipoConta().equals(TipoConta.PF)){
                if(conta.getLimiteCredito().compareTo(limiteCreditoPF) < -1
                        && operacao.getValor()
                        .compareTo(limiteCreditoPF.subtract(conta.getLimiteCredito())) < -1){
                    // pagamento automatico do crédito pego
                    conta.setSaldo(conta.getSaldo().subtract(limiteCreditoPF.subtract(conta.getLimiteCredito())));
                }
            } else if(conta.getTipoConta().equals(TipoConta.PJ)){
                if(conta.getLimiteCredito().compareTo(limiteCreditoPJ) < -1
                        && operacao.getValor()
                        .compareTo(limiteCreditoPJ.subtract(conta.getLimiteCredito())) < -1){
                    // pagamento automatico do crédito pego
                    conta.setSaldo(conta.getSaldo().subtract(limiteCreditoPJ.subtract(conta.getLimiteCredito())));
                }
            }
            conta.setSaldo(conta.getSaldo().add(operacao.getValor()));
            operacaoRepository.save(operacao);

            return true;
        } return false;
    }

    public boolean transferencia(Conta conta, Operacao operacao){
        if(contaRepository.existsById(conta.getId())) {
            // se o cliente ja pegou credito antes
            // e o pagamento automatico não vai deixar ele negativo
            if (conta.getTipoConta().equals(TipoConta.PF)) {
                if (conta.getLimiteCredito().compareTo(limiteCreditoPF) < -1
                        && operacao.getValor()
                        .compareTo(limiteCreditoPF.subtract(conta.getLimiteCredito())) < -1) {
                    // pagamento automatico do crédito pego
                    conta.setSaldo(conta.getSaldo().subtract(limiteCreditoPF.subtract(conta.getLimiteCredito())));
                }
            } else if (conta.getTipoConta().equals(TipoConta.PJ)) {
                if (conta.getLimiteCredito().compareTo(limiteCreditoPJ) < -1
                        && operacao.getValor()
                        .compareTo(limiteCreditoPJ.subtract(conta.getLimiteCredito())) < -1) {
                    // pagamento automatico do crédito pego
                    conta.setSaldo(conta.getSaldo().subtract(limiteCreditoPJ.subtract(conta.getLimiteCredito())));
                }
            }
            conta.setSaldo(conta.getSaldo().subtract(operacao.getValor()));
            operacaoRepository.save(operacao);

            return true;
        } return false;
    }

    public String saque(Conta conta, Operacao operacao){
        if(contaRepository.existsById(conta.getId())){
            if(operacao.getValor().compareTo(conta.getSaldo()) <= 0){
                return "Não foi possível efetuar o saque, pois seu saldo é insuficiente!";
            } else {
                conta.setSaldo(conta.getSaldo().subtract(operacao.getValor()));
                operacaoRepository.save(operacao);
                return "Saque efetuado com sucesso!";
            }
        } return "conta inválida. Verifique suas informações e tente novamente!";
    }

    public String utilizarCredito(Conta conta, Operacao operacao){
        if (conta.getTipoConta().equals(TipoConta.PF)){
            // se o cliente ja pegou credito anteriormente
            if (conta.getLimiteCredito().compareTo(limiteCreditoPF) < -1){
                return "Pagamento de crédito anterior pendente! É necessário sanar a pendência para liberar mais crédito";
            } else {
                conta.setSaldo(conta.getSaldo().add(operacao.getValor()));
                conta.setLimiteCredito(conta.getLimiteCredito().subtract(operacao.getValor()));
                return "Créditos debitados no seu saldo pronto para uso!";
            }
        } else if (conta.getTipoConta().equals(TipoConta.PJ)){
            if (conta.getLimiteCredito().compareTo(limiteCreditoPJ) < -1){
                return "Pagamento de crédito anterior pendente! É necessário sanar a pendência para liberar mais crédito";
            } else {
                conta.setSaldo(conta.getSaldo().add(operacao.getValor()));
                conta.setLimiteCredito(conta.getLimiteCredito().subtract(operacao.getValor()));
                return "Créditos debitados no seu saldo pronto para uso!";
            }
        } return "Erro! Verifique se todas as informações estão corretas e realize a requisição de créditos novamente";
    }

    public BigDecimal jurosDevidos(Conta conta){
        if (conta.getTipoConta().equals(TipoConta.PF)){
            // aqui a ideia era pegar a ultima solicitação de creditos (USARCREDITOS) e
            // a partir da data calcular os juros até o dia atual e então adicionar aos demais
        }
        return BigDecimal.ZERO; // só para não dar erro
    }




}
