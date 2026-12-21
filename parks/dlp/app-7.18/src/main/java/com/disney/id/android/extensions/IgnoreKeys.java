package com.disney.id.android.extensions;

import com.google.android.gms.common.Scopes;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
enum IgnoreKeys {
    EMAIL(Scopes.EMAIL),
    PASSWORD("password"),
    REGION("region"),
    USERNAME("username");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    IgnoreKeys(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
