package com.google.android.gms.internal.identity;

import P4.B;
import P4.j;
import S.k;
import W4.C2003k;
import android.app.PendingIntent;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.C2578h;
import com.google.android.gms.common.api.internal.InterfaceC2574d;
import com.google.android.gms.common.api.internal.InterfaceC2581k;
import com.google.android.gms.common.d;
import com.google.android.gms.common.internal.AbstractC2602g;
import com.google.android.gms.common.internal.C2599d;
import com.google.android.gms.location.LocationRequest;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A extends AbstractC2602g {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final k f26884I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final k f26885J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final k f26886V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final k f26887W;

    public A(Context context, Looper looper, C2599d c2599d, InterfaceC2574d interfaceC2574d, InterfaceC2581k interfaceC2581k) {
        super(context, looper, 23, c2599d, interfaceC2574d, interfaceC2581k);
        this.f26884I = new k();
        this.f26885J = new k();
        this.f26886V = new k();
        this.f26887W = new k();
    }

    private final boolean n0(d dVar) {
        d dVar2;
        d[] dVarArrO = o();
        if (dVarArrO != null) {
            int i10 = 0;
            while (true) {
                if (i10 >= dVarArrO.length) {
                    dVar2 = null;
                    break;
                }
                dVar2 = dVarArrO[i10];
                if (dVar.h().equals(dVar2.h())) {
                    break;
                }
                i10++;
            }
            if (dVar2 != null && dVar2.X() >= dVar.X()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final String E() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final String F() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    public final void M(int i10) {
        super.M(i10);
        synchronized (this.f26884I) {
            this.f26884I.clear();
        }
        synchronized (this.f26885J) {
            this.f26885J.clear();
        }
        synchronized (this.f26886V) {
            this.f26886V.clear();
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    public final boolean S() {
        return true;
    }

    public final void l0(j jVar, PendingIntent pendingIntent, C2003k c2003k) throws RemoteException {
        if (n0(B.f9731n)) {
            ((zzv) D()).K1(jVar, pendingIntent, new zzdj(null, c2003k));
        } else {
            ((zzv) D()).V3(jVar, pendingIntent, new zzdg(c2003k));
        }
    }

    public final void m0(K k10, C2003k c2003k) throws RemoteException {
        if (n0(B.f9731n)) {
            ((zzv) D()).D0(k10, new zzdj(null, c2003k));
        } else {
            ((zzv) D()).f0(k10, new zzdg(c2003k));
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b, com.google.android.gms.common.api.a.f
    public final int n() {
        return 11717000;
    }

    public final void o0(InterfaceC2639u interfaceC2639u, LocationRequest locationRequest, C2003k c2003k) throws RemoteException {
        zzdv zzdvVar;
        C2578h c2578hZza = interfaceC2639u.zza();
        C2578h.a aVarB = c2578hZza.b();
        Objects.requireNonNull(aVarB);
        boolean zN0 = n0(B.f9727j);
        synchronized (this.f26885J) {
            try {
                zzdv zzdvVar2 = (zzdv) this.f26885J.get(aVarB);
                if (zzdvVar2 == null || zN0) {
                    zzdv zzdvVar3 = new zzdv(interfaceC2639u);
                    this.f26885J.put(aVarB, zzdvVar3);
                    zzdvVar = zzdvVar3;
                } else {
                    zzdvVar2.V(c2578hZza);
                    zzdvVar = zzdvVar2;
                    zzdvVar2 = null;
                }
                if (zN0) {
                    ((zzv) D()).u1(C.h(zzdvVar2, zzdvVar, aVarB.a()), locationRequest, new zzdj(null, c2003k));
                } else {
                    ((zzv) D()).K3(new G(1, E.h(null, locationRequest), null, zzdvVar, null, new zzdd(c2003k, zzdvVar), aVarB.a()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p0(C2578h.a aVar, boolean z10, C2003k c2003k) throws RemoteException {
        synchronized (this.f26885J) {
            try {
                zzdv zzdvVar = (zzdv) this.f26885J.remove(aVar);
                if (zzdvVar == null) {
                    c2003k.c(Boolean.FALSE);
                    return;
                }
                zzdvVar.r4();
                if (!z10) {
                    c2003k.c(Boolean.TRUE);
                } else if (n0(B.f9727j)) {
                    zzv zzvVar = (zzv) D();
                    int iIdentityHashCode = System.identityHashCode(zzdvVar);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 18);
                    sb2.append("ILocationCallback@");
                    sb2.append(iIdentityHashCode);
                    zzvVar.Y1(C.h(null, zzdvVar, sb2.toString()), new zzdj(Boolean.TRUE, c2003k));
                } else {
                    ((zzv) D()).K3(new G(2, null, null, zzdvVar, null, new zzdn(Boolean.TRUE, c2003k), null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    protected final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof zzv ? (zzv) iInterfaceQueryLocalInterface : new zzu(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b
    public final d[] v() {
        return B.f9733p;
    }
}
