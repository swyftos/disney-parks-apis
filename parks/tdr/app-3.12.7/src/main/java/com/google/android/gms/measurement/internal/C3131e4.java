package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3131e4 implements InterfaceC3209u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f29920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m4 f29921b;

    C3131e4(m4 m4Var, String str) {
        this.f29921b = m4Var;
        this.f29920a = str;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC3209u1
    public final void a(String str, int i10, Throwable th, byte[] bArr, Map map) {
        this.f29921b.p(i10, th, bArr, this.f29920a);
    }
}
