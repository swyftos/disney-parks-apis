package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map;

import android.content.Context;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToMAEntitlementPartyGuest;
import com.disney.wdpro.ma.detail.ui.detail.mappers.MAEntitlementParkModelToMAReplacementParkInfoMapper;
import com.disney.wdpro.ma.detail.ui.detail.nav_outputs.MADetailNavigationOutputs;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailMapFragmentModule_ProvideMADetailNavigationOutputsFactory implements e<MADetailNavigationOutputs> {
    private final j<Context> contextProvider;
    private final j<EntitlementGuestDetailsToMAEntitlementPartyGuest> mapperProvider;
    private final MADetailMapFragmentModule module;
    private final j<MAEntitlementParkModelToMAReplacementParkInfoMapper> parkMapperProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private MADetailMapFragmentModule_ProvideMADetailNavigationOutputsFactory(MADetailMapFragmentModule mADetailMapFragmentModule, j<Context> jVar, j<EntitlementGuestDetailsToMAEntitlementPartyGuest> jVar2, j<ScreenNavigationHelper> jVar3, j<MAEntitlementParkModelToMAReplacementParkInfoMapper> jVar4) {
        this.module = mADetailMapFragmentModule;
        this.contextProvider = jVar;
        this.mapperProvider = jVar2;
        this.screenNavigationHelperProvider = jVar3;
        this.parkMapperProvider = jVar4;
    }

    public static MADetailMapFragmentModule_ProvideMADetailNavigationOutputsFactory create(MADetailMapFragmentModule mADetailMapFragmentModule, j<Context> jVar, j<EntitlementGuestDetailsToMAEntitlementPartyGuest> jVar2, j<ScreenNavigationHelper> jVar3, j<MAEntitlementParkModelToMAReplacementParkInfoMapper> jVar4) {
        return new MADetailMapFragmentModule_ProvideMADetailNavigationOutputsFactory(mADetailMapFragmentModule, jVar, jVar2, jVar3, jVar4);
    }

    public static MADetailNavigationOutputs provideMADetailNavigationOutputs(MADetailMapFragmentModule mADetailMapFragmentModule, Context context, EntitlementGuestDetailsToMAEntitlementPartyGuest entitlementGuestDetailsToMAEntitlementPartyGuest, ScreenNavigationHelper screenNavigationHelper, MAEntitlementParkModelToMAReplacementParkInfoMapper mAEntitlementParkModelToMAReplacementParkInfoMapper) {
        return (MADetailNavigationOutputs) i.e(mADetailMapFragmentModule.provideMADetailNavigationOutputs(context, entitlementGuestDetailsToMAEntitlementPartyGuest, screenNavigationHelper, mAEntitlementParkModelToMAReplacementParkInfoMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailNavigationOutputs m132get() {
        return provideMADetailNavigationOutputs(this.module, (Context) this.contextProvider.get(), (EntitlementGuestDetailsToMAEntitlementPartyGuest) this.mapperProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (MAEntitlementParkModelToMAReplacementParkInfoMapper) this.parkMapperProvider.get());
    }
}
