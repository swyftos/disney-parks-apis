package com.google.android.gms.internal.identity;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final /* synthetic */ class ExecutorC2629j implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ ExecutorC2629j f26948a = new ExecutorC2629j();

    private /* synthetic */ ExecutorC2629j() {
    }

    @Override // java.util.concurrent.Executor
    public final /* synthetic */ void execute(Runnable runnable) {
        runnable.run();
    }
}
