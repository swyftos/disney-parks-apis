package B1;

import N0.InterfaceC0580g;
import java.util.List;

/* JADX INFO: compiled from: LegacySubtitleUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i {
    private static int a(k kVar, r.b bVar) {
        long j5 = bVar.f189a;
        if (j5 == -9223372036854775807L) {
            return 0;
        }
        int iA = kVar.a(j5);
        if (iA == -1) {
            return kVar.i();
        }
        return (iA <= 0 || kVar.g(iA + (-1)) != bVar.f189a) ? iA : iA - 1;
    }

    private static void b(k kVar, int i5, InterfaceC0580g<e> interfaceC0580g) {
        long jG = kVar.g(i5);
        List<M0.a> listB = kVar.b(jG);
        if (listB.isEmpty()) {
            return;
        }
        if (i5 == kVar.i() - 1) {
            throw new IllegalStateException();
        }
        long jG2 = kVar.g(i5 + 1) - kVar.g(i5);
        if (jG2 > 0) {
            interfaceC0580g.accept(new e(listB, jG, jG2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    public static void c(k kVar, r.b bVar, InterfaceC0580g<e> interfaceC0580g) {
        boolean z4;
        if (kVar.i() == 0) {
            return;
        }
        int iA = a(kVar, bVar);
        long j5 = bVar.f189a;
        if (j5 != -9223372036854775807L) {
            List<M0.a> listB = kVar.b(j5);
            long jG = kVar.g(iA);
            if (listB.isEmpty() || iA >= kVar.i()) {
                z4 = false;
            } else {
                long j6 = bVar.f189a;
                if (j6 < jG) {
                    interfaceC0580g.accept(new e(listB, j6, jG - j6));
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
        } else {
            z4 = false;
        }
        for (int i5 = iA; i5 < kVar.i(); i5++) {
            b(kVar, i5, interfaceC0580g);
        }
        if (bVar.f190b) {
            if (z4) {
                iA--;
            }
            for (int i6 = 0; i6 < iA; i6++) {
                b(kVar, i6, interfaceC0580g);
            }
            if (z4) {
                interfaceC0580g.accept(new e(kVar.b(bVar.f189a), kVar.g(iA), bVar.f189a - kVar.g(iA)));
            }
        }
    }
}
