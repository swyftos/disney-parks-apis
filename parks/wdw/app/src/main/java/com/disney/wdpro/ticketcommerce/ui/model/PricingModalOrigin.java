package com.disney.wdpro.ticketcommerce.ui.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/model/PricingModalOrigin;", "", "<init>", "(Ljava/lang/String;I)V", "HUB", "CHANGE_DATE", "CHANGE_NUMBER_OF_DAYS", "CHANGE_TICKET_TYPE", "CHANGE_PARK", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum PricingModalOrigin {
    HUB,
    CHANGE_DATE,
    CHANGE_NUMBER_OF_DAYS,
    CHANGE_TICKET_TYPE,
    CHANGE_PARK;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<PricingModalOrigin> getEntries() {
        return $ENTRIES;
    }
}
