package br.com.fiap.winery;

import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.fiap.winery.WineStockService")
public class WineStockServiceImplementation implements WineStockService {

    @Override
    public String getMenu() {
        return "=== Menu de Vinhos ===\n" +
                "1. Cabernet Sauvignon - Uva tinta encorpada\n" +
                "2. Merlot - Uva tinta suave\n" +
                "3. Chardonnay - Uva branca frutada\n" +
                "4. Pinot Noir - Uva tinta delicada\n" +
                "5. Sauvignon Blanc - Uva branca aromática\n" +
                "======================";
    }

    @Override
    public String placeOrder(String name, int quantity) {
        return "Pedido confirmado! Cliente: " + name + " | Quantidade: " + quantity;
    }

}