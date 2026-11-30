package com.disney.hkdlreservation.constants;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/hkdlreservation/constants/HKDLConfigInfoSdkConstants;", "", "field", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getField", "()Ljava/lang/String;", "Reservation", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum HKDLConfigInfoSdkConstants {
    Reservation("reservation");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String field;

    HKDLConfigInfoSdkConstants(String str) {
        this.field = str;
    }

    public static EnumEntries<HKDLConfigInfoSdkConstants> getEntries() {
        return $ENTRIES;
    }

    public final String getField() {
        return this.field;
    }
}
