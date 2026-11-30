package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.BitSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xf extends va0 {
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    @Override // com.snap.camerakit.internal.va0
    public final Object a(yx4 yx4Var) throws IOException {
        BitSet bitSet = new BitSet();
        yx4Var.P();
        u16 u16VarQ = yx4Var.q();
        int i = 0;
        while (u16VarQ != u16.END_ARRAY) {
            int i2 = i51.a[u16VarQ.ordinal()];
            boolean zP0 = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    zP0 = yx4Var.p0();
                } else {
                    if (i2 != 3) {
                        throw new sr5("Invalid bitset value type: " + u16VarQ);
                    }
                    String strB = yx4Var.b();
                    try {
                        if (Integer.parseInt(strB) == 0) {
                            zP0 = false;
                        }
                    } catch (NumberFormatException unused) {
                        throw new sr5("Error: Expecting: bitset number value (1, 0), Found: " + strB);
                    }
                }
            } else if (yx4Var.v0() == 0) {
                zP0 = false;
            }
            if (zP0) {
                bitSet.set(i);
            }
            i++;
            u16VarQ = yx4Var.q();
        }
        yx4Var.d0();
        return bitSet;
    }

    @Override // com.snap.camerakit.internal.va0
    public final void b(jd0 jd0Var, Object obj) throws IOException {
        BitSet bitSet = (BitSet) obj;
        jd0Var.K();
        int length = bitSet.length();
        for (int i = 0; i < length; i++) {
            jd0Var.u(bitSet.get(i) ? 1L : 0L);
        }
        jd0Var.P();
    }
}
