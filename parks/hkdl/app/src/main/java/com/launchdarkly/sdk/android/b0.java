package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDValue;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class b0 extends hf0.v implements jf0.g, u {
    b0() {
    }

    @Override // jf0.g
    public LDValue b(jf0.c cVar) {
        return LDValue.c().f("streamingDisabled", false).b("backgroundPollingIntervalMillis", this.a).b("reconnectTimeMillis", this.b).a();
    }

    @Override // jf0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public jf0.e a(jf0.c cVar) {
        if (cVar.k() && !this.c) {
            return t.d().c(this.a).d(this.a).a(cVar);
        }
        cVar.c().c(ConnectionInformation.ConnectionMode.STREAMING, null);
        return new w1(cVar, cVar.f(), cVar.c(), s.o(cVar).q(), this.b, this.c);
    }
}
