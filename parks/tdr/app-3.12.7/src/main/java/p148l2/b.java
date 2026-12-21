package p148l2;

import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p030c2.e;
import p030c2.l;
import p030c2.o;
import p030c2.u;
import p030c2.w;
import p043d2.c;
import p043d2.f;
import p043d2.g;
import p043d2.i;
import p134k2.a;
import p134k2.j;
import p134k2.p;
import p134k2.q;
import p134k2.s;

/* JADX INFO: compiled from: EnqueueRunnable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f47360c = l.f("EnqueueRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f47361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f47362b = new c();

    public b(g gVar) {
        this.f47361a = gVar;
    }

    private static boolean b(g gVar) {
        boolean zC = c(gVar.g(), gVar.f(), (String[]) g.l(gVar).toArray(new String[0]), gVar.d(), gVar.b());
        gVar.k();
        return zC;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0135 A[PHI: r0 r8 r11 r12 r13
  0x0135: PHI (r0v1 java.lang.String[]) = 
  (r0v0 java.lang.String[])
  (r0v0 java.lang.String[])
  (r0v0 java.lang.String[])
  (r0v13 java.lang.String[])
  (r0v13 java.lang.String[])
 binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r8v2 boolean) = (r8v1 boolean), (r8v1 boolean), (r8v1 boolean), (r8v5 boolean), (r8v6 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r11v2 boolean) = (r11v1 boolean), (r11v1 boolean), (r11v1 boolean), (r11v4 boolean), (r11v4 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r12v2 boolean) = (r12v1 boolean), (r12v1 boolean), (r12v1 boolean), (r12v5 boolean), (r12v5 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v1 boolean), (r13v5 boolean), (r13v5 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    private static boolean c(i iVar, List<? extends w> list, String[] strArr, String str, e eVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabaseT = iVar.t();
        boolean z14 = strArr2 != null && strArr2.length > 0;
        if (z14) {
            z10 = false;
            z11 = false;
            z12 = true;
            for (String str2 : strArr2) {
                p pVarF = workDatabaseT.D().f(str2);
                if (pVarF == null) {
                    l.c().b(f47360c, String.format("Prerequisite %s doesn't exist; not enqueuing", str2), new Throwable[0]);
                    return false;
                }
                u.a aVar = pVarF.f47038b;
                z12 &= aVar == u.a.SUCCEEDED;
                if (aVar == u.a.FAILED) {
                    z11 = true;
                } else if (aVar == u.a.CANCELLED) {
                    z10 = true;
                }
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z14) {
            z13 = false;
        } else {
            List<p.b> listK = workDatabaseT.D().k(str);
            if (listK.isEmpty()) {
                z13 = false;
            } else if (eVar == e.APPEND || eVar == e.APPEND_OR_REPLACE) {
                p134k2.b bVarV = workDatabaseT.v();
                List arrayList = new ArrayList();
                for (p.b bVar : listK) {
                    if (!bVarV.d(bVar.f47055a)) {
                        u.a aVar2 = bVar.f47056b;
                        boolean z15 = (aVar2 == u.a.SUCCEEDED) & z12;
                        if (aVar2 == u.a.FAILED) {
                            z11 = true;
                        } else if (aVar2 == u.a.CANCELLED) {
                            z10 = true;
                        }
                        arrayList.add(bVar.f47055a);
                        z12 = z15;
                    }
                }
                if (eVar == e.APPEND_OR_REPLACE && (z10 || z11)) {
                    q qVarD = workDatabaseT.D();
                    Iterator<p.b> it = qVarD.k(str).iterator();
                    while (it.hasNext()) {
                        qVarD.delete(it.next().f47055a);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z10 = false;
                    z11 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z14 = strArr2.length > 0;
                z13 = false;
            } else {
                if (eVar == e.KEEP) {
                    Iterator<p.b> it2 = listK.iterator();
                    while (it2.hasNext()) {
                        u.a aVar3 = it2.next().f47056b;
                        if (aVar3 == u.a.ENQUEUED || aVar3 == u.a.RUNNING) {
                            return false;
                        }
                    }
                }
                a.c(str, iVar, false).run();
                q qVarD2 = workDatabaseT.D();
                Iterator<p.b> it3 = listK.iterator();
                while (it3.hasNext()) {
                    qVarD2.delete(it3.next().f47055a);
                }
                z13 = true;
            }
        }
        Iterator<? extends w> it4 = list.iterator();
        while (it4.hasNext()) {
            w next = it4.next();
            p pVarD = next.d();
            if (!z14 || z12) {
                if (pVarD.d()) {
                    pVarD.f47050n = 0L;
                } else {
                    pVarD.f47050n = jCurrentTimeMillis;
                }
            } else if (z11) {
                pVarD.f47038b = u.a.FAILED;
            } else if (z10) {
                pVarD.f47038b = u.a.CANCELLED;
            } else {
                pVarD.f47038b = u.a.BLOCKED;
            }
            if (pVarD.f47038b == u.a.ENQUEUED) {
                z13 = true;
            }
            workDatabaseT.D().q(pVarD);
            if (z14) {
                int length = strArr2.length;
                int i10 = 0;
                while (i10 < length) {
                    workDatabaseT.v().c(new a(next.b(), strArr2[i10]));
                    i10++;
                    strArr2 = strArr2;
                    it4 = it4;
                }
            }
            String[] strArr3 = strArr2;
            Iterator<? extends w> it5 = it4;
            Iterator<String> it6 = next.c().iterator();
            while (it6.hasNext()) {
                workDatabaseT.E().b(new s(it6.next(), next.b()));
            }
            if (!zIsEmpty) {
                workDatabaseT.B().a(new j(str, next.b()));
            }
            strArr2 = strArr3;
            it4 = it5;
        }
        return z13;
    }

    private static boolean e(g gVar) {
        List<g> listE = gVar.e();
        boolean z10 = false;
        if (listE != null) {
            boolean zE = false;
            for (g gVar2 : listE) {
                if (gVar2.j()) {
                    l.c().h(f47360c, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", gVar2.c())), new Throwable[0]);
                } else {
                    zE |= e(gVar2);
                }
            }
            z10 = zE;
        }
        return b(gVar) | z10;
    }

    public boolean a() {
        WorkDatabase workDatabaseT = this.f47361a.g().t();
        workDatabaseT.c();
        try {
            boolean zE = e(this.f47361a);
            workDatabaseT.t();
            return zE;
        } finally {
            workDatabaseT.g();
        }
    }

    public o d() {
        return this.f47362b;
    }

    public void f() {
        i iVarG = this.f47361a.g();
        f.b(iVarG.n(), iVarG.t(), iVarG.s());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f47361a.h()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f47361a));
            }
            if (a()) {
                e.a(this.f47361a.g().m(), RescheduleReceiver.class, true);
                f();
            }
            this.f47362b.a(o.f23130a);
        } catch (Throwable th) {
            this.f47362b.a(new o.b.a(th));
        }
    }
}
