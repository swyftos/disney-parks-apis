package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.zzat;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class V implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ X f14004a;

    /* synthetic */ V(X x4, W w4) {
        Objects.requireNonNull(x4);
        this.f14004a = x4;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.G.k("BillingClientTesting", "Billing Override Service connected.");
        X x4 = this.f14004a;
        x4.f14007M = zzat.S(iBinder);
        x4.f14006L = 2;
        x4.L0(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.G.l("BillingClientTesting", "Billing Override Service disconnected.");
        X x4 = this.f14004a;
        x4.f14007M = null;
        x4.f14006L = 0;
    }
}
