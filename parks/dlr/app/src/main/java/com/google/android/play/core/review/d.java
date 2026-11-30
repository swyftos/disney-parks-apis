package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import ga0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class d extends j {
    final /* synthetic */ TaskCompletionSource b;
    final /* synthetic */ g c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d(g gVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.c = gVar;
        this.b = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, ga0.f] */
    @Override // ga0.j
    protected final void a() {
        try {
            ?? E = this.c.a.e();
            String str = this.c.b;
            Bundle bundleA = fa0.d.a();
            g gVar = this.c;
            E.u(str, bundleA, new f(gVar, this.b, gVar.b));
        } catch (RemoteException e) {
            g.c.c(e, "error requesting in-app review for %s", this.c.b);
            this.b.trySetException(new RuntimeException(e));
        }
    }
}
