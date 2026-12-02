package com.cursospring.pedidos.application.usecase.out;

public interface FacturacionPort {
	void registrarAsiento(Integer idPedido, String producto, Double total);
}
