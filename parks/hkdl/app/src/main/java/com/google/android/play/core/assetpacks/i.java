package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class i extends xa0.i0 {
    final /* synthetic */ Map b;
    final /* synthetic */ TaskCompletionSource c;
    final /* synthetic */ b0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(b0 b0Var, TaskCompletionSource taskCompletionSource, Map map, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.d = b0Var;
        this.b = map;
        this.c = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, xa0.y] */
    @Override // xa0.i0
    protected final void a() {
        try {
            this.d.d.e().m(this.d.a, b0.q(this.b), new t(this.d, this.c));
        } catch (RemoteException e) {
            b0.g.c(e, "syncPacks", new Object[0]);
            this.c.trySetException(new RuntimeException(e));
        }
    }
}
