package com.go.disney.disneycruise.athome.dashboard.jounrneytool.listeners;

/* JADX INFO: loaded from: classes5.dex */
public interface SecondaryCardListener {
    void onCardAcknowledged(int cardType, String actionText);

    void onCardActionYes(int cardType, String actionText, String actionSecondaryText);
}
