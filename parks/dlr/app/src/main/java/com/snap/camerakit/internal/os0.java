package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class os0 implements Cloneable {
    public final sm1 a;
    public sm1 b;

    public os0(sm1 sm1Var) {
        this.a = sm1Var;
        if (sm1Var.o()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.b = sm1Var.r();
    }

    public static void b(Object obj, Object obj2) {
        xo xoVar = xo.c;
        xoVar.getClass();
        xoVar.a(obj.getClass()).a(obj, obj2);
    }

    public final sm1 a() {
        sm1 sm1Var;
        if (this.b.o()) {
            this.b.p();
            sm1Var = this.b;
        } else {
            sm1Var = this.b;
        }
        sm1Var.getClass();
        if (sm1.k(sm1Var, true)) {
            return sm1Var;
        }
        throw new tp1();
    }

    public final void c() {
        if (this.b.o()) {
            return;
        }
        sm1 sm1VarR = this.a.r();
        b(sm1VarR, this.b);
        this.b = sm1VarR;
    }

    public final Object clone() {
        sm1 sm1Var;
        os0 os0Var = (os0) this.a.h(lc1.NEW_BUILDER);
        if (this.b.o()) {
            this.b.p();
            sm1Var = this.b;
        } else {
            sm1Var = this.b;
        }
        os0Var.b = sm1Var;
        return os0Var;
    }
}
