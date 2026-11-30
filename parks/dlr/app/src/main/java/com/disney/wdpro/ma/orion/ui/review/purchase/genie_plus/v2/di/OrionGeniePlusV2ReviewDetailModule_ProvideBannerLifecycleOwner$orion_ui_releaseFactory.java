package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory implements e<u> {
    private final OrionGeniePlusV2ReviewDetailModule module;

    private OrionGeniePlusV2ReviewDetailModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule) {
        this.module = orionGeniePlusV2ReviewDetailModule;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideBannerLifecycleOwner$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailModule);
    }

    public static u provideBannerLifecycleOwner$orion_ui_release(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule) {
        return (u) i.e(orionGeniePlusV2ReviewDetailModule.provideBannerLifecycleOwner$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m856get() {
        return provideBannerLifecycleOwner$orion_ui_release(this.module);
    }
}
