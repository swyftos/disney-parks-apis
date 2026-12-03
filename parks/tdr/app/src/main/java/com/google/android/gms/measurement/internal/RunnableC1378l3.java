package com.google.android.gms.measurement.internal;

import T4.EnumC0754a;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1378l3 implements Runnable {
    final /* synthetic */ AtomicReference a;
    final /* synthetic */ y4 b;
    final /* synthetic */ G3 c;

    RunnableC1378l3(G3 g3, AtomicReference atomicReference, y4 y4Var) {
        this.c = g3;
        this.a = atomicReference;
        this.b = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.a) {
            try {
                try {
                    if (this.c.a.F().q().i(EnumC0754a.ANALYTICS_STORAGE)) {
                        G3 g3 = this.c;
                        zzek zzekVar = g3.d;
                        if (zzekVar != null) {
                            C0819m.l(this.b);
                            this.a.set(zzekVar.V2(this.b));
                            String str = (String) this.a.get();
                            if (str != null) {
                                this.c.a.I().C(str);
                                this.c.a.F().g.b(str);
                            }
                            this.c.E();
                            atomicReference = this.a;
                            atomicReference.notify();
                            return;
                        }
                        g3.a.b().r().a("Failed to get app instance id");
                        this.a.notify();
                    } else {
                        this.c.a.b().x().a("Analytics storage consent denied; will not get app instance id");
                        this.c.a.I().C(null);
                        this.c.a.F().g.b(null);
                        this.a.set(null);
                        this.a.notify();
                    }
                } catch (RemoteException e) {
                    this.c.a.b().r().b("Failed to get app instance id", e);
                    atomicReference = this.a;
                }
            } catch (Throwable th) {
                this.a.notify();
                throw th;
            }
        }
    }
}
