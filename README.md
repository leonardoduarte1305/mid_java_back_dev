# Compass UOL

### Vaga: Java Backend Developer [(MID Remote)](https://compass.gupy.io/jobs/11393613?jobBoardSource=gupy_public_page)
* Link para o código fonte se encontra [aqui](https://github.com/leonardoduarte1305/mid_java_back_dev)

### Documentação do desafio técnico

Arquitetura da solução:

* [api-spec](api-spec)
  * Módulo que contém as OpenAPI Specifications (SWAGGER)
* [service](service)
  * Módulo servidor, que implementa as especificações

### Para execução local
* Requisitos: Java 21 instalado na máquina
    
Rode o comando
``` bash
    ./mvnw clean package -DskipTests -DskipITs spring-boot:run
```

### O que acontecerá?
* A aplicação sera construída e executada localmente na porta 8080

* Por questões de facilidade para o avaliador o banco de dados usado foi o H2
  * Em uma aplicação real poderia ser PostgreSQL ou até um Cassandra

* A aplicação pode ser testada com o swagger-ui disponível em http://localhost:8080/swagger-ui.html*

### Stack (conforme solicitado)
* Java
* Spring Boot
* APIs REST
* Banco de dados relacionais
* Spring Data JPA
* Transações, consistência e concorrência
* Documentação de APIs com Swagger
* Build de dependencias Maven
* Versionamento com Gitflow usando GitHub

### Decisões técnicas
* O banco de dados H2 para facilitar o desenvolvimento e a execução local por parte do avaliador
* Api-first neste modelo os contratos de api são desenvolvidos primeiro, a geração de código server-side
e client-side são facilitadas e evita-se erros de sintaxe e descasamento de atributos e nomes
* A Consistência dos dados é dada via Database Transaction como pode ser observado em [ContasService](service/src/main/java/br/dev/leoduarte/service/contas/service/ContasService.java)
* O tratamento a concorrência pode ser observado na entidade Conta através do atributo de versionamento de entidade
  * @Version private Long version
* Testes de integração e testes unitários podem ser encontrados em: [Testes](service/src/test/java/br/dev/leoduarte/service)
* Para o envio de notificações foi utilizado um ApplicationEventPublisher que após a efetivação da transferencia de fundos
(após o commit da transação) dispara um evento de notificação para as partes interessadas, duas notificações são printadas
no log da aplicação. Em um cenário real utilizaríamos Kafka ou RabbitMQ dependendo do cenário.

### Por motivos desconhecidos os exemplos que deveriam aparecer no swagger-ui não apareceram, por este motivo estou deixando uma collection do postman para facilitar o acesso.
Collection: [collection](Compass_UOL.postman_collection.json)