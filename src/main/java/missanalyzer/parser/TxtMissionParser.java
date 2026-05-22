package missanalyzer.parser;

import missanalyzer.exception.InvalidMissionFormatException;
import missanalyzer.model.Curse;
import missanalyzer.model.Mission;
import missanalyzer.model.Sorcerer;
import missanalyzer.model.Technique;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TxtMissionParser implements MissionParser {

    @Override
    public Mission parse(File file) throws InvalidMissionFormatException {

        Mission mission = new Mission();
        List<Sorcerer> sorcerers = new ArrayList<>();
        List<Technique> techniques = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.startsWith("missionId:")) {
                    mission.setMissionId(getValue(line));
                } else if (line.startsWith("date:")) {
                    mission.setDate(getValue(line));
                } else if (line.startsWith("location:")) {
                    mission.setLocation(getValue(line));
                } else if (line.startsWith("outcome:")) {
                    mission.setOutcome(getValue(line));
                } else if (line.startsWith("damageCost:")) {
                    mission.setDamageCost(Long.parseLong(getValue(line)));
                } else if (line.startsWith("curse.name:")) {
                    if (mission.getCurse() == null) {
                        mission.setCurse(new Curse());
                    }
                    mission.getCurse().setName(getValue(line));
                } else if (line.startsWith("curse.threatLevel:")) {
                    if (mission.getCurse() == null) {
                        mission.setCurse(new Curse());
                    }
                    mission.getCurse().setThreatLevel(getValue(line));
                } else if (line.contains(".name:") && line.startsWith("sorcerer")) {
                    Sorcerer sorcerer = new Sorcerer();
                    sorcerer.setName(getValue(line));
                    sorcerers.add(sorcerer);
                } else if (line.contains(".rank:")) {
                    sorcerers.get(sorcerers.size() - 1).setRank(getValue(line));
                } else if (line.contains(".name:") && line.startsWith("technique")) {
                    Technique technique = new Technique();
                    technique.setName(getValue(line));
                    techniques.add(technique);
                } else if (line.contains(".type:")) {
                    techniques.get(techniques.size() - 1).setType(getValue(line));
                } else if (line.contains(".owner:")) {
                    techniques.get(techniques.size() - 1).setOwner(getValue(line));
                } else if (line.contains(".damage:")) {
                    techniques.get(techniques.size() - 1)
                            .setDamage(Long.parseLong(getValue(line)));
                } else if (line.startsWith("comment:") || line.startsWith("note:")) {
                    mission.setComment(getValue(line));
                }
            }

            mission.setSorcerers(sorcerers);
            mission.setTechniques(techniques);

            return mission;

        } catch (Exception e) {
            throw new InvalidMissionFormatException("Ошибка чтения TXT файла", e);
        }
    }

    private String getValue(String line) {
        return line.substring(line.indexOf(":") + 1).trim();
    }

    @Override
    public boolean supports(File file) {
        return file.getName().endsWith(".txt");
    }
}
