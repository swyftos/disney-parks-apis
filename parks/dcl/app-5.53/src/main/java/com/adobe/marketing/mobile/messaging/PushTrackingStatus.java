package com.adobe.marketing.mobile.messaging;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public enum PushTrackingStatus {
    TRACKING_INITIATED(0, "Tracking initiated"),
    NO_DATASET_CONFIGURED(1, "No dataset configured"),
    NO_TRACKING_DATA(2, "Missing tracking data in the intent"),
    INVALID_INTENT(3, "Provided intent for tracking is invalid"),
    INVALID_MESSAGE_ID(4, "Provided MessageId for tracking is empty/null"),
    UNKNOWN_ERROR(5, "Unknown error");

    final String description;
    final int value;

    PushTrackingStatus(int i, String str) {
        this.value = i;
        this.description = str;
    }

    public String getDescription() {
        return this.description;
    }

    public int getValue() {
        return this.value;
    }

    public static PushTrackingStatus fromInt(int i) {
        for (PushTrackingStatus pushTrackingStatus : values()) {
            if (pushTrackingStatus.value == i) {
                return pushTrackingStatus;
            }
        }
        return UNKNOWN_ERROR;
    }
}
