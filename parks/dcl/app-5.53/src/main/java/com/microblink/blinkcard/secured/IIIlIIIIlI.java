package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.entities.recognizers.blinkcard.Issuer;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIIlIIIIlI {
    public static final HashMap IlIllIlIIl;
    public final ArrayList llIIlIlIIl = new ArrayList();

    static {
        HashMap map = new HashMap();
        IlIllIlIIl = map;
        map.put(Issuer.Other, new IIIlIIIIlI(4, 4, 4));
        map.put(Issuer.Visa, new IIIlIIIIlI(4, 4, 4));
        map.put(Issuer.AmericanExpress, new IIIlIIIIlI(4, 6));
        map.put(Issuer.ChinaUnionPay, new IIIlIIIIlI(4, 4, 4));
        map.put(Issuer.Mastercard, new IIIlIIIIlI(4, 4, 4));
        map.put(Issuer.Maestro, new IIIlIIIIlI(4, 4));
        map.put(Issuer.Diners, new IIIlIIIIlI(4, 4, 4));
        map.put(Issuer.DiscoverCard, new IIIlIIIIlI(4, 4, 4));
        map.put(Issuer.Jcb, new IIIlIIIIlI(4, 4, 4));
    }

    public IIIlIIIIlI(Integer... numArr) {
        int i = 0;
        for (Integer num : numArr) {
            int iIntValue = num.intValue() + i;
            this.llIIlIlIIl.add(Integer.valueOf(iIntValue));
            i = iIntValue + 1;
        }
        this.llIIlIlIIl.add(100);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IIIlIIIIlI.class != obj.getClass()) {
            return false;
        }
        IIIlIIIIlI iIIlIIIIlI = (IIIlIIIIlI) obj;
        if (iIIlIIIIlI.llIIlIlIIl.size() != this.llIIlIlIIl.size()) {
            return false;
        }
        for (int i = 0; i < this.llIIlIlIIl.size(); i++) {
            if (!((Integer) iIIlIIIIlI.llIIlIlIIl.get(i)).equals(this.llIIlIlIIl.get(i))) {
                return false;
            }
        }
        return true;
    }
}
