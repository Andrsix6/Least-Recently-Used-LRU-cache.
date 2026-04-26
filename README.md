# Implementação do LRU Cache

Uma implementação simples e eficiente de Cache LRU (Least Recently Used) em Java usando uma lista duplamente encadeada e HashMap para operações com complexidade de tempo O(1).

## Como Funciona

Esta implementação mantém:
- Um HashMap para buscas O(1) de entradas do cache por chave
- Uma lista duplamente encadeada para rastrear a ordem de uso (mais recientemente usado na cabeça, menos recientemente usado na cauda)
- Nós sentinela (dummy) head e tail para simplificar casos de borda

## Uso

```java
// Crie um LRU Cache com capacidade 2
LRUCache cache = new LRUCache(2);

// Coloque pares chave-valor
cache.put(1, 1);
cache.put(2, 2);

// Obtenha o valor para a chave (retorna 1)
cache.get(1);

// Coloque uma nova chave (expulsa a chave 2 como é a menos recentemente usada)
cache.put(3, 3);

// Obtenha o valor para a chave 2 (retorna -1 pois foi expulsa)
cache.get(2);
```

## Principais Recursos

- **Complexidade de Tempo O(1)**: Tanto as operações `get` quanto `put` executam em tempo constante
- **Eficiência de Espaço**: Usa apenas as estruturas de dados necessárias
- **Nota sobre Segurança de Threads**: Esta implementação não é thread-safe; sincronização externa é necessária para uso concorrente

## Detalhes da Implementação

- Usa a classe interna `Node` para representar entradas do cache
- Mantém nós sentinela `head` e `tail` para evitar verificações de nulidade
- Em `get`: Move o nó acessado para a cabeça (mais recientemente usado)
- Em `put`: Adiciona/atualiza o nó na cabeça; expulsa o nó `tail.prev` quando excede a capacidade
