package com.disney.wdpro.ma.orion.ui.party.common.accessibility.di;

import com.disney.wdpro.ma.orion.ui.party.common.OrionDefaultPartyAccessibilityGenieGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyAccessibilityGenieGuestHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityGenieGuestHelper$orion_ui_releaseFactory implements e<OrionPartyAccessibilityGenieGuestHelper> {
    private final j<OrionDefaultPartyAccessibilityGenieGuestHelper> helperProvider;
    private final OrionPartyAccessibilityModule module;

    private OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityGenieGuestHelper$orion_ui_releaseFactory(OrionPartyAccessibilityModule orionPartyAccessibilityModule, j<OrionDefaultPartyAccessibilityGenieGuestHelper> jVar) {
        this.module = orionPartyAccessibilityModule;
        this.helperProvider = jVar;
    }

    public static OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityGenieGuestHelper$orion_ui_releaseFactory create(OrionPartyAccessibilityModule orionPartyAccessibilityModule, j<OrionDefaultPartyAccessibilityGenieGuestHelper> jVar) {
        return new OrionPartyAccessibilityModule_ProvideOrionPartyAccessibilityGenieGuestHelper$orion_ui_releaseFactory(orionPartyAccessibilityModule, jVar);
    }

    public static OrionPartyAccessibilityGenieGuestHelper provideOrionPartyAccessibilityGenieGuestHelper$orion_ui_release(OrionPartyAccessibilityModule orionPartyAccessibilityModule, OrionDefaultPartyAccessibilityGenieGuestHelper orionDefaultPartyAccessibilityGenieGuestHelper) {
        return (OrionPartyAccessibilityGenieGuestHelper) i.e(orionPartyAccessibilityModule.provideOrionPartyAccessibilityGenieGuestHelper$orion_ui_release(orionDefaultPartyAccessibilityGenieGuestHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyAccessibilityGenieGuestHelper m653get() {
        return provideOrionPartyAccessibilityGenieGuestHelper$orion_ui_release(this.module, (OrionDefaultPartyAccessibilityGenieGuestHelper) this.helperProvider.get());
    }
}
