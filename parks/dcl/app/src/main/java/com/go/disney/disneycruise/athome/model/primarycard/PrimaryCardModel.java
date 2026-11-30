package com.go.disney.disneycruise.athome.model.primarycard;

import com.go.disney.disneycruise.athome.R;

/* JADX INFO: loaded from: classes5.dex */
public interface PrimaryCardModel {
    public static final int EMPTY = R.string.empty_string;

    int cardType();

    default int getActionStringText() {
        return 0;
    }

    int[] getActionStrings();

    int getButtonVisibility();

    int getDescription();

    int getTitle();

    int getTitleStatus();

    boolean isAcknowledged();

    default String getDueDate() {
        return "";
    }

    default String getDueBalance() {
        return "";
    }
}
