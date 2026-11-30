package p8;

import android.text.TextUtils;
import e6.w;
import g8.s;
import h6.c0;
import h6.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g implements s {
    private final c0 a = new c0();
    private final b b = new b();

    private static int d(c0 c0Var) {
        int i = -1;
        int iG = 0;
        while (i == -1) {
            iG = c0Var.g();
            String strB = c0Var.B();
            if (strB == null) {
                i = 0;
            } else if ("STYLE".equals(strB)) {
                i = 2;
            } else {
                i = strB.startsWith("NOTE") ? 1 : 3;
            }
        }
        c0Var.f0(iG);
        return i;
    }

    private static void e(c0 c0Var) {
        while (!TextUtils.isEmpty(c0Var.B())) {
        }
    }

    @Override // g8.s
    public int a() {
        return 1;
    }

    @Override // g8.s
    public void b(byte[] bArr, int i, int i2, s.b bVar, k<g8.e> kVar) {
        d dVarN;
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        ArrayList arrayList = new ArrayList();
        try {
            h.e(this.a);
            while (!TextUtils.isEmpty(this.a.B())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iD = d(this.a);
                if (iD == 0) {
                    g8.i.c(new j(arrayList2), bVar, kVar);
                    return;
                }
                if (iD == 1) {
                    e(this.a);
                } else if (iD == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.a.B();
                    arrayList.addAll(this.b.d(this.a));
                } else if (iD == 3 && (dVarN = e.n(this.a, arrayList)) != null) {
                    arrayList2.add(dVarN);
                }
            }
        } catch (w e) {
            throw new IllegalArgumentException(e);
        }
    }
}
