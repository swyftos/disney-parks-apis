package com.facebook.yoga;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public enum YogaBoxSizing {
    BORDER_BOX(0),
    CONTENT_BOX(1);

    private final int mIntValue;

    YogaBoxSizing(int i) {
        this.mIntValue = i;
    }

    public int intValue() {
        return this.mIntValue;
    }

    public static YogaBoxSizing fromInt(int i) {
        if (i == 0) {
            return BORDER_BOX;
        }
        if (i == 1) {
            return CONTENT_BOX;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i);
    }
}
