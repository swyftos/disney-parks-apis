package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import ob0.i;

/* JADX INFO: loaded from: classes30.dex */
final class f extends e {
    final String d;

    f(g gVar, TaskCompletionSource taskCompletionSource, String str) {
        super(gVar, new i("OnRequestInstallCallback"), taskCompletionSource);
        this.d = str;
    }

    @Override // com.google.android.play.core.review.e, ob0.h
    public final void l(Bundle bundle) throws RemoteException {
        super.l(bundle);
        this.b.trySetResult(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
