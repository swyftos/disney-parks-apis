package b8;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class i {
    private static int a(k kVar, long j) {
        if (j == -9223372036854775807L) {
            return 0;
        }
        int iD = kVar.d(j);
        if (iD == -1) {
            iD = kVar.c();
        }
        return (iD <= 0 || kVar.b(iD + (-1)) != j) ? iD : iD - 1;
    }

    private static void b(k kVar, int i, z5.m<e> mVar) {
        long jB = kVar.b(i);
        List<y5.a> listE = kVar.e(jB);
        if (listE.isEmpty()) {
            return;
        }
        if (i == kVar.c() - 1) {
            throw new IllegalStateException();
        }
        long jB2 = kVar.b(i + 1) - kVar.b(i);
        if (jB2 > 0) {
            mVar.accept(new e(listE, jB, jB2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    public static void c(k kVar, s.b bVar, z5.m<e> mVar) {
        boolean z;
        int iA = a(kVar, bVar.a);
        if (bVar.a == -9223372036854775807L || iA >= kVar.c()) {
            z = false;
        } else {
            List<y5.a> listE = kVar.e(bVar.a);
            long jB = kVar.b(iA);
            if (listE.isEmpty()) {
                z = false;
            } else {
                long j = bVar.a;
                if (j < jB) {
                    mVar.accept(new e(listE, j, jB - j));
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        for (int i = iA; i < kVar.c(); i++) {
            b(kVar, i, mVar);
        }
        if (bVar.b) {
            if (z) {
                iA--;
            }
            for (int i2 = 0; i2 < iA; i2++) {
                b(kVar, i2, mVar);
            }
            if (z) {
                mVar.accept(new e(kVar.e(bVar.a), kVar.b(iA), bVar.a - kVar.b(iA)));
            }
        }
    }
}
