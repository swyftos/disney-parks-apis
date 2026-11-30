package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.lenses.LensesComponent;
import com.venuenext.vncoredata.utils.Utils;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vi4 implements yd1 {
    public final pm0 a;
    public final pm0 b;
    public final yd1 c;
    public final yd1 d;
    public final yd1 e;
    public final yd1 f;
    public final pm0 g;
    public final yd1 h;
    public final yd1 i;
    public final yd1 j;
    public final pm0 k;

    public vi4(pm0 pm0Var, pm0 pm0Var2, yd1 yd1Var, yd1 yd1Var2, yd1 yd1Var3, yd1 yd1Var4, pm0 pm0Var3, yd1 yd1Var5, yd1 yd1Var6, yd1 yd1Var7, pm0 pm0Var4) {
        this.a = pm0Var;
        this.b = pm0Var2;
        this.c = yd1Var;
        this.d = yd1Var2;
        this.e = yd1Var3;
        this.f = yd1Var4;
        this.g = pm0Var3;
        this.h = yd1Var5;
        this.i = yd1Var6;
        this.j = yd1Var7;
        this.k = pm0Var4;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() throws IOException {
        Consumer consumer;
        Extension.Point pointExtend;
        AtomicReference atomicReference = (AtomicReference) this.a.a;
        wh0 wh0Var = (wh0) this.b.a;
        bd4 bd4Var = (bd4) this.c.get();
        bd4 bd4Var2 = (bd4) this.d.get();
        bd4 bd4Var3 = (bd4) this.e.get();
        wj3 wj3Var = (wj3) this.f.get();
        i42 i42Var = (i42) this.g.a;
        Extension.Registry registry = (Extension.Registry) this.h.get();
        nj1 nj1Var = (nj1) this.i.get();
        cs1 cs1Var = (cs1) this.j.get();
        Map map = (Map) this.k.a;
        vc0.j(atomicReference, "externalOptions");
        vc0.j(wh0Var, "session");
        vc0.j(bd4Var, "lensesComponentViewStub");
        vc0.j(bd4Var2, "appInBackground");
        vc0.j(bd4Var3, "legalPromptAccepted");
        vc0.j(wj3Var, "watermarkEnabled");
        vc0.j(i42Var, "applicationInfo");
        vc0.j(nj1Var, "disposeOnClose");
        vc0.j(map, "additionalConfiguration");
        j12 j12Var = u26.d;
        bv1 bv1Var = new bv1();
        bv1Var.b = wh0Var;
        bv1Var.c = lt5.a;
        Boolean bool = Boolean.FALSE;
        bv1Var.d = bd4.j0(bool);
        bv1Var.e = bd4.j0(Boolean.TRUE);
        wj3.m(bool);
        bv1Var.g = bool;
        bv1Var.i = bi.a;
        bv1Var.c = bd4Var;
        bv1Var.d = bd4Var2;
        bv1Var.e = bd4Var3;
        bv1Var.f = wj3Var;
        bv1Var.g = Boolean.valueOf(i42Var.l);
        bv1Var.h = cs1Var;
        bv1Var.i = map;
        LensesComponent.Builder builder = bv1Var;
        if (registry != null && (pointExtend = registry.extend(bv1Var, rn.h(rn.h(ez1.c(LensesComponent.Builder.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null)) != null) {
            pointExtend.close();
            LensesComponent.Builder builder2 = (LensesComponent.Builder) pointExtend.getValue();
            if (builder2 != null) {
                builder = bv1Var;
                builder = bv1Var;
                builder = builder2;
            }
        }
        builder = bv1Var;
        builder = bv1Var;
        builder = bv1Var;
        pb1 pb1Var = (pb1) atomicReference.get();
        if (pb1Var != null && (consumer = pb1Var.l) != null) {
            if (registry != null) {
                int i = iw2.c;
                Extension.Point pointExtend2 = registry.extend(consumer, rn.h(rn.h(ez1.a(new iw2(d63.INVARIANT, ez1.c(LensesComponent.Builder.class))).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null);
                if (pointExtend2 != null) {
                    pointExtend2.close();
                    Consumer consumer2 = (Consumer) pointExtend2.getValue();
                    if (consumer2 != null) {
                        consumer = consumer2;
                    }
                }
            }
            consumer.accept(builder);
        }
        LensesComponent lensesComponentBuild = builder.build();
        nj1Var.a(ki1.b(lensesComponentBuild));
        return new AtomicReference(lensesComponentBuild);
    }
}
