package com.google.mlkit.vision.barcode.internal;

import H6.AbstractC0186f;
import H6.C0187g;
import H6.C0189i;
import M4.C0227a0;
import M4.C0304g7;
import M4.C0445t6;
import M4.C0489x6;
import M4.E6;
import M4.EnumC0500y6;
import M4.G9;
import M4.H9;
import M4.InterfaceC0481w9;
import M4.J9;
import M4.K9;
import M4.R6;
import M4.S6;
import M4.T6;
import M4.U6;
import M4.W0;
import M4.X0;
import M4.Z0;
import android.os.SystemClock;
import com.google.android.gms.common.internal.C0819m;
import com.google.mlkit.common.MlKitException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class i extends AbstractC0186f {
    private static final O6.d j = O6.d.b();
    static boolean k = true;
    private final J6.b d;
    private final j e;
    private final H9 f;
    private final J9 g;
    private final O6.a h = new O6.a();
    private boolean i;

    public i(C0189i c0189i, J6.b bVar, j jVar, H9 h9) {
        C0819m.m(c0189i, "MlKitContext can not be null");
        C0819m.m(bVar, "BarcodeScannerOptions can not be null");
        this.d = bVar;
        this.e = jVar;
        this.f = h9;
        this.g = J9.a(c0189i.b());
    }

    private final void m(final S6 s9, long j2, final N6.a aVar, List list) {
        final C0227a0 c0227a0 = new C0227a0();
        final C0227a0 c0227a1 = new C0227a0();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                K6.a aVar2 = (K6.a) it.next();
                c0227a0.e(b.a(aVar2.b()));
                c0227a1.e(b.b(aVar2.d()));
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        this.f.f(new G9() { // from class: com.google.mlkit.vision.barcode.internal.g
            @Override // M4.G9
            public final InterfaceC0481w9 zza() {
                return this.a.j(jElapsedRealtime, s9, c0227a0, c0227a1, aVar);
            }
        }, T6.ON_DEVICE_BARCODE_DETECT);
        X0 x0 = new X0();
        x0.e(s9);
        x0.f(Boolean.valueOf(k));
        x0.g(b.c(this.d));
        x0.c(c0227a0.g());
        x0.d(c0227a1.g());
        final Z0 z0H = x0.h();
        final h hVar = new h(this);
        final H9 h9 = this.f;
        final T6 t9 = T6.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
        C0187g.d().execute(new Runnable() { // from class: M4.F9
            @Override // java.lang.Runnable
            public final void run() {
                h9.h(t9, z0H, jElapsedRealtime, hVar);
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.g.c(true != this.i ? 24301 : 24302, s9.zza(), jCurrentTimeMillis - jElapsedRealtime, jCurrentTimeMillis);
    }

    @Override // H6.AbstractC0191k
    public final synchronized void b() throws MlKitException {
        this.i = this.e.c();
    }

    @Override // H6.AbstractC0191k
    public final synchronized void d() {
        try {
            this.e.zzb();
            k = true;
            U6 u9 = new U6();
            R6 r9 = this.i ? R6.TYPE_THICK : R6.TYPE_THIN;
            H9 h9 = this.f;
            u9.e(r9);
            C0304g7 c0304g7 = new C0304g7();
            c0304g7.i(b.c(this.d));
            u9.g(c0304g7.j());
            h9.d(K9.a(u9), T6.ON_DEVICE_BARCODE_CLOSE);
        } catch (Throwable th) {
            throw th;
        }
    }

    final /* synthetic */ InterfaceC0481w9 j(long j2, S6 s9, C0227a0 c0227a0, C0227a0 c0227a1, N6.a aVar) {
        EnumC0500y6 enumC0500y6;
        C0304g7 c0304g7 = new C0304g7();
        E6 e9 = new E6();
        e9.c(Long.valueOf(j2));
        e9.d(s9);
        e9.e(Boolean.valueOf(k));
        Boolean bool = Boolean.TRUE;
        e9.a(bool);
        e9.b(bool);
        c0304g7.h(e9.f());
        c0304g7.i(b.c(this.d));
        c0304g7.e(c0227a0.g());
        c0304g7.f(c0227a1.g());
        int iE = aVar.e();
        int iC = j.c(aVar);
        C0489x6 c0489x6 = new C0489x6();
        if (iE == -1) {
            enumC0500y6 = EnumC0500y6.BITMAP;
        } else if (iE == 35) {
            enumC0500y6 = EnumC0500y6.YUV_420_888;
        } else if (iE == 842094169) {
            enumC0500y6 = EnumC0500y6.YV12;
        } else if (iE != 16) {
            enumC0500y6 = iE != 17 ? EnumC0500y6.UNKNOWN_FORMAT : EnumC0500y6.NV21;
        } else {
            enumC0500y6 = EnumC0500y6.NV16;
        }
        c0489x6.a(enumC0500y6);
        c0489x6.b(Integer.valueOf(iC));
        c0304g7.g(c0489x6.d());
        U6 u9 = new U6();
        u9.e(this.i ? R6.TYPE_THICK : R6.TYPE_THIN);
        u9.g(c0304g7.j());
        return K9.a(u9);
    }

    final /* synthetic */ InterfaceC0481w9 k(Z0 z0, int i, C0445t6 c0445t6) {
        U6 u9 = new U6();
        u9.e(this.i ? R6.TYPE_THICK : R6.TYPE_THIN);
        W0 w0 = new W0();
        w0.a(Integer.valueOf(i));
        w0.c(z0);
        w0.b(c0445t6);
        u9.d(w0.e());
        return K9.a(u9);
    }

    @Override // H6.AbstractC0186f
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final synchronized List i(N6.a aVar) throws Throwable {
        i iVar;
        N6.a aVar2;
        try {
            try {
                O6.a aVar3 = this.h;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                aVar3.a(aVar);
                try {
                    List listA = this.e.a(aVar);
                    iVar = this;
                    aVar2 = aVar;
                    try {
                        iVar.m(S6.NO_ERROR, jElapsedRealtime, aVar2, listA);
                        k = false;
                        return listA;
                    } catch (MlKitException e) {
                        e = e;
                        MlKitException mlKitException = e;
                        iVar.m(mlKitException.a() == 14 ? S6.MODEL_NOT_DOWNLOADED : S6.UNKNOWN_ERROR, jElapsedRealtime, aVar2, null);
                        throw mlKitException;
                    }
                } catch (MlKitException e2) {
                    e = e2;
                    iVar = this;
                    aVar2 = aVar;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }
}
