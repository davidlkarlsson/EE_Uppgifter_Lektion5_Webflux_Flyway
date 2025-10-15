package com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.mapper;

import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.domain.Message;
import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.dto.CreateMessageDTO;
import com.david.EE_Uppgifter_Lektion5_Webflux_Flyway.message.dto.ResponseMessageDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class MessageMapper {

    public Message toDomainObject(CreateMessageDTO createMessageDTO) {
        return new Message(
                null,
                createMessageDTO.message(),
                LocalDateTime.now(),
                createMessageDTO.pinned()
        );
    }

    public ResponseMessageDTO toResponseMessageDTO(Message message) {

        return new ResponseMessageDTO(
                message.message(),
                message.createdAt(),
                message.pinned()
        );
    }


}
