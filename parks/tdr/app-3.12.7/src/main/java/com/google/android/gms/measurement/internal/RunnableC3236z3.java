package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3236z3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f30422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f30423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f30424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ y4 f30425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f30426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ G3 f30427f;

    RunnableC3236z3(G3 g10, AtomicReference atomicReference, String str, String str2, String str3, y4 y4Var, boolean z10) {
        this.f30427f = g10;
        this.f30422a = atomicReference;
        this.f30423b = str2;
        this.f30424c = str3;
        this.f30425d = y4Var;
        this.f30426e = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.f30422a) {
            try {
                try {
                    G3 g10 = this.f30427f;
                    zzek zzekVar = g10.f29602d;
                    if (zzekVar == null) {
                        g10.f30193a.b().r().d("(legacy) Failed to get user properties; not connected to service", null, this.f30423b, this.f30424c);
                        this.f30422a.set(Collections.EMPTY_LIST);
                        this.f30422a.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        C2608m.l(this.f30425d);
                        this.f30422a.set(zzekVar.H1(this.f30423b, this.f30424c, this.f30426e, this.f30425d));
                    } else {
                        this.f30422a.set(zzekVar.G2(null, this.f30423b, this.f30424c, this.f30426e));
                    }
                    this.f30427f.E();
                    atomicReference = this.f30422a;
                    atomicReference.notify();
                } catch (RemoteException e10) {
                    this.f30427f.f30193a.b().r().d("(legacy) Failed to get user properties; remote exception", null, this.f30423b, e10);
                    this.f30422a.set(Collections.EMPTY_LIST);
                    atomicReference = this.f30422a;
                }
            } catch (Throwable th) {
                this.f30422a.notify();
                throw th;
            }
        }
    }
}
