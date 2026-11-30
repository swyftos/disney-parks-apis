package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fn1 implements op3 {
    public final bd4 a;
    public final b56 b;
    public final lk c;
    public final p05 d;
    public final a5 e;
    public final lj1 f;
    public final mo2 g;
    public final et4 h;
    public final et4 i;
    public final zc1 j;
    public final x21 k;

    public fn1(bd4 bd4Var, b56 b56Var, lk lkVar, p05 p05Var, a5 a5Var) {
        vc0.j(bd4Var, "lensCore");
        vc0.j(lkVar, "configurationRepository");
        this.a = bd4Var;
        this.b = b56Var;
        this.c = lkVar;
        this.d = p05Var;
        this.e = a5Var;
        this.f = l15.a();
        this.g = new mo2() { // from class: com.snap.camerakit.internal.en1
            @Override // com.snap.camerakit.internal.mo2
            public final void accept(Object obj) {
                fn1.a(this.a, (f61) obj);
            }
        };
        this.h = new et4(new db3(this));
        this.i = new et4(new sc1(this));
        this.j = zc1.b;
        this.k = x21.b;
    }

    public static final void a(fn1 fn1Var, f61 f61Var) {
        vc0.j(fn1Var, "this$0");
        vc0.j(f61Var, "it");
        fu0.a.a("DefaultCameraUseCase", "inputs, action=" + f61Var, new Object[0]);
        fn1Var.f.a(f61Var);
    }

    @Override // com.snap.camerakit.internal.sr
    public final mo2 b() {
        return this.g;
    }

    @Override // com.snap.camerakit.internal.sr
    public final bd4 e() {
        return (bd4) this.h.getValue();
    }
}
