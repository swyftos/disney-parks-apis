package com.google.mlkit.common.sdkinternal;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
enum u implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        g.a().a.post(runnable);
    }
}
