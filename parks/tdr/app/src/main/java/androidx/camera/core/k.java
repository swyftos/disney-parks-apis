package androidx.camera.core;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import p112x.S;

/* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class k extends i {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final Executor f7605t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f7606u = new Object();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    n f7607v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private b f7608w;

    /* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    static class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final WeakReference<k> f7611d;

        b(n nVar, k kVar) {
            super(nVar);
            this.f7611d = new WeakReference<>(kVar);
            a(new e.a() { // from class: androidx.camera.core.l
                @Override // androidx.camera.core.e.a
                public final void b(n nVar2) {
                    k.b.h(this.f7612a, nVar2);
                }
            });
        }

        public static /* synthetic */ void h(b bVar, n nVar) {
            final k kVar = bVar.f7611d.get();
            if (kVar != null) {
                kVar.f7605t.execute(new Runnable() { // from class: androidx.camera.core.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        kVar.x();
                    }
                });
            }
        }
    }

    k(Executor executor) {
        this.f7605t = executor;
    }

    @Override // androidx.camera.core.i
    n d(S s5) {
        return s5.c();
    }

    @Override // androidx.camera.core.i
    void g() {
        synchronized (this.f7606u) {
            try {
                n nVar = this.f7607v;
                if (nVar != null) {
                    nVar.close();
                    this.f7607v = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.i
    void m(n nVar) {
        synchronized (this.f7606u) {
            try {
                if (!this.f7374s) {
                    nVar.close();
                    return;
                }
                if (this.f7608w == null) {
                    b bVar = new b(nVar, this);
                    this.f7608w = bVar;
                    A.n.j(e(bVar), new a(bVar), p122z.a.a());
                } else {
                    if (nVar.J0().c() <= this.f7608w.J0().c()) {
                        nVar.close();
                    } else {
                        n nVar2 = this.f7607v;
                        if (nVar2 != null) {
                            nVar2.close();
                        }
                        this.f7607v = nVar;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x() {
        synchronized (this.f7606u) {
            try {
                this.f7608w = null;
                n nVar = this.f7607v;
                if (nVar != null) {
                    this.f7607v = null;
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
        final /* synthetic */ b f7609a;

        a(b bVar) {
            this.f7609a = bVar;
        }

        @Override // A.c
        public void a(Throwable th) {
            this.f7609a.close();
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
        }
    }
}
