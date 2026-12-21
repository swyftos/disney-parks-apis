package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class A2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f29480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f29481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f29482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Bundle f29483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f29484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ boolean f29485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ boolean f29486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f29487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ U2 f29488i;

    A2(U2 u10, String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        this.f29488i = u10;
        this.f29480a = str;
        this.f29481b = str2;
        this.f29482c = j10;
        this.f29483d = bundle;
        this.f29484e = z10;
        this.f29485f = z11;
        this.f29486g = z12;
        this.f29487h = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f29488i.w(this.f29480a, this.f29481b, this.f29482c, this.f29483d, this.f29484e, this.f29485f, this.f29486g, this.f29487h);
    }
}
