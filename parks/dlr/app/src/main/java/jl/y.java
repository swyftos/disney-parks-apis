package jl;

import androidx.lifecycle.r1;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class y implements tk0.e<r1> {
    private final l module;
    private final tk0.j<com.disney.wdpro.async_messaging.salesforce.s> salesForceViewModelProvider;

    private y(l lVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.s> jVar) {
        this.module = lVar;
        this.salesForceViewModelProvider = jVar;
    }

    public static y a(l lVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.s> jVar) {
        return new y(lVar, jVar);
    }

    public static r1 c(l lVar, com.disney.wdpro.async_messaging.salesforce.s sVar) {
        return (r1) tk0.i.e(lVar.m(sVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.s) this.salesForceViewModelProvider.get());
    }
}
