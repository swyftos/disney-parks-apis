package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class c implements R4.a.InterfaceC0110a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f31751a;

    public c(d dVar) {
        this.f31751a = dVar;
    }

    @Override // S4.s
    public final void a(String str, String str2, Bundle bundle, long j10) {
        if (this.f31751a.f31752a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", b.a(str2));
            this.f31751a.f31753b.a(2, bundle2);
        }
    }
}
