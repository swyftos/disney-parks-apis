package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import cb0.j;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class d extends j {
    final /* synthetic */ TaskCompletionSource b;
    final /* synthetic */ g c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d(g gVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.c = gVar;
        this.b = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, cb0.f] */
    @Override // cb0.j
    protected final void a() {
        try {
            ?? E = this.c.a.e();
            String str = this.c.b;
            Bundle bundleA = bb0.d.a();
            g gVar = this.c;
            E.e(str, bundleA, new f(gVar, this.b, gVar.b));
        } catch (RemoteException e) {
            g.c.c(e, "error requesting in-app review for %s", this.c.b);
            this.b.trySetException(new RuntimeException(e));
        }
    }
}
