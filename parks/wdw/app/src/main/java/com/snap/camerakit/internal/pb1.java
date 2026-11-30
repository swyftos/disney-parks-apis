package com.snap.camerakit.internal;

import android.view.ViewStub;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: classes31.dex */
public final class pb1 {
    public androidx.lifecycle.e0 a;
    public ViewStub b;
    public boolean c;
    public wl0.t d;
    public wl0.t e;
    public wl0.t f;
    public wl0.t g;
    public wl0.t h;
    public wl0.t i;
    public wl0.t j;
    public Consumer k = new wv2();
    public Consumer l = new Consumer() { // from class: com.snap.camerakit.internal.ob1
        public final void accept(Object obj) {
            pb1.a((LensesComponent.Builder) obj);
        }
    };

    public static final void a(LensesComponent.Builder builder) {
    }
}
