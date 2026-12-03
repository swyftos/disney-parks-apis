package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1342e4 implements InterfaceC1420u1 {
    final /* synthetic */ String a;
    final /* synthetic */ m4 b;

    C1342e4(m4 m4Var, String str) {
        this.b = m4Var;
        this.a = str;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1420u1
    public final void a(String str, int i, Throwable th, byte[] bArr, Map map) {
        this.b.p(i, th, bArr, this.a);
    }
}
