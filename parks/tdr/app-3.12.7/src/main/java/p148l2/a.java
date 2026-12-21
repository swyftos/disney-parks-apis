package p148l2;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import p030c2.o;
import p030c2.u;
import p043d2.c;
import p043d2.e;
import p043d2.f;
import p043d2.i;
import p134k2.q;

/* JADX INFO: compiled from: CancelWorkRunnable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f47354a = new c();

    /* JADX INFO: renamed from: l2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelWorkRunnable.java */
    class C0441a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f47355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UUID f47356c;

        C0441a(i iVar, UUID uuid) {
            this.f47355b = iVar;
            this.f47356c = uuid;
        }

        @Override // p148l2.a
        void g() {
            WorkDatabase workDatabaseT = this.f47355b.t();
            workDatabaseT.c();
            try {
                a(this.f47355b, this.f47356c.toString());
                workDatabaseT.t();
                workDatabaseT.g();
                f(this.f47355b);
            } catch (Throwable th) {
                workDatabaseT.g();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: CancelWorkRunnable.java */
    class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f47357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f47358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f47359d;

        b(i iVar, String str, boolean z10) {
            this.f47357b = iVar;
            this.f47358c = str;
            this.f47359d = z10;
        }

        @Override // p148l2.a
        void g() {
            WorkDatabase workDatabaseT = this.f47357b.t();
            workDatabaseT.c();
            try {
                Iterator<String> it = workDatabaseT.D().d(this.f47358c).iterator();
                while (it.hasNext()) {
                    a(this.f47357b, it.next());
                }
                workDatabaseT.t();
                workDatabaseT.g();
                if (this.f47359d) {
                    f(this.f47357b);
                }
            } catch (Throwable th) {
                workDatabaseT.g();
                throw th;
            }
        }
    }

    public static a b(UUID uuid, i iVar) {
        return new C0441a(iVar, uuid);
    }

    public static a c(String str, i iVar, boolean z10) {
        return new b(iVar, str, z10);
    }

    private void e(WorkDatabase workDatabase, String str) {
        q qVarD = workDatabase.D();
        p134k2.b bVarV = workDatabase.v();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            u.a aVarE = qVarD.e(str2);
            if (aVarE != u.a.SUCCEEDED && aVarE != u.a.FAILED) {
                qVarD.c(u.a.CANCELLED, str2);
            }
            linkedList.addAll(bVarV.a(str2));
        }
    }

    void a(i iVar, String str) {
        e(iVar.t(), str);
        iVar.r().l(str);
        Iterator<e> it = iVar.s().iterator();
        while (it.hasNext()) {
            it.next().c(str);
        }
    }

    public o d() {
        return this.f47354a;
    }

    void f(i iVar) {
        f.b(iVar.n(), iVar.t(), iVar.s());
    }

    abstract void g();

    @Override // java.lang.Runnable
    public void run() {
        try {
            g();
            this.f47354a.a(o.f23130a);
        } catch (Throwable th) {
            this.f47354a.a(new o.b.a(th));
        }
    }
}
