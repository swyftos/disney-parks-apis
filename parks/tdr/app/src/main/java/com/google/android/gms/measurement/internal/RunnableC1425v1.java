package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1425v1 implements Runnable {
    private final InterfaceC1420u1 a;
    private final int b;
    private final Throwable c;
    private final byte[] d;
    private final String e;
    private final Map f;

    /* synthetic */ RunnableC1425v1(String str, InterfaceC1420u1 interfaceC1420u1, int i, Throwable th, byte[] bArr, Map map, T4.f fVar) {
        C0819m.l(interfaceC1420u1);
        this.a = interfaceC1420u1;
        this.b = i;
        this.c = th;
        this.d = bArr;
        this.e = str;
        this.f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(this.e, this.b, this.c, this.d, this.f);
    }
}
