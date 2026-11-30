package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class n extends xa0.i0 {
    final /* synthetic */ int b;
    final /* synthetic */ TaskCompletionSource c;
    final /* synthetic */ b0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    n(b0 b0Var, TaskCompletionSource taskCompletionSource, int i, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.d = b0Var;
        this.b = i;
        this.c = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, xa0.y] */
    @Override // xa0.i0
    protected final void a() {
        try {
            this.d.d.e().T(this.d.a, b0.k(this.b), b0.j(), new x(this.d, this.c));
        } catch (RemoteException e) {
            b0.g.c(e, "notifySessionFailed", new Object[0]);
        }
    }
}
