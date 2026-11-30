package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.EvaluationReason;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class v extends hf0.h implements jf0.g {

    private final class a implements jf0.h {
        private final mf0.b a;

        a(mf0.b bVar) {
            this.a = bVar;
        }

        @Override // jf0.h
        public void a2(LDContext lDContext) {
            this.a.s(new mf0.j.c(System.currentTimeMillis(), lDContext));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.close();
        }

        @Override // jf0.h
        public void q1(boolean z) {
            this.a.q1(z);
        }

        @Override // jf0.h
        public void setOffline(boolean z) {
            this.a.setOffline(z);
        }

        @Override // jf0.h
        public void x0(LDContext lDContext, String str, int i, int i2, LDValue lDValue, EvaluationReason evaluationReason, LDValue lDValue2, boolean z, Long l) {
            this.a.s(new mf0.j.b(System.currentTimeMillis(), str, lDContext, i, i2, lDValue, lDValue2, evaluationReason, null, z, l, false));
        }
    }

    v() {
    }

    @Override // jf0.g
    public LDValue b(jf0.c cVar) {
        return LDValue.c().f("allAttributesPrivate", this.a).b("diagnosticRecordingIntervalMillis", this.c).b("eventsCapacity", this.b).b("diagnosticRecordingIntervalMillis", this.c).b("eventsFlushIntervalMillis", this.d).a();
    }

    @Override // jf0.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public jf0.h a(jf0.c cVar) {
        return new a(new mf0.b(new mf0.q(this.a, this.b, null, this.c, s.o(cVar).p(), new mf0.e(i1.e(cVar), "/mobile/events/bulk", "/mobile/events/diagnostic", 0L, false, cVar.a()), 1, cVar.i().a(), this.d, cVar.k(), true, this.e, true), l0.b(), 5, cVar.a()));
    }
}
