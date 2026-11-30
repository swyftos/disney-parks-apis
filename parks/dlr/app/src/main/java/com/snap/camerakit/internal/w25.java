package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w25 implements hm1 {
    public final gb2 a;
    public final Object b;

    public w25(gb2 gb2Var) {
        vc0.j(gb2Var, "lensCore");
        this.a = gb2Var;
        this.b = w24.a(zy4.PUBLICATION, new ss4(this));
        new mo2() { // from class: com.snap.camerakit.internal.v25
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                w25.b(this.a, (w70) obj);
            }
        };
    }

    public static final void b(w25 w25Var, w70 w70Var) {
        vc0.j(w25Var, "this$0");
        vc0.j(w70Var, "action");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.hm1
    public final b03 a() {
        return (b03) this.b.getValue();
    }
}
