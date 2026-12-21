package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.f;
import java.util.Collections;
import java.util.List;
import p030c2.l;
import p043d2.i;
import p082g2.c;
import p082g2.d;
import p134k2.p;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f22433k = l.f("ConstraintTrkngWrkr");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WorkerParameters f22434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Object f22435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    volatile boolean f22436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    androidx.work.impl.utils.futures.c<ListenableWorker.a> f22437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ListenableWorker f22438j;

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
        final /* synthetic */ f f22440a;

        b(f fVar) {
            this.f22440a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.f22435g) {
                try {
                    if (ConstraintTrackingWorker.this.f22436h) {
                        ConstraintTrackingWorker.this.t();
                    } else {
                        ConstraintTrackingWorker.this.f22437i.s(this.f22440a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f22434f = workerParameters;
        this.f22435g = new Object();
        this.f22436h = false;
        this.f22437i = androidx.work.impl.utils.futures.c.u();
    }

    @Override // p082g2.c
    public void b(List<String> list) {
        l.c().a(f22433k, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f22435g) {
            this.f22436h = true;
        }
    }

    @Override // androidx.work.ListenableWorker
    public p161m2.a h() {
        return i.p(a()).u();
    }

    @Override // androidx.work.ListenableWorker
    public boolean j() {
        ListenableWorker listenableWorker = this.f22438j;
        return listenableWorker != null && listenableWorker.j();
    }

    @Override // androidx.work.ListenableWorker
    public void m() {
        super.m();
        ListenableWorker listenableWorker = this.f22438j;
        if (listenableWorker == null || listenableWorker.k()) {
            return;
        }
        this.f22438j.q();
    }

    @Override // androidx.work.ListenableWorker
    public f<ListenableWorker.a> p() {
        c().execute(new a());
        return this.f22437i;
    }

    public WorkDatabase r() {
        return i.p(a()).t();
    }

    void s() {
        this.f22437i.q(ListenableWorker.a.a());
    }

    void t() {
        this.f22437i.q(ListenableWorker.a.b());
    }

    void u() {
        String strJ = g().j("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(strJ)) {
            l.c().b(f22433k, "No worker to delegate to.", new Throwable[0]);
            s();
            return;
        }
        ListenableWorker listenableWorkerB = i().b(a(), strJ, this.f22434f);
        this.f22438j = listenableWorkerB;
        if (listenableWorkerB == null) {
            l.c().a(f22433k, "No worker to delegate to.", new Throwable[0]);
            s();
            return;
        }
        p pVarF = r().D().f(e().toString());
        if (pVarF == null) {
            s();
            return;
        }
        d dVar = new d(a(), h(), this);
        dVar.d(Collections.singletonList(pVarF));
        if (!dVar.c(e().toString())) {
            l.c().a(f22433k, String.format("Constraints not met for delegate %s. Requesting retry.", strJ), new Throwable[0]);
            t();
            return;
        }
        l.c().a(f22433k, String.format("Constraints met for delegate %s", strJ), new Throwable[0]);
        try {
            f<ListenableWorker.a> fVarP = this.f22438j.p();
            fVarP.i(new b(fVarP), c());
        } catch (Throwable th) {
            l lVarC = l.c();
            String str = f22433k;
            lVarC.a(str, String.format("Delegated worker %s threw exception in startWork.", strJ), th);
            synchronized (this.f22435g) {
                try {
                    if (this.f22436h) {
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

    @Override // p082g2.c
    public void f(List<String> list) {
    }
}
