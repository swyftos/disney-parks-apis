package androidx.camera.core;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import p300x.S;

/* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class k extends i {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final Executor f16957t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f16958u = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    n f16959v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private b f16960w;

    /* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    static class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final WeakReference<k> f16963d;

        b(n nVar, k kVar) {
            super(nVar);
            this.f16963d = new WeakReference<>(kVar);
            a(new e.a() { // from class: androidx.camera.core.l
                @Override // androidx.camera.core.e.a
                public final void b(n nVar2) {
                    k.b.h(this.f16964a, nVar2);
                }
            });
        }

        public static /* synthetic */ void h(b bVar, n nVar) {
            final k kVar = bVar.f16963d.get();
            if (kVar != null) {
                kVar.f16957t.execute(new Runnable() { // from class: androidx.camera.core.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        kVar.x();
                    }
                });
            }
        }
    }

    k(Executor executor) {
        this.f16957t = executor;
    }

    @Override // androidx.camera.core.i
    n d(S s10) {
        return s10.c();
    }

    @Override // androidx.camera.core.i
    void g() {
        synchronized (this.f16958u) {
            try {
                n nVar = this.f16959v;
                if (nVar != null) {
                    nVar.close();
                    this.f16959v = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.i
    void m(n nVar) {
        synchronized (this.f16958u) {
            try {
                if (!this.f16726s) {
                    nVar.close();
                    return;
                }
                if (this.f16960w == null) {
                    b bVar = new b(nVar, this);
                    this.f16960w = bVar;
                    A.n.j(e(bVar), new a(bVar), p326z.a.a());
                } else {
                    if (nVar.K0().c() <= this.f16960w.K0().c()) {
                        nVar.close();
                    } else {
                        n nVar2 = this.f16959v;
                        if (nVar2 != null) {
                            nVar2.close();
                        }
                        this.f16959v = nVar;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x() {
        synchronized (this.f16958u) {
            try {
                this.f16960w = null;
                n nVar = this.f16959v;
                if (nVar != null) {
                    this.f16959v = null;
                    m(nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    class a implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f16961a;

        a(b bVar) {
            this.f16961a = bVar;
        }

        @Override // A.c
        public void a(Throwable th) {
            this.f16961a.close();
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
