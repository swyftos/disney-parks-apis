package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.RemoteException;
import cb0.i;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class f extends e {
    final String d;

    f(g gVar, TaskCompletionSource taskCompletionSource, String str) {
        super(gVar, new i("OnRequestInstallCallback"), taskCompletionSource);
        this.d = str;
    }

    @Override // com.google.android.play.core.review.e, cb0.h
    public final void w(Bundle bundle) throws RemoteException {
        super.w(bundle);
        this.b.trySetResult(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
