package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l76 implements rw2 {
    public final gb2 a;
    public final t3 b;
    public final x53 c;
    public final bz0 d;
    public final et4 e;
    public final et4 f;
    public final ur2 g;

    public l76(gb2 gb2Var, t3 t3Var, lk lkVar) {
        vc0.j(gb2Var, "lensCore");
        vc0.j(t3Var, "systemUiElementsPositionProvider");
        vc0.j(lkVar, "configurationRepository");
        this.a = gb2Var;
        this.b = t3Var;
        x53 x53VarJ = x53.J();
        x53VarJ.L();
        this.c = x53VarJ;
        rq0 rq0Var = new rq0(lkVar.a(yj5.a).a(ev1.MEDIA_PICKER_FORCE_SHOW_ALL_MEDIAS));
        s81.a(16, "initialCapacity");
        this.d = new bz0(rq0Var);
        this.e = new et4(new qm3(this));
        this.f = new et4(new rx5(this));
        this.g = new ur2(this);
        gb2Var.d.a(gb2Var.b(new o72(this)));
    }

    @Override // com.snap.camerakit.internal.rw2
    public final bd4 a() {
        Object value = this.e.getValue();
        vc0.i(value, "<get-requests>(...)");
        return (bd4) value;
    }
}
