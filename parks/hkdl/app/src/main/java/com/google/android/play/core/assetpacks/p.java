package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class p extends xa0.i0 {
    final /* synthetic */ TaskCompletionSource b;
    final /* synthetic */ b0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    p(b0 b0Var, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.c = b0Var;
        this.b = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, xa0.y] */
    @Override // xa0.i0
    protected final void a() {
        try {
            this.c.e.e().o(this.c.a, b0.j(), new u(this.c, this.b));
        } catch (RemoteException e) {
            b0.g.c(e, "keepAlive", new Object[0]);
        }
    }
}
