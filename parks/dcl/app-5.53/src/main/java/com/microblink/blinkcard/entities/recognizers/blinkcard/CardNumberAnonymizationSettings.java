package com.microblink.blinkcard.entities.recognizers.blinkcard;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class CardNumberAnonymizationSettings {
    public final BlinkCardAnonymizationMode anonymizationMode;
    public final int prefixDigitsVisible;
    public final int suffixDigitsVisible;

    public CardNumberAnonymizationSettings() {
        this.anonymizationMode = BlinkCardAnonymizationMode.None;
        this.prefixDigitsVisible = 0;
        this.suffixDigitsVisible = 0;
    }

    public CardNumberAnonymizationSettings(BlinkCardAnonymizationMode blinkCardAnonymizationMode, int i, int i2) {
        this.anonymizationMode = blinkCardAnonymizationMode;
        this.prefixDigitsVisible = i;
        this.suffixDigitsVisible = i2;
    }
}
