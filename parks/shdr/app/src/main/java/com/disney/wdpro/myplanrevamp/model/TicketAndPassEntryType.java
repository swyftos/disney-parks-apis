package com.disney.wdpro.myplanrevamp.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/TicketAndPassEntryType;", "", "<init>", "(Ljava/lang/String;I)V", "PASS_UPGRADE_ENTRY", "PASS_ACTIVE_ENTRY", "PASS_RENEW_ENTRY", "CONFIRMID_OR_VID_ENTRY", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum TicketAndPassEntryType {
    PASS_UPGRADE_ENTRY,
    PASS_ACTIVE_ENTRY,
    PASS_RENEW_ENTRY,
    CONFIRMID_OR_VID_ENTRY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
