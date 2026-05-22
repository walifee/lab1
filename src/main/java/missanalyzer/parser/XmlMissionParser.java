package missanalyzer.parser;

import missanalyzer.exception.InvalidMissionFormatException;
import missanalyzer.model.Mission;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.io.File;
import java.io.IOException;

public class XmlMissionParser implements MissionParser {

    private final XmlMapper mapper = new XmlMapper();

    @Override
    public Mission parse(File file) throws InvalidMissionFormatException {
        try {
            return mapper.readValue(file, Mission.class);
        } catch (IOException e) {
            throw new InvalidMissionFormatException("Ошибка чтения XML файла", e);
        }
    }

    @Override
    public boolean supports(File file) {
        return file.getName().endsWith(".xml");
    }
}
