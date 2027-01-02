/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package view;

import controller.DepotController;

import javax.swing.*;
import java.awt.*;

/**
 * The main application window. Implements DepotController.DepotListener
 * (the Observer role) so that it is notified, and refreshes its child
 * panels, every time the model changes.
 */
public class DepotManagerFrame extends JFrame implements DepotController.DepotListener {

    private static final long serialVersionUID = 1L;

    private DepotController controller;
    private final ParcelListPanel parcelListPanel = new ParcelListPanel();
    private final CustomerQueuePanel customerQueuePanel = new CustomerQueuePanel();
    private final ProcessingPanel processingPanel = new ProcessingPanel();
    private ControlPanel controlPanel;

    /**
     * Creates the main window: registers itself with the controller as a
     * DepotListener, lays out the parcel list, customer queue, processing and
     * control panels, and displays the initial state of the model.
     *
     * @param controller the application's controller
     */
    public DepotManagerFrame(DepotController controller) {
        super("Depot Manager");
        this.controller = controller;
        this.controlPanel = new ControlPanel(controller, processingPanel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel lists = new JPanel(new GridLayout(1, 2, 8, 8));
        lists.add(parcelListPanel);
        lists.add(customerQueuePanel);

        JPanel bottom = new JPanel(new BorderLayout(8, 8));
        bottom.add(processingPanel, BorderLayout.CENTER);
        bottom.add(controlPanel, BorderLayout.SOUTH);

        add(lists, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // Observer pattern: ask to be told whenever the model changes
        controller.addListener(this);

        // show the initial state of the model
        onDepotUpdated();

        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Called by the controller whenever the model changes: refreshes the
     * parcel list and customer queue panels from the controller's model.
     */
    @Override
    public void onDepotUpdated() {
        parcelListPanel.refresh(controller.getParcelMap());
        customerQueuePanel.refresh(controller.getCustomerQueue());
    }
}
