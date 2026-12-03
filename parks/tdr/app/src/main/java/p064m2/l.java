package p064m2;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.impl.utils.futures.c;
import p019d2.f;
import p019d2.g;
import p059l2.p;

/* JADX INFO: compiled from: WorkForegroundRunnable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f18267g = p019d2.l.f("WorkForegroundRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final c<Void> f18268a = c.u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Context f18269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final p f18270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ListenableWorker f18271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final g f18272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final p068n2.a f18273f;

    /* JADX INFO: compiled from: WorkForegroundRunnable.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f18274a;

        a(c cVar) {
            this.f18274a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18274a.s(l.this.f18271d.d());
        }
    }

    /* JADX INFO: compiled from: WorkForegroundRunnable.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f18276a;

        b(c cVar) {
            this.f18276a = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                f fVar = (f) this.f18276a.get();
                if (fVar == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", l.this.f18270c.f18077c));
                }
                p019d2.l.c().a(l.f18267g, String.format("Updating notification for %s", l.this.f18270c.f18077c), new Throwable[0]);
                l.this.f18271d.n(true);
                l lVar = l.this;
                lVar.f18268a.s(lVar.f18272e.a(lVar.f18269b, lVar.f18271d.e(), fVar));
            } catch (Throwable th) {
                l.this.f18268a.r(th);
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public l(Context context, p pVar, ListenableWorker listenableWorker, g gVar, p068n2.a aVar) {
        this.f18269b = context;
        this.f18270c = pVar;
        this.f18271d = listenableWorker;
        this.f18272e = gVar;
        this.f18273f = aVar;
    }

    public com.google.common.util.concurrent.f<Void> a() {
        return this.f18268a;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public void run() {
        if (!this.f18270c.f18091q || p047j0.a.b()) {
            this.f18268a.q(null);
            return;
        }
        c cVarU = c.u();
        this.f18273f.a().execute(new a(cVarU));
        cVarU.b(new b(cVarU), this.f18273f.a());
    }
}
