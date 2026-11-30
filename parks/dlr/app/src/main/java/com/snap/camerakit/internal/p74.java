package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p74 implements Runnable {
    public final /* synthetic */ et a;
    public final /* synthetic */ wj4 b;

    public p74(wj4 wj4Var, et etVar) {
        this.b = wj4Var;
        this.a = etVar;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0116  */
    /* JADX WARN: Code duplicated, block: B:49:0x0122  */
    /* JADX WARN: Code duplicated, block: B:50:0x0125  */
    @Override // java.lang.Runnable
    public final void run() {
        dk4 dk4Var;
        String str;
        lg2 lg2VarA;
        Object obj;
        wj4 wj4Var = this.b;
        wn1 wn1Var = wj4Var.c;
        if (wn1Var.y != wj4Var.b) {
            return;
        }
        et etVar = this.a;
        List list = etVar.a;
        fb4 fb4Var = wn1Var.P;
        uf3 uf3Var = uf3.DEBUG;
        fb4Var.b(uf3Var, "Resolved address: {0}, config={1}", list, etVar.b);
        wn1 wn1Var2 = this.b.c;
        cz czVar = wn1Var2.S;
        cz czVar2 = cz.SUCCESS;
        if (czVar != czVar2) {
            wn1Var2.P.b(uf3.INFO, "Address resolved: {0}", list);
            this.b.c.S = czVar2;
        }
        et etVar2 = this.a;
        o8 o8Var = etVar2.c;
        ld0 ld0Var = (ld0) etVar2.b.a.get(ay0.d);
        r20 r20Var = (r20) this.a.b.a.get(r20.a);
        dk4 dk4Var2 = (o8Var == null || (obj = o8Var.b) == null) ? null : (dk4) obj;
        lg2 lg2Var = o8Var != null ? o8Var.a : null;
        wn1 wn1Var3 = this.b.c;
        if (wn1Var3.V) {
            try {
                if (dk4Var2 == null) {
                    if (lg2Var == null) {
                        dk4Var = wn1.h0;
                        wn1Var3.R.g(null);
                    } else {
                        if (!wn1Var3.U) {
                            wn1Var3.P.a(uf3.INFO, "Fallback to error due to invalid first service config without default config");
                            this.b.b(o8Var.a);
                            if (ld0Var != null) {
                                if (o8Var.a.f()) {
                                    ld0Var.a.b.c();
                                    return;
                                } else {
                                    ay0 ay0Var = ld0Var.a;
                                    ay0Var.b.b(new n30(ay0Var));
                                    return;
                                }
                            }
                            return;
                        }
                        dk4Var2 = wn1Var3.T;
                    }
                    if (!dk4Var.equals(this.b.c.T)) {
                        fb4 fb4Var2 = this.b.c.P;
                        uf3 uf3Var2 = uf3.INFO;
                        if (dk4Var == wn1.h0) {
                            str = " to empty";
                        } else {
                            str = Utils.Str.EMPTY_STRING;
                        }
                        fb4Var2.b(uf3Var2, "Service config changed{0}", str);
                        wn1 wn1Var4 = this.b.c;
                        wn1Var4.T = dk4Var;
                        wn1Var4.c0.a = dk4Var.d;
                    }
                    this.b.c.U = true;
                } else if (r20Var != null) {
                    wn1Var3.R.g(r20Var);
                    if (dk4Var2.a() != null) {
                        this.b.c.P.a(uf3Var, "Method configs in service config will be discarded due to presence ofconfig-selector");
                    }
                } else {
                    wn1Var3.R.g(dk4Var2.a());
                }
                this.b.c.U = true;
            } catch (RuntimeException e) {
                wn1.e0.log(Level.WARNING, "[" + this.b.c.a + "] Unexpected exception from parsing service config", (Throwable) e);
            }
            dk4Var = dk4Var2;
            if (!dk4Var.equals(this.b.c.T)) {
                fb4 fb4Var3 = this.b.c.P;
                uf3 uf3Var3 = uf3.INFO;
                if (dk4Var == wn1.h0) {
                    str = " to empty";
                } else {
                    str = Utils.Str.EMPTY_STRING;
                }
                fb4Var3.b(uf3Var3, "Service config changed{0}", str);
                wn1 wn1Var5 = this.b.c;
                wn1Var5.T = dk4Var;
                wn1Var5.c0.a = dk4Var.d;
            }
        } else {
            if (dk4Var2 != null) {
                wn1Var3.P.a(uf3.INFO, "Service config from name resolver discarded by channel settings");
            }
            this.b.c.getClass();
            dk4Var = wn1.h0;
            if (r20Var != null) {
                this.b.c.P.a(uf3.INFO, "Config selector from name resolver discarded by channel settings");
            }
            this.b.c.R.g(dk4Var.a());
        }
        am1 am1Var = this.a.b;
        wj4 wj4Var2 = this.b;
        if (wj4Var2.a == wj4Var2.c.A) {
            am1Var.getClass();
            u11 u11Var = new u11(am1Var);
            ub1 ub1Var = r20.a;
            if (u11Var.a.a.containsKey(ub1Var)) {
                IdentityHashMap identityHashMap = new IdentityHashMap(u11Var.a.a);
                identityHashMap.remove(ub1Var);
                u11Var.a = new am1(identityHashMap);
            }
            IdentityHashMap identityHashMap2 = u11Var.b;
            if (identityHashMap2 != null) {
                identityHashMap2.remove(ub1Var);
            }
            Map map = dk4Var.f;
            if (map != null) {
                u11Var.a(y25.b, map).b();
            }
            am1 am1VarB = u11Var.b();
            d80 d80Var = this.b.a.a;
            am1 am1Var2 = am1.b;
            Object obj2 = dk4Var.e;
            List listUnmodifiableList = Collections.unmodifiableList(new ArrayList((Collection) gt0.a(list, "addresses")));
            am1 am1Var3 = (am1) gt0.a(am1VarB, "attributes");
            d80Var.getClass();
            cy2 cy2Var = (cy2) obj2;
            if (cy2Var == null) {
                try {
                    pm1 pm1Var = d80Var.d;
                    cy2Var = new cy2(pm1.a(pm1Var, pm1Var.b), null);
                } catch (ic1 e2) {
                    d80Var.a.c(bt3.TRANSIENT_FAILURE, new ls0(lg2.n.e(e2.getMessage())));
                    d80Var.b.d();
                    d80Var.c = null;
                    d80Var.b = new i21();
                    lg2VarA = lg2.e;
                }
            }
            if (d80Var.c == null || !cy2Var.a.c().equals(d80Var.c.c())) {
                d80Var.a.c(bt3.CONNECTING, new bi0());
                d80Var.b.d();
                vc5 vc5Var = cy2Var.a;
                d80Var.c = vc5Var;
                y25 y25Var = d80Var.b;
                d80Var.b = vc5Var.b(d80Var.a);
                d80Var.a.b.P.b(uf3.INFO, "Load balancer changed from {0} to {1}", y25Var.getClass().getSimpleName(), d80Var.b.getClass().getSimpleName());
            }
            Object obj3 = cy2Var.b;
            if (obj3 != null) {
                d80Var.a.b.P.b(uf3.DEBUG, "Load-balancing config: {0}", obj3);
            }
            lg2VarA = d80Var.b.a(new u64(listUnmodifiableList, am1Var3, obj3));
            if (ld0Var != null) {
                if (lg2VarA.f()) {
                    ld0Var.a.b.c();
                } else {
                    ay0 ay0Var2 = ld0Var.a;
                    ay0Var2.b.b(new n30(ay0Var2));
                }
            }
        }
    }
}
