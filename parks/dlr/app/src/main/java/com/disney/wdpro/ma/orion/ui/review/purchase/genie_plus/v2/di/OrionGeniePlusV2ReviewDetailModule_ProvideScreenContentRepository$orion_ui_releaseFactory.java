package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.OrionGenieReviewDetailsV2ScreenContent;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideScreenContentRepository$orion_ui_releaseFactory implements e<MAScreenContentSuspendRepository<OrionGenieReviewDetailsV2ScreenContent>> {
    private final OrionGeniePlusV2ReviewDetailModule module;
    private final j<GeniePlusV2ReviewDetailScreenContentRepository> screenContentRepositoryProvider;

    private OrionGeniePlusV2ReviewDetailModule_ProvideScreenContentRepository$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<GeniePlusV2ReviewDetailScreenContentRepository> jVar) {
        this.module = orionGeniePlusV2ReviewDetailModule;
        this.screenContentRepositoryProvider = jVar;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideScreenContentRepository$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<GeniePlusV2ReviewDetailScreenContentRepository> jVar) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideScreenContentRepository$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailModule, jVar);
    }

    public static MAScreenContentSuspendRepository<OrionGenieReviewDetailsV2ScreenContent> provideScreenContentRepository$orion_ui_release(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, GeniePlusV2ReviewDetailScreenContentRepository geniePlusV2ReviewDetailScreenContentRepository) {
        return (MAScreenContentSuspendRepository) i.e(orionGeniePlusV2ReviewDetailModule.provideScreenContentRepository$orion_ui_release(geniePlusV2ReviewDetailScreenContentRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAScreenContentSuspendRepository<OrionGenieReviewDetailsV2ScreenContent> m869get() {
        return provideScreenContentRepository$orion_ui_release(this.module, (GeniePlusV2ReviewDetailScreenContentRepository) this.screenContentRepositoryProvider.get());
    }
}
