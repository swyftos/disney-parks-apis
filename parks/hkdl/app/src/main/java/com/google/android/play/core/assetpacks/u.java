package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class u extends q {
    final /* synthetic */ b0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    u(b0 b0Var, TaskCompletionSource taskCompletionSource) {
        super(b0Var, taskCompletionSource);
        this.c = b0Var;
    }

    @Override // com.google.android.play.core.assetpacks.q, xa0.a0
    public final void d(Bundle bundle) {
        this.c.e.u(this.a);
        int i = bundle.getInt("error_code");
        b0.g.b("onError(%d)", Integer.valueOf(i));
        this.a.trySetException(new a(i));
    }

    @Override // com.google.android.play.core.assetpacks.q, xa0.a0
    public final void n(Bundle bundle, Bundle bundle2) {
        super.n(bundle, bundle2);
        if (!this.c.f.compareAndSet(true, false)) {
            b0.g.e("Expected keepingAlive to be true, but was false.", new Object[0]);
        }
        if (bundle.getBoolean("keep_alive")) {
            this.c.f();
        }
    }
}
