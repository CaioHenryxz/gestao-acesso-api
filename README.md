# API de gestão de acesso

Serviço de autenticação e autorização em Java e Spring Boot. Os controles de acesso organizam operações de clientes e portaria.

## Recursos da API

- `POST /auth/registrar`
- `POST /auth/login`
- `GET /cliente/relatorios`
- `POST /portaria/liberar-acesso`

## Executar localmente

Use o JDK 21. Configure o MySQL com o banco `gestao_acesso` e as propriedades de autenticação JWT. As configurações ficam em [src/main/resources](src/main/resources).

No PowerShell, execute na raiz:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS, use `sh mvnw spring-boot:run`. Para hospedagem, planeje um serviço com runtime Java e configure a conexão com o banco no ambiente de destino.
