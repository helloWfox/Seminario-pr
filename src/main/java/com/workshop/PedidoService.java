package com.workshop;

import java.util.List;

public class PedidoService {

    private static final double DESCONTO_VIP = 0.85;
    private static final double DESCONTO_CUPOM_10 = 0.9;
    private static final double DESCONTO_CUPOM_20 = 0.8;
    private static final double VALOR_FRETE_GRATIS = 15.99;
    private static final double VALOR_MINIMO_DESCONTO_TOTAL = 500;
    private static final double DESCONTO_TOTAL_ALTO = 0.95;

    public double processarPedido(List<Double> itens, String cliente, boolean vip, String cupom) {
        double total = somarItens(itens);
        if (vip) {
            total = total * DESCONTO_VIP;
        }
        total = aplicarCupom(total, cupom);
        if (total > VALOR_MINIMO_DESCONTO_TOTAL) {
            total = total * DESCONTO_TOTAL_ALTO;
        }
        if (total < 0) {
            total = 0;
        }
        System.out.println("Pedido do cliente " + cliente + " processado com total: " + total);
        return total;
    }

    private double somarItens(List<Double> itens) {
        double total = 0;
        for (int i = 0; i < itens.size(); i++) {
            total = total + itens.get(i);
        }
        return total;
    }

    private double aplicarCupom(double total, String cupom) {
        double totalComCupom = total;
        if (cupom != null) {
            if (cupom.equals("DESC10")) {
                totalComCupom = totalComCupom * DESCONTO_CUPOM_10;
            }
            if (cupom.equals("DESC20")) {
                totalComCupom = totalComCupom * DESCONTO_CUPOM_20;
            }
            if (cupom.equals("FRETEGRATIS")) {
                totalComCupom = totalComCupom - VALOR_FRETE_GRATIS;
            }
        }
        return totalComCupom;
    }

    public void imprimirNota(String cliente, double total) {
        System.out.println("=====================");
        System.out.println("NOTA FISCAL");
        System.out.println("Cliente: " + cliente);
        System.out.println("Total: " + total);
        System.out.println("=====================");
    }
}
