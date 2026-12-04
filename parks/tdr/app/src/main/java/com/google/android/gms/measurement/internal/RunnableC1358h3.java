package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1358h3 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ y4 c;
    final /* synthetic */ boolean d;
    final /* synthetic */ zzcf e;
    final /* synthetic */ G3 f;

    RunnableC1358h3(G3 g3, String str, String str2, y4 y4Var, boolean z, zzcf zzcfVar) {
        this.f = g3;
        this.a = str;
        this.b = str2;
        this.c = y4Var;
        this.d = z;
        this.e = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e;
        Bundle bundle2 = new Bundle();
        try {
            try {
                G3 g3 = this.f;
                zzek zzekVar = g3.d;
                if (zzekVar == null) {
                    g3.a.b().r().c("Failed to get user properties; not connected to service", this.a, this.b);
                    this.f.a.N().F(this.e, bundle2);
                    return;
                }
                C0819m.l(this.c);
                List<p4> listI1 = zzekVar.I1(this.a, this.b, this.d, this.c);
                bundle = new Bundle();
                if (listI1 != null) {
                    for (p4 p4Var : listI1) {
                        String str = p4Var.e;
                        if (str != null) {
                            bundle.putString(p4Var.b, str);
                        } else {
                            Long l = p4Var.d;
                            if (l != null) {
                                bundle.putLong(p4Var.b, l.longValue());
                            } else {
                                Double d = p4Var.g;
                                if (d != null) {
                                    bundle.putDouble(p4Var.b, d.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    this.f.E();
                    this.f.a.N().F(this.e, bundle);
                } catch (RemoteException e2) {
                    e = e2;
                    this.f.a.b().r().c("Failed to get user properties; remote exception", this.a, e);
                    this.f.a.N().F(this.e, bundle);
                }
            } catch (Throwable th) {
                th = th;
                bundle2 = bundle;
                this.f.a.N().F(this.e, bundle2);
                throw th;
            }
        } catch (RemoteException e3) {
            bundle = bundle2;
            e = e3;
        } catch (Throwable th2) {
            th = th2;
            this.f.a.N().F(this.e, bundle2);
            throw th;
        }
    }
}
