package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyManager;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyManagerAccessibility;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewDetailsModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory implements e<OrionPartyManagerAccessibility> {
    private final OrionFlexModsReviewDetailsModule module;
    private final j<OrionPartyManager> partyManagerProvider;

    private OrionFlexModsReviewDetailsModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, j<OrionPartyManager> jVar) {
        this.module = orionFlexModsReviewDetailsModule;
        this.partyManagerProvider = jVar;
    }

    public static OrionFlexModsReviewDetailsModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory create(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, j<OrionPartyManager> jVar) {
        return new OrionFlexModsReviewDetailsModule_ProvidePartyManagerAccessibility$orion_ui_releaseFactory(orionFlexModsReviewDetailsModule, jVar);
    }

    public static OrionPartyManagerAccessibility providePartyManagerAccessibility$orion_ui_release(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule, OrionPartyManager orionPartyManager) {
        return (OrionPartyManagerAccessibility) i.e(orionFlexModsReviewDetailsModule.providePartyManagerAccessibility$orion_ui_release(orionPartyManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyManagerAccessibility m389get() {
        return providePartyManagerAccessibility$orion_ui_release(this.module, (OrionPartyManager) this.partyManagerProvider.get());
    }
}
