package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/UniDomain;", "", "code", "", "business", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getBusiness", "TKT_DCS", "PFC_DCS", MyPlanConstants.DPA, MyPlanConstants.DSP, MyPlanConstants.AAP, MyPlanAnalyticsConstants.ACTION_TAP_EPEP, MyPlanConstants.SMED, "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum UniDomain {
    TKT_DCS("TKT", "DCS"),
    PFC_DCS("PFC", "DCS"),
    DPA("PFC", MyPlanConstants.DPA),
    DSP("PFC", MyPlanConstants.DSP),
    AAP("PFC", MyPlanConstants.AAP),
    EPEP("PFC", MyPlanAnalyticsConstants.ACTION_TAP_EPEP),
    SMED(MyPlanConstants.SMED, MyPlanConstants.SMED);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String business;
    private final String code;

    UniDomain(String str, String str2) {
        this.code = str;
        this.business = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getBusiness() {
        return this.business;
    }

    public final String getCode() {
        return this.code;
    }
}
