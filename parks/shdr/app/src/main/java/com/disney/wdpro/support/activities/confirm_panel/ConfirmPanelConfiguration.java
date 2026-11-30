package com.disney.wdpro.support.activities.confirm_panel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public interface ConfirmPanelConfiguration {
    void attachActionListener(ConfirmPanelListener confirmPanelListener);

    void changeConfirmPanelTexts(int i, int i2, int i3);

    void disableConfirmPanel();

    void enableConfirmPanel();

    void preventBackPress(boolean z);
}
