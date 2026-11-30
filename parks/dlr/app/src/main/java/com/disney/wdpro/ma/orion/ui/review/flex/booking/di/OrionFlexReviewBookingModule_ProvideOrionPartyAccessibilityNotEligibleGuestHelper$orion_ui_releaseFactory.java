package com.disney.wdpro.ma.orion.ui.review.flex.booking.di;

import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionDefaultPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexReviewBookingModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory implements e<OrionPartyAccessibilityNotEligibleGuestHelper> {
    private final j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> helperProvider;
    private final OrionFlexReviewBookingModule module;

    private OrionFlexReviewBookingModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory(OrionFlexReviewBookingModule orionFlexReviewBookingModule, j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> jVar) {
        this.module = orionFlexReviewBookingModule;
        this.helperProvider = jVar;
    }

    public static OrionFlexReviewBookingModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory create(OrionFlexReviewBookingModule orionFlexReviewBookingModule, j<OrionDefaultPartyAccessibilityNotEligibleGuestHelper> jVar) {
        return new OrionFlexReviewBookingModule_ProvideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_releaseFactory(orionFlexReviewBookingModule, jVar);
    }

    public static OrionPartyAccessibilityNotEligibleGuestHelper provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(OrionFlexReviewBookingModule orionFlexReviewBookingModule, OrionDefaultPartyAccessibilityNotEligibleGuestHelper orionDefaultPartyAccessibilityNotEligibleGuestHelper) {
        return (OrionPartyAccessibilityNotEligibleGuestHelper) i.e(orionFlexReviewBookingModule.provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(orionDefaultPartyAccessibilityNotEligibleGuestHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPartyAccessibilityNotEligibleGuestHelper m840get() {
        return provideOrionPartyAccessibilityNotEligibleGuestHelper$orion_ui_release(this.module, (OrionDefaultPartyAccessibilityNotEligibleGuestHelper) this.helperProvider.get());
    }
}
