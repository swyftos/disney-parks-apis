package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class zzc extends ResultReceiver {
    final /* synthetic */ TaskCompletionSource a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzc(c cVar, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.a = taskCompletionSource;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        this.a.trySetResult((Object) null);
    }
}
