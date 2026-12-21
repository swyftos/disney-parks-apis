package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class B2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f29503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f29504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Object f29505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f29506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ U2 f29507e;

    B2(U2 u10, String str, String str2, Object obj, long j10) {
        this.f29507e = u10;
        this.f29503a = str;
        this.f29504b = str2;
        this.f29505c = obj;
        this.f29506d = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29507e.M(this.f29503a, this.f29504b, this.f29505c, this.f29506d);
    }
}
