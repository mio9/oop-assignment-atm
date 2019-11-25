import javax.swing.*;
import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;

public class Screen {
    private JButton switchToLoginButton;
    private JButton switchToMainButton;
    private JPanel switchablePanel;
    private JPanel loginPanel;
    private JPanel mainMenuPanel;
    private JPanel mainPanel;
    private JPanel devSwitcherPanel;
    private JTextField loginAcField;
    private JPasswordField loginPwField;
    private JButton loginButton;
    private JButton balanceInquiryButton;
    private JButton withdrawButton;
    private JButton transferButton;
    private JButton depositButton;
    private JButton exitButton;
    private JButton switchToInquiryButton;
    private JButton switchToDepositButton;
    private JButton switchToWithdrawButton;
    private JButton switchToTransferButton;
    private JPanel inquiryPanel;
    private JPanel transferPanel;
    private JPanel withdrawlPanel;
    private JPanel depositPanel;
    private JLabel currentAccount;
    private JButton withdrawButton1;
    private JButton returnToMenuButton;
    private JLabel totalBalanceLabel;
    private JLabel availableBalanceLabel;
    private JLabel accountNumberLabel;
    private JPanel loadingPanel;
    private JLabel loadingLabel;
    private JTextField withdrawAmountField;
    private JButton withdrawButton2;
    private JPanel withdrawCompletePanel;
    private ATM atm;

    public Screen(ATM atm) {
        //setup loading page
        setupLoading();


        //development button array
        switchToMainButton.addActionListener(e -> switchTo(mainMenuPanel));
        switchToLoginButton.addActionListener(e -> switchTo(loginPanel));
        switchToInquiryButton.addActionListener(e -> switchTo(inquiryPanel));
        switchToDepositButton.addActionListener(e -> switchTo(loadingPanel));
        switchToTransferButton.addActionListener(e -> switchTo(transferPanel));
        switchToWithdrawButton.addActionListener(e -> switchTo(withdrawlPanel));

        //login form
        loginButton.addActionListener(e -> {
            //login
            if (!loginAcField.getText().isEmpty() && loginPwField.getPassword().length != 0 && atm.getBankDatabase().authenticateUser(Integer.parseInt(loginAcField.getText()), Integer.parseInt(String.valueOf(loginPwField.getPassword())))) {
                setDevCurrentAccountText(loginAcField.getText());
                atm.setCurrentAccountNumber(Integer.parseInt(loginAcField.getText()));
                load(mainMenuPanel);

            } else {
                JOptionPane.showMessageDialog(atm.getFrame(), "Invalid account / password, please try again!", "Unable to sign on", JOptionPane.WARNING_MESSAGE);
            }

        });
        //main menu
        exitButton.addActionListener(e -> {
            atm.setCurrentAccountNumber(0);
            //todo
            //eject card
            //thank you for using

            load(loginPanel);
        });
        depositButton.addActionListener(e -> JOptionPane.showMessageDialog(atm.getFrame(), "Deposit function is not yet ready. Please try again later or contact our staff", "Function Not Ready", JOptionPane.INFORMATION_MESSAGE));
        transferButton.addActionListener(e -> switchTo(transferPanel));
        withdrawButton.addActionListener(e -> switchTo(withdrawlPanel));
        balanceInquiryButton.addActionListener(e -> {
            load(inquiryPanel);
            totalBalanceLabel.setText(String.valueOf(atm.getBankDatabase().getTotalBalance(atm.getCurrentAccountNumber())));
            availableBalanceLabel.setText(String.valueOf(atm.getBankDatabase().getAvailableBalance(atm.getCurrentAccountNumber())));
            accountNumberLabel.setText(String.valueOf(atm.getCurrentAccountNumber()));
        });

        //inquiry page
        returnToMenuButton.addActionListener(e -> switchTo(mainMenuPanel));

        withdrawButton1.addActionListener(e -> switchTo(withdrawlPanel));

        // withdraw page
        withdrawButton2.addActionListener(e -> {
            int withdrawAmount = Integer.parseInt(withdrawAmountField.getText());
            Withdrawal withdrawalTransaction = new Withdrawal(atm, withdrawAmount);

            Transaction.Status status = withdrawalTransaction.execute();

            switch (status) {
                case SUCCESS:

                    break;
                case WITHDRAW_AMOUNT_NOT_SUPPORTED:
                    JOptionPane.showMessageDialog(atm.getFrame(), "This ATM provides only HK$100 and HKD500 cash. Please correct your amount and proceed.", "Unable to withdraw", JOptionPane.WARNING_MESSAGE);
                    withdrawAmountField.setText("");
                    break;
                case WITHDRAW_AMOUNT_MORE_THAN_BALANCE:

                    break;
                case WITHDRAW_DISPENSER_NOT_ENOUGH_CASH:
            }


            // confirm
            // $400 withdrawal accepted, please take your card
            // enter
            // Please take your fucking cash
            //
        });
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public void switchTo(JPanel targetPanel) {
        switchablePanel.removeAll();
        switchablePanel.add(targetPanel);
        switchablePanel.repaint();
        switchablePanel.revalidate();
    }

    /**
     * switchTo, but with simulated loading delay
     *
     * @param targetPanel
     */
    public void load(JPanel targetPanel) {
        switchTo(loadingPanel);
        new Timer().schedule(new TimerTask() {
            @Override
            public void run() {
                switchTo(targetPanel);
            }
        }, (long) (1000 + (Math.random() * 5000) % 3000));
    }

    public void setDevCurrentAccountText(String accountNum) {
        this.currentAccount.setText(accountNum);
    }

    private void setupLoading() {
        String[] loadingTxt = {"Please wait.", "Please wait..", "Please wait..."};

        TimerTask update = new TimerTask() {
            int count = 0;

            @Override
            public void run() {
                loadingLabel.setText(loadingTxt[count % 3]);
                count++;
            }
        };
        Timer t = new Timer("Timer");
        t.scheduleAtFixedRate(update, 1000L, 1000L);
    }

    private void thankyouAndExit() {

    }

    {
// GUI initializer generated by IntelliJ IDEA GUI Designer
// >>> IMPORTANT!! <<<
// DO NOT EDIT OR ADD ANY CODE HERE!
        $$$setupUI$$$();
    }

    /**
     * Method generated by IntelliJ IDEA GUI Designer
     * >>> IMPORTANT!! <<<
     * DO NOT edit this method OR call it in your code!
     *
     * @noinspection ALL
     */
    private void $$$setupUI$$$() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(2, 1, new Insets(20, 20, 20, 20), 10, 10));
        mainPanel.setPreferredSize(new Dimension(500, 400));
        switchablePanel = new JPanel();
        switchablePanel.setLayout(new CardLayout(0, 0));
        mainPanel.add(switchablePanel, new com.intellij.uiDesigner.core.GridConstraints(1, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_BOTH, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        loginPanel = new JPanel();
        loginPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(4, 2, new Insets(0, 0, 0, 0), -1, -1));
        loginPanel.setInheritsPopupMenu(false);
        loginPanel.setPreferredSize(new Dimension(192, 50));
        switchablePanel.add(loginPanel, "Card1");
        loginAcField = new JTextField();
        loginPanel.add(loginAcField, new com.intellij.uiDesigner.core.GridConstraints(1, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, new Dimension(150, 30), null, 0, false));
        loginPwField = new JPasswordField();
        loginPanel.add(loginPwField, new com.intellij.uiDesigner.core.GridConstraints(2, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, new Dimension(150, 30), new Dimension(-1, 30), 0, false));
        final JLabel label1 = new JLabel();
        label1.setText("Account Number");
        loginPanel.add(label1, new com.intellij.uiDesigner.core.GridConstraints(1, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label2 = new JLabel();
        label2.setText("PIN");
        loginPanel.add(label2, new com.intellij.uiDesigner.core.GridConstraints(2, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        loginButton = new JButton();
        loginButton.setText("Login");
        loginPanel.add(loginButton, new com.intellij.uiDesigner.core.GridConstraints(3, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_EAST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label3 = new JLabel();
        Font label3Font = this.$$$getFont$$$(null, -1, 18, label3.getFont());
        if (label3Font != null) label3.setFont(label3Font);
        label3.setText("Welcome to Holland Bank. Please insert card or Login");
        loginPanel.add(label3, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 2, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        mainMenuPanel = new JPanel();
        mainMenuPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(3, 2, new Insets(0, 0, 0, 0), -1, -1));
        switchablePanel.add(mainMenuPanel, "Card2");
        balanceInquiryButton = new JButton();
        balanceInquiryButton.setOpaque(true);
        balanceInquiryButton.setText("Balance Inquiry");
        balanceInquiryButton.setVerticalAlignment(0);
        mainMenuPanel.add(balanceInquiryButton, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_BOTH, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        withdrawButton = new JButton();
        withdrawButton.setText("Withdraw");
        mainMenuPanel.add(withdrawButton, new com.intellij.uiDesigner.core.GridConstraints(1, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_BOTH, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        transferButton = new JButton();
        transferButton.setText("Transfer");
        mainMenuPanel.add(transferButton, new com.intellij.uiDesigner.core.GridConstraints(0, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_BOTH, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        exitButton = new JButton();
        exitButton.setText("Exit");
        mainMenuPanel.add(exitButton, new com.intellij.uiDesigner.core.GridConstraints(2, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_BOTH, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        depositButton = new JButton();
        depositButton.setText("Deposit");
        mainMenuPanel.add(depositButton, new com.intellij.uiDesigner.core.GridConstraints(1, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_BOTH, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        inquiryPanel = new JPanel();
        inquiryPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(4, 2, new Insets(0, 0, 0, 0), -1, -1));
        switchablePanel.add(inquiryPanel, "Card3");
        totalBalanceLabel = new JLabel();
        totalBalanceLabel.setText("------");
        inquiryPanel.add(totalBalanceLabel, new com.intellij.uiDesigner.core.GridConstraints(1, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label4 = new JLabel();
        label4.setText("Available Balance");
        inquiryPanel.add(label4, new com.intellij.uiDesigner.core.GridConstraints(2, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_EAST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        availableBalanceLabel = new JLabel();
        availableBalanceLabel.setText("------");
        inquiryPanel.add(availableBalanceLabel, new com.intellij.uiDesigner.core.GridConstraints(2, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        withdrawButton1 = new JButton();
        withdrawButton1.setText("Withdraw...");
        inquiryPanel.add(withdrawButton1, new com.intellij.uiDesigner.core.GridConstraints(3, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        returnToMenuButton = new JButton();
        returnToMenuButton.setText("Return to Menu");
        inquiryPanel.add(returnToMenuButton, new com.intellij.uiDesigner.core.GridConstraints(3, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label5 = new JLabel();
        label5.setText("Total Balance:");
        inquiryPanel.add(label5, new com.intellij.uiDesigner.core.GridConstraints(1, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_EAST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label6 = new JLabel();
        label6.setText("Account Number:");
        inquiryPanel.add(label6, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_EAST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        accountNumberLabel = new JLabel();
        accountNumberLabel.setText("------");
        inquiryPanel.add(accountNumberLabel, new com.intellij.uiDesigner.core.GridConstraints(0, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        transferPanel = new JPanel();
        transferPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1));
        switchablePanel.add(transferPanel, "Card4");
        withdrawlPanel = new JPanel();
        withdrawlPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(3, 3, new Insets(0, 0, 0, 0), -1, -1));
        switchablePanel.add(withdrawlPanel, "Card5");
        final JLabel label7 = new JLabel();
        Font label7Font = this.$$$getFont$$$(null, -1, 14, label7.getFont());
        if (label7Font != null) label7.setFont(label7Font);
        label7.setText("Please enter the amount to withdraw ");
        withdrawlPanel.add(label7, new com.intellij.uiDesigner.core.GridConstraints(0, 1, 1, 2, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        withdrawAmountField = new JTextField();
        Font withdrawAmountFieldFont = this.$$$getFont$$$("Consolas", Font.BOLD, 16, withdrawAmountField.getFont());
        if (withdrawAmountFieldFont != null) withdrawAmountField.setFont(withdrawAmountFieldFont);
        withdrawlPanel.add(withdrawAmountField, new com.intellij.uiDesigner.core.GridConstraints(1, 1, 1, 2, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, new Dimension(-1, 30), new Dimension(150, -1), null, 0, false));
        withdrawButton2 = new JButton();
        withdrawButton2.setText("Withdraw");
        withdrawlPanel.add(withdrawButton2, new com.intellij.uiDesigner.core.GridConstraints(2, 2, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final com.intellij.uiDesigner.core.Spacer spacer1 = new com.intellij.uiDesigner.core.Spacer();
        withdrawlPanel.add(spacer1, new com.intellij.uiDesigner.core.GridConstraints(2, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_WANT_GROW, 1, null, null, null, 0, false));
        final JLabel label8 = new JLabel();
        label8.setText("HK$");
        withdrawlPanel.add(label8, new com.intellij.uiDesigner.core.GridConstraints(1, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        depositPanel = new JPanel();
        depositPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1));
        switchablePanel.add(depositPanel, "Card6");
        loadingPanel = new JPanel();
        loadingPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1));
        switchablePanel.add(loadingPanel, "Card7");
        loadingLabel = new JLabel();
        Font loadingLabelFont = this.$$$getFont$$$(null, -1, 18, loadingLabel.getFont());
        if (loadingLabelFont != null) loadingLabel.setFont(loadingLabelFont);
        loadingLabel.setText("Please wait");
        loadingPanel.add(loadingLabel, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        withdrawCompletePanel = new JPanel();
        withdrawCompletePanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(1, 1, new Insets(0, 0, 0, 0), -1, -1));
        switchablePanel.add(withdrawCompletePanel, "Card8");
        final JLabel label9 = new JLabel();
        label9.setText("");
        withdrawCompletePanel.add(label9, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        devSwitcherPanel = new JPanel();
        devSwitcherPanel.setLayout(new com.intellij.uiDesigner.core.GridLayoutManager(3, 3, new Insets(0, 0, 0, 0), -1, -1));
        mainPanel.add(devSwitcherPanel, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_BOTH, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, 1, null, new Dimension(-1, 100), new Dimension(-1, 100), 0, false));
        switchToLoginButton = new JButton();
        switchToLoginButton.setText("Login");
        devSwitcherPanel.add(switchToLoginButton, new com.intellij.uiDesigner.core.GridConstraints(0, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        switchToMainButton = new JButton();
        switchToMainButton.setText("Main Menu");
        devSwitcherPanel.add(switchToMainButton, new com.intellij.uiDesigner.core.GridConstraints(1, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        switchToWithdrawButton = new JButton();
        switchToWithdrawButton.setText("switch to withdraw");
        devSwitcherPanel.add(switchToWithdrawButton, new com.intellij.uiDesigner.core.GridConstraints(1, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        switchToInquiryButton = new JButton();
        switchToInquiryButton.setText("switch to Inquiry");
        devSwitcherPanel.add(switchToInquiryButton, new com.intellij.uiDesigner.core.GridConstraints(0, 1, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        switchToDepositButton = new JButton();
        switchToDepositButton.setText("switch to deposit");
        devSwitcherPanel.add(switchToDepositButton, new com.intellij.uiDesigner.core.GridConstraints(1, 2, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        switchToTransferButton = new JButton();
        switchToTransferButton.setText("switch to transfer");
        devSwitcherPanel.add(switchToTransferButton, new com.intellij.uiDesigner.core.GridConstraints(0, 2, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_CENTER, com.intellij.uiDesigner.core.GridConstraints.FILL_HORIZONTAL, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_SHRINK | com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_CAN_GROW, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        currentAccount = new JLabel();
        currentAccount.setText("CurrentAccount");
        devSwitcherPanel.add(currentAccount, new com.intellij.uiDesigner.core.GridConstraints(2, 0, 1, 1, com.intellij.uiDesigner.core.GridConstraints.ANCHOR_WEST, com.intellij.uiDesigner.core.GridConstraints.FILL_NONE, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, com.intellij.uiDesigner.core.GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        label1.setLabelFor(loginAcField);
        label2.setLabelFor(loginPwField);
    }

    /**
     * @noinspection ALL
     */
    private Font $$$getFont$$$(String fontName, int style, int size, Font currentFont) {
        if (currentFont == null) return null;
        String resultName;
        if (fontName == null) {
            resultName = currentFont.getName();
        } else {
            Font testFont = new Font(fontName, Font.PLAIN, 10);
            if (testFont.canDisplay('a') && testFont.canDisplay('1')) {
                resultName = fontName;
            } else {
                resultName = currentFont.getName();
            }
        }
        return new Font(resultName, style >= 0 ? style : currentFont.getStyle(), size >= 0 ? size : currentFont.getSize());
    }

    /**
     * @noinspection ALL
     */
    public JComponent $$$getRootComponent$$$() {
        return mainPanel;
    }

}
