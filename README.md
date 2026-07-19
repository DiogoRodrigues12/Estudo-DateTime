Projeto: Sistema de Agendamento de Consultas
Objetivo do sistema

"Eu preciso de um sistema simples para controlar minhas consultas. Quero conseguir cadastrar uma consulta e depois visualizar as informações dela."

Funcionalidade 1 — Cadastrar uma consulta

Eu quero informar:

Quem é a pessoa que será atendida
Qual o dia da consulta
Qual o horário da consulta

Exemplo:

Paciente: João Silva
Dia: 20/07/2026
Horário: 14:30

Depois que eu cadastrar, o sistema deve guardar essa informação.

Funcionalidade 2 — Ver os detalhes da consulta

Quando eu consultar uma consulta cadastrada, quero ver:

Paciente: João Silva

Data marcada:
20/07/2026

Horário:
14:30

Data e horário completo:
20/07/2026 às 14:30
Funcionalidade 3 — Saber se a consulta é hoje

Eu quero que o sistema consiga me responder:

"Essa consulta acontece hoje?"

Exemplo:

Hoje é:

18/07/2026

Consulta:

20/07/2026

Resposta:

Não, essa consulta será daqui 2 dias.

Outro exemplo:

Hoje:

18/07/2026

Consulta:

18/07/2026

Resposta:

Sim, a consulta é hoje.
Funcionalidade 4 — Alterar horário

Eu quero conseguir remarcar a consulta.

Exemplo:

Antes:

20/07/2026
14:30

Alteração:

20/07/2026
16:00

O sistema deve atualizar o horário.

Funcionalidade 5 — Calcular duração

Uma consulta dura 1 hora.

Então quero saber:

"Quando essa consulta termina?"

Exemplo:

Início:

14:30

Duração:

1 hora

Resultado:

15:30
Funcionalidade 6 — Ver próximas consultas

Eu quero uma opção:

"Mostrar minhas próximas consultas"

O sistema deve listar somente consultas que ainda vão acontecer.

Exemplo:

Hoje:

18/07/2026

Tenho:

15/07/2026 - Maria
20/07/2026 - João
25/07/2026 - Pedro

Resultado:

20/07/2026 - João
25/07/2026 - Pedro
Funcionalidade 7 — Cancelar consulta

Eu quero conseguir cancelar.

Antes:

João
20/07/2026
14:30

Depois:

Consulta cancelada