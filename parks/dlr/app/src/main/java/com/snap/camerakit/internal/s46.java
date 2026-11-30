package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s46 {
    public final bd4 a;
    public final a5 b;
    public final hx c;

    public s46(bd4 bd4Var, a5 a5Var) {
        vg4 vg4Var = vg4.b;
        this.a = bd4Var;
        this.b = a5Var;
        this.c = vg4Var;
    }

    public static final mx3 b(s46 s46Var, ae2 ae2Var) {
        vc0.j(s46Var, "this$0");
        vc0.j(ae2Var, "errors");
        su5 su5Var = new su5(s46Var);
        ae2Var.getClass();
        return new i56(ae2Var, su5Var);
    }

    public final pq2 a() {
        return new pq2() { // from class: com.snap.camerakit.internal.r46
            @Override // com.snap.camerakit.internal.pq2
            public final Object a(Object obj) {
                return s46.b(this.a, (ae2) obj);
            }
        };
    }
}
