package com.disney.wdpro.ma.das.ui.booking.party_selection.di;

import com.disney.wdpro.ma.das.ui.booking.party_selection.manager.DasBookingPartyManager;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAGuestAccessibilityFocusHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasBookingPartyAccessibilityModule_ProvideDasAccessibilityFocusHelper$ma_das_ui_releaseFactory implements e<MAGuestAccessibilityFocusHelper> {
    private final DasBookingPartyAccessibilityModule module;
    private final j<DasBookingPartyManager> partyManagerProvider;

    private DasBookingPartyAccessibilityModule_ProvideDasAccessibilityFocusHelper$ma_das_ui_releaseFactory(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, j<DasBookingPartyManager> jVar) {
        this.module = dasBookingPartyAccessibilityModule;
        this.partyManagerProvider = jVar;
    }

    public static DasBookingPartyAccessibilityModule_ProvideDasAccessibilityFocusHelper$ma_das_ui_releaseFactory create(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, j<DasBookingPartyManager> jVar) {
        return new DasBookingPartyAccessibilityModule_ProvideDasAccessibilityFocusHelper$ma_das_ui_releaseFactory(dasBookingPartyAccessibilityModule, jVar);
    }

    public static MAGuestAccessibilityFocusHelper provideDasAccessibilityFocusHelper$ma_das_ui_release(DasBookingPartyAccessibilityModule dasBookingPartyAccessibilityModule, DasBookingPartyManager dasBookingPartyManager) {
        return (MAGuestAccessibilityFocusHelper) i.e(dasBookingPartyAccessibilityModule.provideDasAccessibilityFocusHelper$ma_das_ui_release(dasBookingPartyManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGuestAccessibilityFocusHelper m84get() {
        return provideDasAccessibilityFocusHelper$ma_das_ui_release(this.module, (DasBookingPartyManager) this.partyManagerProvider.get());
    }
}
