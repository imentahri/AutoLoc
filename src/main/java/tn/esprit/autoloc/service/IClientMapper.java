package tn.esprit.autoloc.service;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;
@Mapper(componentModel = "spring")
public interface IClientMapper {
    @Mapping(source = "idClient", target = "id")
    ClientResponseDto toDto(Client client);
    //@Mapping(source = "idClient", target = "idClient")
    Client toEntity(ClientRequestDto clientRequestDto);

}
