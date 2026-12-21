package com.disney.id.android;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
enum EditableFieldKeys {
    ID("id"),
    VALUE("value"),
    REQUIRED("required");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String key;

    EditableFieldKeys(String str) {
        this.key = str;
    }

    public final String getKey() {
        return this.key;
    }
}
