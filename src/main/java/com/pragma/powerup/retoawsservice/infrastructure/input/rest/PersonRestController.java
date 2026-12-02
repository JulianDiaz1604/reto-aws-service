package com.pragma.powerup.retoawsservice.infrastructure.input.rest;

import com.pragma.powerup.retoawsservice.application.dto.PersonRequest;
import com.pragma.powerup.retoawsservice.application.dto.PersonResponse;
import com.pragma.powerup.retoawsservice.application.handler.IPersonHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/persons")
@RequiredArgsConstructor
public class PersonRestController {

    private final IPersonHandler personHandler;

    @Operation(summary = "Save a new person")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Person created", content = @Content),
            @ApiResponse(responseCode = "409", description = "Person already exists", content = @Content)
    })
    @PostMapping("/")
    public ResponseEntity<Void> savePerson(@RequestBody PersonRequest personRequest) {
        personHandler.savePerson(personRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Operation(summary = "Consult a person by their identification number")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Person found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = PersonResponse.class))),
            @ApiResponse(responseCode = "404", description = "Person not found", content = @Content)
    })
    @GetMapping("/{identificationNumber}")
    public ResponseEntity<PersonResponse> getPerson(
            @Parameter(description = "Identification number of the person to be consulted")
            @PathVariable Long identificationNumber) {
        return ResponseEntity.ok(personHandler.getPerson(identificationNumber));
    }
}
