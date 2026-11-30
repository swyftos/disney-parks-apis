package g8;

import com.google.common.collect.d2;
import com.google.common.collect.h1;
import com.google.common.collect.v0;
import h6.q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class g implements k {
    private static final d2<e> c = d2.natural().onResultOf(new com.google.common.base.k() { // from class: g8.f
        public final Object apply(Object obj) {
            return Long.valueOf(g.c(((e) obj).b));
        }
    });
    private final v0<v0<g6.a>> a;
    private final long[] b;

    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    public g(List<e> list) {
        if (list.size() == 1) {
            e eVar = (e) h1.l(list);
            long jC = c(eVar.b);
            if (eVar.c == -9223372036854775807L) {
                this.a = v0.z(eVar.a);
                this.b = new long[]{jC};
                return;
            } else {
                this.a = v0.A(eVar.a, v0.y());
                this.b = new long[]{jC, eVar.c + jC};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        v0 v0VarG = v0.G(c, list);
        int i = 0;
        for (int i2 = 0; i2 < v0VarG.size(); i2++) {
            e eVar2 = (e) v0VarG.get(i2);
            long jC2 = c(eVar2.b);
            long j = eVar2.c + jC2;
            if (i != 0) {
                int i3 = i - 1;
                long j2 = this.b[i3];
                if (j2 < jC2) {
                    this.b[i] = jC2;
                    arrayList.add(eVar2.a);
                    i++;
                } else if (j2 == jC2 && ((v0) arrayList.get(i3)).isEmpty()) {
                    arrayList.set(i3, eVar2.a);
                } else {
                    h6.t.h("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.b[i3] = jC2;
                    arrayList.set(i3, eVar2.a);
                }
            } else {
                this.b[i] = jC2;
                arrayList.add(eVar2.a);
                i++;
            }
            if (eVar2.c != -9223372036854775807L) {
                this.b[i] = j;
                arrayList.add(v0.y());
                i++;
            }
        }
        this.a = v0.r(arrayList);
    }

    private static long c(long j) {
        if (j == -9223372036854775807L) {
            return 0L;
        }
        return j;
    }

    @Override // g8.k
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v0<g6.a> getCues(long j) {
        int iH = q0.h(this.b, j, true, false);
        return iH == -1 ? v0.y() : (v0) this.a.get(iH);
    }

    @Override // g8.k
    public long getEventTime(int i) {
        com.google.common.base.s.d(i < this.a.size());
        return this.b[i];
    }

    @Override // g8.k
    public int getEventTimeCount() {
        return this.a.size();
    }

    @Override // g8.k
    public int getNextEventTimeIndex(long j) {
        int iD = q0.d(this.b, j, false, false);
        if (iD < this.a.size()) {
            return iD;
        }
        return -1;
    }
}
