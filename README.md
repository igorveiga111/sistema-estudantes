# Sistema Estudantes

## É um sistema com algumas endpoints, 
## contendo informações sobre o sistema, 5 cursos, 3 alunos, 
## e uma parte criativa, sendo póssivel ver a situação da matrícula (Ativa/Trancada)

## Com o que foi construído: 
Foi construído utilizando Java 25 e Spring Boot, com gerenciamento de dependências via Maven. Os testes dos endpoints foram realizados com o Postman.

## Por que foi contruído:
Sendo contruído com a inteção de aprender e entregar o projeto ao professor.

## Como Executar o Projeto

1. Certifique-se de que o Java 25 esteja instalado na máquina.
2. Clone o repositório do projeto.
3. Abra o projeto em uma IDE Java (IntelliJ IDEA ou Eclipse).
4. Aguarde o download automático das dependências pelo Maven.
5. Execute a classe principal do projeto (SistemaEstudantesApplication).
6. A aplicação será iniciada em http://localhost:8080.


## Testes Endpoints:

Para testar os endpoints da aplicação, utilize as URLs abaixo
em um navegador ou no Postman, com o método HTTP GET.


### Sistema
http://localhost:8080/api/sistema/info

### Cursos
http://localhost:8080/api/cursos
http://localhost:8080/api/cursos/1
http://localhost:8080/api/cursos/2
http://localhost:8080/api/cursos/3
http://localhost:8080/api/cursos/4
http://localhost:8080/api/cursos/5

### Estudantes
http://localhost:8080/api/estudantes/2026001
http://localhost:8080/api/estudantes/2026002
http://localhost:8080/api/estudantes/2026003

### Situação da Matrícula (Endpoint Criativo)
http://localhost:8080/api/estudantes/2026001/situacao
http://localhost:8080/api/estudantes/2026002/situacao
http://localhost:8080/api/estudantes/2026003/situacao

## Aluno Igor da Veiga Almeida.
## Curso:Análise e Desenvolvimento de Sistemas | RA: 20246813 | Periódo: 3 | Faculdade Donnaduzzi.