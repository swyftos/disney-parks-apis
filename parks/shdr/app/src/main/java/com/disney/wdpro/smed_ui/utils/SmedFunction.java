package com.disney.wdpro.smed_ui.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/smed_ui/utils/SmedFunction;", "", "path", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPath", "()Ljava/lang/String;", "RUN_LUCKY_DRAW", "GET_LUCKY_DRAW_RESULT", "GET_HISTORY", "HISTORY_SUFFIX", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum SmedFunction {
    RUN_LUCKY_DRAW("/guest/draw"),
    GET_LUCKY_DRAW_RESULT("/guest/magic_surprise/result?requestPartyId="),
    GET_HISTORY("/guest/magic_surprise/"),
    HISTORY_SUFFIX("/history");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String path;

    SmedFunction(String str) {
        this.path = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getPath() {
        return this.path;
    }
}
