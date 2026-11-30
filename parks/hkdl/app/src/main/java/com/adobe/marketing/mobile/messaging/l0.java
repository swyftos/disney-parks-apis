package com.adobe.marketing.mobile.messaging;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public enum l0 {
    TRACKING_INITIATED(0, "Tracking initiated"),
    NO_DATASET_CONFIGURED(1, "No dataset configured"),
    NO_TRACKING_DATA(2, "Missing tracking data in the intent"),
    INVALID_INTENT(3, "Provided intent for tracking is invalid"),
    INVALID_MESSAGE_ID(4, "Provided MessageId for tracking is empty/null"),
    UNKNOWN_ERROR(5, "Unknown error");

    final String description;
    final int value;

    l0(int i, String str) {
        this.value = i;
        this.description = str;
    }

    public static l0 fromInt(int i) {
        for (l0 l0Var : values()) {
            if (l0Var.value == i) {
                return l0Var;
            }
        }
        return UNKNOWN_ERROR;
    }

    public String getDescription() {
        return this.description;
    }

    public int getValue() {
        return this.value;
    }
}
