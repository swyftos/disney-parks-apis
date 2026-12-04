package com.google.android.gms.internal.identity;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final /* synthetic */ class ExecutorC0840j implements Executor {
    static final /* synthetic */ ExecutorC0840j a = new ExecutorC0840j();

    private /* synthetic */ ExecutorC0840j() {
    }

    @Override // java.util.concurrent.Executor
    public final /* synthetic */ void execute(Runnable runnable) {
        runnable.run();
    }
}
