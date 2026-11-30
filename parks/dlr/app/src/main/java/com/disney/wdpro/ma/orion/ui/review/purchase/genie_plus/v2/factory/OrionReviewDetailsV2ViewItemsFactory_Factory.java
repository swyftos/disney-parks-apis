package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewDetailsV2ViewItemsFactory_Factory implements e<OrionReviewDetailsV2ViewItemsFactory> {
    private final j<CustomAssetColorHelper> peptasiaAssetHelperProvider;
    private final j<x> timeProvider;

    private OrionReviewDetailsV2ViewItemsFactory_Factory(j<x> jVar, j<CustomAssetColorHelper> jVar2) {
        this.timeProvider = jVar;
        this.peptasiaAssetHelperProvider = jVar2;
    }

    public static OrionReviewDetailsV2ViewItemsFactory_Factory create(j<x> jVar, j<CustomAssetColorHelper> jVar2) {
        return new OrionReviewDetailsV2ViewItemsFactory_Factory(jVar, jVar2);
    }

    public static OrionReviewDetailsV2ViewItemsFactory newInstance(x xVar, CustomAssetColorHelper customAssetColorHelper) {
        return new OrionReviewDetailsV2ViewItemsFactory(xVar, customAssetColorHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionReviewDetailsV2ViewItemsFactory m876get() {
        return newInstance((x) this.timeProvider.get(), (CustomAssetColorHelper) this.peptasiaAssetHelperProvider.get());
    }
}
