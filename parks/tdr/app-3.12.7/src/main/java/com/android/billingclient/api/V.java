package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.zzat;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class V implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ X f23482a;

    /* synthetic */ V(X x10, W w10) {
        Objects.requireNonNull(x10);
        this.f23482a = x10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Billing Override Service connected.");
        X x10 = this.f23482a;
        x10.f23485M = zzat.S(iBinder);
        x10.f23484L = 2;
        x10.L0(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "Billing Override Service disconnected.");
        X x10 = this.f23482a;
        x10.f23485M = null;
        x10.f23484L = 0;
    }
}
