package com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di;

import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderCartSharedModule_ProvideTrustDefenderMobileFactory implements e<TrustDefenderMobile> {
    private final MobileOrderCartSharedModule module;

    private MobileOrderCartSharedModule_ProvideTrustDefenderMobileFactory(MobileOrderCartSharedModule mobileOrderCartSharedModule) {
        this.module = mobileOrderCartSharedModule;
    }

    public static MobileOrderCartSharedModule_ProvideTrustDefenderMobileFactory create(MobileOrderCartSharedModule mobileOrderCartSharedModule) {
        return new MobileOrderCartSharedModule_ProvideTrustDefenderMobileFactory(mobileOrderCartSharedModule);
    }

    public static TrustDefenderMobile provideTrustDefenderMobile(MobileOrderCartSharedModule mobileOrderCartSharedModule) {
        return (TrustDefenderMobile) i.e(mobileOrderCartSharedModule.provideTrustDefenderMobile());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TrustDefenderMobile m74get() {
        return provideTrustDefenderMobile(this.module);
    }
}
