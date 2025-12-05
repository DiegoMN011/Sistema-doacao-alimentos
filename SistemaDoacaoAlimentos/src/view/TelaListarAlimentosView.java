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
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaListarAlimentosView extends JFrame{
    private Usuario usuarioLogado;
    private JTable tabela;

    public TelaListarAlimentosView(Usuario usuario) {
        this.usuarioLogado = usuario;
        configurarTela();
    }

    private void configurarTela() {

        setTitle("Lista de Alimentos Cadastrados");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] colunas = {"Nome", "Quantidade", "Validade"};

        DefaultTableModel modelo = new DefaultTableModel(colunas, 0);

        tabela = new JTable(modelo);

        // Preencher tabela com os alimentos cadastrados
        for (Alimento a : BancoSimulado.alimentos) {
            modelo.addRow(new Object[]{
                    a.getNome(),
                    a.getQuantidade(),
                    a.getValidade()
            });
        }

        JScrollPane scroll = new JScrollPane(tabela);

        JButton btnFechar = new JButton("Fechar");
        btnFechar.addActionListener(e -> dispose());

        JPanel painelBotao = new JPanel();
        painelBotao.add(btnFechar);

        add(scroll, BorderLayout.CENTER);
        add(painelBotao, BorderLayout.SOUTH);
    }
}
