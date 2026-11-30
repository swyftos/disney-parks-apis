package com.disney.wdpro.guestphotolib.model;

import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/guestphotolib/model/GuestPhotoTicketTypes;", "", "ticketType", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTicketType", "()Ljava/lang/String;", MyPlanConstants.TICKET, "PASS", "firstUpperTicketType", "getFirstUpperTicketType", "guest-photo-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum GuestPhotoTicketTypes {
    TICKET(MyPlanConstants.TICKET),
    PASS("PASS");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String ticketType;

    GuestPhotoTicketTypes(String str) {
        this.ticketType = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getFirstUpperTicketType() {
        String strSubstring = this.ticketType.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String upperCase = strSubstring.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strSubstring2 = this.ticketType.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String lowerCase = strSubstring2.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return upperCase + lowerCase;
    }

    public final String getTicketType() {
        return this.ticketType;
    }
}
