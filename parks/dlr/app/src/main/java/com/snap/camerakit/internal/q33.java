package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q33 implements ir3 {
    public static final /* synthetic */ boolean d = true;
    public final ir3 a;
    public volatile boolean b;
    public List c = new ArrayList();

    public q33(ir3 ir3Var) {
        this.a = ir3Var;
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void a() {
        if (this.b) {
            this.a.a();
        } else {
            d(new k92(this));
        }
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void b(jg1 jg1Var) {
        d(new ij2(this, jg1Var));
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void c(fq1 fq1Var) {
        if (this.b) {
            this.a.c(fq1Var);
        } else {
            d(new iz1(this, fq1Var));
        }
    }

    public final void d(Runnable runnable) {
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

    public final void e() {
        List list;
        if (!d && this.b) {
            throw new AssertionError();
        }
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                try {
                    if (this.c.isEmpty()) {
                        this.c = null;
                        this.b = true;
                        return;
                    } else {
                        list = this.c;
                        this.c = arrayList;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            list.clear();
            arrayList = list;
        }
    }

    @Override // com.snap.camerakit.internal.ir3
    public final void a(lg2 lg2Var, ug3 ug3Var, jg1 jg1Var) {
        d(new tt2(this, lg2Var, ug3Var, jg1Var));
    }
}
