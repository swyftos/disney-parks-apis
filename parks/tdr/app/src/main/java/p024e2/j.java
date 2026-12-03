package p024e2;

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
import p019d2.i;
import p019d2.l;
import p019d2.u;
import p059l2.p;
import p059l2.q;
import p059l2.t;
import p064m2.e;
import p064m2.m;
import p064m2.n;

/* JADX INFO: compiled from: WorkerWrapper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j implements Runnable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String f17229t = l.f("WorkerWrapper");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f17230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<e> f17232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WorkerParameters.a f17233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    p f17234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ListenableWorker f17235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    p068n2.a f17236g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.work.a f17238i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p054k2.a f17239j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WorkDatabase f17240k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private q f17241l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private p059l2.b f17242m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private t f17243n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<String> f17244o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f17245p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f17248s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ListenableWorker.a f17237h = ListenableWorker.a.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    androidx.work.impl.utils.futures.c<Boolean> f17246q = androidx.work.impl.utils.futures.c.u();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    f<ListenableWorker.a> f17247r = null;

    /* JADX INFO: compiled from: WorkerWrapper.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f17249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f17250b;

        a(f fVar, androidx.work.impl.utils.futures.c cVar) {
            this.f17249a = fVar;
            this.f17250b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f17249a.get();
                l.c().a(j.f17229t, String.format("Starting work for %s", j.this.f17234e.f18077c), new Throwable[0]);
                j jVar = j.this;
                jVar.f17247r = jVar.f17235f.p();
                this.f17250b.s(j.this.f17247r);
            } catch (Throwable th) {
                this.f17250b.r(th);
            }
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f17252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f17253b;

        b(androidx.work.impl.utils.futures.c cVar, String str) {
            this.f17252a = cVar;
            this.f17253b = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            try {
                ListenableWorker.a aVar = (ListenableWorker.a) this.f17252a.get();
                if (aVar == null) {
                    l.c().b(j.f17229t, String.format("%s returned a null result. Treating it as a failure.", j.this.f17234e.f18077c), new Throwable[0]);
                } else {
                    l.c().a(j.f17229t, String.format("%s returned a %s result.", j.this.f17234e.f18077c, aVar), new Throwable[0]);
                    j.this.f17237h = aVar;
                }
            } catch (InterruptedException | ExecutionException e5) {
                l.c().b(j.f17229t, String.format("%s failed because it threw an exception/error", this.f17253b), e5);
            } catch (CancellationException e6) {
                l.c().d(j.f17229t, String.format("%s was cancelled", this.f17253b), e6);
            } finally {
                j.this.f();
            }
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f17255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ListenableWorker f17256b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        p054k2.a f17257c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        p068n2.a f17258d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.work.a f17259e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        WorkDatabase f17260f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f17261g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        List<e> f17262h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        WorkerParameters.a f17263i = new WorkerParameters.a();

        public c(Context context, androidx.work.a aVar, p068n2.a aVar2, p054k2.a aVar3, WorkDatabase workDatabase, String str) {
            this.f17255a = context.getApplicationContext();
            this.f17258d = aVar2;
            this.f17257c = aVar3;
            this.f17259e = aVar;
            this.f17260f = workDatabase;
            this.f17261g = str;
        }

        public j a() {
            return new j(this);
        }

        public c b(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f17263i = aVar;
            }
            return this;
        }

        public c c(List<e> list) {
            this.f17262h = list;
            return this;
        }
    }

    j(c cVar) {
        this.f17230a = cVar.f17255a;
        this.f17236g = cVar.f17258d;
        this.f17239j = cVar.f17257c;
        this.f17231b = cVar.f17261g;
        this.f17232c = cVar.f17262h;
        this.f17233d = cVar.f17263i;
        this.f17235f = cVar.f17256b;
        this.f17238i = cVar.f17259e;
        WorkDatabase workDatabase = cVar.f17260f;
        this.f17240k = workDatabase;
        this.f17241l = workDatabase.D();
        this.f17242m = this.f17240k.v();
        this.f17243n = this.f17240k.E();
    }

    private String a(List<String> list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.f17231b);
        sb.append(", tags={ ");
        boolean z4 = true;
        for (String str : list) {
            if (z4) {
                z4 = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        return sb.toString();
    }

    private void c(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            l.c().d(f17229t, String.format("Worker result SUCCESS for %s", this.f17245p), new Throwable[0]);
            if (this.f17234e.d()) {
                h();
                return;
            } else {
                m();
                return;
            }
        }
        if (aVar instanceof ListenableWorker.a.b) {
            l.c().d(f17229t, String.format("Worker result RETRY for %s", this.f17245p), new Throwable[0]);
            g();
            return;
        }
        l.c().d(f17229t, String.format("Worker result FAILURE for %s", this.f17245p), new Throwable[0]);
        if (this.f17234e.d()) {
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
            if (this.f17241l.d(str2) != u.a.CANCELLED) {
                this.f17241l.n(u.a.FAILED, str2);
            }
            linkedList.addAll(this.f17242m.a(str2));
        }
    }

    private void g() {
        this.f17240k.c();
        try {
            this.f17241l.n(u.a.ENQUEUED, this.f17231b);
            this.f17241l.t(this.f17231b, System.currentTimeMillis());
            this.f17241l.i(this.f17231b, -1L);
            this.f17240k.t();
        } finally {
            this.f17240k.g();
            i(true);
        }
    }

    private void h() {
        this.f17240k.c();
        try {
            this.f17241l.t(this.f17231b, System.currentTimeMillis());
            this.f17241l.n(u.a.ENQUEUED, this.f17231b);
            this.f17241l.q(this.f17231b);
            this.f17241l.i(this.f17231b, -1L);
            this.f17240k.t();
        } finally {
            this.f17240k.g();
            i(false);
        }
    }

    private void i(boolean z4) {
        ListenableWorker listenableWorker;
        this.f17240k.c();
        try {
            if (!this.f17240k.D().p()) {
                e.a(this.f17230a, RescheduleReceiver.class, false);
            }
            if (z4) {
                this.f17241l.n(u.a.ENQUEUED, this.f17231b);
                this.f17241l.i(this.f17231b, -1L);
            }
            if (this.f17234e != null && (listenableWorker = this.f17235f) != null && listenableWorker.j()) {
                this.f17239j.b(this.f17231b);
            }
            this.f17240k.t();
            this.f17240k.g();
            this.f17246q.q(Boolean.valueOf(z4));
        } catch (Throwable th) {
            this.f17240k.g();
            throw th;
        }
    }

    private void j() {
        u.a aVarD = this.f17241l.d(this.f17231b);
        if (aVarD == u.a.RUNNING) {
            l.c().a(f17229t, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f17231b), new Throwable[0]);
            i(true);
        } else {
            l.c().a(f17229t, String.format("Status for %s is %s; not doing any work", this.f17231b, aVarD), new Throwable[0]);
            i(false);
        }
    }

    private void k() {
        androidx.work.b bVarB;
        if (n()) {
            return;
        }
        this.f17240k.c();
        try {
            p pVarE = this.f17241l.e(this.f17231b);
            this.f17234e = pVarE;
            if (pVarE == null) {
                l.c().b(f17229t, String.format("Didn't find WorkSpec for id %s", this.f17231b), new Throwable[0]);
                i(false);
                this.f17240k.t();
                this.f17240k.g();
                return;
            }
            if (pVarE.f18076b != u.a.ENQUEUED) {
                j();
                this.f17240k.t();
                l.c().a(f17229t, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f17234e.f18077c), new Throwable[0]);
                this.f17240k.g();
                return;
            }
            if (pVarE.d() || this.f17234e.c()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                p pVar = this.f17234e;
                if (pVar.f18088n != 0 && jCurrentTimeMillis < pVar.a()) {
                    l.c().a(f17229t, String.format("Delaying execution for %s because it is being executed before schedule.", this.f17234e.f18077c), new Throwable[0]);
                    i(true);
                    this.f17240k.t();
                    this.f17240k.g();
                    return;
                }
            }
            this.f17240k.t();
            this.f17240k.g();
            if (this.f17234e.d()) {
                bVarB = this.f17234e.f18079e;
            } else {
                i iVarB = this.f17238i.f().b(this.f17234e.f18078d);
                if (iVarB == null) {
                    l.c().b(f17229t, String.format("Could not create Input Merger %s", this.f17234e.f18078d), new Throwable[0]);
                    l();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f17234e.f18079e);
                    arrayList.addAll(this.f17241l.f(this.f17231b));
                    bVarB = iVarB.b(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f17231b), bVarB, this.f17244o, this.f17233d, this.f17234e.f18085k, this.f17238i.e(), this.f17236g, this.f17238i.m(), new n(this.f17240k, this.f17236g), new m(this.f17240k, this.f17239j, this.f17236g));
            if (this.f17235f == null) {
                this.f17235f = this.f17238i.m().b(this.f17230a, this.f17234e.f18077c, workerParameters);
            }
            ListenableWorker listenableWorker = this.f17235f;
            if (listenableWorker == null) {
                l.c().b(f17229t, String.format("Could not create Worker %s", this.f17234e.f18077c), new Throwable[0]);
                l();
                return;
            }
            if (listenableWorker.l()) {
                l.c().b(f17229t, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f17234e.f18077c), new Throwable[0]);
                l();
                return;
            }
            this.f17235f.o();
            if (!o()) {
                j();
                return;
            }
            if (n()) {
                return;
            }
            androidx.work.impl.utils.futures.c cVarU = androidx.work.impl.utils.futures.c.u();
            p064m2.l lVar = new p064m2.l(this.f17230a, this.f17234e, this.f17235f, workerParameters.b(), this.f17236g);
            this.f17236g.a().execute(lVar);
            f<Void> fVarA = lVar.a();
            fVarA.b(new a(fVarA, cVarU), this.f17236g.a());
            cVarU.b(new b(cVarU, this.f17245p), this.f17236g.c());
        } catch (Throwable th) {
            this.f17240k.g();
            throw th;
        }
    }

    private void m() {
        this.f17240k.c();
        try {
            this.f17241l.n(u.a.SUCCEEDED, this.f17231b);
            this.f17241l.l(this.f17231b, ((ListenableWorker.a.c) this.f17237h).e());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : this.f17242m.a(this.f17231b)) {
                if (this.f17241l.d(str) == u.a.BLOCKED && this.f17242m.b(str)) {
                    l.c().d(f17229t, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.f17241l.n(u.a.ENQUEUED, str);
                    this.f17241l.t(str, jCurrentTimeMillis);
                }
            }
            this.f17240k.t();
        } finally {
            this.f17240k.g();
            i(false);
        }
    }

    private boolean n() {
        if (!this.f17248s) {
            return false;
        }
        l.c().a(f17229t, String.format("Work interrupted for %s", this.f17245p), new Throwable[0]);
        u.a aVarD = this.f17241l.d(this.f17231b);
        if (aVarD == null) {
            i(false);
        } else {
            i(!aVarD.a());
        }
        return true;
    }

    private boolean o() {
        boolean z4;
        this.f17240k.c();
        try {
            if (this.f17241l.d(this.f17231b) == u.a.ENQUEUED) {
                this.f17241l.n(u.a.RUNNING, this.f17231b);
                this.f17241l.s(this.f17231b);
                z4 = true;
            } else {
                z4 = false;
            }
            this.f17240k.t();
            return z4;
        } finally {
            this.f17240k.g();
        }
    }

    public f<Boolean> b() {
        return this.f17246q;
    }

    public void d() {
        boolean zIsDone;
        this.f17248s = true;
        n();
        f<ListenableWorker.a> fVar = this.f17247r;
        if (fVar != null) {
            zIsDone = fVar.isDone();
            this.f17247r.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = this.f17235f;
        if (listenableWorker != null && !zIsDone) {
            listenableWorker.q();
        } else {
            l.c().a(f17229t, String.format("WorkSpec %s is already done. Not interrupting.", this.f17234e), new Throwable[0]);
        }
    }

    void f() {
        if (!n()) {
            this.f17240k.c();
            try {
                u.a aVarD = this.f17241l.d(this.f17231b);
                this.f17240k.C().delete(this.f17231b);
                if (aVarD == null) {
                    i(false);
                } else if (aVarD == u.a.RUNNING) {
                    c(this.f17237h);
                } else if (!aVarD.a()) {
                    g();
                }
                this.f17240k.t();
                this.f17240k.g();
            } catch (Throwable th) {
                this.f17240k.g();
                throw th;
            }
        }
        List<e> list = this.f17232c;
        if (list != null) {
            Iterator<e> it = list.iterator();
            while (it.hasNext()) {
                it.next().a(this.f17231b);
            }
            f.b(this.f17238i, this.f17240k, this.f17232c);
        }
    }

    void l() {
        this.f17240k.c();
        try {
            e(this.f17231b);
            this.f17241l.l(this.f17231b, ((ListenableWorker.a.C0133a) this.f17237h).e());
            this.f17240k.t();
        } finally {
            this.f17240k.g();
            i(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List<String> listB = this.f17243n.b(this.f17231b);
        this.f17244o = listB;
        this.f17245p = a(listB);
        k();
    }
}
