package missanalyzer.service;

import missanalyzer.model.Mission;
import missanalyzer.model.Sorcerer;
import missanalyzer.model.Technique;

public class MissionFormatter {

    public static String format(Mission mission) {

        StringBuilder builder = new StringBuilder();

        builder.append("ИНФОРМАЦИЯ О МИССИИ \n\n");
        builder.append("ID миссии: ").append(mission.getMissionId()).append("\n");
        builder.append("Дата: ").append(mission.getDate()).append("\n");
        builder.append("Локация: ").append(mission.getLocation()).append("\n");
        builder.append("Результат: ").append(mission.getOutcome()).append("\n");
        builder.append("Ущерб: ").append(mission.getDamageCost()).append("\n\n");

        builder.append("Проклятие:\n");
        builder.append("- Имя: ").append(mission.getCurse().getName()).append("\n");
        builder.append("- Уровень угрозы: ")
                .append(mission.getCurse().getThreatLevel()).append("\n\n");

        builder.append("Маги:\n");

        for (Sorcerer sorcerer : mission.getSorcerers()) {
            builder.append("- ")
                    .append(sorcerer.getName())
                    .append(" | Ранг: ")
                    .append(sorcerer.getRank())
                    .append("\n");
        }

        builder.append("\nТехники:\n");

        for (Technique technique : mission.getTechniques()) {
            builder.append("- ")
                    .append(technique.getName())
                    .append(" | Тип: ")
                    .append(technique.getType())
                    .append(" | Владелец: ")
                    .append(technique.getOwner())
                    .append(" | Урон: ")
                    .append(technique.getDamage())
                    .append("\n");
        }

        if (mission.getComment() != null) {
            builder.append("\nКомментарий: ")
                    .append(mission.getComment());
        }

        return builder.toString();
    }
}
