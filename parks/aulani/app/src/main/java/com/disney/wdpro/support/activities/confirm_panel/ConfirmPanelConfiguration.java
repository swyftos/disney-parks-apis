package com.disney.wdpro.support.activities.confirm_panel;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface ConfirmPanelConfiguration {
    void attachActionListener(ConfirmPanelListener panelActions);

    void changeConfirmPanelTexts(int title, int yesCancelButtonText, int noButtonText);

    void disableConfirmPanel();

    void enableConfirmPanel();

    void preventBackPress(boolean preventBackPress);
}
