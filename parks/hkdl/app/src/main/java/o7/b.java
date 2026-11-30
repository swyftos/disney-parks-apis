package o7;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import n7.d;
import x5.u;
import z5.d0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b extends d {
    private static u c(d0 d0Var) {
        d0Var.r(12);
        int iD = (d0Var.d() + d0Var.h(12)) - 4;
        d0Var.r(44);
        d0Var.s(d0Var.h(12));
        d0Var.r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strL = null;
            if (d0Var.d() >= iD) {
                break;
            }
            d0Var.r(48);
            int iH = d0Var.h(8);
            d0Var.r(4);
            int iD2 = d0Var.d() + d0Var.h(12);
            String strL2 = null;
            while (d0Var.d() < iD2) {
                int iH2 = d0Var.h(8);
                int iH3 = d0Var.h(8);
                int iD3 = d0Var.d() + iH3;
                if (iH2 == 2) {
                    int iH4 = d0Var.h(16);
                    d0Var.r(8);
                    if (iH4 == 3) {
                        while (d0Var.d() < iD3) {
                            strL = d0Var.l(d0Var.h(8), StandardCharsets.US_ASCII);
                            int iH5 = d0Var.h(8);
                            for (int i = 0; i < iH5; i++) {
                                d0Var.s(d0Var.h(8));
                            }
                        }
                    }
                } else if (iH2 == 21) {
                    strL2 = d0Var.l(iH3, StandardCharsets.US_ASCII);
                }
                d0Var.p(iD3 * 8);
            }
            d0Var.p(iD2 * 8);
            if (strL != null && strL2 != null) {
                arrayList.add(new a(iH, strL + strL2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new u(arrayList);
    }

    @Override // n7.d
    protected u b(n7.b bVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return c(new d0(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
