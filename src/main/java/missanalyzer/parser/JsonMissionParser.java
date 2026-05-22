package missanalyzer.parser;

import missanalyzer.exception.InvalidMissionFormatException;
import missanalyzer.model.Mission;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class JsonMissionParser implements MissionParser {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public Mission parse(File file) throws InvalidMissionFormatException {
        try {
            return mapper.readValue(file, Mission.class);
        } catch (IOException e) {
            throw new InvalidMissionFormatException("Ошибка чтения JSON файла", e);
        }
    }

    @Override
    public boolean supports(File file) {
        return file.getName().endsWith(".json");
    }
}
