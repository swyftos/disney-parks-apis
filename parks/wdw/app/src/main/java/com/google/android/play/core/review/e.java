package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import ob0.i;
import ob0.t;

/* JADX INFO: loaded from: classes30.dex */
class e extends ob0.g {
    final i a;
    final TaskCompletionSource b;
    final /* synthetic */ g c;

    e(g gVar, i iVar, TaskCompletionSource taskCompletionSource) {
        this.c = gVar;
        this.a = iVar;
        this.b = taskCompletionSource;
    }

    @Override // ob0.h
    public void l(Bundle bundle) throws RemoteException {
        t tVar = this.c.a;
        if (tVar != null) {
            tVar.r(this.b);
        }
        this.a.d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
