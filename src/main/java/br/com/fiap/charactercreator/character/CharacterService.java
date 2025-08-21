package br.com.fiap.charactercreator.character;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CharacterService {

    private final CharacterRepository characterRepository;

    public CharacterService(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    public List<CharacterEntity> getAllCharacters(){
        return  characterRepository.findAll();
    }

    public CharacterEntity save(CharacterEntity character) {
        return characterRepository.save(character);
    }
}
