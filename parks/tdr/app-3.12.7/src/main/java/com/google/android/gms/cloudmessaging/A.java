package com.google.android.gms.cloudmessaging;

import W4.C2003k;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f26271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C2003k f26272b = new C2003k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f26273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Bundle f26274d;

    A(int i10, int i11, Bundle bundle) {
        this.f26271a = i10;
        this.f26273c = i11;
        this.f26274d = bundle;
    }

    abstract void a(Bundle bundle);

    abstract boolean b();

    final void c(zzt zztVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + zztVar.toString());
        }
        this.f26272b.b(zztVar);
    }

    final void d(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(obj));
        }
        this.f26272b.c(obj);
    }

    public final String toString() {
        return "Request { what=" + this.f26273c + " id=" + this.f26271a + " oneWay=" + b() + "}";
    }
}
