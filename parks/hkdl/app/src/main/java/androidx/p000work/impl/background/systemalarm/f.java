package androidx.p000work.impl.background.systemalarm;

import android.content.Context;
import android.os.PowerManager;
import androidx.p000work.a0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import la.n;
import ln0.y;
import na.WorkGenerationalId;
import na.u;
import p002ja.b;
import p002ja.h;
import p002ja.i;
import t4.h0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class f implements p002ja.f, h0.a {
    private static final String o = a0.i("DelayMetCommandHandler");
    private final Context a;
    private final int b;
    private final WorkGenerationalId c;
    private final g d;
    private final h e;
    private final Object f;
    private int g;
    private final Executor h;
    private final Executor i;
    private PowerManager.WakeLock j;
    private boolean k;
    private final y l;
    private final l0 m;
    private volatile f2 n;

    f(Context context, int i, g gVar, y yVar) {
        this.a = context;
        this.b = i;
        this.d = gVar;
        this.c = yVar.getId();
        this.l = yVar;
        n nVarV = gVar.g().v();
        this.h = gVar.f().d();
        this.i = gVar.f().c();
        this.m = gVar.f().a();
        this.e = new h(nVarV);
        this.k = false;
        this.g = 0;
        this.f = new Object();
    }

    private void d() {
        synchronized (this.f) {
            try {
                if (this.n != null) {
                    this.n.cancel((CancellationException) null);
                }
                this.d.h().b(this.c);
                PowerManager.WakeLock wakeLock = this.j;
                if (wakeLock != null && wakeLock.isHeld()) {
                    a0.e().a(o, "Releasing wakelock " + this.j + "for WorkSpec " + this.c);
                    this.j.release();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.g != 0) {
            a0.e().a(o, "Already started work for " + this.c);
            return;
        }
        this.g = 1;
        a0.e().a(o, "onAllConstraintsMet for " + this.c);
        if (this.d.e().o(this.l)) {
            this.d.h().a(this.c, 600000L, this);
        } else {
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        String strB = this.c.getWorkSpecId();
        if (this.g >= 2) {
            a0.e().a(o, "Already stopped work for " + strB);
            return;
        }
        this.g = 2;
        a0 a0VarE = a0.e();
        String str = o;
        a0VarE.a(str, "Stopping work for WorkSpec " + strB);
        this.i.execute(new g.b(this.d, b.f(this.a, this.c), this.b));
        if (!this.d.e().k(this.c.getWorkSpecId())) {
            a0.e().a(str, "Processor does not have WorkSpec " + strB + ". No need to reschedule");
            return;
        }
        a0.e().a(str, "WorkSpec " + strB + " needs to be rescheduled");
        this.i.execute(new g.b(this.d, b.e(this.a, this.c), this.b));
    }

    @Override // oa.h0.a
    public void a(WorkGenerationalId mVar) {
        a0.e().a(o, "Exceeded time limits on execution for " + mVar);
        this.h.execute(new d(this));
    }

    @Override // p002ja.f
    public void e(u uVar, b bVar) {
        if (bVar instanceof b.a) {
            this.h.execute(new e(this));
        } else {
            this.h.execute(new d(this));
        }
    }

    void f() {
        String strB = this.c.getWorkSpecId();
        this.j = t4.a0.b(this.a, strB + " (" + this.b + ")");
        a0 a0VarE = a0.e();
        String str = o;
        a0VarE.a(str, "Acquiring wakelock " + this.j + "for WorkSpec " + strB);
        this.j.acquire();
        u uVarT = this.d.g().w().j().t(strB);
        if (uVarT == null) {
            this.h.execute(new d(this));
            return;
        }
        boolean zL = uVarT.l();
        this.k = zL;
        if (zL) {
            this.n = i.c(this.e, uVarT, this.m, this);
            return;
        }
        a0.e().a(str, "No constraints for " + strB);
        this.h.execute(new e(this));
    }

    void g(boolean z) {
        a0.e().a(o, "onExecuted " + this.c + ", " + z);
        d();
        if (z) {
            this.i.execute(new g.b(this.d, b.e(this.a, this.c), this.b));
        }
        if (this.k) {
            this.i.execute(new g.b(this.d, b.a(this.a), this.b));
        }
    }
}
