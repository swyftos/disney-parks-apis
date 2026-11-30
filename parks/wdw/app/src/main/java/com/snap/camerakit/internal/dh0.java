package com.snap.camerakit.internal;

import android.view.View;

/* JADX INFO: loaded from: classes31.dex */
public final class dh0 extends yl2 implements zg1 {
    public ni0 b;
    public bd4 c;
    public p05 d;
    public bd4 e;

    @Override // com.snap.camerakit.internal.l45
    public final Object build() {
        vi0.b(ni0.class, this.b);
        vi0.b(bd4.class, this.c);
        vi0.b(p05.class, this.d);
        vi0.b(bd4.class, this.e);
        return new nb1(this.b, this.c, this.d, this.e);
    }

    @Override // com.snap.camerakit.internal.zg1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final dh0 a(bd4 bd4Var) {
        a5 a5Var = new a5(new l2("LoadingOverlayComponent.Builder#attachToViewStub"), ((wg0) ((ni0) b())).F().a);
        this.c = bd4Var.D(new rh(wl0.n.camera_kit_lens_loading_overlay_view, View.class, true, (hx) vi0.a((hx) ((h11) ((wg0) ((ni0) b())).e).t.get()), null, false, true, false)).R(a5Var.k).W(a5Var.k).r0().B0();
        return this;
    }
}
