package p063m1;

import p023e1.A;
import p023e1.J;
import p023e1.K;
import p023e1.O;
import p023e1.r;

/* JADX INFO: compiled from: StartOffsetExtractorOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f18226b;

    /* JADX INFO: compiled from: StartOffsetExtractorOutput.java */
    class a extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ J f18227b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(J j5, J j6) {
            super(j5);
            this.f18227b = j6;
        }

        @Override // p023e1.A, p023e1.J
        public J.a d(long j5) {
            J.a aVarD = this.f18227b.d(j5);
            K k5 = aVarD.f16995a;
            K k6 = new K(k5.f17000a, k5.f17001b + e.this.f18225a);
            K k7 = aVarD.f16996b;
            return new J.a(k6, new K(k7.f17000a, k7.f17001b + e.this.f18225a));
        }
    }

    public e(long j5, r rVar) {
        this.f18225a = j5;
        this.f18226b = rVar;
    }

    @Override // p023e1.r
    public void n() {
        this.f18226b.n();
    }

    @Override // p023e1.r
    public void q(J j5) {
        this.f18226b.q(new a(j5, j5));
    }

    @Override // p023e1.r
    public O s(int i5, int i6) {
        return this.f18226b.s(i5, i6);
    }
}
