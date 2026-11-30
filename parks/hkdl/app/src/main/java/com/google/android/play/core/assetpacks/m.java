package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class m extends xa0.i0 {
    final /* synthetic */ int b;
    final /* synthetic */ String c;
    final /* synthetic */ TaskCompletionSource d;
    final /* synthetic */ int e;
    final /* synthetic */ b0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(b0 b0Var, TaskCompletionSource taskCompletionSource, int i, String str, TaskCompletionSource taskCompletionSource2, int i2) {
        super(taskCompletionSource);
        this.f = b0Var;
        this.b = i;
        this.c = str;
        this.d = taskCompletionSource2;
        this.e = i2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.IInterface, xa0.y] */
    @Override // xa0.i0
    protected final void a() {
        try {
            this.f.d.e().U(this.f.a, b0.C(this.b, this.c), b0.j(), new w(this.f, this.d, this.b, this.c, this.e));
        } catch (RemoteException e) {
            b0.g.c(e, "notifyModuleCompleted", new Object[0]);
        }
    }
}
