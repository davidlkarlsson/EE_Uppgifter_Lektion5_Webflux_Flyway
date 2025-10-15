package com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.service;

import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.domain.Message;
import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.dto.CreateMessageDTO;
import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.mapper.MessageMapper;
import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.repository.MessageRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final MessageMapper messageMapper;

    public MessageService(MessageRepository messageRepository, MessageMapper messageMapper) {
        this.messageRepository = messageRepository;
        this.messageMapper = messageMapper;
    }

    public Mono<Message> createMessage(CreateMessageDTO createMessageDTO) {

        return messageRepository.save(messageMapper.toDomainObject(createMessageDTO));
    }
}
