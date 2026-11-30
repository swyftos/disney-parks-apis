package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class od1 implements yn1 {
    public int a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public od1(gb2 gb2Var, nu3 nu3Var, mo2 mo2Var) {
        vc0.j(gb2Var, "lensCore");
        vc0.j(nu3Var, "processingSizeMapper");
        vc0.j(mo2Var, "inputImageSizeReceiver");
        zy4 zy4Var = zy4.PUBLICATION;
        this.c = w24.a(zy4Var, new m76(gb2Var, this, mo2Var, nu3Var));
        this.d = w24.a(zy4Var, new m31(gb2Var));
        this.e = w24.a(zy4Var, new uw3(gb2Var));
    }

    public static final void b(vz2 vz2Var) {
        vc0.j(vz2Var, "it");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.yn1
    public final b03 a() {
        return (b03) this.c.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.yn1
    public final b03 c() {
        return (b03) this.d.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.sc2, java.lang.Object] */
    @Override // com.snap.camerakit.internal.yn1
    public final b03 b() {
        return (b03) this.e.getValue();
    }

    public /* synthetic */ od1(gb2 gb2Var) {
        this(gb2Var, t93.a, new mo2() { // from class: com.snap.camerakit.internal.nd1
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                od1.b((vz2) obj);
            }
        });
    }
}
