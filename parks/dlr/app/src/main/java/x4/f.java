package x4;

import android.text.TextUtils;
import androidx.p000work.a0;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.m;
import androidx.p000work.s0;
import androidx.p000work.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ua.a;
import ua.b;
import ua.n;
import ua.u;
import ua.v;
import zm0.f0;
import zm0.o0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class f {
    private static final String a = a0.i("EnqueueRunnable");

    public static boolean a(f0 f0Var) {
        o0 o0VarH = f0Var.h();
        WorkDatabase workDatabaseZ = o0VarH.z();
        workDatabaseZ.beginTransaction();
        try {
            g.a(workDatabaseZ, o0VarH.s(), f0Var);
            boolean zE = e(f0Var);
            workDatabaseZ.setTransactionSuccessful();
            return zE;
        } finally {
            workDatabaseZ.endTransaction();
        }
    }

    public static void b(f0 f0Var) {
        if (!f0Var.i()) {
            if (a(f0Var)) {
                f(f0Var);
            }
        } else {
            throw new IllegalStateException("WorkContinuation has cycles (" + f0Var + ")");
        }
    }

    private static boolean c(f0 f0Var) {
        boolean zD = d(f0Var.h(), f0Var.g(), (String[]) f0.m(f0Var).toArray(new String[0]), f0Var.e(), f0Var.c());
        f0Var.l();
        return zD;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0154  */
    private static boolean d(o0 o0Var, List<? extends u0> list, String[] strArr, String str, m mVar) {
        boolean z;
        boolean z2;
        boolean z3;
        o0 o0Var2;
        WorkDatabase workDatabase;
        boolean z4;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = o0Var.s().getClock().currentTimeMillis();
        WorkDatabase workDatabaseZ = o0Var.z();
        boolean z10 = strArr2 != null && strArr2.length > 0;
        if (z10) {
            z = false;
            z2 = false;
            z3 = true;
            for (String str2 : strArr2) {
                u uVarU = workDatabaseZ.j().u(str2);
                if (uVarU == null) {
                    a0.e().c(a, "Prerequisite " + str2 + " doesn't exist; not enqueuing");
                    return false;
                }
                s0.c cVar = uVarU.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String;
                z3 &= cVar == s0.c.SUCCEEDED;
                if (cVar == s0.c.FAILED) {
                    z2 = true;
                } else if (cVar == s0.c.CANCELLED) {
                    z = true;
                }
            }
        } else {
            z = false;
            z2 = false;
            z3 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z10) {
            o0Var2 = o0Var;
            workDatabase = workDatabaseZ;
            z4 = false;
        } else {
            List<u.IdAndState> listX = workDatabaseZ.j().x(str);
            if (listX.isEmpty()) {
                o0Var2 = o0Var;
                workDatabase = workDatabaseZ;
            } else if (mVar == m.APPEND || mVar == m.APPEND_OR_REPLACE) {
                o0Var2 = o0Var;
                b bVarE = workDatabaseZ.e();
                List arrayList = new ArrayList();
                for (u.IdAndState idAndState : listX) {
                    if (!bVarE.d(idAndState.id)) {
                        s0.c cVar2 = idAndState.state;
                        boolean z11 = (cVar2 == s0.c.SUCCEEDED) & z3;
                        if (cVar2 == s0.c.FAILED) {
                            z2 = true;
                        } else if (cVar2 == s0.c.CANCELLED) {
                            z = true;
                        }
                        arrayList.add(idAndState.id);
                        z3 = z11;
                    }
                    workDatabaseZ = workDatabaseZ;
                }
                workDatabase = workDatabaseZ;
                if (mVar == m.APPEND_OR_REPLACE && (z || z2)) {
                    v vVarJ = workDatabase.j();
                    Iterator<u.IdAndState> it = vVarJ.x(str).iterator();
                    while (it.hasNext()) {
                        vVarJ.delete(it.next().id);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z = false;
                    z2 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z10 = strArr2.length > 0;
            } else {
                if (mVar == m.KEEP) {
                    Iterator<u.IdAndState> it2 = listX.iterator();
                    while (it2.hasNext()) {
                        s0.c cVar3 = it2.next().state;
                        if (cVar3 == s0.c.ENQUEUED || cVar3 == s0.c.RUNNING) {
                            return false;
                        }
                    }
                }
                o0Var2 = o0Var;
                d.g(str, o0Var2);
                v vVarJ2 = workDatabaseZ.j();
                Iterator<u.IdAndState> it3 = listX.iterator();
                while (it3.hasNext()) {
                    vVarJ2.delete(it3.next().id);
                }
                workDatabase = workDatabaseZ;
                z4 = true;
            }
            z4 = false;
        }
        Iterator<? extends u0> it4 = list.iterator();
        while (it4.hasNext()) {
            u0 next = it4.next();
            u workSpec = next.getWorkSpec();
            if (!z10 || z3) {
                workSpec.lastEnqueueTime = jCurrentTimeMillis;
            } else if (z2) {
                workSpec.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String = s0.c.FAILED;
            } else if (z) {
                workSpec.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String = s0.c.CANCELLED;
            } else {
                workSpec.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String = s0.c.BLOCKED;
            }
            if (workSpec.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String == s0.c.ENQUEUED) {
                z4 = true;
            }
            workDatabase.j().a(g.c(o0Var2.x(), workSpec));
            if (z10) {
                int length = strArr2.length;
                int i = 0;
                while (i < length) {
                    workDatabase.e().c(new a(next.b(), strArr2[i]));
                    i++;
                    it4 = it4;
                    strArr2 = strArr2;
                }
            }
            String[] strArr3 = strArr2;
            Iterator<? extends u0> it5 = it4;
            workDatabase.k().b(next.b(), next.c());
            if (!zIsEmpty) {
                workDatabase.h().b(new n(str, next.b()));
            }
            it4 = it5;
            strArr2 = strArr3;
        }
        return z4;
    }

    private static boolean e(f0 f0Var) {
        List<f0> listF = f0Var.f();
        boolean zE = false;
        if (listF != null) {
            for (f0 f0Var2 : listF) {
                if (f0Var2.k()) {
                    a0.e().k(a, "Already enqueued work ids (" + TextUtils.join(", ", f0Var2.d()) + ")");
                } else {
                    zE |= e(f0Var2);
                }
            }
        }
        return c(f0Var) | zE;
    }

    public static void f(f0 f0Var) {
        o0 o0VarH = f0Var.h();
        androidx.p000work.impl.a.f(o0VarH.s(), o0VarH.z(), o0VarH.x());
    }
}
