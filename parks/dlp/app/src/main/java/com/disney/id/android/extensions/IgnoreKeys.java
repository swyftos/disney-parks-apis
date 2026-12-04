package com.disney.id.android.extensions;

import com.google.android.gms.common.Scopes;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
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
