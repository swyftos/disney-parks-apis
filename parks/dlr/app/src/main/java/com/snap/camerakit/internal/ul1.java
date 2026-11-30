package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ul1 extends yl2 implements zg1 {
    public d83 b;
    public ro3 c;
    public qb4 d;
    public Boolean e;
    public LensesComponent.MediaPicker.Configuration f;

    @Override // com.snap.camerakit.internal.zg1
    public final l45 a(bd4 bd4Var) {
        this.b = (d83) bd4Var;
        return this;
    }

    @Override // com.snap.camerakit.internal.l45
    public final Object build() {
        vi0.b(bd4.class, this.b);
        vi0.b(ro3.class, this.c);
        vi0.b(qb4.class, this.d);
        vi0.b(Boolean.class, this.e);
        vi0.b(LensesComponent.MediaPicker.Configuration.class, this.f);
        return new sf2(this.c, this.b, this.d, this.e, this.f);
    }
}
