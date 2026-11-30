package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementModalFragment_MembersInjector implements sk0.b<PamPurchasedEntitlementModalFragment> {
    private final j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> pixelDimensionTransformerProvider;
    private final j<x> timeProvider;
    private final j<MAViewModelFactory<PamPurchasedEntitlementModalViewModel>> viewModelFactoryProvider;

    private PamPurchasedEntitlementModalFragment_MembersInjector(j<MAViewModelFactory<PamPurchasedEntitlementModalViewModel>> jVar, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2, j<x> jVar3) {
        this.viewModelFactoryProvider = jVar;
        this.pixelDimensionTransformerProvider = jVar2;
        this.timeProvider = jVar3;
    }

    public static sk0.b<PamPurchasedEntitlementModalFragment> create(j<MAViewModelFactory<PamPurchasedEntitlementModalViewModel>> jVar, j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> jVar2, j<x> jVar3) {
        return new PamPurchasedEntitlementModalFragment_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectPixelDimensionTransformer(PamPurchasedEntitlementModalFragment pamPurchasedEntitlementModalFragment, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        pamPurchasedEntitlementModalFragment.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public static void injectTime(PamPurchasedEntitlementModalFragment pamPurchasedEntitlementModalFragment, x xVar) {
        pamPurchasedEntitlementModalFragment.time = xVar;
    }

    public static void injectViewModelFactory(PamPurchasedEntitlementModalFragment pamPurchasedEntitlementModalFragment, MAViewModelFactory<PamPurchasedEntitlementModalViewModel> mAViewModelFactory) {
        pamPurchasedEntitlementModalFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(PamPurchasedEntitlementModalFragment pamPurchasedEntitlementModalFragment) {
        injectViewModelFactory(pamPurchasedEntitlementModalFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectPixelDimensionTransformer(pamPurchasedEntitlementModalFragment, (MADimensionSpecTransformer) this.pixelDimensionTransformerProvider.get());
        injectTime(pamPurchasedEntitlementModalFragment, (x) this.timeProvider.get());
    }
}
