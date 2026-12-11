import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class CampusNavigator extends JFrame {
    private final CampusLocation[] locations = {
        new CampusLocation(
            "Craig-Lee Hall",
            "520 5th Ave",
            "Computer Science, Math, Philosophy, English classrooms and offices, Student Life, and Disability Support Services."
        ),
        new CampusLocation(
            "Adams Library",
            "425 Library Rd",
            "Research desks, quiet study floors, computer labs, tutoring, and the Writing Center."
        ),
        new CampusLocation(
            "Gaige Hall",
            "431 Library Rd",
            "Humanities and social sciences classrooms, lecture halls, and faculty offices."
        ),
        new CampusLocation(
            "Clarke Science Building",
            "421 Library Rd",
            "Chemistry, physics, and physical science classrooms, labs, and faculty offices."
        ),
        new CampusLocation(
            "Fogarty Life Sciences Building",
            "422 Library Rd",
            "Biology, nursing, and health sciences labs and classrooms."
        ),
        new CampusLocation(
            "Horace Mann Hall",
            "346 RI College Rd",
            "Feinstein School of Education and Human Development classrooms and offices."
        ),
        new CampusLocation(
            "Alger Hall",
            "415 Library Rd",
            "School of Business classrooms, computer labs, and faculty offices."
        ),
        new CampusLocation(
            "ALEX AND ANI Hall",
            "338 RI College Rd",
            "Studio art, graphic design, digital media, and fine arts facilities."
        ),
        new CampusLocation(
            "Building 3",
            "739 Cole Rd",
            "Financial Aid office, classrooms, and vending area."
        ),
        new CampusLocation(
            "Building 4",
            "743 Cole Rd",
            "Registrar (registration and transcripts), Bursar (billing), and Student Loan offices."
        ),
        new CampusLocation(
            "Building 1",
            "731 Cole Rd",
            "IT Help Desk for Wi-Fi, MyRIC login, laptop, and account support."
        ),
        new CampusLocation(
            "Building 30",
            "291 Fruit Hill Ave",
            "New Student Programs, orientation, and English department offices."
        ),
        new CampusLocation(
            "Roberts Hall",
            "330 RI College Rd",
            "Admissions, administrative offices, and the main auditorium."
        ),
        new CampusLocation(
            "Student Union",
            "352 RI College Rd",
            "Campus bookstore, student lounges, club offices, and Chaplain offices."
        ),
        new CampusLocation(
            "Donovan Dining Center",
            "350 RI College Rd",
            "Main campus dining hall and food court."
        ),
        new CampusLocation(
            "Recreation Center",
            "748 Cole Rd",
            "Student gym, fitness equipment, indoor track, and intramural courts."
        ),
        new CampusLocation(
            "The Murray Center",
            "601 6th Ave",
            "Intercollegiate athletics, gymnasium, and physical education facilities."
        ),
        new CampusLocation(
            "Nazarian Center for the Performing Arts",
            "115 1st Ave",
            "Main theaters, concert halls, and music and theatre rehearsal spaces."
        ),
        new CampusLocation(
            "Sweet Hall",
            "355 RI College Rd",
            "Residence hall."
        ),
        new CampusLocation(
            "Thorp Hall",
            "351 RI College Rd",
            "Residence hall."
        ),
        new CampusLocation(
            "Browne Hall",
            "621 6th Ave",
            "Residence hall."
        ),
        new CampusLocation(
            "Penfield Hall",
            "622 6th Ave",
            "Residence hall."
        ),
        new CampusLocation(
            "Willard Hall",
            "627 6th Ave",
            "Residence hall."
        ),
        new CampusLocation(
            "Weber Hall",
            "631 6th Ave",
            "Residence hall."
        )
    };

    private final JComboBox<String> destinationBox = new JComboBox<>();
    private final JTextArea detailsArea = new JTextArea(
        "Choose a destination and select Show Details."
    );

    public CampusNavigator() {
        setTitle("Rhode Island College Campus Navigator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 500);
        setMinimumSize(new Dimension(460, 420));
        setLocationRelativeTo(null);

        for (CampusLocation location : locations) {
            destinationBox.addItem(location.getName());
        }

        JPanel content = new JPanel(new BorderLayout(12, 16));
        content.setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));
        content.setBackground(new Color(245, 248, 252));

        JLabel title = new JLabel("RIC Campus Navigator");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(new Color(36, 57, 91));

        JLabel subtitle = new JLabel("Find campus buildings, offices, and services");
        subtitle.setForeground(new Color(98, 109, 126));

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 4));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);
        content.add(heading, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 14));
        center.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 230, 238)),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));
        center.setBackground(Color.WHITE);

        JLabel chooseLabel = new JLabel("What are you looking for?");
        chooseLabel.setForeground(new Color(74, 86, 105));

        JPanel selectorRow = new JPanel(new BorderLayout(10, 0));
        selectorRow.setOpaque(false);
        selectorRow.add(destinationBox, BorderLayout.CENTER);

        JButton findButton = new JButton("Show Details");
        findButton.setBackground(new Color(54, 96, 166));
        findButton.setForeground(Color.WHITE);
        findButton.addActionListener(event -> showDetails());
        selectorRow.add(findButton, BorderLayout.EAST);

        JPanel selectionPanel = new JPanel(new BorderLayout(0, 8));
        selectionPanel.setOpaque(false);
        selectionPanel.add(chooseLabel, BorderLayout.NORTH);
        selectionPanel.add(selectorRow, BorderLayout.CENTER);

        detailsArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        detailsArea.setForeground(new Color(54, 67, 87));
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setEditable(false);
        detailsArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JScrollPane detailsScrollPane = new JScrollPane(detailsArea);
        detailsScrollPane.setBorder(BorderFactory.createLineBorder(new Color(235, 239, 244)));
        center.add(selectionPanel, BorderLayout.NORTH);
        center.add(detailsScrollPane, BorderLayout.CENTER);
        content.add(center, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "Campus information from your research. Follow campus signs for directions.",
            SwingConstants.CENTER
        );
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.setForeground(new Color(120, 130, 145));

        JPanel south = new JPanel(new GridLayout(1, 1, 0, 5));
        south.setOpaque(false);
        south.add(footer);
        content.add(south, BorderLayout.SOUTH);

        setContentPane(content);
    }

    private void showDetails() {
        int selectedIndex = destinationBox.getSelectedIndex();
        if (selectedIndex < 0) {
            return;
        }

        CampusLocation selected = locations[selectedIndex];
        detailsArea.setText(
            "Destination: " + selected.getName() + "\n"
                + "Address: " + selected.getAddress() + "\n\n"
                + "What you'll find:\n" + selected.getDetails()
        );
        detailsArea.setCaretPosition(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CampusNavigator().setVisible(true));
    }
}

class CampusLocation {
    private final String name;
    private final String address;
    private final String details;

    public CampusLocation(String name, String address, String details) {
        this.name = name;
        this.address = address;
        this.details = details;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getDetails() {
        return details;
    }
}
