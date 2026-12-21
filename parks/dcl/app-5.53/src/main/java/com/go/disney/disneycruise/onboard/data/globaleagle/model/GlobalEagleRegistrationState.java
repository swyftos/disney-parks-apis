package com.go.disney.disneycruise.onboard.data.globaleagle.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
