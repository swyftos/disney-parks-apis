package com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility;

import com.disney.wdpro.ma.das.ui.booking.party_selection.manager.DasBookingPartyManager;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyAccessibilityFocusHelper_Factory implements e<DasBookingPartyAccessibilityFocusHelper> {
    private final j<DasBookingPartyManager> partyManagerProvider;

    private DasBookingPartyAccessibilityFocusHelper_Factory(j<DasBookingPartyManager> jVar) {
        this.partyManagerProvider = jVar;
    }

    public static DasBookingPartyAccessibilityFocusHelper_Factory create(j<DasBookingPartyManager> jVar) {
        return new DasBookingPartyAccessibilityFocusHelper_Factory(jVar);
    }

    public static DasBookingPartyAccessibilityFocusHelper newInstance(DasBookingPartyManager dasBookingPartyManager) {
        return new DasBookingPartyAccessibilityFocusHelper(dasBookingPartyManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasBookingPartyAccessibilityFocusHelper m79get() {
        return newInstance((DasBookingPartyManager) this.partyManagerProvider.get());
    }
}
