package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import java.util.Collections;
import java.util.List;
import p030c2.l;
import p134k2.p;
import p148l2.k;
import p148l2.o;

/* JADX INFO: compiled from: DelayMetCommandHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements p082g2.c, p043d2.b, o.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f22339j = l.f("DelayMetCommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f22343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p082g2.d f22344e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PowerManager.WakeLock f22347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f22348i = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22346g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f22345f = new Object();

    d(Context context, int i10, String str, e eVar) {
        this.f22340a = context;
        this.f22341b = i10;
        this.f22343d = eVar;
        this.f22342c = str;
        this.f22344e = new p082g2.d(context, eVar.f(), this);
    }

    private void c() {
        synchronized (this.f22345f) {
            try {
                this.f22344e.e();
                this.f22343d.h().c(this.f22342c);
                PowerManager.WakeLock wakeLock = this.f22347h;
                if (wakeLock != null && wakeLock.isHeld()) {
                    l.c().a(f22339j, String.format("Releasing wakelock %s for WorkSpec %s", this.f22347h, this.f22342c), new Throwable[0]);
                    this.f22347h.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void g() {
        synchronized (this.f22345f) {
            try {
                if (this.f22346g < 2) {
                    this.f22346g = 2;
                    l lVarC = l.c();
                    String str = f22339j;
                    lVarC.a(str, String.format("Stopping work for WorkSpec %s", this.f22342c), new Throwable[0]);
                    Intent intentF = b.f(this.f22340a, this.f22342c);
                    e eVar = this.f22343d;
                    eVar.k(new e.b(eVar, intentF, this.f22341b));
                    if (this.f22343d.d().g(this.f22342c)) {
                        l.c().a(str, String.format("WorkSpec %s needs to be rescheduled", this.f22342c), new Throwable[0]);
                        Intent intentD = b.d(this.f22340a, this.f22342c);
                        e eVar2 = this.f22343d;
                        eVar2.k(new e.b(eVar2, intentD, this.f22341b));
                    } else {
                        l.c().a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f22342c), new Throwable[0]);
                    }
                } else {
                    l.c().a(f22339j, String.format("Already stopped work for %s", this.f22342c), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l2.o.b
    public void a(String str) {
        l.c().a(f22339j, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        g();
    }

    @Override // p082g2.c
    public void b(List<String> list) {
        g();
    }

    void d() {
        this.f22347h = k.b(this.f22340a, String.format("%s (%s)", this.f22342c, Integer.valueOf(this.f22341b)));
        l lVarC = l.c();
        String str = f22339j;
        lVarC.a(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.f22347h, this.f22342c), new Throwable[0]);
        this.f22347h.acquire();
        p pVarF = this.f22343d.g().t().D().f(this.f22342c);
        if (pVarF == null) {
            g();
            return;
        }
        boolean zB = pVarF.b();
        this.f22348i = zB;
        if (zB) {
            this.f22344e.d(Collections.singletonList(pVarF));
        } else {
            l.c().a(str, String.format("No constraints for %s", this.f22342c), new Throwable[0]);
            f(Collections.singletonList(this.f22342c));
        }
    }

    @Override // p043d2.b
    public void e(String str, boolean z10) {
        l.c().a(f22339j, String.format("onExecuted %s, %s", str, Boolean.valueOf(z10)), new Throwable[0]);
        c();
        if (z10) {
            Intent intentD = b.d(this.f22340a, this.f22342c);
            e eVar = this.f22343d;
            eVar.k(new e.b(eVar, intentD, this.f22341b));
        }
        if (this.f22348i) {
            Intent intentA = b.a(this.f22340a);
            e eVar2 = this.f22343d;
            eVar2.k(new e.b(eVar2, intentA, this.f22341b));
        }
    }

    @Override // p082g2.c
    public void f(List<String> list) {
        if (list.contains(this.f22342c)) {
            synchronized (this.f22345f) {
                try {
                    if (this.f22346g == 0) {
                        this.f22346g = 1;
                        l.c().a(f22339j, String.format("onAllConstraintsMet for %s", this.f22342c), new Throwable[0]);
                        if (this.f22343d.d().j(this.f22342c)) {
                            this.f22343d.h().b(this.f22342c, 600000L, this);
                        } else {
                            c();
                        }
                    } else {
                        l.c().a(f22339j, String.format("Already started work for %s", this.f22342c), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
