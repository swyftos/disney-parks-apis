package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDValue;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class b0 extends ne0.v implements pe0.g, u {
    b0() {
    }

    @Override // pe0.g
    public LDValue b(pe0.c cVar) {
        return LDValue.c().f("streamingDisabled", false).b("backgroundPollingIntervalMillis", this.a).b("reconnectTimeMillis", this.b).a();
    }

    @Override // pe0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pe0.e a(pe0.c cVar) {
        if (cVar.k() && !this.c) {
            return t.d().c(this.a).d(this.a).a(cVar);
        }
        cVar.c().c(ConnectionInformation.ConnectionMode.STREAMING, null);
        return new w1(cVar, cVar.f(), cVar.c(), s.o(cVar).q(), this.b, this.c);
    }
}
