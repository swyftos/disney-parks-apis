package com.disney.wdpro.dlr.di;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProviderImpl;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class u8 implements tk0.e<MobileOrderCopyProvider> {
    private final tk0.j<MobileOrderCopyProviderImpl> implProvider;
    private final r8 module;

    private u8(r8 r8Var, tk0.j<MobileOrderCopyProviderImpl> jVar) {
        this.module = r8Var;
        this.implProvider = jVar;
    }

    public static u8 a(r8 r8Var, tk0.j<MobileOrderCopyProviderImpl> jVar) {
        return new u8(r8Var, jVar);
    }

    public static MobileOrderCopyProvider c(r8 r8Var, MobileOrderCopyProviderImpl mobileOrderCopyProviderImpl) {
        return (MobileOrderCopyProvider) tk0.i.e(r8Var.f(mobileOrderCopyProviderImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobileOrderCopyProvider get() {
        return c(this.module, (MobileOrderCopyProviderImpl) this.implProvider.get());
    }
}
