package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class a0 extends q {
    private final q1 c;
    private final c3 d;

    a0(b0 b0Var, TaskCompletionSource taskCompletionSource, q1 q1Var, c3 c3Var) {
        super(b0Var, taskCompletionSource);
        this.c = q1Var;
        this.d = c3Var;
    }

    @Override // com.google.android.play.core.assetpacks.q, xa0.a0
    public final void D(int i, Bundle bundle) {
        super.D(i, bundle);
        this.a.trySetResult(d.a(bundle, this.c, this.d, l0.a));
    }
}
