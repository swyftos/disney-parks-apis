package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.measurement.zzbq;
import com.google.android.gms.internal.measurement.zzbr;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class I1 implements ServiceConnection {
    private final String a;
    final /* synthetic */ J1 b;

    I1(J1 j1, String str) {
        this.b = j1;
        this.a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.b.a.b().w().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            zzbr zzbrVarS = zzbq.S(iBinder);
            if (zzbrVarS == null) {
                this.b.a.b().w().a("Install Referrer Service implementation was not found");
            } else {
                this.b.a.b().v().a("Install Referrer Service connected");
                this.b.a.a().z(new H1(this, zzbrVarS, this));
            }
        } catch (RuntimeException e) {
            this.b.a.b().w().b("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.b.a.b().v().a("Install Referrer Service disconnected");
    }
}
