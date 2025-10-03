# 🗳️ Urna Eletrônica Acadêmica  

Este projeto foi desenvolvido como parte de um trabalho acadêmico no **ICEA - UFOP**, com o objetivo de simular uma **urna eletrônica simplificada** para eleição de representantes discentes (CDICEA, CONGRAD e CUNI).  

A implementação segue o modelo oficial do TSE, utilizando **Java** e conceitos de **Programação Orientada a Objetos (POO)**.  

---

## 📌 Funcionalidades  
✅ Cadastro dinâmico de cargos e até 5 candidatos por cargo.  
✅ Processo de votação sequencial para três cargos.  
✅ Opções de voto: **número do candidato, BRANCO, CORRIGE e CONFIRMA**.  
✅ Tratamento de votos **válidos, brancos e nulos**.  
✅ Encerramento da eleição com o código especial **999**.  
✅ Apuração automática com **relatório final detalhado**.  
✅ Exceções personalizadas para entradas inválidas.  

---

## 🧩 Arquitetura do Sistema  
O sistema foi desenvolvido em **Java**, utilizando POO, com as seguintes classes principais:  

- **Pessoa** (abstrata) → classe base para candidatos.  
- **Candidato** → representa cada candidato, com atributos como número, nome e total de votos.  
- **Cargo** → armazena candidatos e contabiliza votos (brancos e nulos).  
- **Eleição** → coordena os cargos e realiza a apuração final.  
- **UrnaEletronica** → controla a interação com o usuário durante a votação.  

Essa estrutura modular favorece a manutenção e futuras expansões, como a adição de **persistência em banco de dados** ou uma **interface gráfica**.  

---

## 🚀 Como Executar  

### Pré-requisitos  
- Java JDK 17+  
- IDE (Eclipse, IntelliJ, VS Code) ou compilação via terminal  

### Passos  
1. Clone este repositório:  
   ```bash
   git clone https://github.com/seu-usuario/urna-eletronica-academica.git
2. Compile os arquivos .java:

javac *.java

3. Execute a aplicação:

java Principal

📊 Exemplo de Uso
🗳️ Tela de Votação

Digite o número do candidato:
12

Candidato: João Silva
Cargo: CDICEA
Partido: Estudantil Livre

[1] CONFIRMA   [2] CORRIGE   [3] BRANCO

✅ Voto Confirmado

Voto registrado com sucesso para João Silva (CDICEA)!

🛑 Encerramento da Eleição

Digite 999 para encerrar a votação.
999
Votação encerrada com sucesso!

📄 Relatório Final

===== RESULTADO FINAL =====

Cargo: CDICEA
João Silva - 12 votos
Maria Souza - 8 votos
Brancos: 2 | Nulos: 1

Cargo: CONGRAD
Pedro Gomes - 10 votos
Brancos: 1 | Nulos: 3

Cargo: CUNI
Ana Costa - 15 votos
Brancos: 0 | Nulos: 2

===========================

👨‍💻 Equipe de Desenvolvimento

Arthur Vasconcelos → Apuração, exceções e relatório final.

Pedro Silveira → Interface textual e fluxo de votação.

Vladimir Fernandes → Modelagem e implementação das classes principais.

🏆 Resultados

Simulação fiel ao modelo de urna eletrônica do TSE.

Estrutura modular e reutilizável.

Relatório final detalhado com votos válidos, brancos e nulos.

Flexível para futuras expansões (GUI, banco de dados, etc).
