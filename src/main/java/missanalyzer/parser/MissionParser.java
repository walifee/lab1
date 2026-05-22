package missanalyzer.parser;

import missanalyzer.exception.InvalidMissionFormatException;
import missanalyzer.model.Mission;

import java.io.File;

public interface MissionParser {

    Mission parse(File file) throws InvalidMissionFormatException;

    boolean supports(File file);
}
