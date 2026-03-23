package com.mycompany.dogosobregon_servicios;

import com.mycompany.dogosobregon.Dominio.Cliente;

public interface IClienteService extends IGenericoService<Cliente, Long> {
    Cliente buscarPorNombre(String nombre);
    void registrarClienteNuevo(Cliente c);
}
