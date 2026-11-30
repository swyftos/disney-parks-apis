package com.snap.camerakit.internal;

import android.view.ViewStub;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pb1 {
    public androidx.lifecycle.e0 a;
    public ViewStub b;
    public boolean c;
    public dk0.t d;
    public dk0.t e;
    public dk0.t f;
    public dk0.t g;
    public dk0.t h;
    public dk0.t i;
    public dk0.t j;
    public Consumer k = new wv2();
    public Consumer l = new Consumer() { // from class: com.snap.camerakit.internal.ob1
        public final void accept(Object obj) {
            pb1.a((LensesComponent.Builder) obj);
        }
    };

    public static final void a(LensesComponent.Builder builder) {
    }
}
