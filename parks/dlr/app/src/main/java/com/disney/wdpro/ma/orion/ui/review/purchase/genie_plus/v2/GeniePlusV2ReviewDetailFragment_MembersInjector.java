package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2;

import com.disney.wdpro.ma.orion.ui.review.purchase.OrionPurchaseReviewScreenConfig;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class GeniePlusV2ReviewDetailFragment_MembersInjector implements sk0.b<GeniePlusV2ReviewDetailFragment> {
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<MAHeaderHelper> headerHelperProvider;
    private final tk0.j<OrionPurchaseReviewScreenConfig> screenConfigProvider;
    private final tk0.j<MAViewModelFactory<GeniePlusV2ReviewDetailViewModel>> viewModelFactoryProvider;

    private GeniePlusV2ReviewDetailFragment_MembersInjector(tk0.j<MAViewModelFactory<GeniePlusV2ReviewDetailViewModel>> jVar, tk0.j<MAHeaderHelper> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<OrionPurchaseReviewScreenConfig> jVar4) {
        this.viewModelFactoryProvider = jVar;
        this.headerHelperProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.screenConfigProvider = jVar4;
    }

    public static sk0.b<GeniePlusV2ReviewDetailFragment> create(tk0.j<MAViewModelFactory<GeniePlusV2ReviewDetailViewModel>> jVar, tk0.j<MAHeaderHelper> jVar2, tk0.j<com.disney.wdpro.analytics.o> jVar3, tk0.j<OrionPurchaseReviewScreenConfig> jVar4) {
        return new GeniePlusV2ReviewDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectCrashHelper(GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment, com.disney.wdpro.analytics.o oVar) {
        geniePlusV2ReviewDetailFragment.crashHelper = oVar;
    }

    public static void injectHeaderHelper(GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment, MAHeaderHelper mAHeaderHelper) {
        geniePlusV2ReviewDetailFragment.headerHelper = mAHeaderHelper;
    }

    public static void injectScreenConfig(GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment, OrionPurchaseReviewScreenConfig orionPurchaseReviewScreenConfig) {
        geniePlusV2ReviewDetailFragment.screenConfig = orionPurchaseReviewScreenConfig;
    }

    public static void injectViewModelFactory(GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment, MAViewModelFactory<GeniePlusV2ReviewDetailViewModel> mAViewModelFactory) {
        geniePlusV2ReviewDetailFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment) {
        injectViewModelFactory(geniePlusV2ReviewDetailFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectHeaderHelper(geniePlusV2ReviewDetailFragment, (MAHeaderHelper) this.headerHelperProvider.get());
        injectCrashHelper(geniePlusV2ReviewDetailFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        injectScreenConfig(geniePlusV2ReviewDetailFragment, (OrionPurchaseReviewScreenConfig) this.screenConfigProvider.get());
    }
}
