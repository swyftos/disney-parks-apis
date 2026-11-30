package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.extension.Extension;
import com.snap.camerakit.lenses.LensesComponent;
import com.venuenext.vncoredata.utils.Utils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rt1 implements yd1 {
    public final jh4 a;
    public final pm0 b;
    public final yd1 c;

    public rt1(jh4 jh4Var, pm0 pm0Var, yd1 yd1Var) {
        this.a = jh4Var;
        this.b = pm0Var;
        this.c = yd1Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        Consumer consumer;
        Extension.Point pointExtend;
        Extension.Registry registry = (Extension.Registry) this.a.get();
        AtomicReference atomicReference = (AtomicReference) this.b.a;
        nj1 nj1Var = (nj1) this.c.get();
        vc0.j(atomicReference, "externalOptions");
        vc0.j(nj1Var, "disposeOnClose");
        LensesComponent.MediaPicker.Configuration xh1Var = new xh1();
        if (registry != null && (pointExtend = registry.extend(xh1Var, rn.h(rn.h(ez1.c(LensesComponent.MediaPicker.Configuration.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null)) != null) {
            nj1Var.a(ki1.b(pointExtend));
            LensesComponent.MediaPicker.Configuration configuration = (LensesComponent.MediaPicker.Configuration) pointExtend.getValue();
            if (configuration != null) {
                xh1Var = configuration;
            }
        }
        kc4 kc4Var = (kc4) atomicReference.get();
        if (kc4Var != null && (consumer = kc4Var.g) != null) {
            consumer.accept(xh1Var);
        }
        return xh1Var;
    }
}
