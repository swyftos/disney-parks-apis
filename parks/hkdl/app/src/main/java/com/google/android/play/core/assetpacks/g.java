package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class g extends xa0.i0 {
    final /* synthetic */ List b;
    final /* synthetic */ Map c;
    final /* synthetic */ TaskCompletionSource d;
    final /* synthetic */ b0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(b0 b0Var, TaskCompletionSource taskCompletionSource, List list, Map map, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.e = b0Var;
        this.b = list;
        this.c = map;
        this.d = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [android.os.IInterface, xa0.y] */
    @Override // xa0.i0
    protected final void a() {
        ArrayList arrayListY = b0.y(this.b);
        try {
            ?? E = this.e.d.e();
            String str = this.e.a;
            Bundle bundleQ = b0.q(this.c);
            b0 b0Var = this.e;
            E.q(str, arrayListY, bundleQ, new a0(b0Var, this.d, b0Var.b, b0Var.c));
        } catch (RemoteException e) {
            b0.g.c(e, "startDownload(%s)", this.b);
            this.d.trySetException(new RuntimeException(e));
        }
    }
}
