package com.disney.wdpro.my_plans_ui.ui.view;

import com.disney.wdpro.analytics.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ReserveDiningCTA_Factory implements tk0.e<ReserveDiningCTA> {
    private final j<k> analyticsHelperProvider;
    private final j<ReserveDiningCTA.ReserveDiningCTANavigationEntry> reserveDiningCTANavigationEntryProvider;

    private ReserveDiningCTA_Factory(j<ReserveDiningCTA.ReserveDiningCTANavigationEntry> jVar, j<k> jVar2) {
        this.reserveDiningCTANavigationEntryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static ReserveDiningCTA_Factory create(j<ReserveDiningCTA.ReserveDiningCTANavigationEntry> jVar, j<k> jVar2) {
        return new ReserveDiningCTA_Factory(jVar, jVar2);
    }

    public static ReserveDiningCTA newInstance(ReserveDiningCTA.ReserveDiningCTANavigationEntry reserveDiningCTANavigationEntry, k kVar) {
        return new ReserveDiningCTA(reserveDiningCTANavigationEntry, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReserveDiningCTA m281get() {
        return newInstance((ReserveDiningCTA.ReserveDiningCTANavigationEntry) this.reserveDiningCTANavigationEntryProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
