package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import ga0.i;
import ga0.t;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
class e extends ga0.g {
    final i a;
    final TaskCompletionSource b;
    final /* synthetic */ g c;

    e(g gVar, i iVar, TaskCompletionSource taskCompletionSource) {
        this.c = gVar;
        this.a = iVar;
        this.b = taskCompletionSource;
    }

    @Override // ga0.h
    public void m(Bundle bundle) throws RemoteException {
        t tVar = this.c.a;
        if (tVar != null) {
            tVar.r(this.b);
        }
        this.a.d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
