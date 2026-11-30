package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProviderImpl;

/* JADX INFO: loaded from: classes32.dex */
public final class ec implements jm0.e<MobileOrderCopyProvider> {
    private final jm0.j<MobileOrderCopyProviderImpl> implProvider;
    private final cc module;

    private ec(cc ccVar, jm0.j<MobileOrderCopyProviderImpl> jVar) {
        this.module = ccVar;
        this.implProvider = jVar;
    }

    public static ec a(cc ccVar, jm0.j<MobileOrderCopyProviderImpl> jVar) {
        return new ec(ccVar, jVar);
    }

    public static MobileOrderCopyProvider c(cc ccVar, MobileOrderCopyProviderImpl mobileOrderCopyProviderImpl) {
        return (MobileOrderCopyProvider) jm0.i.e(ccVar.f(mobileOrderCopyProviderImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderCopyProvider get() {
        return c(this.module, (MobileOrderCopyProviderImpl) this.implProvider.get());
    }
}
