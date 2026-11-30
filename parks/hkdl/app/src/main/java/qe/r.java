package qe;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class r {
    private final l a;
    private final long b;
    private final long c;
    private final boolean d;

    private r(l lVar, long j, long j2, boolean z) {
        this.a = lVar;
        this.b = j;
        this.c = j2;
        this.d = z;
    }

    public static r e(Map<String, Object> map) {
        if (map == null) {
            return new r(l.best, 0L, 5000L, false);
        }
        Integer num = (Integer) map.get("accuracy");
        Integer num2 = (Integer) map.get("distanceFilter");
        Integer num3 = (Integer) map.get("timeInterval");
        Boolean bool = (Boolean) map.get("useMSLAltitude");
        l lVar = l.best;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                lVar = l.lowest;
            } else if (iIntValue == 1) {
                lVar = l.low;
            } else if (iIntValue == 2) {
                lVar = l.medium;
            } else if (iIntValue == 3) {
                lVar = l.high;
            } else if (iIntValue == 5) {
                lVar = l.bestForNavigation;
            }
        }
        return new r(lVar, num2 != null ? num2.intValue() : 0L, num3 != null ? num3.intValue() : 5000L, bool != null && bool.booleanValue());
    }

    public l a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }

    public long c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}
