Fila (Queue)
A Fila é uma estrutura de dados linear que segue o princípio FIFO — First In, First Out (o primeiro a entrar é o primeiro a sair). Podemos tomar como exemplo, a fila de um supermercado: quem chega primeiro é atendido primeiro.
Operações principais:

enqueue(x) — insere um elemento no final da fila
dequeue() — remove o elemento do início da fila
peek/front() — consulta o elemento do início sem remover
isEmpty() — verifica se a fila está vazia
Aplicações práticas: filas de impressão, escalonamento de processos em sistemas operacionais, buffers de comunicação em redes, atendimento em sistemas de espera.
Fila (Queue — FIFO): a ordem de saída respeita estritamente a ordem de chegada. Dois ponteiros controlam a estrutura: front (início, onde ocorrem remoções) e rear (fim, onde ocorrem inserções). É ideal para situações onde a justiça temporal importa, como escalonamento de CPU e buffers de rede.

A Pilha segue o princípio LIFO — Last In, First Out (o último a entrar é o primeiro a sair). A analogia clássica é uma pilha de pratos: o último prato colocado é o primeiro a ser retirado.
Operações principais:

push(x) — empilhar ou adicionar um elemento para o topo da pilha
pop() — Desempilhar ou remove e retorna o elemento do topo
peek/top() — consulta o topo sem remover
isEmpty() — verifica se a pilha está vazia

Aplicações práticas: histórico de navegação (botão "voltar"), chamadas de funções recursivas (call stack), operações de desfazer/refazer em editores, análise e avaliação de expressões matemáticas.

Pilha (Stack — LIFO): todas as operações acontecem no mesmo ponto, o topo. Um único ponteiro top é suficiente. É a estrutura natural para contextos onde precisamos "desfazer" a última ação ou manter o rastreamento de chamadas aninhadas, como ocorre em funções recursivas e na análise sintática de expressões.
Ambas têm complexidade O(1) para todas as operações principais, tornando-as extremamente eficientes. A diferença fundamental está somente na ordem de acesso aos elementos.
