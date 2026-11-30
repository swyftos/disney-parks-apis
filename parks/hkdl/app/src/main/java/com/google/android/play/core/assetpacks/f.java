package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class f extends xa0.i0 {
    final /* synthetic */ String b;
    final /* synthetic */ TaskCompletionSource c;
    final /* synthetic */ b0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(b0 b0Var, TaskCompletionSource taskCompletionSource, String str, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.d = b0Var;
        this.b = str;
        this.c = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, xa0.y] */
    @Override // xa0.i0
    protected final void a() {
        try {
            this.d.d.e().V(this.d.a, b0.C(0, this.b), b0.j(), new y(this.d, this.c));
        } catch (RemoteException e) {
            b0.g.c(e, "removePack(%s)", this.b);
        }
    }
}
