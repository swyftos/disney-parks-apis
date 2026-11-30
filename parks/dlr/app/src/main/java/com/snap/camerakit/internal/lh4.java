package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lh4 implements px1 {
    public final gb2 a;
    public final bb b;
    public final a75 c;
    public final Object d;

    public lh4(gb2 gb2Var, bb bbVar, j25 j25Var) {
        vc0.j(gb2Var, "lensCore");
        vc0.j(bbVar, "coreResourceManager");
        vc0.j(j25Var, "rectFactory");
        this.a = gb2Var;
        this.b = bbVar;
        this.c = new a75();
        gb2Var.d.a(gc0.i(new jz4() { // from class: com.snap.camerakit.internal.kh4
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                lh4.a(this.a);
            }
        }));
        gb2Var.d.a(gb2Var.l.c().P(k50.class).i(new xl(this), oi4.e, oi4.c));
        this.d = w24.a(zy4.PUBLICATION, new k54(this));
    }

    public static final void a(lh4 lh4Var) {
        vc0.j(lh4Var, "this$0");
        lh4Var.c.a(zw4.b);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.px1
    public final b03 b() {
        return (b03) this.d.getValue();
    }
}
