package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.EvaluationReason;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class v extends ne0.h implements pe0.g {

    private final class a implements pe0.h {
        private final se0.b a;

        a(se0.b bVar) {
            this.a = bVar;
        }

        @Override // pe0.h
        public void U1(LDContext lDContext) {
            this.a.w(new se0.j.c(System.currentTimeMillis(), lDContext));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.close();
        }

        @Override // pe0.h
        public void s1(boolean z) {
            this.a.s1(z);
        }

        @Override // pe0.h
        public void setOffline(boolean z) {
            this.a.setOffline(z);
        }

        @Override // pe0.h
        public void y0(LDContext lDContext, String str, int i, int i2, LDValue lDValue, EvaluationReason evaluationReason, LDValue lDValue2, boolean z, Long l) {
            this.a.w(new se0.j.b(System.currentTimeMillis(), str, lDContext, i, i2, lDValue, lDValue2, evaluationReason, null, z, l, false));
        }
    }

    v() {
    }

    @Override // pe0.g
    public LDValue b(pe0.c cVar) {
        return LDValue.c().f("allAttributesPrivate", this.a).b("diagnosticRecordingIntervalMillis", this.c).b("eventsCapacity", this.b).b("diagnosticRecordingIntervalMillis", this.c).b("eventsFlushIntervalMillis", this.d).a();
    }

    @Override // pe0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pe0.h a(pe0.c cVar) {
        return new a(new se0.b(new se0.q(this.a, this.b, null, this.c, s.o(cVar).p(), new se0.e(i1.e(cVar), "/mobile/events/bulk", "/mobile/events/diagnostic", 0L, false, cVar.a()), 1, cVar.i().a(), this.d, cVar.k(), true, this.e, true), l0.b(), 5, cVar.a()));
    }
}
