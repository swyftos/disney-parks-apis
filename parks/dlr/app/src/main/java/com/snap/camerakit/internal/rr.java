package com.snap.camerakit.internal;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.view.Display;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rr implements ComponentCallbacks {
    public final /* synthetic */ oj5 a;
    public final /* synthetic */ Display b;

    public rr(oj5 oj5Var, Display display) {
        this.a = oj5Var;
        this.b = display;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        vc0.j(configuration, "newConfig");
        oj5 oj5Var = this.a;
        Display display = this.b;
        ((bs3) oj5Var).a(Integer.valueOf(display != null ? i20.a(display) : 0));
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
