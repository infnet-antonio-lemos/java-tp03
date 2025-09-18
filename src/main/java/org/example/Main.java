package org.example;

public class Main {
    public static void main(String[] args) {
        // EX01 - Listar todos
        System.out.println("EX01 - Listar todos");
        ListEntities.listAllEntities();
        // EX02 - Buscar por ID
        System.out.println("EX02 - Buscar por ID");
        GetEntitiesById.getEntities();
        // EX03 - Buscar por ID inexistente
        System.out.println("EX03 - Buscar por ID inexistente");
        GetEntitiesById.getEntityById(13);
        // EX04 - Buscar com parametros de URL
        System.out.println("EX04 - Buscar com parametros de URL");
        GetEntitiesById.getEntitiesWithParams("teste", 5);
        // EX05 - POST nova entidade
        System.out.println("EX05 - POST nova entidade");
        PostEntity.createEntity();
        // EX06 - Buscar por ID da entidade criada
        System.out.println("EX06 - Buscar por ID da entidade criada");
        GetEntitiesById.getEntityById(11);
        // EX07 - POST para atualizar uma entidade
        System.out.println("EX07 - POST para atualizar uma entidade");
        UpdateEntityWithPost.updateEntity10();
        GetEntitiesById.getEntityById(10);
        // EX08 - PUT para atualizar entidade
        System.out.println("EX08 - PUT para atualizar entidade");
        PutEntity.updateEntity10WithPut();
        GetEntitiesById.getEntityById(10);
        // EX09 - DELETE da entidade válida
        System.out.println("EX09 - DELETE da entidade válida");
        DeleteEntity.deleteEntity9();
        GetEntitiesById.getEntityById(9);
        // EX10 - DELETE inválido
        System.out.println("EX10 - DELETE inválido");
        DeleteEntity.deleteEntity2();
        // EX11 - OPTIONS com verificação de métodos
        System.out.println("EX11 - OPTIONS com verificação de métodos");
        DeleteEntity.optionsEntities();
        // EX12 - Simple API Experiments
        System.out.println("EX12 - Simple API Experiments");
        SimpleApiExperiments.getAllItems();
        String isbn = SimpleApiExperiments.getRandomIsbn();
        System.out.println("ISBN gerado: " + isbn);
        SimpleApiExperiments.createItem(isbn);
        SimpleApiExperiments.updateItem(isbn);
        SimpleApiExperiments.deleteItem(isbn);
    }
}