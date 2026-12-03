package androidx.camera.core;

import p112x.S;

/* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class j extends i {
    j() {
    }

    @Override // androidx.camera.core.i
    n d(S s5) {
        return s5.i();
    }

    @Override // androidx.camera.core.i
    void m(n nVar) {
        A.n.j(e(nVar), new a(nVar), p122z.a.a());
    }

    @Override // androidx.camera.core.i
    void g() {
    }

    /* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
    class a implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f7603a;

        a(n nVar) {
            this.f7603a = nVar;
        }

        @Override // A.c
        public void a(Throwable th) {
            this.f7603a.close();
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
        }
    }
}
