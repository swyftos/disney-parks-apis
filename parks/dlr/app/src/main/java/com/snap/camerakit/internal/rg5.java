package com.snap.camerakit.internal;

import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rg5 implements com.snap.camerakit.a {
    public final /* synthetic */ qq5 a;

    public rg5(qq5 qq5Var) {
        this.a = qq5Var;
    }

    public static final void a() {
    }

    public final Closeable connectInput(com.snap.camerakit.a.a aVar) {
        vc0.j(aVar, "input");
        gc0 gc0Var = (gc0) this.a.d.a.get();
        if (gc0Var == d04.DISPOSED) {
            gc0Var = m16.INSTANCE;
        }
        if (gc0Var != null && !gc0Var.o()) {
            fu0.a.a("DefaultLensAudioProcessor", "connectInput(" + aVar + "), connected to another input already", new Object[0]);
            return new Closeable() { // from class: com.snap.camerakit.internal.qg5
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    rg5.a();
                }
            };
        }
        fu0.a.a("DefaultLensAudioProcessor", "connectInput(" + aVar + ')', new Object[0]);
        ou5 ou5VarW0 = this.a.b.w0(new s65(aVar));
        kr5 kr5Var = new kr5();
        ou5VarW0.m(kr5Var);
        d04.a(this.a.d.a, kr5Var);
        return ki1.c(kr5Var);
    }
}
