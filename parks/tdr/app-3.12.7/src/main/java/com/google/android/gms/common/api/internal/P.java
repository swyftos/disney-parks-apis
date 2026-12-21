package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class P extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f26420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O f26421b;

    public P(O o10) {
        this.f26421b = o10;
    }

    public final void a(Context context) {
        this.f26420a = context;
    }

    public final synchronized void b() {
        try {
            Context context = this.f26420a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f26420a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f26421b.a();
            b();
        }
    }
}
