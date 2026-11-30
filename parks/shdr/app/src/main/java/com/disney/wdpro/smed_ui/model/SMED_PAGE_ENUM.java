package com.disney.wdpro.smed_ui.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/smed_ui/model/SMED_PAGE_ENUM;", "", "page", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPage", "()Ljava/lang/String;", "RUN_LUCKY_DRAW", "PRIZE_REVORD", "SMED_TC", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum SMED_PAGE_ENUM {
    RUN_LUCKY_DRAW("to_run_lucky_draw"),
    PRIZE_REVORD("to_prize_record"),
    SMED_TC("to_tc");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String page;

    SMED_PAGE_ENUM(String str) {
        this.page = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getPage() {
        return this.page;
    }
}
