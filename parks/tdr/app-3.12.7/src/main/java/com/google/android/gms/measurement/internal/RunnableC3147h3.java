package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3147h3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f29954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f29955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y4 f29956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f29957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzcf f29958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ G3 f29959f;

    RunnableC3147h3(G3 g10, String str, String str2, y4 y4Var, boolean z10, zzcf zzcfVar) {
        this.f29959f = g10;
        this.f29954a = str;
        this.f29955b = str2;
        this.f29956c = y4Var;
        this.f29957d = z10;
        this.f29958e = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e10;
        Bundle bundle2 = new Bundle();
        try {
            try {
                G3 g10 = this.f29959f;
                zzek zzekVar = g10.f29602d;
                if (zzekVar == null) {
                    g10.f30193a.b().r().c("Failed to get user properties; not connected to service", this.f29954a, this.f29955b);
                    this.f29959f.f30193a.N().F(this.f29958e, bundle2);
                    return;
                }
                C2608m.l(this.f29956c);
                List<p4> listH1 = zzekVar.H1(this.f29954a, this.f29955b, this.f29957d, this.f29956c);
                bundle = new Bundle();
                if (listH1 != null) {
                    for (p4 p4Var : listH1) {
                        String str = p4Var.f30216e;
                        if (str != null) {
                            bundle.putString(p4Var.f30213b, str);
                        } else {
                            Long l10 = p4Var.f30215d;
                            if (l10 != null) {
                                bundle.putLong(p4Var.f30213b, l10.longValue());
                            } else {
                                Double d10 = p4Var.f30218g;
                                if (d10 != null) {
                                    bundle.putDouble(p4Var.f30213b, d10.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    this.f29959f.E();
                    this.f29959f.f30193a.N().F(this.f29958e, bundle);
                } catch (RemoteException e11) {
                    e10 = e11;
                    this.f29959f.f30193a.b().r().c("Failed to get user properties; remote exception", this.f29954a, e10);
                    this.f29959f.f30193a.N().F(this.f29958e, bundle);
                }
            } catch (Throwable th) {
                th = th;
                bundle2 = bundle;
                this.f29959f.f30193a.N().F(this.f29958e, bundle2);
                throw th;
            }
        } catch (RemoteException e12) {
            bundle = bundle2;
            e10 = e12;
        } catch (Throwable th2) {
            th = th2;
            this.f29959f.f30193a.N().F(this.f29958e, bundle2);
            throw th;
        }
    }
}
