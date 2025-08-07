package notepad;
import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class MyNotepad extends JFrame implements ActionListener, KeyListener {
	private static final long serialVersionUID = 1L;

    JLabel detailsOfFile;
    JPanel bottomPanel;
    JMenuBar menuBar;
    JMenu file, edit, format;
    JMenuItem newdoc, open, save, print, exit;
    JMenuItem copy, paste, cut, selectall;
    JMenuItem fontfamily, fontstyle, fontsize;

    JList<String> familylist, stylelist, sizelist;
    String[] fontFamilyvalue = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
    String[] stylevalues = {"Plain", "Bold", "Italic", "Bold Italic"};
    String[] sizevalue = {"10", "12", "14", "16", "18", "20", "24", "28", "32", "36"};

    JTextArea area;
    JScrollPane scpane;

    String text = "";
    String fontFamily = "SAN_SERIF", fontSize = "20";
    int fstyle = Font.PLAIN, fsize = 20;
    Font newFont = new Font(fontFamily, fstyle, fsize);

    public MyNotepad() {
        super("Notepad");
        initUI();
    }

    public void initUI() {
        
        detailsOfFile = new JLabel("Length: 0  Lines: 1");
        bottomPanel = new JPanel();
        menuBar = new JMenuBar();

        // File Menu
        file = new JMenu("File");
        newdoc = new JMenuItem("New");
        newdoc.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));

        open = new JMenuItem("Open");
        open.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));

        save = new JMenuItem("Save");
        save.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));

        print = new JMenuItem("Print");
        print.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.CTRL_DOWN_MASK));

        exit = new JMenuItem("Exit");
        exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0));

        // Edit Menu
        edit = new JMenu("Edit");
        copy = new JMenuItem("Copy");
        copy.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.CTRL_DOWN_MASK));

        paste = new JMenuItem("Paste");
        paste.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V, InputEvent.CTRL_DOWN_MASK));

        cut = new JMenuItem("Cut");
        cut.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, InputEvent.CTRL_DOWN_MASK));

        selectall = new JMenuItem("Select All");
        selectall.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, InputEvent.CTRL_DOWN_MASK));

        // Format Menu
        format = new JMenu("Format");
        fontfamily = new JMenuItem("Font Family");
        fontstyle = new JMenuItem("Font Style");
        fontsize = new JMenuItem("Font Size");

        familylist = new JList<>(fontFamilyvalue);
        stylelist = new JList<>(stylevalues);
        sizelist = new JList<>(sizevalue);

        familylist.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        sizelist.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        stylelist.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        area = new JTextArea();
        area.setFont(new Font("SAN_SERIF", Font.PLAIN, 20));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.addKeyListener(this);

        scpane = new JScrollPane(area);
        scpane.setBorder(BorderFactory.createEmptyBorder());

        // Menu Setup
        setJMenuBar(menuBar);
        menuBar.add(file);
        menuBar.add(edit);
        menuBar.add(format);

        file.add(newdoc);
        file.add(open);
        file.add(save);
        file.add(print);
        file.add(exit);

        edit.add(copy);
        edit.add(paste);
        edit.add(cut);
        edit.add(selectall);

        format.add(fontfamily);
        format.add(fontstyle);
        format.add(fontsize);

        bottomPanel.add(detailsOfFile);

        setSize(980, 480);
        setLayout(new BorderLayout());
        add(scpane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        addActionEvents();
    }

    public void addActionEvents() {
        newdoc.addActionListener(this);
        save.addActionListener(this);
        print.addActionListener(this);
        exit.addActionListener(this);
        copy.addActionListener(this);
        paste.addActionListener(this);
        cut.addActionListener(this);
        selectall.addActionListener(this);
        open.addActionListener(this);
        fontfamily.addActionListener(this);
        fontsize.addActionListener(this);
        fontstyle.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();

        switch (command) {
            case "New":
                area.setText("");
                break;

            case "Open":
                JFileChooser chooser = new JFileChooser("C:/");
                chooser.setAcceptAllFileFilterUsed(false);
                FileNameExtensionFilter restrict = new FileNameExtensionFilter("Only .txt files", "txt");
                chooser.addChoosableFileFilter(restrict);

                int result = chooser.showOpenDialog(this);
                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = chooser.getSelectedFile();
                    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                        area.read(br, null);
                        area.requestFocus();
                    } catch (Exception e) {
                        System.out.println(e);
                    }
                }
                break;

            case "Save":
                JFileChooser saveAs = new JFileChooser();
                saveAs.setApproveButtonText("Save");
                int actionDialog = saveAs.showSaveDialog(this);
                if (actionDialog != JFileChooser.APPROVE_OPTION) return;

                File fileName = new File(saveAs.getSelectedFile() + ".txt");
                try (BufferedWriter outFile = new BufferedWriter(new FileWriter(fileName))) {
                    area.write(outFile);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;

            case "Print":
                try {
                    area.print();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case "Exit":
                dispose();
                break;

            case "Copy":
                text = area.getSelectedText();
                break;

            case "Paste":
                area.insert(text, area.getCaretPosition());
                break;

            case "Cut":
                text = area.getSelectedText();
                area.replaceRange("", area.getSelectionStart(), area.getSelectionEnd());
                break;

            case "Select All":
                area.selectAll();
                break;

            case "Font Family":
                JOptionPane.showConfirmDialog(null, familylist, "Choose Font Family", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                if (familylist.getSelectedValue() != null)
                    fontFamily = familylist.getSelectedValue();
                newFont = new Font(fontFamily, fstyle, fsize);
                area.setFont(newFont);
                break;

            case "Font Style":
                JOptionPane.showConfirmDialog(null, stylelist, "Choose Font Style", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                int selectedStyle = stylelist.getSelectedIndex();
                if (selectedStyle >= 0)
                    fstyle = selectedStyle;
                newFont = new Font(fontFamily, fstyle, fsize);
                area.setFont(newFont);
                break;

            case "Font Size":
                JOptionPane.showConfirmDialog(null, sizelist, "Choose Font Size", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                if (sizelist.getSelectedValue() != null) {
                    fontSize = sizelist.getSelectedValue();
                    fsize = Integer.parseInt(fontSize);
                    newFont = new Font(fontFamily, fstyle, fsize);
                    area.setFont(newFont);
                }
                break;
        }
    }

    public void keyTyped(KeyEvent ke) {
        int cl = area.getText().length();
        int linecount = area.getLineCount();
        detailsOfFile.setText("Length: " + cl + "  Lines: " + linecount);
    }

    public void keyPressed(KeyEvent ke) {}

    public void keyReleased(KeyEvent ke) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MyNotepad());
    }
}
