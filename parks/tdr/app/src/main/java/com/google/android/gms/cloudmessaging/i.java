package com.google.android.gms.cloudmessaging;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class i extends I4.f {
    final /* synthetic */ C0775c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(C0775c c0775c, Looper looper) {
        super(looper);
        this.b = c0775c;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C0775c.g(this.b, message);
    }
}
