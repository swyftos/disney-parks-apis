package ln0;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.lifecycle.m0;
import androidx.p000work.a0;
import androidx.p000work.c;
import androidx.p000work.d0;
import androidx.p000work.e0;
import androidx.p000work.impl.WorkDatabase;
import androidx.p000work.impl.j;
import androidx.p000work.impl.utils.ForceStopRunnable;
import androidx.p000work.k0;
import androidx.p000work.l;
import androidx.p000work.m;
import androidx.p000work.q0;
import androidx.p000work.s0;
import androidx.p000work.t0;
import androidx.p000work.u0;
import com.google.common.util.concurrent.p;
import ia.f;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.p0;
import la.n;
import na.WorkGenerationalId;
import na.u;
import t4.d;
import t4.v;
import t4.y;
import t4.z;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class o0 extends t0 {
    private static final String m = a0.i("WorkManagerImpl");
    private static o0 n = null;
    private static o0 o = null;
    private static final Object p = new Object();
    private Context b;
    private c c;
    private WorkDatabase d;
    private pa.b e;
    private List<v> f;
    private t g;
    private v h;
    private boolean i = false;
    private BroadcastReceiver.PendingResult j;
    private final n k;
    private final p0 l;

    class a implements q.a<List<u.WorkInfoPojo>, s0> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s0 apply(List<u.WorkInfoPojo> list) {
            if (list == null || list.size() <= 0) {
                return null;
            }
            return list.get(0).e();
        }
    }

    static class b {
        static boolean a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public o0(Context context, c cVar, pa.b bVar, WorkDatabase workDatabase, List<v> list, t tVar, n nVar) {
        Context applicationContext = context.getApplicationContext();
        if (b.a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        a0.h(new a0.a(cVar.getMinimumLoggingLevel()));
        this.b = applicationContext;
        this.e = bVar;
        this.d = workDatabase;
        this.g = tVar;
        this.k = nVar;
        this.c = cVar;
        this.f = list;
        p0 p0VarF = j.f(bVar);
        this.l = p0VarF;
        this.h = new v(this.d);
        androidx.p000work.impl.a.e(list, this.g, bVar.d(), this.d, cVar);
        this.e.b(new ForceStopRunnable(applicationContext, this));
        d0.c(p0VarF, this.b, cVar, workDatabase);
    }

    public static void l(Context context, c cVar) {
        synchronized (p) {
            try {
                o0 o0Var = n;
                if (o0Var != null && o != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (o0Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (o == null) {
                        o = j.c(applicationContext, cVar);
                    }
                    n = o;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ Unit m(o0 o0Var) {
        f.d(o0Var.o());
        o0Var.w().j().v();
        androidx.p000work.impl.a.f(o0Var.p(), o0Var.w(), o0Var.u());
        return Unit.INSTANCE;
    }

    @Deprecated
    public static o0 q() {
        synchronized (p) {
            try {
                o0 o0Var = n;
                if (o0Var != null) {
                    return o0Var;
                }
                return o;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static o0 r(Context context) {
        o0 o0VarQ;
        synchronized (p) {
            try {
                o0VarQ = q();
                if (o0VarQ == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof c.InterfaceC0055c)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    l(applicationContext, ((c.InterfaceC0055c) applicationContext).q());
                    o0VarQ = r(applicationContext);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return o0VarQ;
    }

    public void A(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (p) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.j;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.j = pendingResult;
                if (this.i) {
                    pendingResult.finish();
                    this.j = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void B(WorkGenerationalId workGenerationalId, int i) {
        this.e.b(new z(this.g, new y(workGenerationalId), true, i));
    }

    @Override // androidx.p000work.t0
    public e0 a(String str) {
        return d.f(str, this);
    }

    @Override // androidx.p000work.t0
    public e0 b(UUID uuid) {
        return d.e(uuid, this);
    }

    @Override // androidx.p000work.t0
    public e0 d(List<? extends u0> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new f0(this, list).b();
    }

    @Override // androidx.p000work.t0
    public e0 e(String str, l lVar, k0 k0Var) {
        return lVar == l.UPDATE ? s0.c(this, str, k0Var) : n(str, lVar, k0Var).b();
    }

    @Override // androidx.p000work.t0
    public e0 g(String str, m mVar, List<d0> list) {
        return new f0(this, str, mVar, list).b();
    }

    @Override // androidx.p000work.t0
    public p<s0> i(UUID uuid) {
        return y.a(this.d, this.e, uuid);
    }

    @Override // androidx.p000work.t0
    public m0<s0> j(UUID uuid) {
        return t4.m.a(this.d.j().l(Collections.singletonList(uuid.toString())), new a(), this.e);
    }

    @Override // androidx.p000work.t0
    public p<List<s0>> k(String str) {
        return y.b(this.d, this.e, str);
    }

    public f0 n(String str, l lVar, k0 k0Var) {
        return new f0(this, str, lVar == l.KEEP ? m.KEEP : m.REPLACE, Collections.singletonList(k0Var));
    }

    public Context o() {
        return this.b;
    }

    public c p() {
        return this.c;
    }

    public v s() {
        return this.h;
    }

    public t t() {
        return this.g;
    }

    public List<v> u() {
        return this.f;
    }

    public n v() {
        return this.k;
    }

    public WorkDatabase w() {
        return this.d;
    }

    public pa.b x() {
        return this.e;
    }

    public void y() {
        synchronized (p) {
            try {
                this.i = true;
                BroadcastReceiver.PendingResult pendingResult = this.j;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.j = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void z() {
        q0.a(p().getTracer(), "ReschedulingWork", new Function0() { // from class: ga.n0
            public final Object invoke() {
                return o0.m(this.a);
            }
        });
    }
}
