package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "", UIProperty.action_value, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", MyPlanConstants.DPA, MyPlanConstants.AAP, MyPlanConstants.DSP, MyPlanConstants.SMED, MyPlanConstants.VIP_TOUR, MyPlanConstants.TERRACE, MyPlanConstants.HOTEL, MyPlanConstants.STAYCATION, MyPlanConstants.DREAM_DAY_WITHOUT_EPEP, MyPlanConstants.DREAM_DAY_EPEP, MyPlanConstants.PAID_EPEP, MyPlanConstants.COMP_EPEP, MyPlanConstants.STAND_EPA, MyPlanConstants.MH1_PA, MyPlanConstants.MH1_EPA, MyPlanConstants.MH2_PA, MyPlanConstants.MH2_EPA, MyPlanConstants.MH3_PA, MyPlanConstants.MH3_EPA, MyPlanConstants.TICKET, MyPlanConstants.ANNUAL_PASS, "UNKNOWN", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum EntitlementType {
    DPA(MyPlanConstants.DPA),
    AAP(MyPlanConstants.AAP),
    DSP(MyPlanConstants.DSP),
    SMED(MyPlanConstants.SMED),
    VIP_TOUR(MyPlanConstants.VIP_TOUR),
    TERRACE(MyPlanConstants.TERRACE),
    HOTEL(MyPlanConstants.HOTEL),
    STAYCATION(MyPlanConstants.STAYCATION),
    DREAM_DAY_WITHOUT_EPEP(MyPlanConstants.DREAM_DAY_WITHOUT_EPEP),
    DREAM_DAY_EPEP(MyPlanConstants.DREAM_DAY_EPEP),
    PAID_EPEP(MyPlanConstants.PAID_EPEP),
    COMP_EPEP(MyPlanConstants.COMP_EPEP),
    STAND_EPA(MyPlanConstants.STAND_EPA),
    MH1_PA(MyPlanConstants.MH1_PA),
    MH1_EPA(MyPlanConstants.MH1_EPA),
    MH2_PA(MyPlanConstants.MH2_PA),
    MH2_EPA(MyPlanConstants.MH2_EPA),
    MH3_PA(MyPlanConstants.MH3_PA),
    MH3_EPA(MyPlanConstants.MH3_EPA),
    TICKET(MyPlanConstants.TICKET),
    ANNUAL_PASS(MyPlanConstants.ANNUAL_PASS),
    UNKNOWN("UNKNOWN");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    EntitlementType(String str) {
        this.value = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
