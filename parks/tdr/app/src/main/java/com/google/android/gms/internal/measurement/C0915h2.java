package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0915h2 extends ContentObserver {
    final /* synthetic */ C0923i2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0915h2(C0923i2 c0923i2, Handler handler) {
        super(null);
        this.a = c0923i2;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.f();
    }
}
