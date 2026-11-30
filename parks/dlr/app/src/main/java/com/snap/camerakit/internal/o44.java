package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o44 implements pq2 {
    public static final o44 a = new o44();

    public static final void b(LensesComponent.MediaPicker.View view, final oj5 oj5Var) {
        vc0.j(view, "$view");
        vc0.j(oj5Var, "emitter");
        d04.b((bs3) oj5Var, ki1.b(view.observe(new Consumer() { // from class: com.snap.camerakit.internal.n44
            public final void accept(Object obj) {
                oj5Var.a((LensesComponent.MediaPicker.View.Event) obj);
            }
        })));
    }

    @Override // com.snap.camerakit.internal.pq2
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        return a((LensesComponent.MediaPicker.View) obj);
    }

    public static e34 a(final LensesComponent.MediaPicker.View view) {
        vc0.j(view, "view");
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.m44
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                o44.b(view, oj5Var);
            }
        });
    }
}
