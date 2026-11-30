package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.di;

import android.content.Context;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToMAEntitlementPartyGuest;
import com.disney.wdpro.ma.detail.ui.detail.mappers.MAEntitlementParkModelToMAReplacementParkInfoMapper;
import com.disney.wdpro.ma.detail.ui.detail.nav_outputs.MADetailNavigationOutputs;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAReplacementOptionsFragmentModule_ProvideMADetailNavigationOutputsFactory implements e<MADetailNavigationOutputs> {
    private final j<Context> contextProvider;
    private final j<EntitlementGuestDetailsToMAEntitlementPartyGuest> mapperProvider;
    private final MAReplacementOptionsFragmentModule module;
    private final j<MAEntitlementParkModelToMAReplacementParkInfoMapper> parkMapperProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private MAReplacementOptionsFragmentModule_ProvideMADetailNavigationOutputsFactory(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule, j<Context> jVar, j<EntitlementGuestDetailsToMAEntitlementPartyGuest> jVar2, j<ScreenNavigationHelper> jVar3, j<MAEntitlementParkModelToMAReplacementParkInfoMapper> jVar4) {
        this.module = mAReplacementOptionsFragmentModule;
        this.contextProvider = jVar;
        this.mapperProvider = jVar2;
        this.screenNavigationHelperProvider = jVar3;
        this.parkMapperProvider = jVar4;
    }

    public static MAReplacementOptionsFragmentModule_ProvideMADetailNavigationOutputsFactory create(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule, j<Context> jVar, j<EntitlementGuestDetailsToMAEntitlementPartyGuest> jVar2, j<ScreenNavigationHelper> jVar3, j<MAEntitlementParkModelToMAReplacementParkInfoMapper> jVar4) {
        return new MAReplacementOptionsFragmentModule_ProvideMADetailNavigationOutputsFactory(mAReplacementOptionsFragmentModule, jVar, jVar2, jVar3, jVar4);
    }

    public static MADetailNavigationOutputs provideMADetailNavigationOutputs(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule, Context context, EntitlementGuestDetailsToMAEntitlementPartyGuest entitlementGuestDetailsToMAEntitlementPartyGuest, ScreenNavigationHelper screenNavigationHelper, MAEntitlementParkModelToMAReplacementParkInfoMapper mAEntitlementParkModelToMAReplacementParkInfoMapper) {
        return (MADetailNavigationOutputs) i.e(mAReplacementOptionsFragmentModule.provideMADetailNavigationOutputs(context, entitlementGuestDetailsToMAEntitlementPartyGuest, screenNavigationHelper, mAEntitlementParkModelToMAReplacementParkInfoMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailNavigationOutputs m129get() {
        return provideMADetailNavigationOutputs(this.module, (Context) this.contextProvider.get(), (EntitlementGuestDetailsToMAEntitlementPartyGuest) this.mapperProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (MAEntitlementParkModelToMAReplacementParkInfoMapper) this.parkMapperProvider.get());
    }
}
