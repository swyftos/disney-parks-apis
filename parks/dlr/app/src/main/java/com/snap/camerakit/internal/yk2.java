package com.snap.camerakit.internal;

import android.view.WindowManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yk2 implements xa2 {
    public final WindowManager a;

    public yk2(WindowManager windowManager) {
        this.a = windowManager;
    }

    @Override // com.snap.camerakit.internal.xa2
    public final void a() {
    }

    @Override // com.snap.camerakit.internal.xa2
    public final void a(w02 w02Var) {
        w02Var.a(this.a.getDefaultDisplay());
    }
}
