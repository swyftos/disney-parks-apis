package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.EvaluationReason;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class v extends vf0.h implements xf0.g {

    private final class a implements xf0.h {
        private final ag0.b a;

        a(ag0.b bVar) {
            this.a = bVar;
        }

        @Override // xf0.h
        public void O1(LDContext lDContext) {
            this.a.E(new ag0.j.c(System.currentTimeMillis(), lDContext));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.close();
        }

        @Override // xf0.h
        public void o1(boolean z) {
            this.a.o1(z);
        }

        @Override // xf0.h
        public void setOffline(boolean z) {
            this.a.setOffline(z);
        }

        @Override // xf0.h
        public void x0(LDContext lDContext, String str, int i, int i2, LDValue lDValue, EvaluationReason evaluationReason, LDValue lDValue2, boolean z, Long l) {
            this.a.E(new ag0.j.b(System.currentTimeMillis(), str, lDContext, i, i2, lDValue, lDValue2, evaluationReason, null, z, l, false));
        }
    }

    v() {
    }

    @Override // xf0.g
    public LDValue a(xf0.c cVar) {
        return LDValue.c().f("allAttributesPrivate", this.a).b("diagnosticRecordingIntervalMillis", this.c).b("eventsCapacity", this.b).b("diagnosticRecordingIntervalMillis", this.c).b("eventsFlushIntervalMillis", this.d).a();
    }

    @Override // xf0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public xf0.h b(xf0.c cVar) {
        return new a(new ag0.b(new ag0.q(this.a, this.b, null, this.c, s.o(cVar).p(), new ag0.e(i1.e(cVar), "/mobile/events/bulk", "/mobile/events/diagnostic", 0L, false, cVar.a()), 1, cVar.i().a(), this.d, cVar.k(), true, this.e, true), l0.b(), 5, cVar.a()));
    }
}
