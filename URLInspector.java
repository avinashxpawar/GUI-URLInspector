import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.*;

public class URLInspector extends JFrame implements ActionListener {
    private JTextArea urlInput;
    private JTextArea outputArea;
    private JButton ipBtn, hostBtn, fileBtn, contentBtn, protocolBtn, portBtn, clearBtn;

    public URLInspector() {
        super("URL Inspector");
        setSize(515, 510);
        setLayout(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 500, 475);
        panel.setBackground(Color.DARK_GRAY);
        panel.setLayout(null);
        add(panel);

        urlInput = new JTextArea();
        urlInput.setBounds(0, 0, 500, 50);
        urlInput.setBackground(Color.GRAY);
        urlInput.setForeground(Color.WHITE);
        urlInput.setCaretColor(Color.WHITE);
        urlInput.setFont(new Font("SansSerif", Font.PLAIN, 14));
        panel.add(urlInput);

        ipBtn = new JButton("IP");
        ipBtn.setBounds(0, 50, 82, 45);
        ipBtn.addActionListener(this);
        panel.add(ipBtn);

        hostBtn = new JButton("Host");
        hostBtn.setBounds(83, 50, 82, 45);
        hostBtn.addActionListener(this);
        panel.add(hostBtn);

        fileBtn = new JButton("File");
        fileBtn.setBounds(166, 50, 82, 45);
        fileBtn.addActionListener(this);
        panel.add(fileBtn);

        contentBtn = new JButton("Content");
        contentBtn.setBounds(249, 50, 84, 45);
        contentBtn.addActionListener(this);
        panel.add(contentBtn);

        protocolBtn = new JButton("Protocol");
        protocolBtn.setBounds(334, 50, 84, 45);
        protocolBtn.addActionListener(this);
        panel.add(protocolBtn);

        portBtn = new JButton("Port");
        portBtn.setBounds(419, 50, 81, 45);
        portBtn.addActionListener(this);
        panel.add(portBtn);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBounds(0, 96, 500, 325);
        panel.add(scrollPane);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(0, 422, 500, 50);
        clearBtn.addActionListener(this);
        panel.add(clearBtn);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.equals("Clear")) {
            urlInput.setText("");
            outputArea.setText("");
            return;
        }

        String rawUrl = urlInput.getText().trim();
        if (rawUrl.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a URL first (e.g., https://google.com).");
            return;
        }

        try {
            URL url = new URI(rawUrl).toURL();

            switch (command) {
                case "IP":
                    InetAddress ip = InetAddress.getByName(url.getHost());
                    String ipAddress = ip.getHostAddress();
                    JOptionPane.showMessageDialog(this, "IP Address is: " + ipAddress);
                    outputArea.append("IP Address is: " + ipAddress + "\n");
                    break;

                case "Host":
                    String host = url.getHost();
                    JOptionPane.showMessageDialog(this, "Host is: " + host);
                    outputArea.append("Host is: " + host + "\n");
                    break;

                case "File":
                    String file = url.getFile().isEmpty() ? "(none)" : url.getFile();
                    JOptionPane.showMessageDialog(this, "File is: " + file);
                    outputArea.append("File is: " + file + "\n");
                    break;

                case "Content":
                    URLConnection connection = url.openConnection();
                    String contentType = connection.getContentType();
                    JOptionPane.showMessageDialog(this, "Content Type is: " + contentType);
                    outputArea.append("Content Type is: " + contentType + "\n");
                    break;

                case "Protocol":
                    String protocol = url.getProtocol();
                    JOptionPane.showMessageDialog(this, "Protocol is: " + protocol);
                    outputArea.append("Protocol is: " + protocol + "\n");
                    break;

                case "Port":
                    int port = url.getPort();
                    String portInfo = (port == -1)
                            ? "Default (" + url.getDefaultPort() + ")"
                            : String.valueOf(port);
                    JOptionPane.showMessageDialog(this, "Port is: " + portInfo);
                    outputArea.append("Port is: " + portInfo + "\n");
                    break;
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Invalid URL or Network Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(URLInspector::new);
    }
}
