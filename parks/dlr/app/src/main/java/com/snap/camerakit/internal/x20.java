package com.snap.camerakit.internal;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x20 implements dx0 {
    public final w61 a;
    public final String b;
    public final String c;
    public final rc2 d;
    public final ij0 e;
    public final na0 f;
    public final ScheduledExecutorService g;
    public final lh h;
    public final bp1 i;
    public final iq3 j;
    public final ArrayList k;
    public final hj4 l;
    public final fr5 m;
    public volatile List n;
    public xm2 o;
    public final si4 p;
    public d74 q;
    public d74 r;
    public b45 s;
    public hh5 v;
    public volatile hh5 w;
    public lg2 y;
    public final ArrayList t = new ArrayList();
    public final dl2 u = new dl2(this);
    public volatile e44 x = e44.a(bt3.IDLE);

    public x20(List list, String str, String str2, rc2 rc2Var, na0 na0Var, ScheduledExecutorService scheduledExecutorService, zg2 zg2Var, hj4 hj4Var, ij0 ij0Var, lh lhVar, bp1 bp1Var, kh5 kh5Var, w61 w61Var, iq3 iq3Var, ArrayList arrayList) {
        gt0.a(list, "addressGroups");
        if (list.isEmpty()) {
            throw new IllegalArgumentException("addressGroups is empty");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gt0.a(it.next(), "addressGroups contains null entry");
        }
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.n = listUnmodifiableList;
        this.m = new fr5(listUnmodifiableList);
        this.b = str;
        this.c = str2;
        this.d = rc2Var;
        this.f = na0Var;
        this.g = scheduledExecutorService;
        this.p = (si4) zg2Var.get();
        this.l = hj4Var;
        this.e = ij0Var;
        this.h = lhVar;
        this.i = bp1Var;
        this.a = (w61) gt0.a(w61Var, "logId");
        this.j = (iq3) gt0.a(iq3Var, "channelLogger");
        this.k = arrayList;
    }

    public static void e(x20 x20Var) {
        SocketAddress socketAddress;
        wv0 wv0Var;
        x20Var.l.c();
        gt0.f("Should have no reconnectTask scheduled", x20Var.q == null);
        fr5 fr5Var = x20Var.m;
        if (fr5Var.b == 0 && fr5Var.c == 0) {
            si4 si4Var = x20Var.p;
            si4Var.getClass();
            si4Var.a = false;
            si4Var.b();
        }
        fr5 fr5Var2 = x20Var.m;
        SocketAddress socketAddress2 = (SocketAddress) ((q12) fr5Var2.a.get(fr5Var2.b)).a.get(fr5Var2.c);
        if (socketAddress2 instanceof wv0) {
            wv0Var = (wv0) socketAddress2;
            socketAddress = wv0Var.b;
        } else {
            socketAddress = socketAddress2;
            wv0Var = null;
        }
        fr5 fr5Var3 = x20Var.m;
        am1 am1Var = ((q12) fr5Var3.a.get(fr5Var3.b)).b;
        String str = (String) am1Var.a.get(q12.d);
        n85 n85Var = new n85();
        if (str == null) {
            str = x20Var.b;
        }
        n85Var.a = (String) gt0.a(str, "authority");
        n85Var.b = am1Var;
        n85Var.c = x20Var.c;
        n85Var.d = wv0Var;
        is isVar = new is();
        isVar.a = x20Var.a;
        v91 v91VarA0 = x20Var.f.a0(socketAddress, n85Var, isVar);
        hh5 hh5Var = new hh5(v91VarA0, x20Var.i);
        isVar.a = v91VarA0.a();
        dx0 dx0Var = (dx0) x20Var.h.c.put(Long.valueOf(hh5Var.a().c), hh5Var);
        if (!lh.f && dx0Var != null) {
            throw new AssertionError();
        }
        x20Var.v = hh5Var;
        x20Var.t.add(hh5Var);
        Runnable runnableA = v91VarA0.a(new vh(x20Var, hh5Var));
        if (runnableA != null) {
            x20Var.l.b.add((Runnable) gt0.a(runnableA, "runnable is null"));
        }
        x20Var.j.b(uf3.INFO, "Started transport {0}", isVar.a);
    }

    public static void f(x20 x20Var, bt3 bt3Var) {
        x20Var.l.c();
        x20Var.g(e44.a(bt3Var));
    }

    public static String h(lg2 lg2Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(lg2Var.a);
        if (lg2Var.b != null) {
            sb.append("(");
            sb.append(lg2Var.b);
            sb.append(")");
        }
        if (lg2Var.c != null) {
            sb.append("[");
            sb.append(lg2Var.c);
            sb.append("]");
        }
        return sb.toString();
    }

    @Override // com.snap.camerakit.internal.dx0
    public final w61 a() {
        return this.a;
    }

    public final void g(e44 e44Var) {
        this.l.c();
        if (this.x.a != e44Var.a) {
            gt0.f("Cannot transition out of SHUTDOWN to " + e44Var, this.x.a != bt3.SHUTDOWN);
            this.x = e44Var;
            ij0 ij0Var = this.e;
            gt0.f("listener is null", ij0Var.a != null);
            ij0Var.a.a(e44Var);
        }
    }

    public final String toString() {
        return new lx0(x20.class.getSimpleName()).a(String.valueOf(this.a.c), "logId").a(this.n, "addressGroups").toString();
    }
}
