package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideLegalDetailsV2Navigator$orion_ui_releaseFactory implements e<OrionLegalDetailsScreenV2Navigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionGeniePlusV2ReviewDetailModule module;

    private OrionGeniePlusV2ReviewDetailModule_ProvideLegalDetailsV2Navigator$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionGeniePlusV2ReviewDetailModule;
        this.helperProvider = jVar;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideLegalDetailsV2Navigator$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, j<ScreenNavigationHelper> jVar) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideLegalDetailsV2Navigator$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailModule, jVar);
    }

    public static OrionLegalDetailsScreenV2Navigator provideLegalDetailsV2Navigator$orion_ui_release(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionLegalDetailsScreenV2Navigator) i.e(orionGeniePlusV2ReviewDetailModule.provideLegalDetailsV2Navigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenV2Navigator m862get() {
        return provideLegalDetailsV2Navigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
