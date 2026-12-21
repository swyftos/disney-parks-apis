package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3226x3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f30375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f30376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f30377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ y4 f30378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ G3 f30379e;

    RunnableC3226x3(G3 g10, AtomicReference atomicReference, String str, String str2, String str3, y4 y4Var) {
        this.f30379e = g10;
        this.f30375a = atomicReference;
        this.f30376b = str2;
        this.f30377c = str3;
        this.f30378d = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.f30375a) {
            try {
                try {
                    G3 g10 = this.f30379e;
                    zzek zzekVar = g10.f29602d;
                    if (zzekVar == null) {
                        g10.f30193a.b().r().d("(legacy) Failed to get conditional properties; not connected to service", null, this.f30376b, this.f30377c);
                        this.f30375a.set(Collections.EMPTY_LIST);
                        this.f30375a.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        C2608m.l(this.f30378d);
                        this.f30375a.set(zzekVar.F3(this.f30376b, this.f30377c, this.f30378d));
                    } else {
                        this.f30375a.set(zzekVar.c3(null, this.f30376b, this.f30377c));
                    }
                    this.f30379e.E();
                    atomicReference = this.f30375a;
                    atomicReference.notify();
                } catch (RemoteException e10) {
                    this.f30379e.f30193a.b().r().d("(legacy) Failed to get conditional properties; remote exception", null, this.f30376b, e10);
                    this.f30375a.set(Collections.EMPTY_LIST);
                    atomicReference = this.f30375a;
                }
            } catch (Throwable th) {
                this.f30375a.notify();
                throw th;
            }
        }
    }
}
