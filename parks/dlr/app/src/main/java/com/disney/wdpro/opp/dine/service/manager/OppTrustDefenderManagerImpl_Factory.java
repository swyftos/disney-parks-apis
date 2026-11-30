package com.disney.wdpro.opp.dine.service.manager;

import android.content.Context;
import com.threatmetrix.TrustDefenderMobile.TrustDefenderMobile;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class OppTrustDefenderManagerImpl_Factory implements e<OppTrustDefenderManagerImpl> {
    private final j<Context> contextProvider;
    private final j<TrustDefenderMobile> trustDefenderMobileProvider;

    private OppTrustDefenderManagerImpl_Factory(j<Context> jVar, j<TrustDefenderMobile> jVar2) {
        this.contextProvider = jVar;
        this.trustDefenderMobileProvider = jVar2;
    }

    public static OppTrustDefenderManagerImpl_Factory create(j<Context> jVar, j<TrustDefenderMobile> jVar2) {
        return new OppTrustDefenderManagerImpl_Factory(jVar, jVar2);
    }

    public static OppTrustDefenderManagerImpl newInstance(Context context, TrustDefenderMobile trustDefenderMobile) {
        return new OppTrustDefenderManagerImpl(context, trustDefenderMobile);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppTrustDefenderManagerImpl m425get() {
        return newInstance((Context) this.contextProvider.get(), (TrustDefenderMobile) this.trustDefenderMobileProvider.get());
    }
}
