package g8;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class i {
    private static int a(k kVar, long j) {
        if (j == -9223372036854775807L) {
            return 0;
        }
        int nextEventTimeIndex = kVar.getNextEventTimeIndex(j);
        if (nextEventTimeIndex == -1) {
            nextEventTimeIndex = kVar.getEventTimeCount();
        }
        return (nextEventTimeIndex <= 0 || kVar.getEventTime(nextEventTimeIndex + (-1)) != j) ? nextEventTimeIndex : nextEventTimeIndex - 1;
    }

    private static void b(k kVar, int i, h6.k<e> kVar2) {
        long eventTime = kVar.getEventTime(i);
        List<g6.a> cues = kVar.getCues(eventTime);
        if (cues.isEmpty()) {
            return;
        }
        if (i == kVar.getEventTimeCount() - 1) {
            throw new IllegalStateException();
        }
        long eventTime2 = kVar.getEventTime(i + 1) - kVar.getEventTime(i);
        if (eventTime2 > 0) {
            kVar2.accept(new e(cues, eventTime, eventTime2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    public static void c(k kVar, s.b bVar, h6.k<e> kVar2) {
        boolean z;
        int iA = a(kVar, bVar.a);
        if (bVar.a == -9223372036854775807L || iA >= kVar.getEventTimeCount()) {
            z = false;
        } else {
            List<g6.a> cues = kVar.getCues(bVar.a);
            long eventTime = kVar.getEventTime(iA);
            if (cues.isEmpty()) {
                z = false;
            } else {
                long j = bVar.a;
                if (j < eventTime) {
                    kVar2.accept(new e(cues, j, eventTime - j));
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        for (int i = iA; i < kVar.getEventTimeCount(); i++) {
            b(kVar, i, kVar2);
        }
        if (bVar.b) {
            if (z) {
                iA--;
            }
            for (int i2 = 0; i2 < iA; i2++) {
                b(kVar, i2, kVar2);
            }
            if (z) {
                kVar2.accept(new e(kVar.getCues(bVar.a), kVar.getEventTime(iA), bVar.a - kVar.getEventTime(iA)));
            }
        }
    }
}
