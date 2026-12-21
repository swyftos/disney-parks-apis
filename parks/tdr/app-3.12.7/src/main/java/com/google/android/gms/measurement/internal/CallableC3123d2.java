package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class CallableC3123d2 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f29905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f29906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f29907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzgw f29908d;

    CallableC3123d2(zzgw zzgwVar, String str, String str2, String str3) {
        this.f29908d = zzgwVar;
        this.f29905a = str;
        this.f29906b = str2;
        this.f29907c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        this.f29908d.f30428f.e();
        return this.f29908d.f30428f.W().a0(this.f29905a, this.f29906b, this.f29907c);
    }
}
