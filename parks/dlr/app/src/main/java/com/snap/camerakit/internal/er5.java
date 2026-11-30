package com.snap.camerakit.internal;

import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class er5 implements ya6 {
    @Override // com.snap.camerakit.internal.ya6
    public final int a(th4 th4Var) {
        return th4Var.o != null ? 1 : 0;
    }

    @Override // com.snap.camerakit.internal.ya6
    public final dg3 b(Looper looper, h75 h75Var, th4 th4Var) {
        if (th4Var.o == null) {
            return null;
        }
        return new dg3(new ln4(new bk2(), 6001));
    }
}
