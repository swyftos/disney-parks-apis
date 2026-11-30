package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionDefaultPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory implements e<OrionPartyAccessibilityNotEligibleGuestHelper> {
    private final j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> helperProvider;
    private final OrionReviewSelectionModule module;

    private OrionReviewSelectionModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory(OrionReviewSelectionModule orionReviewSelectionModule, j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> jVar) {
        this.module = orionReviewSelectionModule;
        this.helperProvider = jVar;
    }

    public static OrionReviewSelectionModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory create(OrionReviewSelectionModule orionReviewSelectionModule, j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> jVar) {
        return new OrionReviewSelectionModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory(orionReviewSelectionModule, jVar);
    }

    public static OrionPartyAccessibilityNotEligibleGuestHelper provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(OrionReviewSelectionModule orionReviewSelectionModule, OrionDefaultPartyAccessibilityNotEligibleGuestHelper orionDefaultPartyAccessibilityNotEligibleGuestHelper) {
        return (OrionPartyAccessibilityNotEligibleGuestHelper) i.e(orionReviewSelectionModule.provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(orionDefaultPartyAccessibilityNotEligibleGuestHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyAccessibilityNotEligibleGuestHelper m911get() {
        return provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(this.module, (OrionDefaultPartyAccessibilityNotEligibleGuestHelper) this.helperProvider.get());
    }
}
