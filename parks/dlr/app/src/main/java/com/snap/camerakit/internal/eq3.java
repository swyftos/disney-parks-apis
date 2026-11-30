package com.snap.camerakit.internal;

import java.net.SocketAddress;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eq3 implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ x20 b;

    public eq3(x20 x20Var, List list) {
        this.b = x20Var;
        this.a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hh5 hh5Var;
        fr5 fr5Var = this.b.m;
        SocketAddress socketAddress = (SocketAddress) ((q12) fr5Var.a.get(fr5Var.b)).a.get(fr5Var.c);
        x20 x20Var = this.b;
        fr5 fr5Var2 = x20Var.m;
        List list = this.a;
        fr5Var2.a = list;
        fr5Var2.b = 0;
        fr5Var2.c = 0;
        x20Var.n = list;
        if (this.b.x.a != bt3.READY && this.b.x.a != bt3.CONNECTING) {
            hh5Var = null;
            break;
        }
        fr5 fr5Var3 = this.b.m;
        int i = 0;
        while (true) {
            if (i < fr5Var3.a.size()) {
                int iIndexOf = ((q12) fr5Var3.a.get(i)).a.indexOf(socketAddress);
                if (iIndexOf == -1) {
                    i++;
                } else {
                    fr5Var3.b = i;
                    fr5Var3.c = iIndexOf;
                }
            } else {
                if (this.b.x.a == bt3.READY) {
                    hh5Var = this.b.w;
                    this.b.w = null;
                    x20 x20Var2 = this.b;
                    fr5 fr5Var4 = x20Var2.m;
                    fr5Var4.b = 0;
                    fr5Var4.c = 0;
                    bt3 bt3Var = bt3.IDLE;
                    x20Var2.l.c();
                    x20Var2.g(e44.a(bt3Var));
                    break;
                }
                this.b.v.e().d(lg2.o.e("InternalSubchannel closed pending transport due to address change"));
                x20 x20Var3 = this.b;
                x20Var3.v = null;
                fr5 fr5Var5 = x20Var3.m;
                fr5Var5.b = 0;
                fr5Var5.c = 0;
                x20.e(x20Var3);
            }
            hh5Var = null;
            break;
        }
        if (hh5Var != null) {
            x20 x20Var4 = this.b;
            if (x20Var4.r != null) {
                x20Var4.s.d(lg2.o.e("InternalSubchannel closed transport early due to address change"));
                this.b.r.a();
                x20 x20Var5 = this.b;
                x20Var5.r = null;
                x20Var5.s = null;
            }
            x20 x20Var6 = this.b;
            x20Var6.s = hh5Var;
            hj4 hj4Var = x20Var6.l;
            pf3 pf3Var = new pf3(this);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            ScheduledExecutorService scheduledExecutorService = x20Var6.g;
            hj4Var.getClass();
            gw3 gw3Var = new gw3(pf3Var);
            x20Var6.r = new d74(gw3Var, scheduledExecutorService.schedule(new hm3(hj4Var, gw3Var, pf3Var), 5L, timeUnit));
        }
    }
}
