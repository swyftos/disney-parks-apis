package com.google.android.gms.internal.identity;

import Q4.B;
import Q4.j;
import S.k;
import X4.C0767k;
import android.app.PendingIntent;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.C0789h;
import com.google.android.gms.common.api.internal.InterfaceC0785d;
import com.google.android.gms.common.api.internal.InterfaceC0792k;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.AbstractC0813g;
import com.google.android.gms.common.internal.C0810d;
import com.google.android.gms.location.LocationRequest;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A extends AbstractC0813g {
    private final k I;
    private final k J;
    private final k V;
    private final k W;

    public A(Context context, Looper looper, C0810d c0810d, InterfaceC0785d interfaceC0785d, InterfaceC0792k interfaceC0792k) {
        super(context, looper, 23, c0810d, interfaceC0785d, interfaceC0792k);
        this.I = new k();
        this.J = new k();
        this.V = new k();
        this.W = new k();
    }

    private final boolean n0(d dVar) {
        d dVar2;
        d[] dVarArrO = o();
        if (dVarArrO != null) {
            int i = 0;
            while (true) {
                if (i >= dVarArrO.length) {
                    dVar2 = null;
                    break;
                }
                dVar2 = dVarArrO[i];
                if (dVar.h().equals(dVar2.h())) {
                    break;
                }
                i++;
            }
            if (dVar2 != null && dVar2.X() >= dVar.X()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final String E() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final String F() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    public final void M(int i) {
        super.M(i);
        synchronized (this.I) {
            this.I.clear();
        }
        synchronized (this.J) {
            this.J.clear();
        }
        synchronized (this.V) {
            this.V.clear();
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    public final boolean S() {
        return true;
    }

    public final void l0(j jVar, PendingIntent pendingIntent, C0767k c0767k) throws RemoteException {
        if (n0(B.n)) {
            ((zzv) D()).q2(jVar, pendingIntent, new zzdj(null, c0767k));
        } else {
            ((zzv) D()).b4(jVar, pendingIntent, new zzdg(c0767k));
        }
    }

    public final void m0(K k, C0767k c0767k) throws RemoteException {
        if (n0(B.n)) {
            ((zzv) D()).D0(k, new zzdj(null, c0767k));
        } else {
            ((zzv) D()).e0(k, new zzdg(c0767k));
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b, com.google.android.gms.common.api.a.f
    public final int n() {
        return 11717000;
    }

    public final void o0(InterfaceC0850u interfaceC0850u, LocationRequest locationRequest, C0767k c0767k) throws RemoteException {
        zzdv zzdvVar;
        C0789h c0789hZza = interfaceC0850u.zza();
        C0789h.a aVarB = c0789hZza.b();
        Objects.requireNonNull(aVarB);
        boolean zN0 = n0(B.j);
        synchronized (this.J) {
            try {
                zzdv zzdvVar2 = (zzdv) this.J.get(aVarB);
                if (zzdvVar2 == null || zN0) {
                    zzdv zzdvVar3 = new zzdv(interfaceC0850u);
                    this.J.put(aVarB, zzdvVar3);
                    zzdvVar = zzdvVar3;
                } else {
                    zzdvVar2.V(c0789hZza);
                    zzdvVar = zzdvVar2;
                    zzdvVar2 = null;
                }
                if (zN0) {
                    ((zzv) D()).v1(C.h(zzdvVar2, zzdvVar, aVarB.a()), locationRequest, new zzdj(null, c0767k));
                } else {
                    ((zzv) D()).L3(new G(1, E.h(null, locationRequest), null, zzdvVar, null, new zzdd(c0767k, zzdvVar), aVarB.a()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p0(C0789h.a aVar, boolean z, C0767k c0767k) throws RemoteException {
        synchronized (this.J) {
            try {
                zzdv zzdvVar = (zzdv) this.J.remove(aVar);
                if (zzdvVar == null) {
                    c0767k.c(Boolean.FALSE);
                    return;
                }
                zzdvVar.r4();
                if (!z) {
                    c0767k.c(Boolean.TRUE);
                } else if (n0(B.j)) {
                    zzv zzvVar = (zzv) D();
                    int iIdentityHashCode = System.identityHashCode(zzdvVar);
                    StringBuilder sb = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 18);
                    sb.append("ILocationCallback@");
                    sb.append(iIdentityHashCode);
                    zzvVar.Y1(C.h(null, zzdvVar, sb.toString()), new zzdj(Boolean.TRUE, c0767k));
                } else {
                    ((zzv) D()).L3(new G(2, null, null, zzdvVar, null, new zzdn(Boolean.TRUE, c0767k), null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof zzv ? (zzv) iInterfaceQueryLocalInterface : new zzu(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b
    public final d[] v() {
        return B.p;
    }
}
