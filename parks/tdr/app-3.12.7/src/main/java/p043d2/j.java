package p043d2;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import com.google.common.util.concurrent.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p030c2.i;
import p030c2.l;
import p030c2.u;
import p134k2.p;
import p134k2.q;
import p134k2.t;
import p148l2.e;
import p148l2.m;
import p148l2.n;

/* JADX INFO: compiled from: WorkerWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j implements Runnable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String f32736t = l.f("WorkerWrapper");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f32737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f32738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<e> f32739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WorkerParameters.a f32740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    p f32741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ListenableWorker f32742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    p161m2.a f32743g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.work.a f32745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p121j2.a f32746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WorkDatabase f32747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private q f32748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private p134k2.b f32749m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private t f32750n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<String> f32751o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f32752p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f32755s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ListenableWorker.a f32744h = ListenableWorker.a.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    androidx.work.impl.utils.futures.c<Boolean> f32753q = androidx.work.impl.utils.futures.c.u();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    f<ListenableWorker.a> f32754r = null;

    /* JADX INFO: compiled from: WorkerWrapper.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f32756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f32757b;

        a(f fVar, androidx.work.impl.utils.futures.c cVar) {
            this.f32756a = fVar;
            this.f32757b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f32756a.get();
                l.c().a(j.f32736t, String.format("Starting work for %s", j.this.f32741e.f47039c), new Throwable[0]);
                j jVar = j.this;
                jVar.f32754r = jVar.f32742f.p();
                this.f32757b.s(j.this.f32754r);
            } catch (Throwable th) {
                this.f32757b.r(th);
            }
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f32759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f32760b;

        b(androidx.work.impl.utils.futures.c cVar, String str) {
            this.f32759a = cVar;
            this.f32760b = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            try {
                ListenableWorker.a aVar = (ListenableWorker.a) this.f32759a.get();
                if (aVar == null) {
                    l.c().b(j.f32736t, String.format("%s returned a null result. Treating it as a failure.", j.this.f32741e.f47039c), new Throwable[0]);
                } else {
                    l.c().a(j.f32736t, String.format("%s returned a %s result.", j.this.f32741e.f47039c, aVar), new Throwable[0]);
                    j.this.f32744h = aVar;
                }
            } catch (InterruptedException | ExecutionException e10) {
                l.c().b(j.f32736t, String.format("%s failed because it threw an exception/error", this.f32760b), e10);
            } catch (CancellationException e11) {
                l.c().d(j.f32736t, String.format("%s was cancelled", this.f32760b), e11);
            } finally {
                j.this.f();
            }
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f32762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ListenableWorker f32763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        p121j2.a f32764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        p161m2.a f32765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.work.a f32766e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        WorkDatabase f32767f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f32768g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        List<e> f32769h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        WorkerParameters.a f32770i = new WorkerParameters.a();

        public c(Context context, androidx.work.a aVar, p161m2.a aVar2, p121j2.a aVar3, WorkDatabase workDatabase, String str) {
            this.f32762a = context.getApplicationContext();
            this.f32765d = aVar2;
            this.f32764c = aVar3;
            this.f32766e = aVar;
            this.f32767f = workDatabase;
            this.f32768g = str;
        }

        public j a() {
            return new j(this);
        }

        public c b(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f32770i = aVar;
            }
            return this;
        }

        public c c(List<e> list) {
            this.f32769h = list;
            return this;
        }
    }

    j(c cVar) {
        this.f32737a = cVar.f32762a;
        this.f32743g = cVar.f32765d;
        this.f32746j = cVar.f32764c;
        this.f32738b = cVar.f32768g;
        this.f32739c = cVar.f32769h;
        this.f32740d = cVar.f32770i;
        this.f32742f = cVar.f32763b;
        this.f32745i = cVar.f32766e;
        WorkDatabase workDatabase = cVar.f32767f;
        this.f32747k = workDatabase;
        this.f32748l = workDatabase.D();
        this.f32749m = this.f32747k.v();
        this.f32750n = this.f32747k.E();
    }

    private String a(List<String> list) {
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        sb2.append(this.f32738b);
        sb2.append(", tags={ ");
        boolean z10 = true;
        for (String str : list) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        sb2.append(" } ]");
        return sb2.toString();
    }

    private void c(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            l.c().d(f32736t, String.format("Worker result SUCCESS for %s", this.f32752p), new Throwable[0]);
            if (this.f32741e.d()) {
                h();
                return;
            } else {
                m();
                return;
            }
        }
        if (aVar instanceof ListenableWorker.a.b) {
            l.c().d(f32736t, String.format("Worker result RETRY for %s", this.f32752p), new Throwable[0]);
            g();
            return;
        }
        l.c().d(f32736t, String.format("Worker result FAILURE for %s", this.f32752p), new Throwable[0]);
        if (this.f32741e.d()) {
            h();
        } else {
            l();
        }
    }

    private void e(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f32748l.e(str2) != u.a.CANCELLED) {
                this.f32748l.c(u.a.FAILED, str2);
            }
            linkedList.addAll(this.f32749m.a(str2));
        }
    }

    private void g() {
        this.f32747k.c();
        try {
            this.f32748l.c(u.a.ENQUEUED, this.f32738b);
            this.f32748l.t(this.f32738b, System.currentTimeMillis());
            this.f32748l.j(this.f32738b, -1L);
            this.f32747k.t();
        } finally {
            this.f32747k.g();
            i(true);
        }
    }

    private void h() {
        this.f32747k.c();
        try {
            this.f32748l.t(this.f32738b, System.currentTimeMillis());
            this.f32748l.c(u.a.ENQUEUED, this.f32738b);
            this.f32748l.p(this.f32738b);
            this.f32748l.j(this.f32738b, -1L);
            this.f32747k.t();
        } finally {
            this.f32747k.g();
            i(false);
        }
    }

    private void i(boolean z10) {
        ListenableWorker listenableWorker;
        this.f32747k.c();
        try {
            if (!this.f32747k.D().o()) {
                e.a(this.f32737a, RescheduleReceiver.class, false);
            }
            if (z10) {
                this.f32748l.c(u.a.ENQUEUED, this.f32738b);
                this.f32748l.j(this.f32738b, -1L);
            }
            if (this.f32741e != null && (listenableWorker = this.f32742f) != null && listenableWorker.j()) {
                this.f32746j.a(this.f32738b);
            }
            this.f32747k.t();
            this.f32747k.g();
            this.f32753q.q(Boolean.valueOf(z10));
        } catch (Throwable th) {
            this.f32747k.g();
            throw th;
        }
    }

    private void j() {
        u.a aVarE = this.f32748l.e(this.f32738b);
        if (aVarE == u.a.RUNNING) {
            l.c().a(f32736t, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f32738b), new Throwable[0]);
            i(true);
        } else {
            l.c().a(f32736t, String.format("Status for %s is %s; not doing any work", this.f32738b, aVarE), new Throwable[0]);
            i(false);
        }
    }

    private void k() {
        androidx.work.b bVarB;
        if (n()) {
            return;
        }
        this.f32747k.c();
        try {
            p pVarF = this.f32748l.f(this.f32738b);
            this.f32741e = pVarF;
            if (pVarF == null) {
                l.c().b(f32736t, String.format("Didn't find WorkSpec for id %s", this.f32738b), new Throwable[0]);
                i(false);
                this.f32747k.t();
                this.f32747k.g();
                return;
            }
            if (pVarF.f47038b != u.a.ENQUEUED) {
                j();
                this.f32747k.t();
                l.c().a(f32736t, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f32741e.f47039c), new Throwable[0]);
                this.f32747k.g();
                return;
            }
            if (pVarF.d() || this.f32741e.c()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                p pVar = this.f32741e;
                if (pVar.f47050n != 0 && jCurrentTimeMillis < pVar.a()) {
                    l.c().a(f32736t, String.format("Delaying execution for %s because it is being executed before schedule.", this.f32741e.f47039c), new Throwable[0]);
                    i(true);
                    this.f32747k.t();
                    this.f32747k.g();
                    return;
                }
            }
            this.f32747k.t();
            this.f32747k.g();
            if (this.f32741e.d()) {
                bVarB = this.f32741e.f47041e;
            } else {
                i iVarB = this.f32745i.f().b(this.f32741e.f47040d);
                if (iVarB == null) {
                    l.c().b(f32736t, String.format("Could not create Input Merger %s", this.f32741e.f47040d), new Throwable[0]);
                    l();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f32741e.f47041e);
                    arrayList.addAll(this.f32748l.g(this.f32738b));
                    bVarB = iVarB.b(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f32738b), bVarB, this.f32751o, this.f32740d, this.f32741e.f47047k, this.f32745i.e(), this.f32743g, this.f32745i.m(), new n(this.f32747k, this.f32743g), new m(this.f32747k, this.f32746j, this.f32743g));
            if (this.f32742f == null) {
                this.f32742f = this.f32745i.m().b(this.f32737a, this.f32741e.f47039c, workerParameters);
            }
            ListenableWorker listenableWorker = this.f32742f;
            if (listenableWorker == null) {
                l.c().b(f32736t, String.format("Could not create Worker %s", this.f32741e.f47039c), new Throwable[0]);
                l();
                return;
            }
            if (listenableWorker.l()) {
                l.c().b(f32736t, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f32741e.f47039c), new Throwable[0]);
                l();
                return;
            }
            this.f32742f.o();
            if (!o()) {
                j();
                return;
            }
            if (n()) {
                return;
            }
            androidx.work.impl.utils.futures.c cVarU = androidx.work.impl.utils.futures.c.u();
            p148l2.l lVar = new p148l2.l(this.f32737a, this.f32741e, this.f32742f, workerParameters.b(), this.f32743g);
            this.f32743g.a().execute(lVar);
            f<Void> fVarA = lVar.a();
            fVarA.i(new a(fVarA, cVarU), this.f32743g.a());
            cVarU.i(new b(cVarU, this.f32752p), this.f32743g.c());
        } catch (Throwable th) {
            this.f32747k.g();
            throw th;
        }
    }

    private void m() {
        this.f32747k.c();
        try {
            this.f32748l.c(u.a.SUCCEEDED, this.f32738b);
            this.f32748l.m(this.f32738b, ((ListenableWorker.a.c) this.f32744h).e());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : this.f32749m.a(this.f32738b)) {
                if (this.f32748l.e(str) == u.a.BLOCKED && this.f32749m.b(str)) {
                    l.c().d(f32736t, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.f32748l.c(u.a.ENQUEUED, str);
                    this.f32748l.t(str, jCurrentTimeMillis);
                }
            }
            this.f32747k.t();
        } finally {
            this.f32747k.g();
            i(false);
        }
    }

    private boolean n() {
        if (!this.f32755s) {
            return false;
        }
        l.c().a(f32736t, String.format("Work interrupted for %s", this.f32752p), new Throwable[0]);
        u.a aVarE = this.f32748l.e(this.f32738b);
        if (aVarE == null) {
            i(false);
        } else {
            i(!aVarE.a());
        }
        return true;
    }

    private boolean o() {
        boolean z10;
        this.f32747k.c();
        try {
            if (this.f32748l.e(this.f32738b) == u.a.ENQUEUED) {
                this.f32748l.c(u.a.RUNNING, this.f32738b);
                this.f32748l.s(this.f32738b);
                z10 = true;
            } else {
                z10 = false;
            }
            this.f32747k.t();
            return z10;
        } finally {
            this.f32747k.g();
        }
    }

    public f<Boolean> b() {
        return this.f32753q;
    }

    public void d() {
        boolean zIsDone;
        this.f32755s = true;
        n();
        f<ListenableWorker.a> fVar = this.f32754r;
        if (fVar != null) {
            zIsDone = fVar.isDone();
            this.f32754r.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = this.f32742f;
        if (listenableWorker != null && !zIsDone) {
            listenableWorker.q();
        } else {
            l.c().a(f32736t, String.format("WorkSpec %s is already done. Not interrupting.", this.f32741e), new Throwable[0]);
        }
    }

    void f() {
        if (!n()) {
            this.f32747k.c();
            try {
                u.a aVarE = this.f32748l.e(this.f32738b);
                this.f32747k.C().delete(this.f32738b);
                if (aVarE == null) {
                    i(false);
                } else if (aVarE == u.a.RUNNING) {
                    c(this.f32744h);
                } else if (!aVarE.a()) {
                    g();
                }
                this.f32747k.t();
                this.f32747k.g();
            } catch (Throwable th) {
                this.f32747k.g();
                throw th;
            }
        }
        List<e> list = this.f32739c;
        if (list != null) {
            Iterator<e> it = list.iterator();
            while (it.hasNext()) {
                it.next().c(this.f32738b);
            }
            f.b(this.f32745i, this.f32747k, this.f32739c);
        }
    }

    void l() {
        this.f32747k.c();
        try {
            e(this.f32738b);
            this.f32748l.m(this.f32738b, ((ListenableWorker.a.C0249a) this.f32744h).e());
            this.f32747k.t();
        } finally {
            this.f32747k.g();
            i(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List<String> listA = this.f32750n.a(this.f32738b);
        this.f32751o = listA;
        this.f32752p = a(listA);
        k();
    }
}
