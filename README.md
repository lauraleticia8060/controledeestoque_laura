## Como compilar e executar
 
Com o JDK instalado, dentro da pasta do projeto:
 
```
javac -d bin src/App.java src/Produto.java
java -cp bin App
```
 
No VsCode: abra a pasta como projeto e clique em Run.

## Regra de reposição
 
- De 0 a 2 unidades: **Repor**
- 3 unidades ou mais: **Estoque OK**

### Etapa 1: um produto (if/else)
 
Previsão feita antes de executar: com 2 unidades, espero "Repor" (2 <= 2 é verdadeiro); com 3 unidades, espero "Estoque OK" (3 <= 2 é falso).
 
| Entrada | Esperado | O programa exibiu |
|---|---|---|
| Caneta 2 | Repor | Caneta \| 2 \| Repor |
| Caneta 3 | Estoque OK | Caneta \| 3 \| Estoque OK |
| Caneta 0 (extra) | Repor | Caneta \| 0 \| Repor |
 
Resultado: a previsão bateu com o programa nos três casos.
 
### Etapa 2: três produtos com dois vetores (for e while)
 
| Caso | Entrada | Esperado | O programa exibiu |
|---|---|---|---|
| Limite da regra | Caneta 2, Caderno 3, Lápis 5 | Repor, Estoque OK, Estoque OK. Total 10 e 1 para reposição | Repor, Estoque OK, Estoque OK. Total 10 e 1 para reposição |
| Estoque zerado | Caneta 0, Caderno 0, Lápis 0 | Repor nos três. Total 0 e 3 para reposição | Repor nos três. Total 0 e 3 para reposição |
| Quantidade inválida | Caneta −1 e depois 2, Caderno 3, Lápis 1 | Pede Caneta de novo; Repor, Estoque OK, Repor. Total 6 e 2 para reposição | Pediu Caneta de novo; Repor, Estoque OK, Repor. Total 6 e 2 para reposição |
 
Resultado: nenhuma diferença encontrada.
 
### Etapa 3: vetor de objetos Produto (versão final)
 
Os mesmos três testes foram executados de novo depois de criar a classe Produto, para confirmar que a mudança preservou os resultados.
 
| Caso | Entrada | Esperado | O programa exibiu |
|---|---|---|---|
| Limite da regra | Caneta 2, Caderno 3, Lápis 5 | Repor, Estoque OK, Estoque OK. Total 10 e 1 para reposição | Repor, Estoque OK, Estoque OK. Total 10 e 1 para reposição |
| Estoque zerado | Caneta 0, Caderno 0, Lápis 0 | Repor nos três. Total 0 e 3 para reposição | Repor nos três. Total 0 e 3 para reposição |
| Quantidade inválida | Caneta −1 e depois 2, Caderno 3, Lápis 1 | Pede Caneta de novo; Repor, Estoque OK, Repor. Total 6 e 2 para reposição | Pediu Caneta de novo; Repor, Estoque OK, Repor. Total 6 e 2 para reposição |
 
Resultado: nenhuma diferença entre a etapa 2 e a etapa 3, então não foi necessário ajustar o código.