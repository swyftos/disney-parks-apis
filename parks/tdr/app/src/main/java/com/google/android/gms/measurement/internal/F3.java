package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.internal.AbstractC0808b;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
public final class F3 implements ServiceConnection, AbstractC0808b.a, AbstractC0808b.InterfaceC0054b {
    private volatile boolean a;
    private volatile C1391o1 b;
    final /* synthetic */ G3 c;

    protected F3(G3 g3) {
        this.c = g3;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b.a
    public final void G(Bundle bundle) {
        C0819m.e("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                C0819m.l(this.b);
                this.c.a.a().z(new C3(this, (zzek) this.b.D()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.b = null;
                this.a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b.a
    public final void S(int i) {
        C0819m.e("MeasurementServiceConnection.onConnectionSuspended");
        this.c.a.b().q().a("Service connection suspended");
        this.c.a.a().z(new D3(this));
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b.InterfaceC0054b
    public final void V(com.google.android.gms.common.b bVar) {
        C0819m.e("MeasurementServiceConnection.onConnectionFailed");
        C1410s1 c1410s1E = this.c.a.E();
        if (c1410s1E != null) {
            c1410s1E.w().b("Service connection failed", bVar);
        }
        synchronized (this) {
            this.a = false;
            this.b = null;
        }
        this.c.a.a().z(new E3(this));
    }

    public final void b(Intent intent) {
        this.c.h();
        Context contextF = this.c.a.f();
        A4.a aVarB = A4.a.b();
        synchronized (this) {
            try {
                if (this.a) {
                    this.c.a.b().v().a("Connection attempt already in progress");
                    return;
                }
                this.c.a.b().v().a("Using local app measurement service");
                this.a = true;
                aVarB.a(contextF, intent, this.c.c, 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        this.c.h();
        Context contextF = this.c.a.f();
        synchronized (this) {
            try {
                if (this.a) {
                    this.c.a.b().v().a("Connection attempt already in progress");
                    return;
                }
                if (this.b != null && (this.b.d() || this.b.b())) {
                    this.c.a.b().v().a("Already awaiting connection attempt");
                    return;
                }
                this.b = new C1391o1(contextF, Looper.getMainLooper(), this, this);
                this.c.a.b().v().a("Connecting to remote service");
                this.a = true;
                C0819m.l(this.b);
                this.b.q();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (this.b != null && (this.b.b() || this.b.d())) {
            this.b.a();
        }
        this.b = null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C0819m.e("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.a = false;
                this.c.a.b().r().a("Service connected with null binder");
                return;
            }
            zzek zzeiVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    zzeiVar = iInterfaceQueryLocalInterface instanceof zzek ? (zzek) iInterfaceQueryLocalInterface : new zzei(iBinder);
                    this.c.a.b().v().a("Bound to IMeasurementService interface");
                } else {
                    this.c.a.b().r().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.c.a.b().r().a("Service connect failed to get IMeasurementService");
            }
            if (zzeiVar == null) {
                this.a = false;
                try {
                    A4.a.b().c(this.c.a.f(), this.c.c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.c.a.a().z(new A3(this, zzeiVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C0819m.e("MeasurementServiceConnection.onServiceDisconnected");
        this.c.a.b().q().a("Service disconnected");
        this.c.a.a().z(new B3(this, componentName));
    }
}
