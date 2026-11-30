package com.disney.wdpro.ma.detail.ui.detail.nav_outputs;

import android.content.Context;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToMAEntitlementPartyGuest;
import com.disney.wdpro.ma.detail.ui.detail.mappers.MAEntitlementParkModelToMAReplacementParkInfoMapper;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailNavigationOutputs_Factory implements e<MADetailNavigationOutputs> {
    private final j<Context> contextProvider;
    private final j<EntitlementGuestDetailsToMAEntitlementPartyGuest> mapperProvider;
    private final j<c> navigatorProvider;
    private final j<MAEntitlementParkModelToMAReplacementParkInfoMapper> parkMapperProvider;

    private MADetailNavigationOutputs_Factory(j<Context> jVar, j<c> jVar2, j<EntitlementGuestDetailsToMAEntitlementPartyGuest> jVar3, j<MAEntitlementParkModelToMAReplacementParkInfoMapper> jVar4) {
        this.contextProvider = jVar;
        this.navigatorProvider = jVar2;
        this.mapperProvider = jVar3;
        this.parkMapperProvider = jVar4;
    }

    public static MADetailNavigationOutputs_Factory create(j<Context> jVar, j<c> jVar2, j<EntitlementGuestDetailsToMAEntitlementPartyGuest> jVar3, j<MAEntitlementParkModelToMAReplacementParkInfoMapper> jVar4) {
        return new MADetailNavigationOutputs_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MADetailNavigationOutputs newInstance(Context context, c cVar, EntitlementGuestDetailsToMAEntitlementPartyGuest entitlementGuestDetailsToMAEntitlementPartyGuest, MAEntitlementParkModelToMAReplacementParkInfoMapper mAEntitlementParkModelToMAReplacementParkInfoMapper) {
        return new MADetailNavigationOutputs(context, cVar, entitlementGuestDetailsToMAEntitlementPartyGuest, mAEntitlementParkModelToMAReplacementParkInfoMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailNavigationOutputs m108get() {
        return newInstance((Context) this.contextProvider.get(), (c) this.navigatorProvider.get(), (EntitlementGuestDetailsToMAEntitlementPartyGuest) this.mapperProvider.get(), (MAEntitlementParkModelToMAReplacementParkInfoMapper) this.parkMapperProvider.get());
    }
}
