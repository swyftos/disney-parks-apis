package n1;

import J0.x;
import M0.u;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p160m1.c;
import p254t5.d;

/* JADX INFO: compiled from: AppInfoTableDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b extends c {
    private static x c(u uVar) {
        uVar.r(12);
        int iD = (uVar.d() + uVar.h(12)) - 4;
        uVar.r(44);
        uVar.s(uVar.h(12));
        uVar.r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strL = null;
            if (uVar.d() >= iD) {
                break;
            }
            uVar.r(48);
            int iH = uVar.h(8);
            uVar.r(4);
            int iD2 = uVar.d() + uVar.h(12);
            String strL2 = null;
            while (uVar.d() < iD2) {
                int iH2 = uVar.h(8);
                int iH3 = uVar.h(8);
                int iD3 = uVar.d() + iH3;
                if (iH2 == 2) {
                    int iH4 = uVar.h(16);
                    uVar.r(8);
                    if (iH4 == 3) {
                        while (uVar.d() < iD3) {
                            strL = uVar.l(uVar.h(8), d.f51845a);
                            int iH5 = uVar.h(8);
                            for (int i10 = 0; i10 < iH5; i10++) {
                                uVar.s(uVar.h(8));
                            }
                        }
                    }
                } else if (iH2 == 21) {
                    strL2 = uVar.l(iH3, d.f51845a);
                }
                uVar.p(iD3 * 8);
            }
            uVar.p(iD2 * 8);
            if (strL != null && strL2 != null) {
                arrayList.add(new a(iH, strL + strL2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new x(arrayList);
    }

    @Override // p160m1.c
    protected x b(p160m1.b bVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return c(new u(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
