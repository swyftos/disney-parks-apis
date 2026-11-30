package com.assaabloy.mobilekeys.api.internal.e;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e implements Executor {
    private static final Handler c = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c.post(runnable);
    }
}
