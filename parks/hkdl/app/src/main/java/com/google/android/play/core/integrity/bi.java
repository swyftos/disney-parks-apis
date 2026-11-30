package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.m0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
class bi extends m0 {
    final TaskCompletionSource a;
    final /* synthetic */ bn b;

    bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        this.b = bnVar;
        this.a = taskCompletionSource;
    }

    @Override // com.google.android.play.integrity.internal.n0
    public final void b(Bundle bundle) throws RemoteException {
        this.b.a.v(this.a);
    }

    @Override // com.google.android.play.integrity.internal.n0
    public void c(Bundle bundle) throws RemoteException {
        this.b.a.v(this.a);
    }

    @Override // com.google.android.play.integrity.internal.n0
    public final void d(Bundle bundle) throws RemoteException {
        this.b.a.v(this.a);
    }

    @Override // com.google.android.play.integrity.internal.n0
    public void e(Bundle bundle) throws RemoteException {
        this.b.a.v(this.a);
    }
}
