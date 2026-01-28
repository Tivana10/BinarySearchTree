package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

    public class Main extends JFrame {

        private BinarySearchTree bst = new BinarySearchTree();

        private JTextField valueField;
        private JTextArea outputArea;

        public Main() {
            setTitle("Binary Search Tree");
            setSize(500, 400);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null); // Center window
            setLayout(new BorderLayout());

            // Top panel for input
            JPanel topPanel = new JPanel();
            topPanel.setLayout(new FlowLayout());

            topPanel.add(new JLabel("Value:"));
            valueField = new JTextField(10);
            topPanel.add(valueField);

            JButton insertBtn = new JButton("Insert");
            JButton deleteBtn = new JButton("Delete");
            JButton searchBtn = new JButton("Search");

            topPanel.add(insertBtn);
            topPanel.add(deleteBtn);
            topPanel.add(searchBtn);

            add(topPanel, BorderLayout.NORTH);

            // Center panel for output
            outputArea = new JTextArea();
            outputArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(outputArea);
            add(scrollPane, BorderLayout.CENTER);

            // Bottom panel for traversals
            JPanel bottomPanel = new JPanel();
            bottomPanel.setLayout(new FlowLayout());

            JButton inOrderBtn = new JButton("In-order");
            JButton preOrderBtn = new JButton("Pre-order");
            JButton postOrderBtn = new JButton("Post-order");

            bottomPanel.add(inOrderBtn);
            bottomPanel.add(preOrderBtn);
            bottomPanel.add(postOrderBtn);

            add(bottomPanel, BorderLayout.SOUTH);

            // Button actions
            insertBtn.addActionListener(e -> {
                try {
                    int value = Integer.parseInt(valueField.getText());
                    bst.insert(value);
                    outputArea.setText("Inserted: " + value);
                    valueField.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid integer!");
                }
            });

            deleteBtn.addActionListener(e -> {
                try {
                    int value = Integer.parseInt(valueField.getText());
                    bst.delete(value);
                    outputArea.setText("Deleted: " + value);
                    valueField.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid integer!");
                }
            });

            searchBtn.addActionListener(e -> {
                try {
                    int value = Integer.parseInt(valueField.getText());
                    boolean found = bst.search(value);
                    outputArea.setText(found ? "Found: " + value : "Not Found: " + value);
                    valueField.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid integer!");
                }
            });

            inOrderBtn.addActionListener(e -> outputArea.setText("In-order: " + bst.inOrder()));
            preOrderBtn.addActionListener(e -> outputArea.setText("Pre-order: " + bst.preOrder()));
            postOrderBtn.addActionListener(e -> outputArea.setText("Post-order: " + bst.postOrder()));
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> {
                new Main().setVisible(true);
            });
        }
    }
