package cm;

import androidx.lifecycle.r1;

/* JADX INFO: loaded from: classes33.dex */
public final class y implements jm0.e<r1> {
    private final l module;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.s> salesForceViewModelProvider;

    private y(l lVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.s> jVar) {
        this.module = lVar;
        this.salesForceViewModelProvider = jVar;
    }

    public static y a(l lVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.s> jVar) {
        return new y(lVar, jVar);
    }

    public static r1 c(l lVar, com.disney.wdpro.async_messaging.salesforce.s sVar) {
        return (r1) jm0.i.e(lVar.m(sVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.s) this.salesForceViewModelProvider.get());
    }
}
