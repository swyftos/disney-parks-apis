package com.facebook.yoga;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public enum YogaGutter {
    COLUMN(0),
    ROW(1),
    ALL(2);

    private final int mIntValue;

    YogaGutter(int i) {
        this.mIntValue = i;
    }

    public int intValue() {
        return this.mIntValue;
    }

    public static YogaGutter fromInt(int i) {
        if (i == 0) {
            return COLUMN;
        }
        if (i == 1) {
            return ROW;
        }
        if (i == 2) {
            return ALL;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i);
    }
}
