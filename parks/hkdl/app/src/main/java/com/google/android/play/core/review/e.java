package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import cb0.i;
import cb0.t;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
class e extends cb0.g {
    final i a;
    final TaskCompletionSource b;
    final /* synthetic */ g c;

    e(g gVar, i iVar, TaskCompletionSource taskCompletionSource) {
        this.c = gVar;
        this.a = iVar;
        this.b = taskCompletionSource;
    }

    @Override // cb0.h
    public void w(Bundle bundle) throws RemoteException {
        t tVar = this.c.a;
        if (tVar != null) {
            tVar.r(this.b);
        }
        this.a.d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
