package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class er2 extends y25 {
    public final za3 f;
    public o31 g;
    public bt3 h = bt3.IDLE;

    public er2(za3 za3Var) {
        this.f = za3Var;
    }

    @Override // com.snap.camerakit.internal.y25
    public final lg2 a(u64 u64Var) {
        Boolean bool;
        List list = u64Var.a;
        if (list.isEmpty()) {
            lg2 lg2VarE = lg2.o.e("NameResolver returned no usable address. addrs=" + u64Var.a + ", attrs=" + u64Var.b);
            c(lg2VarE);
            return lg2VarE;
        }
        Object obj = u64Var.c;
        if ((obj instanceof um1) && (bool = ((um1) obj).a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(list);
            Collections.shuffle(arrayList, new Random());
            list = arrayList;
        }
        o31 o31Var = this.g;
        if (o31Var == null) {
            za3 za3Var = this.f;
            v62 v62Var = new v62();
            if (list.isEmpty()) {
                throw new IllegalArgumentException("addrs is empty");
            }
            List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
            v62Var.a = listUnmodifiableList;
            o31 o31VarA = za3Var.a(new dr2(listUnmodifiableList, v62Var.b, v62Var.c));
            o31VarA.c(new n21(this, o31VarA));
            this.g = o31VarA;
            bt3 bt3Var = bt3.CONNECTING;
            sw1 sw1Var = new sw1(new wv3((o31) gt0.a(o31VarA, "subchannel"), lg2.e, false));
            this.h = bt3Var;
            this.f.c(bt3Var, sw1Var);
            o31VarA.j.o.c();
            gt0.f("not started", o31VarA.g);
            x20 x20Var = o31VarA.f;
            if (x20Var.w == null) {
                hj4 hj4Var = x20Var.l;
                hj4Var.b.add((Runnable) gt0.a(new i53(x20Var), "runnable is null"));
                hj4Var.a();
            }
        } else {
            o31Var.d(list);
        }
        return lg2.e;
    }

    @Override // com.snap.camerakit.internal.y25
    public final void b() {
        o31 o31Var = this.g;
        if (o31Var != null) {
            o31Var.j.o.c();
            gt0.f("not started", o31Var.g);
            x20 x20Var = o31Var.f;
            if (x20Var.w != null) {
                return;
            }
            hj4 hj4Var = x20Var.l;
            hj4Var.b.add((Runnable) gt0.a(new i53(x20Var), "runnable is null"));
            hj4Var.a();
        }
    }

    @Override // com.snap.camerakit.internal.y25
    public final void c(lg2 lg2Var) {
        o31 o31Var = this.g;
        if (o31Var != null) {
            o31Var.b();
            this.g = null;
        }
        bt3 bt3Var = bt3.TRANSIENT_FAILURE;
        sw1 sw1Var = new sw1(wv3.a(lg2Var));
        this.h = bt3Var;
        this.f.c(bt3Var, sw1Var);
    }

    @Override // com.snap.camerakit.internal.y25
    public final void d() {
        o31 o31Var = this.g;
        if (o31Var != null) {
            o31Var.b();
        }
    }
}
