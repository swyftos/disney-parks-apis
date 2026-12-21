package androidx.camera.core;

import p300x.S;

/* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class j extends i {
    j() {
    }

    @Override // androidx.camera.core.i
    n d(S s10) {
        return s10.i();
    }

    @Override // androidx.camera.core.i
    void m(n nVar) {
        A.n.j(e(nVar), new a(nVar), p326z.a.a());
    }

    @Override // androidx.camera.core.i
    void g() {
    }

    /* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
    class a implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f16955a;

        a(n nVar) {
            this.f16955a = nVar;
        }

        @Override // A.c
        public void a(Throwable th) {
            this.f16955a.close();
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
