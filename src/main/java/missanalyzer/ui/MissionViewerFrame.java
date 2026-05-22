package missanalyzer.ui;

import missanalyzer.exception.InvalidMissionFormatException;
import missanalyzer.model.Mission;
import missanalyzer.parser.JsonMissionParser;
import missanalyzer.parser.MissionParser;
import missanalyzer.parser.TxtMissionParser;
import missanalyzer.parser.XmlMissionParser;
import missanalyzer.service.MissionFormatter;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MissionViewerFrame extends JFrame {

    private final JTextArea outputArea;
    private final List<MissionParser> parsers;

    public MissionViewerFrame() {

        setTitle("Локальный анализатор миссий");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        parsers = new ArrayList<>();
        parsers.add(new JsonMissionParser());
        parsers.add(new XmlMissionParser());
        parsers.add(new TxtMissionParser());

        JButton openButton = new JButton("Открыть файл миссии");

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(outputArea);

        openButton.addActionListener(e -> openMission());

        add(openButton, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void openMission() {

        JFileChooser chooser = new JFileChooser();

        chooser.setFileFilter(
                new FileNameExtensionFilter(
                        "Mission files",
                        "json",
                        "xml",
                        "txt"
                )
        );

        int result = chooser.showOpenDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();

        try {

            Mission mission = parseMission(file);

            outputArea.setText(MissionFormatter.format(mission));

        } catch (InvalidMissionFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private Mission parseMission(File file) throws InvalidMissionFormatException {

        for (MissionParser parser : parsers) {

            if (parser.supports(file)) {
                return parser.parse(file);
            }
        }

        throw new InvalidMissionFormatException("Формат файла не поддерживается");
    }
}
