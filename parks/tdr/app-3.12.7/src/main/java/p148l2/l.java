package p148l2;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.impl.utils.futures.c;
import p030c2.f;
import p030c2.g;
import p134k2.p;

/* JADX INFO: compiled from: WorkForegroundRunnable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class l implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f47389g = p030c2.l.f("WorkForegroundRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c<Void> f47390a = c.u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Context f47391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final p f47392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ListenableWorker f47393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final g f47394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final p161m2.a f47395f;

    /* JADX INFO: compiled from: WorkForegroundRunnable.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f47396a;

        a(c cVar) {
            this.f47396a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f47396a.s(l.this.f47393d.d());
        }
    }

    /* JADX INFO: compiled from: WorkForegroundRunnable.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f47398a;

        b(c cVar) {
            this.f47398a = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                f fVar = (f) this.f47398a.get();
                if (fVar == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", l.this.f47392c.f47039c));
                }
                p030c2.l.c().a(l.f47389g, String.format("Updating notification for %s", l.this.f47392c.f47039c), new Throwable[0]);
                l.this.f47393d.n(true);
                l lVar = l.this;
                lVar.f47390a.s(lVar.f47394e.a(lVar.f47391b, lVar.f47393d.e(), fVar));
            } catch (Throwable th) {
                l.this.f47390a.r(th);
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public l(Context context, p pVar, ListenableWorker listenableWorker, g gVar, p161m2.a aVar) {
        this.f47391b = context;
        this.f47392c = pVar;
        this.f47393d = listenableWorker;
        this.f47394e = gVar;
        this.f47395f = aVar;
    }

    public com.google.common.util.concurrent.f<Void> a() {
        return this.f47390a;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public void run() {
        if (!this.f47392c.f47053q || p106i0.a.b()) {
            this.f47390a.q(null);
            return;
        }
        c cVarU = c.u();
        this.f47395f.a().execute(new a(cVarU));
        cVarU.i(new b(cVarU), this.f47395f.a());
    }
}
