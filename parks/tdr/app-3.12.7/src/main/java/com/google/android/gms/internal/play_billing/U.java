package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class U {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final U f28886d = new U();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Runnable f28887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f28888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    U f28889c;

    U() {
        this.f28887a = null;
        this.f28888b = null;
    }

    U(Runnable runnable, Executor executor) {
        this.f28887a = runnable;
        this.f28888b = executor;
    }
}
