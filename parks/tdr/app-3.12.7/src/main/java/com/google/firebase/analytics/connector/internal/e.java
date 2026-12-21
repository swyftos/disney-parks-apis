package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class e implements R4.a.InterfaceC0110a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f31756a;

    public e(f fVar) {
        this.f31756a = fVar;
    }

    @Override // S4.s
    public final void a(String str, String str2, Bundle bundle, long j10) {
        if (str == null || str.equals("crash") || !b.e(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j10);
        bundle2.putBundle("params", bundle);
        this.f31756a.f31757a.a(3, bundle2);
    }
}
