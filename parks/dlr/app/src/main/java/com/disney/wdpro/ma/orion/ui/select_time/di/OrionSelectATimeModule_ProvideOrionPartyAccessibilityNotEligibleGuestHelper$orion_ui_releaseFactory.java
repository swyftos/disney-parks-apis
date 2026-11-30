package com.disney.wdpro.ma.orion.ui.select_time.di;

import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionDefaultPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectATimeModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory implements e<OrionPartyAccessibilityNotEligibleGuestHelper> {
    private final j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> helperProvider;
    private final OrionSelectATimeModule module;

    private OrionSelectATimeModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory(OrionSelectATimeModule orionSelectATimeModule, j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> jVar) {
        this.module = orionSelectATimeModule;
        this.helperProvider = jVar;
    }

    public static OrionSelectATimeModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory create(OrionSelectATimeModule orionSelectATimeModule, j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> jVar) {
        return new OrionSelectATimeModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory(orionSelectATimeModule, jVar);
    }

    public static OrionPartyAccessibilityNotEligibleGuestHelper provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(OrionSelectATimeModule orionSelectATimeModule, OrionDefaultPartyAccessibilityNotEligibleGuestHelper orionDefaultPartyAccessibilityNotEligibleGuestHelper) {
        return (OrionPartyAccessibilityNotEligibleGuestHelper) i.e(orionSelectATimeModule.provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(orionDefaultPartyAccessibilityNotEligibleGuestHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyAccessibilityNotEligibleGuestHelper m948get() {
        return provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(this.module, (OrionDefaultPartyAccessibilityNotEligibleGuestHelper) this.helperProvider.get());
    }
}
