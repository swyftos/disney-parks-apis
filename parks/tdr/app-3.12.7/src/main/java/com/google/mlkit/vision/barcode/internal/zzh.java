package com.google.mlkit.vision.barcode.internal;

import D6.C0769i;
import D6.m;
import L4.C1202g7;
import L4.C1224i7;
import L4.H9;
import L4.K9;
import L4.R6;
import L4.T6;
import L4.U6;
import L4.W9;
import W4.AbstractC2002j;
import W4.C2005m;
import W4.InterfaceC2001i;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzh extends MobileVisionBase implements F6.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final F6.b f32331m = new F6.b.a().a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f32332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final F6.b f32333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final W9 f32334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f32335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f32336l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzh(F6.b bVar, i iVar, Executor executor, H9 h10, C0769i c0769i) {
        super(iVar, executor);
        bVar.b();
        this.f32333i = bVar;
        boolean zF = b.f();
        this.f32332h = zF;
        C1202g7 c1202g7 = new C1202g7();
        c1202g7.i(b.c(bVar));
        C1224i7 c1224i7J = c1202g7.j();
        U6 u10 = new U6();
        u10.e(zF ? R6.TYPE_THICK : R6.TYPE_THIN);
        u10.g(c1224i7J);
        h10.d(K9.b(u10, 1), T6.ON_DEVICE_BARCODE_CREATE);
        this.f32334j = null;
    }

    private final AbstractC2002j I(AbstractC2002j abstractC2002j, final int i10, final int i11) {
        return abstractC2002j.s(new InterfaceC2001i() { // from class: com.google.mlkit.vision.barcode.internal.d
            @Override // W4.InterfaceC2001i
            public final AbstractC2002j a(Object obj) {
                return this.f32296a.H(i10, i11, (List) obj);
            }
        });
    }

    final /* synthetic */ AbstractC2002j H(int i10, int i11, List list) throws Exception {
        return C2005m.f(list);
    }

    @Override // p292w4.b
    public final com.google.android.gms.common.d[] a() {
        return this.f32332h ? m.f1568a : new com.google.android.gms.common.d[]{m.f1569b};
    }

    @Override // com.google.mlkit.vision.common.internal.MobileVisionBase, java.io.Closeable, java.lang.AutoCloseable, F6.a
    public final synchronized void close() {
        super.close();
    }

    @Override // F6.a
    public final AbstractC2002j<List<G6.a>> e0(J6.a aVar) {
        return I(super.i(aVar), aVar.j(), aVar.f());
    }
}
