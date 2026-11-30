package com.go.disney.disneycruise.onboard.data.globaleagle.model;

/* JADX INFO: loaded from: classes5.dex */
public enum GlobalEagleRegistrationState {
    NONE,
    MAC_RETRIEVED,
    MAC_REGISTERED;

    public static GlobalEagleRegistrationState fromInt(int value) {
        if (value == 0) {
            return NONE;
        }
        if (value == 1) {
            return MAC_RETRIEVED;
        }
        if (value == 2) {
            return MAC_REGISTERED;
        }
        throw new IllegalStateException();
    }
}
