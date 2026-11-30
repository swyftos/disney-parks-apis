package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class io3 extends p30 {
    public static final /* synthetic */ boolean d = true;
    public final p30 a;
    public volatile boolean b;
    public List c = new ArrayList();

    public io3(p30 p30Var) {
        this.a = p30Var;
    }

    @Override // com.snap.camerakit.internal.p30
    public final void a() {
        if (this.b) {
            this.a.a();
        } else {
            e(new kd3(this));
        }
    }

    @Override // com.snap.camerakit.internal.p30
    public final void b(jg1 jg1Var) {
        if (this.b) {
            this.a.b(jg1Var);
        } else {
            e(new bj2(this, jg1Var));
        }
    }

    @Override // com.snap.camerakit.internal.p30
    public final void c(lg2 lg2Var, jg1 jg1Var) {
        e(new j33(this, lg2Var, jg1Var));
    }

    @Override // com.snap.camerakit.internal.p30
    public final void d(Object obj) {
        if (this.b) {
            this.a.d(obj);
        } else {
            e(new mt2(this, obj));
        }
    }

    public final void e(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.b) {
                    runnable.run();
                } else {
                    this.c.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
