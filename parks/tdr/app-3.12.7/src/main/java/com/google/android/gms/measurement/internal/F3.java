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
import com.google.android.gms.common.internal.AbstractC2597b;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
public final class F3 implements ServiceConnection, AbstractC2597b.a, AbstractC2597b.InterfaceC0288b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f29570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile C3180o1 f29571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ G3 f29572c;

    protected F3(G3 g10) {
        this.f29572c = g10;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b.a
    public final void G(Bundle bundle) {
        C2608m.e("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                C2608m.l(this.f29571b);
                this.f29572c.f30193a.a().z(new C3(this, (zzek) this.f29571b.D()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f29571b = null;
                this.f29570a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b.a
    public final void S(int i10) {
        C2608m.e("MeasurementServiceConnection.onConnectionSuspended");
        this.f29572c.f30193a.b().q().a("Service connection suspended");
        this.f29572c.f30193a.a().z(new D3(this));
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b.InterfaceC0288b
    public final void V(com.google.android.gms.common.b bVar) {
        C2608m.e("MeasurementServiceConnection.onConnectionFailed");
        C3199s1 c3199s1E = this.f29572c.f30193a.E();
        if (c3199s1E != null) {
            c3199s1E.w().b("Service connection failed", bVar);
        }
        synchronized (this) {
            this.f29570a = false;
            this.f29571b = null;
        }
        this.f29572c.f30193a.a().z(new E3(this));
    }

    public final void b(Intent intent) {
        this.f29572c.h();
        Context contextF = this.f29572c.f30193a.f();
        p331z4.a aVarB = p331z4.a.b();
        synchronized (this) {
            try {
                if (this.f29570a) {
                    this.f29572c.f30193a.b().v().a("Connection attempt already in progress");
                    return;
                }
                this.f29572c.f30193a.b().v().a("Using local app measurement service");
                this.f29570a = true;
                aVarB.a(contextF, intent, this.f29572c.f29601c, 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        this.f29572c.h();
        Context contextF = this.f29572c.f30193a.f();
        synchronized (this) {
            try {
                if (this.f29570a) {
                    this.f29572c.f30193a.b().v().a("Connection attempt already in progress");
                    return;
                }
                if (this.f29571b != null && (this.f29571b.d() || this.f29571b.b())) {
                    this.f29572c.f30193a.b().v().a("Already awaiting connection attempt");
                    return;
                }
                this.f29571b = new C3180o1(contextF, Looper.getMainLooper(), this, this);
                this.f29572c.f30193a.b().v().a("Connecting to remote service");
                this.f29570a = true;
                C2608m.l(this.f29571b);
                this.f29571b.q();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (this.f29571b != null && (this.f29571b.b() || this.f29571b.d())) {
            this.f29571b.a();
        }
        this.f29571b = null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C2608m.e("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f29570a = false;
                this.f29572c.f30193a.b().r().a("Service connected with null binder");
                return;
            }
            zzek zzeiVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    zzeiVar = iInterfaceQueryLocalInterface instanceof zzek ? (zzek) iInterfaceQueryLocalInterface : new zzei(iBinder);
                    this.f29572c.f30193a.b().v().a("Bound to IMeasurementService interface");
                } else {
                    this.f29572c.f30193a.b().r().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f29572c.f30193a.b().r().a("Service connect failed to get IMeasurementService");
            }
            if (zzeiVar == null) {
                this.f29570a = false;
                try {
                    p331z4.a.b().c(this.f29572c.f30193a.f(), this.f29572c.f29601c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f29572c.f30193a.a().z(new A3(this, zzeiVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C2608m.e("MeasurementServiceConnection.onServiceDisconnected");
        this.f29572c.f30193a.b().q().a("Service disconnected");
        this.f29572c.f30193a.a().z(new B3(this, componentName));
    }
}
