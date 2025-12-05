/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author diego
 */

import data.BancoSimulado;
import model.Alimento;
import model.Usuario;

import javax.swing.*;
import java.awt.*;

public class TelaCadastrarAlimentosView extends JFrame{
    private Usuario usuarioLogado;
    private JTextField txtNome;
    private JTextField txtQuantidade;
    private JTextField txtValidade;

    public TelaCadastrarAlimentosView(Usuario usuario) {
        this.usuarioLogado = usuario;
        configurarTela();
    }

    private void configurarTela() {

        setTitle("Cadastrar Alimento");
        setSize(400, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new GridLayout(5, 2, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        painel.add(new JLabel("Nome do alimento:"));
        txtNome = new JTextField();
        painel.add(txtNome);

        painel.add(new JLabel("Quantidade:"));
        txtQuantidade = new JTextField();
        painel.add(txtQuantidade);

        painel.add(new JLabel("Validade (ex: 10/2025):"));
        txtValidade = new JTextField();
        painel.add(txtValidade);

        JButton btnSalvar = new JButton("Salvar");
        JButton btnCancelar = new JButton("Cancelar");

        painel.add(btnSalvar);
        painel.add(btnCancelar);

        btnSalvar.addActionListener(e -> salvarAlimento());
        btnCancelar.addActionListener(e -> dispose());

        add(painel);
    }

    private void salvarAlimento() {

        String nome = txtNome.getText();
        String qtdStr = txtQuantidade.getText();
        String validade = txtValidade.getText();

        if (nome.isBlank() || qtdStr.isBlank() || validade.isBlank()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return;
        }

        int quantidade;

        try {
            quantidade = Integer.parseInt(qtdStr);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Quantidade deve ser um número!");
            return;
        }

        Alimento alimento = new Alimento(nome, quantidade, validade);
        BancoSimulado.alimentos.add(alimento);

        JOptionPane.showMessageDialog(this, "Alimento cadastrado com sucesso!");

        dispose();
    }
}
