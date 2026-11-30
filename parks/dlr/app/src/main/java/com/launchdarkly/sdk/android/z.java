package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.LDValue;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class z extends ne0.r implements pe0.g, u {
    z() {
    }

    @Override // pe0.g
    public LDValue b(pe0.c cVar) {
        return LDValue.c().f("streamingDisabled", true).b("backgroundPollingIntervalMillis", this.a).b("pollingIntervalMillis", this.b).a();
    }

    @Override // pe0.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public pe0.e a(pe0.c cVar) {
        s sVarO = s.o(cVar);
        sVarO.c().c(sVarO.k() ? ConnectionInformation.ConnectionMode.BACKGROUND_POLLING : ConnectionInformation.ConnectionMode.POLLING, null);
        int i = sVarO.k() ? this.a : this.b;
        Long lD = sVarO.r().d(i1.k(sVarO.f()), i1.i(sVarO.f()));
        long j = 0;
        if (lD == null) {
            lD = 0L;
        }
        long j2 = i;
        long jMax = Math.max(j2 - (System.currentTimeMillis() - lD.longValue()), 0L);
        if (!this.c) {
            j = Long.MAX_VALUE;
        } else if (jMax > 0) {
            cVar.a().i("One shot polling attempt will be blocked by rate limiting.");
        } else {
            j = 1;
        }
        return new q1(sVarO.f(), sVarO.c(), jMax, j2, j, sVarO.q(), sVarO.s(), sVarO.t(), cVar.a());
    }
}
