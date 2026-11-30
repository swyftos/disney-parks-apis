package org.antlr.v4.runtime.misc;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class JFileChooserConfirmOverwrite extends JFileChooser {
    public JFileChooserConfirmOverwrite() {
        setMultiSelectionEnabled(false);
    }

    public void approveSelection() {
        if (!getSelectedFile().exists() || JOptionPane.showConfirmDialog(this, "Overwrite existing file?", "Overwrite?", 0) == 0) {
            super.approveSelection();
        }
    }
}
