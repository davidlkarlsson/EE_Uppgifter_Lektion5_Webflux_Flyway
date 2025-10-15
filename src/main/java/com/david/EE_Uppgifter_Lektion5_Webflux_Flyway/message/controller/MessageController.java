package com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.controller;

import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.domain.Message;
import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.dto.CreateMessageDTO;
import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.dto.ResponseMessageDTO;
import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.mapper.MessageMapper;
import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.service.MessageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/message")
public class MessageController {

    private final MessageService messageService;
    private final MessageMapper messageMapper;

    public MessageController(MessageService messageService, MessageMapper messageMapper) {
        this.messageService = messageService;
        this.messageMapper = messageMapper;
    }

    @PostMapping("/create")
    public Mono<ResponseEntity<ResponseMessageDTO>> createMessage (@Valid @RequestBody CreateMessageDTO createMessageDTO) {

        return messageService.createMessage(createMessageDTO)
                .map(savedMessage -> ResponseEntity
                        .status(HttpStatus.CREATED).body(messageMapper.toResponseMessageDTO(savedMessage)));


    }
}
