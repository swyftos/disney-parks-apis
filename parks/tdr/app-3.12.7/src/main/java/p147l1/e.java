package p147l1;

import p042d1.A;
import p042d1.J;
import p042d1.K;
import p042d1.O;
import p042d1.r;

/* JADX INFO: compiled from: StartOffsetExtractorOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f47347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f47348b;

    /* JADX INFO: compiled from: StartOffsetExtractorOutput.java */
    class a extends A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ J f47349b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(J j10, J j11) {
            super(j10);
            this.f47349b = j11;
        }

        @Override // p042d1.A, p042d1.J
        public J.a d(long j10) {
            J.a aVarD = this.f47349b.d(j10);
            K k10 = aVarD.f32502a;
            K k11 = new K(k10.f32507a, k10.f32508b + e.this.f47347a);
            K k12 = aVarD.f32503b;
            return new J.a(k11, new K(k12.f32507a, k12.f32508b + e.this.f47347a));
        }
    }

    public e(long j10, r rVar) {
        this.f47347a = j10;
        this.f47348b = rVar;
    }

    @Override // p042d1.r
    public void k(J j10) {
        this.f47348b.k(new a(j10, j10));
    }

    @Override // p042d1.r
    public void n() {
        this.f47348b.n();
    }

    @Override // p042d1.r
    public O s(int i10, int i11) {
        return this.f47348b.s(i10, i11);
    }
}
