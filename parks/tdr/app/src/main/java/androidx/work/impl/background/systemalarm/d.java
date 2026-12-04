package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import java.util.Collections;
import java.util.List;
import p019d2.l;
import p059l2.p;
import p064m2.k;
import p064m2.o;

/* JADX INFO: compiled from: DelayMetCommandHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements p039h2.c, p024e2.b, o.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f12987j = l.f("DelayMetCommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f12991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p039h2.d f12992e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PowerManager.WakeLock f12995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f12996i = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12994g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f12993f = new Object();

    d(Context context, int i5, String str, e eVar) {
        this.f12988a = context;
        this.f12989b = i5;
        this.f12991d = eVar;
        this.f12990c = str;
        this.f12992e = new p039h2.d(context, eVar.f(), this);
    }

    private void c() {
        synchronized (this.f12993f) {
            try {
                this.f12992e.e();
                this.f12991d.h().c(this.f12990c);
                PowerManager.WakeLock wakeLock = this.f12995h;
                if (wakeLock != null && wakeLock.isHeld()) {
                    l.c().a(f12987j, String.format("Releasing wakelock %s for WorkSpec %s", this.f12995h, this.f12990c), new Throwable[0]);
                    this.f12995h.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void g() {
        synchronized (this.f12993f) {
            try {
                if (this.f12994g < 2) {
                    this.f12994g = 2;
                    l lVarC = l.c();
                    String str = f12987j;
                    lVarC.a(str, String.format("Stopping work for WorkSpec %s", this.f12990c), new Throwable[0]);
                    Intent intentF = b.f(this.f12988a, this.f12990c);
                    e eVar = this.f12991d;
                    eVar.k(new e.b(eVar, intentF, this.f12989b));
                    if (this.f12991d.d().g(this.f12990c)) {
                        l.c().a(str, String.format("WorkSpec %s needs to be rescheduled", this.f12990c), new Throwable[0]);
                        Intent intentD = b.d(this.f12988a, this.f12990c);
                        e eVar2 = this.f12991d;
                        eVar2.k(new e.b(eVar2, intentD, this.f12989b));
                    } else {
                        l.c().a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f12990c), new Throwable[0]);
                    }
                } else {
                    l.c().a(f12987j, String.format("Already stopped work for %s", this.f12990c), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // m2.o.b
    public void a(String str) {
        l.c().a(f12987j, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        g();
    }

    @Override // p039h2.c
    public void b(List<String> list) {
        g();
    }

    void d() {
        this.f12995h = k.b(this.f12988a, String.format("%s (%s)", this.f12990c, Integer.valueOf(this.f12989b)));
        l lVarC = l.c();
        String str = f12987j;
        lVarC.a(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.f12995h, this.f12990c), new Throwable[0]);
        this.f12995h.acquire();
        p pVarE = this.f12991d.g().t().D().e(this.f12990c);
        if (pVarE == null) {
            g();
            return;
        }
        boolean zB = pVarE.b();
        this.f12996i = zB;
        if (zB) {
            this.f12992e.d(Collections.singletonList(pVarE));
        } else {
            l.c().a(str, String.format("No constraints for %s", this.f12990c), new Throwable[0]);
            f(Collections.singletonList(this.f12990c));
        }
    }

    @Override // p024e2.b
    public void e(String str, boolean z4) {
        l.c().a(f12987j, String.format("onExecuted %s, %s", str, Boolean.valueOf(z4)), new Throwable[0]);
        c();
        if (z4) {
            Intent intentD = b.d(this.f12988a, this.f12990c);
            e eVar = this.f12991d;
            eVar.k(new e.b(eVar, intentD, this.f12989b));
        }
        if (this.f12996i) {
            Intent intentA = b.a(this.f12988a);
            e eVar2 = this.f12991d;
            eVar2.k(new e.b(eVar2, intentA, this.f12989b));
        }
    }

    @Override // p039h2.c
    public void f(List<String> list) {
        if (list.contains(this.f12990c)) {
            synchronized (this.f12993f) {
                try {
                    if (this.f12994g == 0) {
                        this.f12994g = 1;
                        l.c().a(f12987j, String.format("onAllConstraintsMet for %s", this.f12990c), new Throwable[0]);
                        if (this.f12991d.d().j(this.f12990c)) {
                            this.f12991d.h().b(this.f12990c, 600000L, this);
                        } else {
                            c();
                        }
                    } else {
                        l.c().a(f12987j, String.format("Already started work for %s", this.f12990c), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
