package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class CallableC3166l2 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f30126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzgw f30127b;

    CallableC3166l2(zzgw zzgwVar, String str) {
        this.f30127b = zzgwVar;
        this.f30126a = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        this.f30127b.f30428f.e();
        return this.f30127b.f30428f.W().c0(this.f30126a);
    }
}
