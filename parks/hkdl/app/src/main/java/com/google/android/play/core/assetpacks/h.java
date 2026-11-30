package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class h extends xa0.i0 {
    final /* synthetic */ List b;
    final /* synthetic */ TaskCompletionSource c;
    final /* synthetic */ b0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h(b0 b0Var, TaskCompletionSource taskCompletionSource, List list, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.d = b0Var;
        this.b = list;
        this.c = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.os.IInterface, xa0.y] */
    @Override // xa0.i0
    protected final void a() {
        try {
            this.d.d.e().G(this.d.a, b0.y(this.b), b0.j(), new r(this.d, this.c));
        } catch (RemoteException e) {
            b0.g.c(e, "cancelDownloads(%s)", this.b);
        }
    }
}
