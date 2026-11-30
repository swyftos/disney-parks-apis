package com.disney.wdpro.ma.orion.ui.review.flex.booking.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexReviewBookingModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory implements e<OrionLegalDetailsScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionFlexReviewBookingModule module;

    private OrionFlexReviewBookingModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(OrionFlexReviewBookingModule orionFlexReviewBookingModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionFlexReviewBookingModule;
        this.helperProvider = jVar;
    }

    public static OrionFlexReviewBookingModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory create(OrionFlexReviewBookingModule orionFlexReviewBookingModule, j<ScreenNavigationHelper> jVar) {
        return new OrionFlexReviewBookingModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(orionFlexReviewBookingModule, jVar);
    }

    public static OrionLegalDetailsScreenNavigator provideLegalDetailsNavigator$orion_ui_release(OrionFlexReviewBookingModule orionFlexReviewBookingModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionLegalDetailsScreenNavigator) i.e(orionFlexReviewBookingModule.provideLegalDetailsNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenNavigator m837get() {
        return provideLegalDetailsNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
