package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C3 implements Runnable {
    final /* synthetic */ zzek a;
    final /* synthetic */ F3 b;

    C3(F3 f3, zzek zzekVar) {
        this.b = f3;
        this.a = zzekVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b) {
            try {
                this.b.a = false;
                if (!this.b.c.z()) {
                    this.b.c.a.b().q().a("Connected to remote service");
                    this.b.c.x(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
