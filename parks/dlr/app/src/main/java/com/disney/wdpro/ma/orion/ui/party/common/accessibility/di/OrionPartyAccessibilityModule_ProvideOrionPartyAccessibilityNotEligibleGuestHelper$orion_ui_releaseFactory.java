package com.disney.wdpro.ma.orion.ui.party.common.accessibility.di;

import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionDefaultPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory implements e<OrionPartyAccessibilityNotEligibleGuestHelper> {
    private final j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> helperProvider;
    private final OrionPartyAccessibilityModule module;

    private OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory(OrionPartyAccessibilityModule orionPartyAccessibilityModule, j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> jVar) {
        this.module = orionPartyAccessibilityModule;
        this.helperProvider = jVar;
    }

    public static OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory create(OrionPartyAccessibilityModule orionPartyAccessibilityModule, j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> jVar) {
        return new OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory(orionPartyAccessibilityModule, jVar);
    }

    public static OrionPartyAccessibilityNotEligibleGuestHelper provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(OrionPartyAccessibilityModule orionPartyAccessibilityModule, OrionDefaultPartyAccessibilityNotEligibleGuestHelper orionDefaultPartyAccessibilityNotEligibleGuestHelper) {
        return (OrionPartyAccessibilityNotEligibleGuestHelper) i.e(orionPartyAccessibilityModule.provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(orionDefaultPartyAccessibilityNotEligibleGuestHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyAccessibilityNotEligibleGuestHelper m654get() {
        return provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(this.module, (OrionDefaultPartyAccessibilityNotEligibleGuestHelper) this.helperProvider.get());
    }
}
