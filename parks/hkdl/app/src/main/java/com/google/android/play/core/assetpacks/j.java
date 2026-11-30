package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class j extends xa0.i0 {
    final /* synthetic */ List b;
    final /* synthetic */ Map c;
    final /* synthetic */ TaskCompletionSource d;
    final /* synthetic */ k0 e;
    final /* synthetic */ b0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(b0 b0Var, TaskCompletionSource taskCompletionSource, List list, Map map, TaskCompletionSource taskCompletionSource2, k0 k0Var) {
        super(taskCompletionSource);
        this.f = b0Var;
        this.b = list;
        this.c = map;
        this.d = taskCompletionSource2;
        this.e = k0Var;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [android.os.IInterface, xa0.y] */
    @Override // xa0.i0
    protected final void a() {
        ArrayList arrayListY = b0.y(this.b);
        try {
            ?? E = this.f.d.e();
            String str = this.f.a;
            Bundle bundleQ = b0.q(this.c);
            b0 b0Var = this.f;
            E.t(str, arrayListY, bundleQ, new z(b0Var, this.d, b0Var.b, b0Var.c, this.e));
        } catch (RemoteException e) {
            b0.g.c(e, "getPackStates(%s)", this.b);
            this.d.trySetException(new RuntimeException(e));
        }
    }
}
