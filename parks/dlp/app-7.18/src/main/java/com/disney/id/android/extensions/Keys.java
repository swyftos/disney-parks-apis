package com.disney.id.android.extensions;

import com.disney.id.android.Profile;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
enum Keys {
    ADDRESSES(Profile.ADDRESSES),
    AGE_BANDS("ageBands"),
    COMPLIANCE("compliance"),
    DATA("data"),
    DEFAULT("DEFAULT"),
    EDITABLE("editable"),
    PHONES(Profile.PHONES),
    PROFILE("profile"),
    REQUIRED("required"),
    SITE_CONFIG("siteConfig"),
    TYPE("type");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    Keys(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
