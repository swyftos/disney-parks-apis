package com.disney.wdpro.sag.data.service.metadata.manager;

import android.content.Context;
import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoTrustDefenderManagerImpl_Factory implements e<ScanAndGoTrustDefenderManagerImpl> {
    private final j<Context> contextProvider;
    private final j<TrustDefenderMobile> trustDefenderMobileProvider;

    private ScanAndGoTrustDefenderManagerImpl_Factory(j<Context> jVar, j<TrustDefenderMobile> jVar2) {
        this.contextProvider = jVar;
        this.trustDefenderMobileProvider = jVar2;
    }

    public static ScanAndGoTrustDefenderManagerImpl_Factory create(j<Context> jVar, j<TrustDefenderMobile> jVar2) {
        return new ScanAndGoTrustDefenderManagerImpl_Factory(jVar, jVar2);
    }

    public static ScanAndGoTrustDefenderManagerImpl newInstance(Context context, TrustDefenderMobile trustDefenderMobile) {
        return new ScanAndGoTrustDefenderManagerImpl(context, trustDefenderMobile);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScanAndGoTrustDefenderManagerImpl m190get() {
        return newInstance((Context) this.contextProvider.get(), (TrustDefenderMobile) this.trustDefenderMobileProvider.get());
    }
}
