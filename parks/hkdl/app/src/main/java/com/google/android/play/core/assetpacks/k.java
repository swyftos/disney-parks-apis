package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class k extends ResultReceiver {
    final /* synthetic */ TaskCompletionSource a;
    final /* synthetic */ a4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    k(a4 a4Var, Handler handler, TaskCompletionSource taskCompletionSource) {
        super(handler);
        this.b = a4Var;
        this.a = taskCompletionSource;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        if (i == 1) {
            this.a.trySetResult(-1);
            this.b.f.b(null);
            return;
        }
        TaskCompletionSource taskCompletionSource = this.a;
        if (i != 2) {
            taskCompletionSource.trySetException(new a(-100));
        } else {
            taskCompletionSource.trySetResult(0);
        }
    }
}
