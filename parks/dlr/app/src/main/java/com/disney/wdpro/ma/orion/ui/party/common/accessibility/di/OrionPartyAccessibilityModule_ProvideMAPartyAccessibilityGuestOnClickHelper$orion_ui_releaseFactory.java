package com.disney.wdpro.ma.orion.ui.party.common.accessibility.di;

import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MADefaultPartyAccessibilityGuestOnClickHelper;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAPartyAccessibilityGuestOnClickHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPartyAccessibilityModule_ProvideMAPartyAccessibilityGuestOnClickHelper$orion_ui_releaseFactory implements e<MAPartyAccessibilityGuestOnClickHelper> {
    private final j<MADefaultPartyAccessibilityGuestOnClickHelper> helperProvider;
    private final OrionPartyAccessibilityModule module;

    private OrionPartyAccessibilityModule_ProvideMAPartyAccessibilityGuestOnClickHelper$orion_ui_releaseFactory(OrionPartyAccessibilityModule orionPartyAccessibilityModule, j<MADefaultPartyAccessibilityGuestOnClickHelper> jVar) {
        this.module = orionPartyAccessibilityModule;
        this.helperProvider = jVar;
    }

    public static OrionPartyAccessibilityModule_ProvideMAPartyAccessibilityGuestOnClickHelper$orion_ui_releaseFactory create(OrionPartyAccessibilityModule orionPartyAccessibilityModule, j<MADefaultPartyAccessibilityGuestOnClickHelper> jVar) {
        return new OrionPartyAccessibilityModule_ProvideMAPartyAccessibilityGuestOnClickHelper$orion_ui_releaseFactory(orionPartyAccessibilityModule, jVar);
    }

    public static MAPartyAccessibilityGuestOnClickHelper provideMAPartyAccessibilityGuestOnClickHelper$orion_ui_release(OrionPartyAccessibilityModule orionPartyAccessibilityModule, MADefaultPartyAccessibilityGuestOnClickHelper mADefaultPartyAccessibilityGuestOnClickHelper) {
        return (MAPartyAccessibilityGuestOnClickHelper) i.e(orionPartyAccessibilityModule.provideMAPartyAccessibilityGuestOnClickHelper$orion_ui_release(mADefaultPartyAccessibilityGuestOnClickHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPartyAccessibilityGuestOnClickHelper m651get() {
        return provideMAPartyAccessibilityGuestOnClickHelper$orion_ui_release(this.module, (MADefaultPartyAccessibilityGuestOnClickHelper) this.helperProvider.get());
    }
}
