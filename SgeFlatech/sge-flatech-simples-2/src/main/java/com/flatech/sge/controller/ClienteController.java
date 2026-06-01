package com.flatech.sge.controller;

import com.flatech.sge.dao.ClienteDAO;
import com.flatech.sge.model.Cliente;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private ClienteDAO clienteDAO = new ClienteDAO();

    /**
     * GET /clientes
     * Lista todos os clientes
     */
    @GetMapping
    public String listar(Model model) {

        List<Cliente> clientes = clienteDAO.listarTodos();

        model.addAttribute("clientes", clientes);

        return "pagina-clientes";
    }

    /**
     * POST /clientes/salvar
     * Salva um novo cliente
     */
    @PostMapping("/salvar")
    public String salvar(
            @RequestParam String nome,
            @RequestParam String cpfCnpj,
            @RequestParam(required = false) String telefone,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String cidade) {

        Cliente cliente = new Cliente();

        cliente.setNome(nome);
        cliente.setCpfCnpj(cpfCnpj);
        cliente.setTelefone(telefone);
        cliente.setEmail(email);
        cliente.setCidade(cidade);

        clienteDAO.inserir(cliente);

        return "redirect:/clientes";
    }

    /**
     * GET /clientes/deletar/{id}
     * Remove um cliente
     */
    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id) {

        clienteDAO.deletar(id);

        return "redirect:/clientes";
    }
}