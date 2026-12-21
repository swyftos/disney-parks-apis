package A1;

import M0.InterfaceC1472g;
import java.util.List;

/* JADX INFO: compiled from: LegacySubtitleUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i {
    private static int a(k kVar, r.b bVar) {
        long j10 = bVar.f83a;
        if (j10 == -9223372036854775807L) {
            return 0;
        }
        int iA = kVar.a(j10);
        if (iA == -1) {
            return kVar.i();
        }
        return (iA <= 0 || kVar.g(iA + (-1)) != bVar.f83a) ? iA : iA - 1;
    }

    private static void b(k kVar, int i10, InterfaceC1472g<e> interfaceC1472g) {
        long jG = kVar.g(i10);
        List<L0.a> listB = kVar.b(jG);
        if (listB.isEmpty()) {
            return;
        }
        if (i10 == kVar.i() - 1) {
            throw new IllegalStateException();
        }
        long jG2 = kVar.g(i10 + 1) - kVar.g(i10);
        if (jG2 > 0) {
            interfaceC1472g.accept(new e(listB, jG, jG2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    public static void c(k kVar, r.b bVar, InterfaceC1472g<e> interfaceC1472g) {
        boolean z10;
        if (kVar.i() == 0) {
            return;
        }
        int iA = a(kVar, bVar);
        long j10 = bVar.f83a;
        if (j10 != -9223372036854775807L) {
            List<L0.a> listB = kVar.b(j10);
            long jG = kVar.g(iA);
            if (listB.isEmpty() || iA >= kVar.i()) {
                z10 = false;
            } else {
                long j11 = bVar.f83a;
                if (j11 < jG) {
                    interfaceC1472g.accept(new e(listB, j11, jG - j11));
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        } else {
            z10 = false;
        }
        for (int i10 = iA; i10 < kVar.i(); i10++) {
            b(kVar, i10, interfaceC1472g);
        }
        if (bVar.f84b) {
            if (z10) {
                iA--;
            }
            for (int i11 = 0; i11 < iA; i11++) {
                b(kVar, i11, interfaceC1472g);
            }
            if (z10) {
                interfaceC1472g.accept(new e(kVar.b(bVar.f83a), kVar.g(iA), bVar.f83a - kVar.g(iA)));
            }
        }
    }
}
