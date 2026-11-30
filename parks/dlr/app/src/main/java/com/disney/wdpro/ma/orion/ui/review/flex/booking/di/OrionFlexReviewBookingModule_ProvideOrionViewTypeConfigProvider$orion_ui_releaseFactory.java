package com.disney.wdpro.ma.orion.ui.review.flex.booking.di;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.DefaultOrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexReviewBookingModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory implements e<OrionGuestViewTypeConfigProvider> {
    private final OrionFlexReviewBookingModule module;
    private final j<DefaultOrionGuestViewTypeConfigProvider> viewTypeConfigProvider;

    private OrionFlexReviewBookingModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory(OrionFlexReviewBookingModule orionFlexReviewBookingModule, j<DefaultOrionGuestViewTypeConfigProvider> jVar) {
        this.module = orionFlexReviewBookingModule;
        this.viewTypeConfigProvider = jVar;
    }

    public static OrionFlexReviewBookingModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory create(OrionFlexReviewBookingModule orionFlexReviewBookingModule, j<DefaultOrionGuestViewTypeConfigProvider> jVar) {
        return new OrionFlexReviewBookingModule_ProvideOrionViewTypeConfigProvider$orion_ui_releaseFactory(orionFlexReviewBookingModule, jVar);
    }

    public static OrionGuestViewTypeConfigProvider provideOrionViewTypeConfigProvider$orion_ui_release(OrionFlexReviewBookingModule orionFlexReviewBookingModule, DefaultOrionGuestViewTypeConfigProvider defaultOrionGuestViewTypeConfigProvider) {
        return (OrionGuestViewTypeConfigProvider) i.e(orionFlexReviewBookingModule.provideOrionViewTypeConfigProvider$orion_ui_release(defaultOrionGuestViewTypeConfigProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestViewTypeConfigProvider m841get() {
        return provideOrionViewTypeConfigProvider$orion_ui_release(this.module, (DefaultOrionGuestViewTypeConfigProvider) this.viewTypeConfigProvider.get());
    }
}
