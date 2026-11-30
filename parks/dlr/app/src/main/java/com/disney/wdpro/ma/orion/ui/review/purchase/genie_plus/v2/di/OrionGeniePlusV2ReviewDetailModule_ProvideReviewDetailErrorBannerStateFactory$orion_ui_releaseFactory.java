package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailBannerState;
import com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory.ReviewDetailErrorBannerStateFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideReviewDetailErrorBannerStateFactory$orion_ui_releaseFactory implements e<OrionUIStateFactory<ReviewDetailErrorBannerStateFactory.ReviewDetailErrorBannerInput, ReviewDetailBannerState>> {
    private final j<ReviewDetailErrorBannerStateFactory> implProvider;
    private final OrionGeniePlusV2ReviewDetailModule module;

    private OrionGeniePlusV2ReviewDetailModule_ProvideReviewDetailErrorBannerStateFactory$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<ReviewDetailErrorBannerStateFactory> jVar) {
        this.module = orionGeniePlusV2ReviewDetailModule;
        this.implProvider = jVar;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideReviewDetailErrorBannerStateFactory$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<ReviewDetailErrorBannerStateFactory> jVar) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideReviewDetailErrorBannerStateFactory$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailModule, jVar);
    }

    public static OrionUIStateFactory<ReviewDetailErrorBannerStateFactory.ReviewDetailErrorBannerInput, ReviewDetailBannerState> provideReviewDetailErrorBannerStateFactory$orion_ui_release(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, ReviewDetailErrorBannerStateFactory reviewDetailErrorBannerStateFactory) {
        return (OrionUIStateFactory) i.e(orionGeniePlusV2ReviewDetailModule.provideReviewDetailErrorBannerStateFactory$orion_ui_release(reviewDetailErrorBannerStateFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionUIStateFactory<ReviewDetailErrorBannerStateFactory.ReviewDetailErrorBannerInput, ReviewDetailBannerState> m868get() {
        return provideReviewDetailErrorBannerStateFactory$orion_ui_release(this.module, (ReviewDetailErrorBannerStateFactory) this.implProvider.get());
    }
}
