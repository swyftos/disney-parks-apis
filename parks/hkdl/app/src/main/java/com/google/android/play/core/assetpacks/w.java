package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class w extends q {
    final int c;
    final String d;
    final int e;
    final /* synthetic */ b0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    w(b0 b0Var, TaskCompletionSource taskCompletionSource, int i, String str, int i2) {
        super(b0Var, taskCompletionSource);
        this.f = b0Var;
        this.c = i;
        this.d = str;
        this.e = i2;
    }

    @Override // com.google.android.play.core.assetpacks.q, xa0.a0
    public final void d(Bundle bundle) {
        this.f.d.u(this.a);
        b0.g.b("onError(%d), retrying notifyModuleCompleted...", Integer.valueOf(bundle.getInt("error_code")));
        int i = this.e;
        if (i > 0) {
            this.f.m(this.c, this.d, i - 1);
        }
    }
}
