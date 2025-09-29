package br.com.cartify.doc;


import br.com.cartify.exception.ExceptionBody;
import br.com.cartify.user.DTO.UserDTO;
import br.com.cartify.user.DTO.UserResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Usuários", description = "Operações de registro e gerenciamento de usuários")
public interface UserDocs {

    @Operation(
            summary = "Cria um novo usuário",
            description = "Endpoint público para cadastro de usuário. Valida os campos do DTO e retorna os dados do usuário criado (sem senha)."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Usuário criado com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = UserResponseDTO.class),
                            examples = @ExampleObject(
                                    name = "Exemplo de resposta (201)",
                                    value = """
                                    {
                                      "userId": "3d1f7f3e-2e7e-4c1a-8c0d-9a8b8c6e9c12",
                                      "fullName": "João Silva",
                                      "email": "joao@email.com",
                                      "address": "Rua A, 123 - Centro",
                                      "phoneNumber": "+55 (85) 99999-8888"
                                    }
                                    """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "422",
                    description = "Falha de validação do payload",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = ExceptionBody.class)),
                            examples = @ExampleObject(
                                    name = "Exemplo de validação (422)",
                                    value = """
                                    [
                                      {
                                        "timestamp": "2025-09-24T23:12:45.123Z",
                                        "field": "email",
                                        "invalidValue": "joao.com",
                                        "errorMessage": "E-mail inválido"
                                      },
                                      {
                                        "timestamp": "2025-09-24T23:12:45.123Z",
                                        "field": "password",
                                        "invalidValue": "123",
                                        "errorMessage": "A senha deve conter ao menos 1 letra maiúscula, 1 letra minúscula, 1 número e 1 caractere especial"
                                      }
                                    ]
                                    """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "E-mail já cadastrado",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ExceptionBody.class),
                            examples = @ExampleObject(
                                    name = "Exemplo de conflito (409)",
                                    value = """
                                    {
                                      "timestamp": "2025-09-24T23:12:45.123Z",
                                      "field": "email",
                                      "invalidValue": null,
                                      "errorMessage": "E-mail já cadastrado"
                                    }
                                    """
                            )
                    )
            )
    })
    @RequestBody(
            required = true,
            description = "Dados necessários para criar um usuário",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = UserDTO.class),
                    examples = @ExampleObject(
                            name = "Exemplo de requisição",
                            value = """
                            {
                              "fullName": "João Silva",
                              "email": "joao@email.com",
                              "password": "Senha@123",
                              "address": "Rua A, 123 - Centro",
                              "phoneNumber": "+55 (85) 99999-8888"
                            }
                            """
                    )
            )
    )
    ResponseEntity<UserResponseDTO> createUser(UserDTO userDTO);

    @Operation(
            summary = "Lista usuários",
            description = """
        Retorna apenas a lista de usuários já paginada/filtrada no backend.
        Use os parâmetros de consulta para paginação e filtros.
        """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista de usuários retornada com sucesso",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = UserResponseDTO.class)),
                            examples = @ExampleObject(
                                    name = "Exemplo de resposta (200)",
                                    value = """
                                [
                                  {
                                    "userId": "a5b35900-d21c-413f-b92c-3e436b37567c",
                                    "fullName": "Marcos Emanuel Ramos de Lima",
                                    "email": "emanuelramos@gmail.com",
                                    "address": "Rua Souza Coelho 123",
                                    "phoneNumber": "+55 (85) 98181-0983"
                                  },
                                  {
                                    "userId": "b62437e0-fffd-4cfa-8411-168f03d272ee",
                                    "fullName": "João Silva",
                                    "email": "joao@email.com",
                                    "address": "Rua A, 123 - Centro",
                                    "phoneNumber": "+55 (85) 99999-8888"
                                  }
                                ]
                                """
                            )
                    )
            )
    })
    ResponseEntity<java.util.List<UserResponseDTO>> viewAll(
            @io.swagger.v3.oas.annotations.Parameter(
                    description = "Número da página (base 0)",
                    example = "0"
            ) int page,
            @io.swagger.v3.oas.annotations.Parameter(
                    description = "Tamanho da página",
                    example = "25"
            ) int size,
            @io.swagger.v3.oas.annotations.Parameter(
                    description = "Filtro por nome completo (contém, case-insensitive)",
                    example = "João"
            ) String fullName,
            @io.swagger.v3.oas.annotations.Parameter(
                    description = "Filtro por e-mail (contém)",
                    example = "joao@email.com"
            ) String email,
            @io.swagger.v3.oas.annotations.Parameter(
                    description = "Filtro por endereço (contém)",
                    example = "Rua A"
            ) String address,
            @io.swagger.v3.oas.annotations.Parameter(
                    description = "Filtro por telefone (contém)",
                    example = "+55 (85)"
            ) String phoneNumber
    );
}
