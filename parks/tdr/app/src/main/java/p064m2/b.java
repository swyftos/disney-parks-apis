package p064m2;

import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p019d2.e;
import p019d2.l;
import p019d2.o;
import p019d2.u;
import p019d2.w;
import p024e2.c;
import p024e2.f;
import p024e2.g;
import p024e2.i;
import p059l2.a;
import p059l2.j;
import p059l2.p;
import p059l2.q;
import p059l2.s;

/* JADX INFO: compiled from: EnqueueRunnable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f18238c = l.f("EnqueueRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f18239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f18240b = new c();

    public b(g gVar) {
        this.f18239a = gVar;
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
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabaseT = iVar.t();
        boolean z8 = strArr2 != null && strArr2.length > 0;
        if (z8) {
            z4 = false;
            z5 = false;
            z6 = true;
            for (String str2 : strArr2) {
                p pVarE = workDatabaseT.D().e(str2);
                if (pVarE == null) {
                    l.c().b(f18238c, String.format("Prerequisite %s doesn't exist; not enqueuing", str2), new Throwable[0]);
                    return false;
                }
                u.a aVar = pVarE.f18076b;
                z6 &= aVar == u.a.SUCCEEDED;
                if (aVar == u.a.FAILED) {
                    z5 = true;
                } else if (aVar == u.a.CANCELLED) {
                    z4 = true;
                }
            }
        } else {
            z4 = false;
            z5 = false;
            z6 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z8) {
            z7 = false;
        } else {
            List<p.b> listJ = workDatabaseT.D().j(str);
            if (listJ.isEmpty()) {
                z7 = false;
            } else if (eVar == e.APPEND || eVar == e.APPEND_OR_REPLACE) {
                p059l2.b bVarV = workDatabaseT.v();
                List arrayList = new ArrayList();
                for (p.b bVar : listJ) {
                    if (!bVarV.d(bVar.f18093a)) {
                        u.a aVar2 = bVar.f18094b;
                        boolean z9 = (aVar2 == u.a.SUCCEEDED) & z6;
                        if (aVar2 == u.a.FAILED) {
                            z5 = true;
                        } else if (aVar2 == u.a.CANCELLED) {
                            z4 = true;
                        }
                        arrayList.add(bVar.f18093a);
                        z6 = z9;
                    }
                }
                if (eVar == e.APPEND_OR_REPLACE && (z4 || z5)) {
                    q qVarD = workDatabaseT.D();
                    Iterator<p.b> it = qVarD.j(str).iterator();
                    while (it.hasNext()) {
                        qVarD.delete(it.next().f18093a);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z4 = false;
                    z5 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z8 = strArr2.length > 0;
                z7 = false;
            } else {
                if (eVar == e.KEEP) {
                    Iterator<p.b> it2 = listJ.iterator();
                    while (it2.hasNext()) {
                        u.a aVar3 = it2.next().f18094b;
                        if (aVar3 == u.a.ENQUEUED || aVar3 == u.a.RUNNING) {
                            return false;
                        }
                    }
                }
                a.c(str, iVar, false).run();
                q qVarD2 = workDatabaseT.D();
                Iterator<p.b> it3 = listJ.iterator();
                while (it3.hasNext()) {
                    qVarD2.delete(it3.next().f18093a);
                }
                z7 = true;
            }
        }
        Iterator<? extends w> it4 = list.iterator();
        while (it4.hasNext()) {
            w next = it4.next();
            p pVarD = next.d();
            if (!z8 || z6) {
                if (pVarD.d()) {
                    pVarD.f18088n = 0L;
                } else {
                    pVarD.f18088n = jCurrentTimeMillis;
                }
            } else if (z5) {
                pVarD.f18076b = u.a.FAILED;
            } else if (z4) {
                pVarD.f18076b = u.a.CANCELLED;
            } else {
                pVarD.f18076b = u.a.BLOCKED;
            }
            if (pVarD.f18076b == u.a.ENQUEUED) {
                z7 = true;
            }
            workDatabaseT.D().m(pVarD);
            if (z8) {
                int length = strArr2.length;
                int i5 = 0;
                while (i5 < length) {
                    workDatabaseT.v().c(new a(next.b(), strArr2[i5]));
                    i5++;
                    strArr2 = strArr2;
                    it4 = it4;
                }
            }
            String[] strArr3 = strArr2;
            Iterator<? extends w> it5 = it4;
            Iterator<String> it6 = next.c().iterator();
            while (it6.hasNext()) {
                workDatabaseT.E().a(new s(it6.next(), next.b()));
            }
            if (!zIsEmpty) {
                workDatabaseT.B().a(new j(str, next.b()));
            }
            strArr2 = strArr3;
            it4 = it5;
        }
        return z7;
    }

    private static boolean e(g gVar) {
        List<g> listE = gVar.e();
        boolean z4 = false;
        if (listE != null) {
            boolean zE = false;
            for (g gVar2 : listE) {
                if (gVar2.j()) {
                    l.c().h(f18238c, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", gVar2.c())), new Throwable[0]);
                } else {
                    zE |= e(gVar2);
                }
            }
            z4 = zE;
        }
        return b(gVar) | z4;
    }

    public boolean a() {
        WorkDatabase workDatabaseT = this.f18239a.g().t();
        workDatabaseT.c();
        try {
            boolean zE = e(this.f18239a);
            workDatabaseT.t();
            return zE;
        } finally {
            workDatabaseT.g();
        }
    }

    public o d() {
        return this.f18240b;
    }

    public void f() {
        i iVarG = this.f18239a.g();
        f.b(iVarG.n(), iVarG.t(), iVarG.s());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f18239a.h()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f18239a));
            }
            if (a()) {
                e.a(this.f18239a.g().m(), RescheduleReceiver.class, true);
                f();
            }
            this.f18240b.a(o.f16918a);
        } catch (Throwable th) {
            this.f18240b.a(new o.b.a(th));
        }
    }
}
