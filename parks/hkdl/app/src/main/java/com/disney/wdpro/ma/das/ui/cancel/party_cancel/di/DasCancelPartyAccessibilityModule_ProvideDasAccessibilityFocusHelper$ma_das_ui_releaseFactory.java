package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import com.disney.wdpro.ma.das.ui.cancel.party_cancel.manager.DasCancelPartyManager;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAGuestAccessibilityFocusHelper;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyAccessibilityModule_ProvideDasAccessibilityFocusHelper$ma_das_ui_releaseFactory implements e<MAGuestAccessibilityFocusHelper> {
    private final DasCancelPartyAccessibilityModule module;
    private final j<DasCancelPartyManager> partyManagerProvider;

    private DasCancelPartyAccessibilityModule_ProvideDasAccessibilityFocusHelper$ma_das_ui_releaseFactory(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, j<DasCancelPartyManager> jVar) {
        this.module = dasCancelPartyAccessibilityModule;
        this.partyManagerProvider = jVar;
    }

    public static DasCancelPartyAccessibilityModule_ProvideDasAccessibilityFocusHelper$ma_das_ui_releaseFactory create(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, j<DasCancelPartyManager> jVar) {
        return new DasCancelPartyAccessibilityModule_ProvideDasAccessibilityFocusHelper$ma_das_ui_releaseFactory(dasCancelPartyAccessibilityModule, jVar);
    }

    public static MAGuestAccessibilityFocusHelper provideDasAccessibilityFocusHelper$ma_das_ui_release(DasCancelPartyAccessibilityModule dasCancelPartyAccessibilityModule, DasCancelPartyManager dasCancelPartyManager) {
        return (MAGuestAccessibilityFocusHelper) i.e(dasCancelPartyAccessibilityModule.provideDasAccessibilityFocusHelper$ma_das_ui_release(dasCancelPartyManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGuestAccessibilityFocusHelper m133get() {
        return provideDasAccessibilityFocusHelper$ma_das_ui_release(this.module, (DasCancelPartyManager) this.partyManagerProvider.get());
    }
}
