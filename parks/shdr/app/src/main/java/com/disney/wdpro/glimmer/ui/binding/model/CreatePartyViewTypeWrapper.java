package com.disney.wdpro.glimmer.ui.binding.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public enum CreatePartyViewTypeWrapper {
    ListTitle(0),
    AvailableTicketTitle(1),
    AvailableTicket(2),
    UnAvailableTicket(3),
    UnAvailableTicketTitle(4),
    LinkedTicket(5);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    CreatePartyViewTypeWrapper(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
