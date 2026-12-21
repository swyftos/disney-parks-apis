package io.realm;

import jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2;
import jp.tokyodisneyresort.portalapp.domain.data.TicketSaleCondition;

/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_ParkConditionResponseV3RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface I0 {
    void Dc(boolean z10);

    void Sh(W<TicketSaleCondition> w10);

    void jb(W<ParkScheduleV2> w10);

    /* JADX INFO: renamed from: kg */
    boolean getOutsideParkOpenFlg();

    /* JADX INFO: renamed from: lk */
    W<ParkScheduleV2> getSchedules();

    /* JADX INFO: renamed from: ze */
    W<TicketSaleCondition> getTicketSales();
}
