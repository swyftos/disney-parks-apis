package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C0819m;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1447z3 implements Runnable {
    final /* synthetic */ AtomicReference a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ y4 d;
    final /* synthetic */ boolean e;
    final /* synthetic */ G3 f;

    RunnableC1447z3(G3 g3, AtomicReference atomicReference, String str, String str2, String str3, y4 y4Var, boolean z) {
        this.f = g3;
        this.a = atomicReference;
        this.b = str2;
        this.c = str3;
        this.d = y4Var;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.a) {
            try {
                try {
                    G3 g3 = this.f;
                    zzek zzekVar = g3.d;
                    if (zzekVar == null) {
                        g3.a.b().r().d("(legacy) Failed to get user properties; not connected to service", null, this.b, this.c);
                        this.a.set(Collections.EMPTY_LIST);
                        this.a.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        C0819m.l(this.d);
                        this.a.set(zzekVar.I1(this.b, this.c, this.e, this.d));
                    } else {
                        this.a.set(zzekVar.E2(null, this.b, this.c, this.e));
                    }
                    this.f.E();
                    atomicReference = this.a;
                    atomicReference.notify();
                } catch (RemoteException e) {
                    this.f.a.b().r().d("(legacy) Failed to get user properties; remote exception", null, this.b, e);
                    this.a.set(Collections.EMPTY_LIST);
                    atomicReference = this.a;
                }
            } catch (Throwable th) {
                this.a.notify();
                throw th;
            }
        }
    }
}
