# Mockito Exemplos (Java)

Projeto Maven com exemplos práticos de uso do Mockito e JUnit 5 para testes unitários em Java. O código demonstra técnicas de mocking, spies, stubs, verificação de interações, ordem e quantidade de chamadas, captura de argumentos e mocking de métodos estáticos.

## Sumário

- **Tecnologias**
- **Estrutura do projeto**
- **Como executar os testes**
- **Visão geral das classes (src/main)**
- **Visão geral dos testes (src/test)**
- **Casos de uso de Mockito demonstrados**

### Tecnologias

- Java 17
- Maven
- JUnit Jupiter (JUnit 5)
- Mockito Core, Mockito JUnit Jupiter, Mockito Inline

`pom.xml` define as dependências de teste:

```xml
<dependency>
  <groupId>org.junit.jupiter</groupId>
  <artifactId>junit-jupiter-engine</artifactId>
  <version>6.0.0-RC3</version>
  <scope>test</scope>
  </dependency>
<dependency>
  <groupId>org.mockito</groupId>
  <artifactId>mockito-core</artifactId>
  <version>5.20.0</version>
  <scope>test</scope>
</dependency>
<dependency>
  <groupId>org.mockito</groupId>
  <artifactId>mockito-junit-jupiter</artifactId>
  <version>5.20.0</version>
  <scope>test</scope>
</dependency>
<dependency>
  <groupId>org.mockito</groupId>
  <artifactId>mockito-inline</artifactId>
  <version>5.2.0</version>
  <scope>test</scope>
</dependency>
```

### Estrutura do projeto

```text
mockito-exemplos/
  pom.xml
  src/
    main/java/me/dio/mockito/exemplos/
      ApiDosCorreios.java
      CadastrarPessoa.java
      Conta.java
      DadosLocalizacao.java
      Email.java
      EnviarMensagem.java
      Formato.java
      GeradorDeNumeros.java
      Mensagem.java
      Pessoa.java
      PlataformaDeEnvio.java
      ServicoEnvioEmail.java
    test/java/me/dio/mockito/exemplos/
      CadastrarPessoaTest.java
      ContaTest.java
      EnviarMensagemTest.java
      GeradorDeNumerosTest.java
      ListaTest.java
      ServicoEnvioEmailTest.java
```

### Como executar os testes

- Pré-requisitos: Java 17 e Maven instalados e no PATH.

```bash
mvn -q -DskipTests=false test
```

Se estiver usando uma IDE (IntelliJ/Eclipse/VS Code), você pode executar cada classe de teste individualmente.

### Visão geral das classes (src/main)

- `ApiDosCorreios`: fachada simulada de busca de endereço por CEP. Método `buscaDadosComBaseNoCep` retorna `DadosLocalizacao` (stubado nos testes).
- `CadastrarPessoa`: orquestra criação de `Pessoa` e enriquece com endereço via `ApiDosCorreios`.
- `Conta`: simula pagamento de boleto. Expõe `pagaBoleto` que valida saldo, debita e “envia crédito”. Métodos separados facilitam verificação de ordem e quantidade de chamadas.
- `DadosLocalizacao`: DTO imutável (UF, cidade, logradouro, complemento, bairro).
- `Email`: valor com endereço, mensagem e `Formato` (HTML/TEXTO).
- `EnviarMensagem`: mantém lista interna de `Mensagem` e expõe leitura imutável.
- `Formato`: enum com `HTML` e `TEXTO`.
- `GeradorDeNumeros`: utilitário com métodos estáticos que usam `SplittableRandom` para gerar listas de inteiros.
- `Mensagem`: valor com `id` (UUID) e conteúdo da mensagem.
- `Pessoa`: agrega dados pessoais e endereço (`DadosLocalizacao`).
- `PlataformaDeEnvio`: dependência externa simulada para envio de e-mail.
- `ServicoEnvioEmail`: monta `Email` com base no formato (HTML/TEXTO) e delega à `PlataformaDeEnvio`.

### Visão geral dos testes (src/test)

- `CadastrarPessoaTest`:

  - Usa `@ExtendWith(MockitoExtension.class)`.
  - `@Mock ApiDosCorreios` + `@InjectMocks CadastrarPessoa`.
  - Stuba retorno de CEP e verifica dados em `Pessoa`.
  - Demonstra exceção com `doThrow(...).when(mock).metodo(...)` e `assertThrows`.

- `ContaTest`:

  - Usa `@Spy` para espiar `Conta` real.
  - Verifica ordem de chamadas com `InOrder` após `pagaBoleto`.
  - Verifica quantidade de invocações (`times(3)`).
  - Demonstra `doNothing().when(spy).validaSaldo(anyInt())`.

- `EnviarMensagemTest`:

  - `@Spy EnviarMensagem` e `verifyNoInteractions` inicial.
  - Verifica interação `adicionarMensagem` e estado da lista.

- `GeradorDeNumerosTest`:

  - Mock de métodos estáticos com `Mockito.mockStatic` em try-with-resources.
  - Stuba `geraNumerosAleatorios(int)` e o overload sem argumentos.

- `ListaTest`:

  - `@Mock List<String>` e stubbing simples de `get(0)`.

- `ServicoEnvioEmailTest`:
  - `@Mock PlataformaDeEnvio` + `@InjectMocks ServicoEnvioEmail`.
  - `@Captor ArgumentCaptor<Email>` para inspecionar valores passados ao mock.
  - Verificações de igualdade e não-igualdade de `Formato`.

### Casos de uso de Mockito demonstrados

- **Criação de doubles**: `@Mock`, `@Spy`, `@InjectMocks`, `@Captor`.
- **Stubbing**: `when(...).thenReturn(...)`, `doThrow(...).when(...)`, `doNothing()`.
- **Verificação**: `verify(...)`, `verifyNoInteractions(...)`, `times(n)`, `inOrder(...)`.
- **Mock estático**: `Mockito.mockStatic(...)` com try-with-resources.
- **Captor de argumentos**: inspeção de objetos enviados a dependências.

### Dicas e observações

- Prefira `doThrow/ doNothing` com spies para evitar chamar lógica real em métodos sensíveis.
- Ao mockar estáticos, use blocos try-with-resources para fechar o escopo do mock.
- Exponha coleções como imutáveis (`Collections.unmodifiableList`) para evitar mutações indevidas nos testes.
