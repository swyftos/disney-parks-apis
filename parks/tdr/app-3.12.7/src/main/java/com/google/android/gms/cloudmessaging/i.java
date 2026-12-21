package com.google.android.gms.cloudmessaging;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class i extends H4.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C2564c f26308b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(C2564c c2564c, Looper looper) {
        super(looper);
        this.f26308b = c2564c;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C2564c.g(this.f26308b, message);
    }
}
