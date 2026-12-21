package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3214v1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3209u1 f30340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Throwable f30342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f30343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f30344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f30345f;

    /* synthetic */ RunnableC3214v1(String str, InterfaceC3209u1 interfaceC3209u1, int i10, Throwable th, byte[] bArr, Map map, S4.f fVar) {
        C2608m.l(interfaceC3209u1);
        this.f30340a = interfaceC3209u1;
        this.f30341b = i10;
        this.f30342c = th;
        this.f30343d = bArr;
        this.f30344e = str;
        this.f30345f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f30340a.a(this.f30344e, this.f30341b, this.f30342c, this.f30343d, this.f30345f);
    }
}
