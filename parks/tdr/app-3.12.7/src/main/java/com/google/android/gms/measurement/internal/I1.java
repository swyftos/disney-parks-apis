package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.measurement.zzbq;
import com.google.android.gms.internal.measurement.zzbr;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class I1 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ J1 f29624b;

    I1(J1 j10, String str) {
        this.f29624b = j10;
        this.f29623a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f29624b.f29633a.b().w().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            zzbr zzbrVarS = zzbq.S(iBinder);
            if (zzbrVarS == null) {
                this.f29624b.f29633a.b().w().a("Install Referrer Service implementation was not found");
            } else {
                this.f29624b.f29633a.b().v().a("Install Referrer Service connected");
                this.f29624b.f29633a.a().z(new H1(this, zzbrVarS, this));
            }
        } catch (RuntimeException e10) {
            this.f29624b.f29633a.b().w().b("Exception occurred while calling Install Referrer API", e10);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f29624b.f29633a.b().v().a("Install Referrer Service disconnected");
    }
}
