package com.disney.wdpro.sag.data.di;

import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDataModule_ProvideTrustDefenderMobileFactory implements e<TrustDefenderMobile> {
    private final ScanAndGoDataModule module;

    private ScanAndGoDataModule_ProvideTrustDefenderMobileFactory(ScanAndGoDataModule scanAndGoDataModule) {
        this.module = scanAndGoDataModule;
    }

    public static ScanAndGoDataModule_ProvideTrustDefenderMobileFactory create(ScanAndGoDataModule scanAndGoDataModule) {
        return new ScanAndGoDataModule_ProvideTrustDefenderMobileFactory(scanAndGoDataModule);
    }

    public static TrustDefenderMobile provideTrustDefenderMobile(ScanAndGoDataModule scanAndGoDataModule) {
        return (TrustDefenderMobile) i.e(scanAndGoDataModule.provideTrustDefenderMobile());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TrustDefenderMobile m181get() {
        return provideTrustDefenderMobile(this.module);
    }
}
