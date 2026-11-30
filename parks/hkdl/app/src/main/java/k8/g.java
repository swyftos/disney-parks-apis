package k8;

import android.text.TextUtils;
import b8.s;
import java.util.ArrayList;
import x5.w;
import z5.e0;
import z5.m;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g implements s {
    private final e0 a = new e0();
    private final b b = new b();

    private static int d(e0 e0Var) {
        int i = -1;
        int iG = 0;
        while (i == -1) {
            iG = e0Var.g();
            String strB = e0Var.B();
            if (strB == null) {
                i = 0;
            } else if ("STYLE".equals(strB)) {
                i = 2;
            } else {
                i = strB.startsWith("NOTE") ? 1 : 3;
            }
        }
        e0Var.f0(iG);
        return i;
    }

    private static void e(e0 e0Var) {
        while (!TextUtils.isEmpty(e0Var.B())) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // b8.s
    public void a(byte[] bArr, int i, int i2, s.b bVar, m<b8.e> mVar) {
        d dVarO;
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
                    b8.i.c(new j(arrayList2), bVar, mVar);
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
                } else if (iD == 3 && (dVarO = e.o(this.a, arrayList)) != null) {
                    arrayList2.add(dVarO);
                }
            }
        } catch (w e) {
            throw new IllegalArgumentException((Throwable) e);
        }
    }

    @Override // b8.s
    public int b() {
        return 1;
    }
}
