package com.snap.camerakit.internal;

import android.content.Context;
import android.content.res.Resources;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.lenses.LensesComponent;
import com.venuenext.vncoredata.utils.Utils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bt5 implements yd1 {
    public final mk3 a;
    public final pm0 b;
    public final yd1 c;
    public final jh4 d;
    public final yd1 e;

    public bt5(mk3 mk3Var, pm0 pm0Var, yd1 yd1Var, jh4 jh4Var, yd1 yd1Var2) {
        this.a = mk3Var;
        this.b = pm0Var;
        this.c = yd1Var;
        this.d = jh4Var;
        this.e = yd1Var2;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Consumer consumer;
        Extension.Point pointExtend;
        Context context = (Context) this.a.get();
        AtomicReference atomicReference = (AtomicReference) this.b.a;
        zq5 zq5Var = (zq5) this.c.get();
        Extension.Registry registry = (Extension.Registry) this.d.get();
        nj1 nj1Var = (nj1) this.e.get();
        vc0.j(atomicReference, "externalOptions");
        vc0.j(zq5Var, "internalCarouselConfiguration");
        vc0.j(nj1Var, "disposeOnClose");
        Resources resources = context.getResources();
        vc0.i(resources, "context.resources");
        LensesComponent.Carousel.Configuration yh5Var = new yh5(resources, zq5Var);
        if (registry != null && (pointExtend = registry.extend(yh5Var, rn.h(rn.h(ez1.c(LensesComponent.Carousel.Configuration.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null)) != null) {
            nj1Var.a(ki1.b(pointExtend));
            LensesComponent.Carousel.Configuration configuration = (LensesComponent.Carousel.Configuration) pointExtend.getValue();
            if (configuration != null) {
                yh5Var = configuration;
            }
        }
        kc4 kc4Var = (kc4) atomicReference.get();
        if (kc4Var != null && (consumer = kc4Var.d) != null) {
            consumer.accept(yh5Var);
        }
        return yh5Var;
    }
}
