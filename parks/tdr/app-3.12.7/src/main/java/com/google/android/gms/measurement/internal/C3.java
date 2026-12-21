package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzek f29526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ F3 f29527b;

    C3(F3 f10, zzek zzekVar) {
        this.f29527b = f10;
        this.f29526a = zzekVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f29527b) {
            try {
                this.f29527b.f29570a = false;
                if (!this.f29527b.f29572c.z()) {
                    this.f29527b.f29572c.f30193a.b().q().a("Connected to remote service");
                    this.f29527b.f29572c.x(this.f29526a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
