package com.google.mlkit.vision.barcode.internal;

import H6.C0189i;
import H6.m;
import M4.C0304g7;
import M4.C0326i7;
import M4.H9;
import M4.K9;
import M4.R6;
import M4.T6;
import M4.U6;
import M4.W9;
import X4.AbstractC0766j;
import X4.C0769m;
import X4.InterfaceC0765i;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzh extends MobileVisionBase implements J6.a {
    private static final J6.b m = new J6.b.a().a();
    private final boolean h;
    private final J6.b i;
    final W9 j;
    private int k;
    private boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzh(J6.b bVar, i iVar, Executor executor, H9 h9, C0189i c0189i) {
        super(iVar, executor);
        bVar.b();
        this.i = bVar;
        boolean zF = b.f();
        this.h = zF;
        C0304g7 c0304g7 = new C0304g7();
        c0304g7.i(b.c(bVar));
        C0326i7 c0326i7J = c0304g7.j();
        U6 u9 = new U6();
        u9.e(zF ? R6.TYPE_THICK : R6.TYPE_THIN);
        u9.g(c0326i7J);
        h9.d(K9.b(u9, 1), T6.ON_DEVICE_BARCODE_CREATE);
        this.j = null;
    }

    private final AbstractC0766j O(AbstractC0766j abstractC0766j, final int i, final int i2) {
        return abstractC0766j.s(new InterfaceC0765i() { // from class: com.google.mlkit.vision.barcode.internal.d
            @Override // X4.InterfaceC0765i
            public final AbstractC0766j a(Object obj) {
                return this.a.G(i, i2, (List) obj);
            }
        });
    }

    @Override // J6.a
    public final AbstractC0766j<List<K6.a>> A0(N6.a aVar) {
        return O(super.i(aVar), aVar.j(), aVar.f());
    }

    final /* synthetic */ AbstractC0766j G(int i, int i2, List list) throws Exception {
        return C0769m.f(list);
    }

    @Override // p070x4.b
    public final com.google.android.gms.common.d[] a() {
        return this.h ? m.a : new com.google.android.gms.common.d[]{m.b};
    }

    @Override // com.google.mlkit.vision.common.internal.MobileVisionBase, java.io.Closeable, java.lang.AutoCloseable, J6.a
    public final synchronized void close() {
        super.close();
    }
}
