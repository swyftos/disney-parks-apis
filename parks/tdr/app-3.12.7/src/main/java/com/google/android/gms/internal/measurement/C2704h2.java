package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2704h2 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C2712i2 f27451a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2704h2(C2712i2 c2712i2, Handler handler) {
        super(null);
        this.f27451a = c2712i2;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        this.f27451a.f();
    }
}
