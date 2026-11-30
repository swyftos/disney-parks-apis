package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class o extends xa0.i0 {
    final /* synthetic */ int b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ int e;
    final /* synthetic */ TaskCompletionSource f;
    final /* synthetic */ b0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    o(b0 b0Var, TaskCompletionSource taskCompletionSource, int i, String str, String str2, int i2, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.g = b0Var;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = i2;
        this.f = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, xa0.y] */
    @Override // xa0.i0
    protected final void a() {
        try {
            this.g.d.e().O(this.g.a, b0.n(this.b, this.c, this.d, this.e), b0.j(), new s(this.g, this.f));
        } catch (RemoteException e) {
            b0.g.b("getChunkFileDescriptor(%s, %s, %d, session=%d)", this.c, this.d, Integer.valueOf(this.e), Integer.valueOf(this.b));
            this.f.trySetException(new RuntimeException(e));
        }
    }
}
