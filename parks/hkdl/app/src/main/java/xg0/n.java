package xg0;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class n {
    public static final HashMap b;
    public final ArrayList a = new ArrayList();

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(com.microblink.blinkcard.entities.recognizers.blinkcard.c.Other, new n(4, 4, 4));
        map.put(com.microblink.blinkcard.entities.recognizers.blinkcard.c.Visa, new n(4, 4, 4));
        map.put(com.microblink.blinkcard.entities.recognizers.blinkcard.c.AmericanExpress, new n(4, 6));
        map.put(com.microblink.blinkcard.entities.recognizers.blinkcard.c.ChinaUnionPay, new n(4, 4, 4));
        map.put(com.microblink.blinkcard.entities.recognizers.blinkcard.c.Mastercard, new n(4, 4, 4));
        map.put(com.microblink.blinkcard.entities.recognizers.blinkcard.c.Maestro, new n(4, 4));
        map.put(com.microblink.blinkcard.entities.recognizers.blinkcard.c.Diners, new n(4, 4, 4));
        map.put(com.microblink.blinkcard.entities.recognizers.blinkcard.c.DiscoverCard, new n(4, 4, 4));
        map.put(com.microblink.blinkcard.entities.recognizers.blinkcard.c.Jcb, new n(4, 4, 4));
    }

    public n(Integer... numArr) {
        int i = 0;
        for (Integer num : numArr) {
            int iIntValue = num.intValue() + i;
            this.a.add(Integer.valueOf(iIntValue));
            i = iIntValue + 1;
        }
        this.a.add(100);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        if (nVar.a.size() != this.a.size()) {
            return false;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (!((Integer) nVar.a.get(i)).equals(this.a.get(i))) {
                return false;
            }
        }
        return true;
    }
}
