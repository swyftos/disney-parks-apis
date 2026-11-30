package com.snap.camerakit.internal;

import android.view.View;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import java.util.HashMap;

/* JADX INFO: loaded from: classes31.dex */
public final class b34 implements yd1 {
    public final yd1 a;
    public final yd1 b;
    public final yd1 c;
    public final yd1 d;
    public final z1 e;
    public final yd1 f;
    public final yd1 g;
    public final yd1 h;
    public final yd1 i;
    public final yd1 j;
    public final yd1 k;
    public final pm0 l;

    public b34(yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, yd1 yd1Var4, z1 z1Var, yd1 yd1Var5, yd1 yd1Var6, yd1 yd1Var7, yd1 yd1Var8, yd1 yd1Var9, yd1 yd1Var10, pm0 pm0Var) {
        this.a = yd1Var;
        this.b = yd1Var2;
        this.c = yd1Var3;
        this.d = yd1Var4;
        this.e = z1Var;
        this.f = yd1Var5;
        this.g = yd1Var6;
        this.h = yd1Var7;
        this.i = yd1Var8;
        this.j = yd1Var9;
        this.k = yd1Var10;
        this.l = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        LensesComponent.Carousel.Configuration configuration = (LensesComponent.Carousel.Configuration) this.a.get();
        bd4 bd4Var = (bd4) this.b.get();
        p05 p05Var = (p05) this.c.get();
        Consumer consumer = (Consumer) this.d.get();
        yq5 yq5Var = (yq5) this.e.get();
        gy gyVar = (gy) this.f.get();
        yd1 yd1Var = this.g;
        bd4 bd4Var2 = (bd4) this.h.get();
        zq5 zq5Var = (zq5) this.i.get();
        b56 b56Var = (b56) this.j.get();
        bd4 bd4Var3 = (bd4) this.k.get();
        u26 u26Var = (u26) this.l.a;
        vc0.j(configuration, "carouselConfiguration");
        vc0.j(bd4Var, "cameraLifecycle");
        vc0.j(p05Var, "lensDownloadStatusProvider");
        vc0.j(consumer, "downloadPriorityConsumer");
        vc0.j(gyVar, "carouselWindowPositionSubject");
        vc0.j(yd1Var, "cameraUseCase");
        vc0.j(bd4Var2, "lensCore");
        vc0.j(zq5Var, "internalCarouselConfiguration");
        vc0.j(b56Var, "mainLensRepository");
        vc0.j(bd4Var3, "viewGroupProvider");
        vc0.j(u26Var, "defaultLensesComponent");
        if (!configuration.getEnabled()) {
            return wb5.a;
        }
        a5 a5Var = new a5(new l2("CameraCarouselBuilderFactory"), yq5Var.a);
        HashMap map = new HashMap();
        gl glVar = new gl(new f24(map));
        uh4 uh4VarB = zq5Var.b.get() != null ? w15.b(new u83(new uh4[]{new ax0(new wg3(zq5Var), new kr3(map)), w15.a()})) : w15.a();
        vc0.j(uh4VarB, "mapper");
        om2 om2Var = new om2(u26Var, new lz2(b56Var, uh4VarB));
        y46 y46Var = new y46();
        y46Var.b = om2Var;
        y46Var.c = bd4.u(va1.a, bd4.E(bd4.j0(Boolean.FALSE), bd4Var.e(cq5.a).p(hw4.class).S(new j06(a5Var)).q0(aa6.a).f0()).f0(), bd4.E(bd4.j0(ra2.a), bd4Var2.v0(e73.a).v0(hi3.a).w(bd4Var2.v0(hd4.a)).I(a5Var.k).W(a5Var.k).q0(tw2.a))).q0(p63.a);
        y46Var.d = p05Var;
        y46Var.e = glVar;
        y46Var.f = configuration;
        y60 y60Var = new y60(new l22(yd1Var), y46Var, new jc2(gyVar), consumer);
        int i = wl0.m.camerakit_lenses_carousel_view_stub;
        o70 o70Var = a5Var.k;
        bd4 bd4VarP = bd4Var3.p(View.class);
        if (o70Var != null) {
            bd4VarP = bd4VarP.I(new qz0(o70Var, u20.b));
        }
        y46Var.a = bd4VarP.v0(new es(i));
        return y60Var;
    }
}
