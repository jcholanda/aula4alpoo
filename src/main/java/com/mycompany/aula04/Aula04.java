
package com.mycompany.aula04;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Aula04 {

    public static void main(String[] args) {
        JFrame janela = new JFrame();
        
        janela.setSize(500,500);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(null);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
        janela.setTitle("Calculadora");
        
    
        JTextField campoNumero1 = new JTextField();
        campoNumero1.setVisible(true);
        campoNumero1.setBounds(100,250,160,30);
        
        JTextField campoNumero2 = new JTextField();
        campoNumero2.setVisible(true);
        campoNumero2.setBounds(300,250,160,30);
        
        JButton btnSomar = new JButton("SOMAR");
        btnSomar.setVisible(true);
        btnSomar.setBounds(500,250,160,30);
        
        JButton btnSubtrair = new JButton("SUBTRAIR");
        btnSubtrair.setVisible(true);
        btnSubtrair.setBounds(650,250,160,30);
        
        JButton btnMultiplicar = new JButton("MULTIPLICAR");
        btnMultiplicar.setVisible(true);
        btnMultiplicar.setBounds(800,250,160,30);
        
        JButton btnDividir = new JButton("DIVIDIR");
        btnDividir.setVisible(true);
        btnDividir.setBounds(950,250,160,30);
        
        JLabel resultado = new JLabel("0");
        resultado.setBounds(300,350,160,30);
        resultado.setVisible(true);
        
        janela.add(btnSomar);
        janela.add(btnMultiplicar);
        janela.add(btnSubtrair);
        janela.add(btnDividir);
        janela.add(campoNumero1);
        janela.add(campoNumero2);
        janela.add(resultado);
 
        
        btnSomar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
               double numero01 = Double.parseDouble(campoNumero1.getText());
               double numero02 = Double.parseDouble(campoNumero2.getText());
               
               double resultadoSoma = numero01 + numero02;
               
               resultado.setText("Resultado:" + resultadoSoma);
                
                
            }
        });
        btnMultiplicar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
               double numero01 = Double.parseDouble(campoNumero1.getText());
               double numero02 = Double.parseDouble(campoNumero2.getText());
               
               double resultadoMultiplicar = numero01 * numero02;
               
               resultado.setText("Resultado:" + resultadoMultiplicar);
                
                
            }
        });
        btnSubtrair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
               double numero01 = Double.parseDouble(campoNumero1.getText());
               double numero02 = Double.parseDouble(campoNumero2.getText());
               
               double resultadoSubtrair = numero01 - numero02;
               
               resultado.setText("Resultado:" + resultadoSubtrair);
                
                
            }
        });
        btnDividir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
               double numero01 = Double.parseDouble(campoNumero1.getText());
               double numero02 = Double.parseDouble(campoNumero2.getText());
               
               double resultadoDividir = numero01 / numero02;
               
               resultado.setText("Resultado:" + resultadoDividir);
                
                
            }
        });
                
}

} 