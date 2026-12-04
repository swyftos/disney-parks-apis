package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public interface I0 {
    /* JADX INFO: renamed from: Lj */
    W<ParkScheduleV2> getSchedules();

    /* JADX INFO: renamed from: Tf */
    boolean getOutsideParkOpenFlg();

    void Za(W<ParkScheduleV2> w);

    /* JADX INFO: renamed from: le */
    W<TicketSaleCondition> getTicketSales();

    void rc(boolean z);

    void wh(W<TicketSaleCondition> w);
}
