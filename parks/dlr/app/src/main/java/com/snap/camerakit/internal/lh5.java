package com.snap.camerakit.internal;

import androidx.lifecycle.DefaultLifecycleObserver;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lh5 implements DefaultLifecycleObserver {
    private final p75 a;

    public lh5(p75 p75Var) {
        vc0.j(p75Var, "emitter");
        this.a = p75Var;
    }

    public void onCreate(androidx.lifecycle.e0 e0Var) {
        vc0.j(e0Var, "owner");
        this.a.a(androidx.lifecycle.u.a.ON_CREATE);
    }

    public void onDestroy(androidx.lifecycle.e0 e0Var) {
        vc0.j(e0Var, "owner");
        this.a.a(androidx.lifecycle.u.a.ON_DESTROY);
    }

    public void onPause(androidx.lifecycle.e0 e0Var) {
        vc0.j(e0Var, "owner");
        this.a.a(androidx.lifecycle.u.a.ON_PAUSE);
    }

    public void onResume(androidx.lifecycle.e0 e0Var) {
        vc0.j(e0Var, "owner");
        this.a.a(androidx.lifecycle.u.a.ON_RESUME);
    }

    public void onStart(androidx.lifecycle.e0 e0Var) {
        vc0.j(e0Var, "owner");
        this.a.a(androidx.lifecycle.u.a.ON_START);
    }

    public void onStop(androidx.lifecycle.e0 e0Var) {
        vc0.j(e0Var, "owner");
        this.a.a(androidx.lifecycle.u.a.ON_STOP);
    }
}
