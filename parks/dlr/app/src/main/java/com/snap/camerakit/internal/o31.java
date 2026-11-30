package com.snap.camerakit.internal;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o31 {
    public final dr2 a;
    public final w61 b;
    public final fb4 c;
    public final kh5 d;
    public List e;
    public x20 f;
    public boolean g;
    public boolean h;
    public d74 i;
    public final /* synthetic */ wn1 j;

    public o31(wn1 wn1Var, dr2 dr2Var) {
        this.j = wn1Var;
        List list = dr2Var.a;
        this.e = list;
        if (wn1Var.c != null) {
            List listA = a(list);
            v62 v62Var = new v62();
            List list2 = dr2Var.a;
            if (list2.isEmpty()) {
                throw new IllegalArgumentException("addrs is empty");
            }
            v62Var.a = Collections.unmodifiableList(new ArrayList(list2));
            v62Var.b = (am1) gt0.a(dr2Var.b, "attrs");
            Object[][] objArr = dr2Var.c;
            Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length, 2);
            v62Var.c = objArr2;
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            if (listA.isEmpty()) {
                throw new IllegalArgumentException("addrs is empty");
            }
            List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(listA));
            v62Var.a = listUnmodifiableList;
            dr2Var = new dr2(listUnmodifiableList, v62Var.b, v62Var.c);
        }
        this.a = dr2Var;
        w61 w61Var = new w61("Subchannel", wn1Var.v.f(), w61.d.incrementAndGet());
        this.b = w61Var;
        Logger logger = wn1.e0;
        wn1Var.n.getClass();
        kh5 kh5Var = new kh5(w61Var, TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis()), "Subchannel for " + dr2Var.a);
        this.d = kh5Var;
        this.c = new fb4(kh5Var, wn1Var.n);
    }

    public static List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q12 q12Var = (q12) it.next();
            List list2 = q12Var.a;
            am1 am1Var = q12Var.b;
            am1Var.getClass();
            ub1 ub1Var = q12.d;
            if (am1Var.a.containsKey(ub1Var)) {
                IdentityHashMap identityHashMap = new IdentityHashMap(am1Var.a);
                identityHashMap.remove(ub1Var);
                am1Var = new am1(identityHashMap);
            }
            arrayList.add(new q12(list2, am1Var));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final void b() {
        d74 d74Var;
        this.j.o.c();
        if (this.f == null) {
            this.h = true;
            return;
        }
        if (!this.h) {
            this.h = true;
        } else {
            if (!this.j.J || (d74Var = this.i) == null) {
                return;
            }
            d74Var.a();
            this.i = null;
        }
        wn1 wn1Var = this.j;
        if (wn1Var.J) {
            x20 x20Var = this.f;
            lg2 lg2Var = wn1.f0;
            hj4 hj4Var = x20Var.l;
            hj4Var.b.add((Runnable) gt0.a(new x04(x20Var, lg2Var), "runnable is null"));
            hj4Var.a();
            return;
        }
        hj4 hj4Var2 = wn1Var.o;
        gx5 gx5Var = new gx5(new ut0(this));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ScheduledExecutorService scheduledExecutorServiceE = this.j.h.a.e();
        hj4Var2.getClass();
        gw3 gw3Var = new gw3(gx5Var);
        this.i = new d74(gw3Var, scheduledExecutorServiceE.schedule(new hm3(hj4Var2, gw3Var, gx5Var), 5L, timeUnit));
    }

    public final void c(vs4 vs4Var) {
        Level level;
        this.j.o.c();
        gt0.f("already started", !this.g);
        gt0.f("already shutdown", !this.h);
        gt0.f("Channel is being terminated", !this.j.J);
        this.g = true;
        List list = this.a.a;
        String strF = this.j.v.f();
        wn1 wn1Var = this.j;
        String str = wn1Var.x;
        rc2 rc2Var = wn1Var.u;
        na0 na0Var = wn1Var.h;
        ScheduledExecutorService scheduledExecutorServiceE = na0Var.a.e();
        wn1 wn1Var2 = this.j;
        zg2 zg2Var = wn1Var2.r;
        hj4 hj4Var = wn1Var2.o;
        ij0 ij0Var = new ij0(this, vs4Var);
        lh lhVar = wn1Var2.Q;
        wn1Var2.M.getClass();
        x20 x20Var = new x20(list, strF, str, rc2Var, na0Var, scheduledExecutorServiceE, zg2Var, hj4Var, ij0Var, lhVar, new bp1(), this.d, this.b, this.c, this.j.w);
        wn1 wn1Var3 = this.j;
        kh5 kh5Var = wn1Var3.O;
        z06 z06Var = z06.CT_INFO;
        wn1Var3.n.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        gt0.a(z06Var, "severity");
        pa6 pa6Var = new pa6("Child Subchannel started", z06Var, nanos, x20Var);
        kh5Var.getClass();
        int i = m75.a[pa6Var.b.ordinal()];
        if (i != 1) {
            level = i != 2 ? Level.FINEST : Level.FINER;
        } else {
            level = Level.FINE;
        }
        synchronized (kh5Var.a) {
        }
        kh5.a(kh5Var.b, level, "Child Subchannel started");
        this.f = x20Var;
        dx0 dx0Var = (dx0) this.j.Q.b.put(Long.valueOf(x20Var.a().c), x20Var);
        if (!lh.f && dx0Var != null) {
            throw new AssertionError();
        }
        this.j.C.add(x20Var);
    }

    public final void d(List list) {
        this.j.o.c();
        this.e = list;
        if (this.j.c != null) {
            list = a(list);
        }
        x20 x20Var = this.f;
        x20Var.getClass();
        gt0.a(list, "newAddressGroups");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gt0.a(it.next(), "newAddressGroups contains null entry");
        }
        if (list.isEmpty()) {
            throw new IllegalArgumentException("newAddressGroups is empty");
        }
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        hj4 hj4Var = x20Var.l;
        hj4Var.b.add((Runnable) gt0.a(new eq3(x20Var, listUnmodifiableList), "runnable is null"));
        hj4Var.a();
    }

    public final String toString() {
        return this.b.toString();
    }
}
