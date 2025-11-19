package javaapplication3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;


public class JavaApplication3 {

    private static JFrame frame;
    private static JPanel panel;
    private static int numMessagesToSend;
    private static int currentMessageCount;
    private static int totalMessagesSent = 0;
    private static String retrievedMessageContent = null;

    public static void main(String[] args) {
        // Use system look & feel for native appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            frame = new JFrame("QuickChat");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(820, 600);
            frame.setLocationRelativeTo(null);
            showWelcomeScreen();
        });
    }

    // ------------------------
    // Welcome Screen
    // ------------------------
    public static void showWelcomeScreen() {
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 240, 240)); // light grey

        JLabel welcomeLabel = new JLabel("Welcome to QuickChat");
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 32));
        welcomeLabel.setForeground(new Color(0, 102, 204));

        JButton continueButton = createStyledButton("Continue");
        continueButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        continueButton.addActionListener(e -> showMainScreen());

        JButton quitButton = createStyledButton("Quit");
        quitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        quitButton.addActionListener(e -> System.exit(0));

        panel.add(Box.createVerticalStrut(80));
        panel.add(welcomeLabel);
        panel.add(Box.createVerticalStrut(40));
        panel.add(continueButton);
        panel.add(Box.createVerticalStrut(12));
        panel.add(quitButton);

        frame.getContentPane().removeAll();
        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }

    // ------------------------
    // Main Screen (simplified)
    // ------------------------
    public static void showMainScreen() {
        panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 240, 240)); // light grey

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel title = new JLabel("QuickChat Main Menu", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(title, gbc);

        // Buttons
        gbc.gridwidth = 1;
        gbc.gridy = 1;

        JButton sendMessageButton = createStyledButton("Send a Message");
        sendMessageButton.addActionListener(e -> showMessageInputScreen());

        JButton showMessagesButton = createStyledButton("Stored Messages");
        showMessagesButton.addActionListener(e -> showStoredMessages());

        JButton sentMessagesButton = createStyledButton("Sent Messages");
        sentMessagesButton.addActionListener(e -> showSentMessagesMenu()); // submenu

        JButton quitButton = createStyledButton("Quit");
        quitButton.addActionListener(e -> System.exit(0));

        // Arrange in two columns
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(sendMessageButton, gbc);

        gbc.gridx = 1;
        panel.add(showMessagesButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(sentMessagesButton, gbc);

        gbc.gridx = 1;
        panel.add(quitButton, gbc);

        frame.getContentPane().removeAll();
        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }

    // ------------------------
    // Sent Messages submenu (new)
    // ------------------------
    public static void showSentMessagesMenu() {
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 240, 240));

        JLabel title = new JLabel("Sent Messages");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(0, 102, 204));

        JButton viewSent = createStyledButton("Show Sent Messages");
        viewSent.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewSent.addActionListener(e -> showAllSentMessages());

        JButton viewDisregarded = createStyledButton("Show Disregarded Messages");
        viewDisregarded.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewDisregarded.addActionListener(e -> showAllDisregardedMessages());

        JButton searchButton = createStyledButton("Search Sent Messages");
        searchButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        searchButton.addActionListener(e -> showSearchSentDialog());

        JButton deleteByHashButton = createStyledButton("Delete Sent Message by Hash");
        deleteByHashButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        deleteByHashButton.addActionListener(e -> showDeleteByHashDialogWithConfirm());

        JButton longestButton = createStyledButton("Show Longest Sent Message");
        longestButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        longestButton.addActionListener(e -> showLongestSentMessage());

        JButton reportButton = createStyledButton("Sent Message Report");
        reportButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        reportButton.addActionListener(e -> showSentReport());

        JButton backButton = createStyledButton("Back to Main");
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.addActionListener(e -> showMainScreen());

        panel.add(Box.createVerticalStrut(12));
        panel.add(title);
        panel.add(Box.createVerticalStrut(14));
        panel.add(viewSent);
        panel.add(Box.createVerticalStrut(8));
        panel.add(viewDisregarded);
        panel.add(Box.createVerticalStrut(8));
        panel.add(searchButton);
        panel.add(Box.createVerticalStrut(8));
        panel.add(deleteByHashButton);
        panel.add(Box.createVerticalStrut(8));
        panel.add(longestButton);
        panel.add(Box.createVerticalStrut(8));
        panel.add(reportButton);
        panel.add(Box.createVerticalStrut(12));
        panel.add(backButton);

        frame.getContentPane().removeAll();
        frame.getContentPane().add(new JScrollPane(panel)); // scroll support for submenu
        frame.setVisible(true);
    }

    // ------------------------
    // Message Input Screen
    // ------------------------
    public static void showMessageInputScreen() {
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 240, 240));

        totalMessagesSent = 0; // reset for this session

        JLabel numberOfMessagesLabel = new JLabel("How many messages would you like to send?");
        numberOfMessagesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        numberOfMessagesLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        JTextField numberOfMessagesField = new JTextField();
        numberOfMessagesField.setMaximumSize(new Dimension(220, 34));
        numberOfMessagesField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton nextButton = createStyledButton("Next");
        nextButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        nextButton.addActionListener(e -> {
            try {
                numMessagesToSend = Integer.parseInt(numberOfMessagesField.getText());
                if (numMessagesToSend <= 0) {
                    JOptionPane.showMessageDialog(frame, "Enter a positive number.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                currentMessageCount = 1;
                showSendMessageScreen();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton back = createStyledButton("Back to Main");
        back.setAlignmentX(Component.CENTER_ALIGNMENT);
        back.addActionListener(e -> showMainScreen());

        panel.add(Box.createVerticalStrut(30));
        panel.add(numberOfMessagesLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(numberOfMessagesField);
        panel.add(Box.createVerticalStrut(16));
        panel.add(nextButton);
        panel.add(Box.createVerticalStrut(8));
        panel.add(back);

        frame.getContentPane().removeAll();
        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }

    // ------------------------
    // Send Message Screen
    // ------------------------
    public static void showSendMessageScreen() {
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 240, 240));

        JLabel messageLabel = new JLabel("Enter Message " + currentMessageCount + ":");
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JTextArea messageArea = new JTextArea(6, 60);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(messageArea);

        if (retrievedMessageContent != null) {
            messageArea.setText(retrievedMessageContent);
            retrievedMessageContent = null;
        }

        JLabel phoneLabel = new JLabel("Enter Recipient Phone Number (9 digits only):");
        phoneLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] countryCodes = {
                "+1 (USA)", "+27 (South Africa)", "+44 (UK)", "+91 (India)",
                "+61 (Australia)", "+81 (Japan)", "+49 (Germany)", "+33 (France)"
        };
        JComboBox<String> countryCodeBox = new JComboBox<>(countryCodes);
        countryCodeBox.setMaximumSize(new Dimension(260, 34));
        countryCodeBox.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField localNumberField = new JTextField();
        localNumberField.setMaximumSize(new Dimension(260, 34));
        localNumberField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton sendButton = createStyledButton("Send Message");
        sendButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        sendButton.addActionListener(e -> {
            String message = messageArea.getText().trim();
            String selectedCode = countryCodeBox.getSelectedItem().toString().split(" ")[0];
            String localNumber = localNumberField.getText().trim();
            String fullNumber = selectedCode + localNumber;

            if (message.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Message cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (message.length() > 500) {
                JOptionPane.showMessageDialog(frame, "Message must be under 500 characters.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (isValidPhoneNumber(selectedCode, localNumber)) {
                JOptionPane.showMessageDialog(frame, "Cell phone number successfully captured.", "Phone Number Valid", JOptionPane.INFORMATION_MESSAGE);

                int action = JOptionPane.showOptionDialog(frame,
                        "What would you like to do with this message?",
                        "Choose Action",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.INFORMATION_MESSAGE,
                        null,
                        new String[]{"Store", "Send", "Delete"},
                        "Send");

                Message msg = new Message(message, currentMessageCount);

                if (action == 0) { // Store (original)
                    MessageStorage.storeMessage(msg);
                    JOptionPane.showMessageDialog(frame, "Message stored in original storage.", "Stored", JOptionPane.INFORMATION_MESSAGE);
                } else if (action == 1) { // Send
                    totalMessagesSent++;
                    SentMessageStorage.storeSentMessage(
                            msg.getContent(),
                            msg.getMessageId(),
                            msg.getMessageHash(),
                            fullNumber
                    );
                    JOptionPane.showMessageDialog(frame, "Message sent and saved to SentMessageStorage.", "Sent", JOptionPane.INFORMATION_MESSAGE);
                } else if (action == 2) { // Delete -> disregarded
                    SentMessageStorage.storeDisregardedMessage(
                            msg.getContent(),
                            msg.getMessageId(),
                            msg.getMessageHash(),
                            fullNumber
                    );
                    JOptionPane.showMessageDialog(frame, "Message discarded and saved to Disregarded Messages.", "Discarded", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    // Cancelled/closed
                }

                if (currentMessageCount < numMessagesToSend) {
                    currentMessageCount++;
                    showSendMessageScreen();
                } else {
                    String input = JOptionPane.showInputDialog(frame,
                            "All messages handled!\nTotal messages sent: " + totalMessagesSent +
                                    "\n\nEnter 0 to delete all stored messages or any other key to continue:");

                    if ("0".equals(input)) {
                        MessageStorage.clearAllMessages();
                        JOptionPane.showMessageDialog(frame, "All stored messages deleted.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
                    }
                    showMainScreen();
                }

            } else {
                JOptionPane.showMessageDialog(frame,
                        "Cell phone incorrectly formulated or does not contain an international code.\nPlease correct number and try again.",
                        "Invalid Number",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton back = createStyledButton("Back to Main");
        back.setAlignmentX(Component.CENTER_ALIGNMENT);
        back.addActionListener(e -> showMainScreen());

        panel.add(Box.createVerticalStrut(10));
        panel.add(messageLabel);
        panel.add(Box.createVerticalStrut(6));
        panel.add(scrollPane);
        panel.add(Box.createVerticalStrut(10));
        panel.add(phoneLabel);
        panel.add(Box.createVerticalStrut(6));
        panel.add(countryCodeBox);
        panel.add(Box.createVerticalStrut(6));
        panel.add(localNumberField);
        panel.add(Box.createVerticalStrut(12));
        panel.add(sendButton);
        panel.add(Box.createVerticalStrut(8));
        panel.add(back);

        frame.getContentPane().removeAll();
        frame.getContentPane().add(new JScrollPane(panel));
        frame.setVisible(true);
    }

    // ------------------------
    // Stored Messages (original)
    // ------------------------
    public static void showStoredMessages() {
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 240, 240));

        JLabel title = new JLabel("Stored Messages");
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(new Font("Arial", Font.BOLD, 20));

        panel.add(Box.createVerticalStrut(10));
        panel.add(title);
        panel.add(Box.createVerticalStrut(10));

        Map<String, Message> storedMessages = MessageStorage.getAllMessages();

        if (storedMessages.isEmpty()) {
            JLabel emptyLabel = new JLabel("No messages stored.");
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(emptyLabel);
        } else {
            for (Message msg : storedMessages.values()) {
                JPanel msgPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                msgPanel.setBackground(new Color(230, 230, 230));
                msgPanel.setMaximumSize(new Dimension(760, 70));

                JLabel info = new JLabel("HASH: " + msg.getMessageHash() + " | ID: " + msg.getMessageId());
                JButton retrieveButton = createStyledButton("Retrieve");

                retrieveButton.addActionListener(e -> {
                    retrievedMessageContent = msg.getContent();
                    MessageStorage.removeMessage(msg.getMessageId());
                    showSendMessageScreen();
                });

                msgPanel.add(info);
                msgPanel.add(Box.createHorizontalStrut(10));
                msgPanel.add(retrieveButton);
                panel.add(msgPanel);
                panel.add(Box.createVerticalStrut(6));
            }
        }

        JButton backButton = createStyledButton("Back to Main");
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        backButton.addActionListener(e -> showMainScreen());

        panel.add(Box.createVerticalStrut(12));
        panel.add(backButton);

        frame.getContentPane().removeAll();
        frame.getContentPane().add(new JScrollPane(panel)); // scroll for stored messages
        frame.setVisible(true);
    }

    // ------------------------
    // Show All Sent Messages UI
    // ------------------------
    private static void showAllSentMessages() {
        SentMessageStorage.SentMessage[] all = SentMessageStorage.getAllSentMessages();
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 240, 240));

        JLabel title = new JLabel("All Sent Messages");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalStrut(8));
        panel.add(title);
        panel.add(Box.createVerticalStrut(8));

        if (all.length == 0) {
            JLabel empty = new JLabel("No sent messages.");
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(empty);
        } else {
            for (SentMessageStorage.SentMessage sm : all) {
                JPanel row = new JPanel(new BorderLayout());
                row.setMaximumSize(new Dimension(760, 100));
                row.setBackground(new Color(245, 245, 245));
                JLabel lbl = new JLabel("<html><b>ID:</b> " + sm.getMessageId()
                        + " &nbsp; <b>HASH:</b> " + sm.getMessageHash()
                        + " &nbsp; <b>TO:</b> " + sm.getRecipient()
                        + "<br/><b>MSG:</b> " + escapeHtml(sm.getContent()) + "</html>");
                lbl.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
                row.add(lbl, BorderLayout.CENTER);

                panel.add(row);
                panel.add(Box.createVerticalStrut(6));
            }
        }

        JButton back = createStyledButton("Back to Sent Menu");
        back.setAlignmentX(Component.CENTER_ALIGNMENT);
        back.addActionListener(e -> showSentMessagesMenu());

        panel.add(Box.createVerticalStrut(10));
        panel.add(back);

        frame.getContentPane().removeAll();
        frame.getContentPane().add(new JScrollPane(panel)); // scroll support
        frame.setVisible(true);
    }

    // ------------------------
    // Show All Disregarded Messages
    // ------------------------
    private static void showAllDisregardedMessages() {
        SentMessageStorage.SentMessage[] all = SentMessageStorage.getAllDisregardedMessages();
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 240, 240));

        JLabel title = new JLabel("Disregarded Messages");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalStrut(8));
        panel.add(title);
        panel.add(Box.createVerticalStrut(8));

        if (all.length == 0) {
            JLabel empty = new JLabel("No disregarded messages.");
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(empty);
        } else {
            for (SentMessageStorage.SentMessage sm : all) {
                JPanel row = new JPanel(new BorderLayout());
                row.setMaximumSize(new Dimension(760, 100));
                row.setBackground(new Color(250, 240, 240));
                JLabel lbl = new JLabel("<html><b>ID:</b> " + sm.getMessageId()
                        + " &nbsp; <b>HASH:</b> " + sm.getMessageHash()
                        + " &nbsp; <b>TO:</b> " + sm.getRecipient()
                        + "<br/><b>MSG:</b> " + escapeHtml(sm.getContent()) + "</html>");
                lbl.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
                row.add(lbl, BorderLayout.CENTER);

                panel.add(row);
                panel.add(Box.createVerticalStrut(6));
            }
        }

        JButton back = createStyledButton("Back to Sent Menu");
        back.setAlignmentX(Component.CENTER_ALIGNMENT);
        back.addActionListener(e -> showSentMessagesMenu());

        panel.add(Box.createVerticalStrut(10));
        panel.add(back);

        frame.getContentPane().removeAll();
        frame.getContentPane().add(new JScrollPane(panel)); // scroll support
        frame.setVisible(true);
    }

    // ------------------------
    // Search Sent Dialog
    // ------------------------
    private static void showSearchSentDialog() {
        String[] options = {"By ID", "By Message Content", "Back"};
        int opt = JOptionPane.showOptionDialog(frame,
                "Search sent messages by ID or by content?",
                "Search",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        if (opt == 0) {
            String id = JOptionPane.showInputDialog(frame, "Enter Message ID:");
            if (id != null && !id.trim().isEmpty()) {
                SentMessageStorage.SentMessage found = SentMessageStorage.searchById(id.trim());
                if (found != null) {
                    JOptionPane.showMessageDialog(frame,
                            "Found:\nID: " + found.getMessageId() +
                                    "\nHash: " + found.getMessageHash() +
                                    "\nRecipient: " + found.getRecipient() +
                                    "\nMessage: " + found.getContent(),
                            "Search Result", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "No sent message found with ID: " + id, "Not Found", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } else if (opt == 1) {
            String content = JOptionPane.showInputDialog(frame, "Enter exact Message Content to search:");
            if (content != null && !content.trim().isEmpty()) {
                SentMessageStorage.SentMessage found = SentMessageStorage.searchByContent(content.trim());
                if (found != null) {
                    JOptionPane.showMessageDialog(frame,
                            "Found:\nID: " + found.getMessageId() +
                                    "\nHash: " + found.getMessageHash() +
                                    "\nRecipient: " + found.getRecipient() +
                                    "\nMessage: " + found.getContent(),
                            "Search Result", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "No sent message found with that content.", "Not Found", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } else {
            // back/cancel
        }
    }

    // ------------------------
    // Delete by Hash with confirmation
    // ------------------------
    private static void showDeleteByHashDialogWithConfirm() {
        String hash = JOptionPane.showInputDialog(frame, "Enter Message Hash to delete from sent messages:");
        if (hash != null && !hash.trim().isEmpty()) {
            int confirm = JOptionPane.showConfirmDialog(frame,
                    "Are you sure you want to delete the sent message with hash:\n" + hash + " ?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (confirm == JOptionPane.YES_OPTION) {
                boolean deleted = SentMessageStorage.deleteByHash(hash.trim());
                if (deleted) {
                    JOptionPane.showMessageDialog(frame, "Sent message deleted by hash: " + hash, "Deleted", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "No sent message found with hash: " + hash, "Not Found", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }
    }

    // ------------------------
    // Show Longest Sent
    // ------------------------
    private static void showLongestSentMessage() {
        SentMessageStorage.SentMessage longest = SentMessageStorage.getLongestMessage();
        if (longest == null) {
            JOptionPane.showMessageDialog(frame, "No sent messages available.", "Longest Message", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(frame,
                    "Longest Sent Message:\nID: " + longest.getMessageId() +
                            "\nHash: " + longest.getMessageHash() +
                            "\nRecipient: " + longest.getRecipient() +
                            "\nLength: " + longest.getContent().length() +
                            "\n\nMessage:\n" + longest.getContent(),
                    "Longest Sent Message", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ------------------------
    // Show Report
    // ------------------------
    private static void showSentReport() {
        String report = SentMessageStorage.generateFullReport();
        JTextArea ta = new JTextArea(report, 24, 80);
        ta.setEditable(false);
        JScrollPane sp = new JScrollPane(ta);

        JOptionPane.showMessageDialog(frame, sp, "Sent Messages Report", JOptionPane.INFORMATION_MESSAGE);
    }

    // ------------------------
    // UI: Styled Blue Button (rounded, hover, pressed)
    // ------------------------
    public static JButton createStyledButton(String text) {
        JButton button = new JButton(text) {
            // custom painting for rounded, colored button
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color normal = new Color(0, 122, 255);   // bright blue
                Color hover = new Color(30, 144, 255);   // lighter
                Color pressed = new Color(0, 90, 200);   // darker

                ButtonModel m = getModel();
                if (m.isPressed()) {
                    g2.setColor(pressed);
                } else if (m.isRollover()) {
                    g2.setColor(hover);
                } else {
                    g2.setColor(normal);
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
                g2.dispose();

                // ensure text is painted
                super.paintComponent(g);
            }
        };

        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setOpaque(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        // enable rollover so model.isRollover() works
        button.setRolloverEnabled(true);
        return button;
    }

    // ------------------------
    // Helpers & Validation
    // ------------------------
    public static boolean isValidPhoneNumber(String countryCode, String localNumber) {
        boolean validCode = Pattern.matches("^\\+\\d{1,3}$", countryCode);
        boolean validLocal = localNumber.matches("\\d{9}");
        return validCode && validLocal;
    }

    private static String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\n", "<br/>");
    }

    // ------------------------
    // Original Message & MessageStorage
    // ------------------------
    static class Message {
        private final String content;
        private final String messageId;
        private final String messageHash;

        public Message(String content, int messageNumber) {
            this.content = content;
            this.messageId = generateMessageId();
            this.messageHash = generateMessageHash(messageNumber);
        }

        public String getContent() { return content; }
        public String getMessageId() { return messageId; }
        public String getMessageHash() { return messageHash; }

        private String generateMessageId() {
            Random rand = new Random();
            long id = (long) (rand.nextDouble() * 1_000_000_0000L);
            return String.format("%010d", id);
        }

        private String generateMessageHash(int messageNumber) {
            String firstTwoDigits = messageId.substring(0, 2);
            String trimmed = content.trim();
            if (trimmed.isEmpty()) return firstTwoDigits + ":" + messageNumber + ":??";
            String[] words = trimmed.split("\\s+");
            return firstTwoDigits + ":" + messageNumber + ":" + getFirstLetter(words[0]) + getLastLetter(words[words.length - 1]);
        }

        private char getFirstLetter(String word) {
            for (char c : word.toCharArray()) if (Character.isLetter(c)) return Character.toUpperCase(c);
            return '?';
        }

        private char getLastLetter(String word) {
            for (int i = word.length() - 1; i >= 0; i--) if (Character.isLetter(word.charAt(i))) return Character.toUpperCase(word.charAt(i));
            return '?';
        }
    }

    static class MessageStorage {
        private static final Map<String, Message> storedMessages = new HashMap<>();
        public static void storeMessage(Message msg) { storedMessages.put(msg.getMessageId(), msg); }
        public static void removeMessage(String id) { storedMessages.remove(id); }
        public static Map<String, Message> getAllMessages() { return storedMessages; }
        public static void clearAllMessages() { storedMessages.clear(); }
    }

    // ------------------------
    // SentMessageStorage (arrays)
    // ------------------------
    static class SentMessageStorage {

        private static final int MAX_SENT = 1000;
        private static final int MAX_DISREGARDED = 1000;

        private static final SentMessage[] sentMessages = new SentMessage[MAX_SENT];
        private static final SentMessage[] disregardedMessages = new SentMessage[MAX_DISREGARDED];

        private static int sentCount = 0;
        private static int disregardedCount = 0;

        public static class SentMessage {
            private final String messageContent;
            private final String messageId;
            private final String messageHash;
            private final String recipientNumber;

            public SentMessage(String content, String messageId, String messageHash, String recipientNumber) {
                this.messageContent = content;
                this.messageId = messageId;
                this.messageHash = messageHash;
                this.recipientNumber = recipientNumber;
            }

            public String getContent() { return messageContent; }
            public String getMessageId() { return messageId; }
            public String getMessageHash() { return messageHash; }
            public String getRecipient() { return recipientNumber; }

            @Override
            public String toString() {
                return "ID: " + messageId +
                        " | HASH: " + messageHash +
                        " | TO: " + recipientNumber +
                        " | MSG: " + messageContent;
            }
        }

        public static boolean storeSentMessage(String content, String id, String hash, String recipient) {
            if (sentCount >= MAX_SENT) return false;
            sentMessages[sentCount++] = new SentMessage(content, id, hash, recipient);
            return true;
        }

        public static boolean storeDisregardedMessage(String content, String id, String hash, String recipient) {
            if (disregardedCount >= MAX_DISREGARDED) return false;
            disregardedMessages[disregardedCount++] = new SentMessage(content, id, hash, recipient);
            return true;
        }

        public static SentMessage searchById(String id) {
            if (id == null) return null;
            for (int i = 0; i < sentCount; i++) {
                if (sentMessages[i].getMessageId().equals(id)) return sentMessages[i];
            }
            return null;
        }

        public static SentMessage searchByContent(String content) {
            if (content == null) return null;
            for (int i = 0; i < sentCount; i++) {
                if (sentMessages[i].getContent().equalsIgnoreCase(content)) return sentMessages[i];
            }
            return null;
        }

        public static boolean deleteByHash(String hash) {
            if (hash == null) return false;
            for (int i = 0; i < sentCount; i++) {
                if (sentMessages[i].getMessageHash().equals(hash)) {
                    for (int j = i; j < sentCount - 1; j++) {
                        sentMessages[j] = sentMessages[j + 1];
                    }
                    sentMessages[--sentCount] = null;
                    return true;
                }
            }
            return false;
        }

        public static SentMessage getLongestMessage() {
            if (sentCount == 0) return null;
            SentMessage longest = sentMessages[0];
            for (int i = 1; i < sentCount; i++) {
                if (sentMessages[i].getContent().length() > longest.getContent().length()) {
                    longest = sentMessages[i];
                }
            }
            return longest;
        }

        public static String generateFullReport() {
            if (sentCount == 0) return "No sent messages available.";
            StringBuilder sb = new StringBuilder();
            sb.append("===== SENT MESSAGE REPORT =====\n");
            for (int i = 0; i < sentCount; i++) {
                SentMessage s = sentMessages[i];
                sb.append((i + 1)).append(". ").append(s.toString()).append("\n");
            }
            sb.append("================================\n");
            return sb.toString();
        }

        public static SentMessage[] getAllSentMessages() {
            SentMessage[] result = new SentMessage[sentCount];
            System.arraycopy(sentMessages, 0, result, 0, sentCount);
            return result;
        }

        public static SentMessage[] getAllDisregardedMessages() {
            SentMessage[] result = new SentMessage[disregardedCount];
            System.arraycopy(disregardedMessages, 0, result, 0, disregardedCount);
            return result;
        }

        public static void clearAllSentMessages() {
            for (int i = 0; i < sentCount; i++) sentMessages[i] = null;
            sentCount = 0;
        }

        public static void clearAllDisregardedMessages() {
            for (int i = 0; i < disregardedCount; i++) disregardedMessages[i] = null;
            disregardedCount = 0;
        }
    }
}