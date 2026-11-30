package com.disney.wdpro.ma.orion.ui.party.common.accessibility.di;

import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionDefaultPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityEligibleGuestHelper$orion_ui_releaseFactory implements e<OrionPartyAccessibilityEligibleGuestHelper> {
    private final j<OrionDefaultPartyAccessibilityEligibleGuestHelper> helperProvider;
    private final OrionPartyAccessibilityModule module;

    private OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityEligibleGuestHelper$orion_ui_releaseFactory(OrionPartyAccessibilityModule orionPartyAccessibilityModule, j<OrionDefaultPartyAccessibilityEligibleGuestHelper> jVar) {
        this.module = orionPartyAccessibilityModule;
        this.helperProvider = jVar;
    }

    public static OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityEligibleGuestHelper$orion_ui_releaseFactory create(OrionPartyAccessibilityModule orionPartyAccessibilityModule, j<OrionDefaultPartyAccessibilityEligibleGuestHelper> jVar) {
        return new OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityEligibleGuestHelper$orion_ui_releaseFactory(orionPartyAccessibilityModule, jVar);
    }

    public static OrionPartyAccessibilityEligibleGuestHelper provideOrionPartyAccessibilityEligibleGuestHelper$orion_ui_release(OrionPartyAccessibilityModule orionPartyAccessibilityModule, OrionDefaultPartyAccessibilityEligibleGuestHelper orionDefaultPartyAccessibilityEligibleGuestHelper) {
        return (OrionPartyAccessibilityEligibleGuestHelper) i.e(orionPartyAccessibilityModule.provideOrionPartyAccessibilityEligibleGuestHelper$orion_ui_release(orionDefaultPartyAccessibilityEligibleGuestHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyAccessibilityEligibleGuestHelper m652get() {
        return provideOrionPartyAccessibilityEligibleGuestHelper$orion_ui_release(this.module, (OrionDefaultPartyAccessibilityEligibleGuestHelper) this.helperProvider.get());
    }
}
