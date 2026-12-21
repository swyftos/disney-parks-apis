package com.go.disney.disneycruise.athome.model.primarycard;

import com.go.disney.disneycruise.athome.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
