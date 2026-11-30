package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import ga0.i;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
final class f extends e {
    final String d;

    f(g gVar, TaskCompletionSource taskCompletionSource, String str) {
        super(gVar, new i("OnRequestInstallCallback"), taskCompletionSource);
        this.d = str;
    }

    @Override // com.google.android.play.core.review.e, ga0.h
    public final void m(Bundle bundle) throws RemoteException {
        super.m(bundle);
        this.b.trySetResult(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
