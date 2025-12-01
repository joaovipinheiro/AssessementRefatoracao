package br.com.infnet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class User {
    // 1. Encapsulamento: Campos privados impedem acesso externo direto
    private String name;
    private String email;

    // Lista tipada especificamente para Address
    private List<Address> addresses;

    // Construtor: Exige os dados obrigatórios na criação
    public User(String name, String email) {
        this.name = name;
        this.email = email;
        // Inicializa a lista para evitar NullPointerException
        this.addresses = new ArrayList<>();
    }

    // 2. Método de Mutação Controlada (addAddress)
    // Oculta a complexidade da lista e permite validação futura
    public void addAddress(Address newAddress) {
        if (newAddress == null) {
            throw new IllegalArgumentException("O endereço não pode ser nulo.");
        }
        this.addresses.add(newAddress);
    }

    // 3. Getters Protegidos
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Retorna uma view imutável da lista.
    // Isso impede que alguém faça user.getAddresses().clear() externamente.
    public List<Address> getAddresses() {
        return Collections.unmodifiableList(addresses);
    }
}