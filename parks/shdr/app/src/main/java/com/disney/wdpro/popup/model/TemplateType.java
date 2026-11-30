package com.disney.wdpro.popup.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public enum TemplateType {
    FIRST("1"),
    SECOND("2"),
    Fourth("4"),
    Fifth("5");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    TemplateType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
