package p064m2;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import p019d2.o;
import p019d2.u;
import p024e2.c;
import p024e2.e;
import p024e2.f;
import p024e2.i;
import p059l2.q;

/* JADX INFO: compiled from: CancelWorkRunnable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f18232a = new c();

    /* JADX INFO: renamed from: m2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelWorkRunnable.java */
    class C0192a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f18233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UUID f18234c;

        C0192a(i iVar, UUID uuid) {
            this.f18233b = iVar;
            this.f18234c = uuid;
        }

        @Override // p064m2.a
        void g() {
            WorkDatabase workDatabaseT = this.f18233b.t();
            workDatabaseT.c();
            try {
                a(this.f18233b, this.f18234c.toString());
                workDatabaseT.t();
                workDatabaseT.g();
                f(this.f18233b);
            } catch (Throwable th) {
                workDatabaseT.g();
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: CancelWorkRunnable.java */
    class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f18235b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f18236c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f18237d;

        b(i iVar, String str, boolean z4) {
            this.f18235b = iVar;
            this.f18236c = str;
            this.f18237d = z4;
        }

        @Override // p064m2.a
        void g() {
            WorkDatabase workDatabaseT = this.f18235b.t();
            workDatabaseT.c();
            try {
                Iterator<String> it = workDatabaseT.D().c(this.f18236c).iterator();
                while (it.hasNext()) {
                    a(this.f18235b, it.next());
                }
                workDatabaseT.t();
                workDatabaseT.g();
                if (this.f18237d) {
                    f(this.f18235b);
                }
            } catch (Throwable th) {
                workDatabaseT.g();
                throw th;
            }
        }
    }

    public static a b(UUID uuid, i iVar) {
        return new C0192a(iVar, uuid);
    }

    public static a c(String str, i iVar, boolean z4) {
        return new b(iVar, str, z4);
    }

    private void e(WorkDatabase workDatabase, String str) {
        q qVarD = workDatabase.D();
        p059l2.b bVarV = workDatabase.v();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            u.a aVarD = qVarD.d(str2);
            if (aVarD != u.a.SUCCEEDED && aVarD != u.a.FAILED) {
                qVarD.n(u.a.CANCELLED, str2);
            }
            linkedList.addAll(bVarV.a(str2));
        }
    }

    void a(i iVar, String str) {
        e(iVar.t(), str);
        iVar.r().l(str);
        Iterator<e> it = iVar.s().iterator();
        while (it.hasNext()) {
            it.next().a(str);
        }
    }

    public o d() {
        return this.f18232a;
    }

    void f(i iVar) {
        f.b(iVar.n(), iVar.t(), iVar.s());
    }

    abstract void g();

    @Override // java.lang.Runnable
    public void run() {
        try {
            g();
            this.f18232a.a(o.f16918a);
        } catch (Throwable th) {
            this.f18232a.a(new o.b.a(th));
        }
    }
}
