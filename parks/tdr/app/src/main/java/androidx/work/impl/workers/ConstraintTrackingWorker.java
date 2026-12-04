package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.f;
import java.util.Collections;
import java.util.List;
import p019d2.l;
import p024e2.i;
import p039h2.c;
import p039h2.d;
import p059l2.p;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f13081k = l.f("ConstraintTrkngWrkr");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WorkerParameters f13082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Object f13083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    volatile boolean f13084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    androidx.work.impl.utils.futures.c<ListenableWorker.a> f13085i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ListenableWorker f13086j;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.u();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f13088a;

        b(f fVar) {
            this.f13088a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.f13083g) {
                try {
                    if (ConstraintTrackingWorker.this.f13084h) {
                        ConstraintTrackingWorker.this.t();
                    } else {
                        ConstraintTrackingWorker.this.f13085i.s(this.f13088a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f13082f = workerParameters;
        this.f13083g = new Object();
        this.f13084h = false;
        this.f13085i = androidx.work.impl.utils.futures.c.u();
    }

    @Override // p039h2.c
    public void b(List<String> list) {
        l.c().a(f13081k, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f13083g) {
            this.f13084h = true;
        }
    }

    @Override // androidx.work.ListenableWorker
    public p068n2.a h() {
        return i.p(a()).u();
    }

    @Override // androidx.work.ListenableWorker
    public boolean j() {
        ListenableWorker listenableWorker = this.f13086j;
        return listenableWorker != null && listenableWorker.j();
    }

    @Override // androidx.work.ListenableWorker
    public void m() {
        super.m();
        ListenableWorker listenableWorker = this.f13086j;
        if (listenableWorker == null || listenableWorker.k()) {
            return;
        }
        this.f13086j.q();
    }

    @Override // androidx.work.ListenableWorker
    public f<ListenableWorker.a> p() {
        c().execute(new a());
        return this.f13085i;
    }

    public WorkDatabase r() {
        return i.p(a()).t();
    }

    void s() {
        this.f13085i.q(ListenableWorker.a.a());
    }

    void t() {
        this.f13085i.q(ListenableWorker.a.b());
    }

    void u() {
        String strJ = g().j("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(strJ)) {
            l.c().b(f13081k, "No worker to delegate to.", new Throwable[0]);
            s();
            return;
        }
        ListenableWorker listenableWorkerB = i().b(a(), strJ, this.f13082f);
        this.f13086j = listenableWorkerB;
        if (listenableWorkerB == null) {
            l.c().a(f13081k, "No worker to delegate to.", new Throwable[0]);
            s();
            return;
        }
        p pVarE = r().D().e(e().toString());
        if (pVarE == null) {
            s();
            return;
        }
        d dVar = new d(a(), h(), this);
        dVar.d(Collections.singletonList(pVarE));
        if (!dVar.c(e().toString())) {
            l.c().a(f13081k, String.format("Constraints not met for delegate %s. Requesting retry.", strJ), new Throwable[0]);
            t();
            return;
        }
        l.c().a(f13081k, String.format("Constraints met for delegate %s", strJ), new Throwable[0]);
        try {
            f<ListenableWorker.a> fVarP = this.f13086j.p();
            fVarP.b(new b(fVarP), c());
        } catch (Throwable th) {
            l lVarC = l.c();
            String str = f13081k;
            lVarC.a(str, String.format("Delegated worker %s threw exception in startWork.", strJ), th);
            synchronized (this.f13083g) {
                try {
                    if (this.f13084h) {
                        l.c().a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                        t();
                    } else {
                        s();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p039h2.c
    public void f(List<String> list) {
    }
}
