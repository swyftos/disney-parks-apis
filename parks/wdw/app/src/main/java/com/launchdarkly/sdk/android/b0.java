package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDValue;

/* JADX INFO: loaded from: classes3.dex */
final class b0 extends vf0.v implements xf0.g, u {
    b0() {
    }

    @Override // xf0.g
    public LDValue a(xf0.c cVar) {
        return LDValue.c().f("streamingDisabled", false).b("backgroundPollingIntervalMillis", this.a).b("reconnectTimeMillis", this.b).a();
    }

    @Override // xf0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public xf0.e b(xf0.c cVar) {
        if (cVar.k() && !this.c) {
            return t.d().c(this.a).d(this.a).b(cVar);
        }
        cVar.c().c(ConnectionInformation.ConnectionMode.STREAMING, null);
        return new w1(cVar, cVar.f(), cVar.c(), s.o(cVar).q(), this.b, this.c);
    }
}
