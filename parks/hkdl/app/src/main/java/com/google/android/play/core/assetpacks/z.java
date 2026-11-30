package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class z extends q {
    private final q1 c;
    private final c3 d;
    private final k0 e;

    z(b0 b0Var, TaskCompletionSource taskCompletionSource, q1 q1Var, c3 c3Var, k0 k0Var) {
        super(b0Var, taskCompletionSource);
        this.c = q1Var;
        this.d = c3Var;
        this.e = k0Var;
    }

    @Override // com.google.android.play.core.assetpacks.q, xa0.a0
    public final void L(Bundle bundle, Bundle bundle2) {
        super.L(bundle, bundle2);
        this.a.trySetResult(d.a(bundle, this.c, this.d, this.e));
    }
}
