package b8;

import com.google.common.collect.i1;
import com.google.common.collect.j0;
import com.google.common.collect.r0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class g implements k {
    private static final i1<e> c = i1.d().h(new com.google.common.base.h() { // from class: b8.f
        public final Object apply(Object obj) {
            return Long.valueOf(g.g(((e) obj).b));
        }
    });
    private final j0<j0<y5.a>> a;
    private final long[] b;

    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    public g(List<e> list) {
        if (list.size() == 1) {
            e eVar = (e) r0.k(list);
            long jG = g(eVar.b);
            if (eVar.c == -9223372036854775807L) {
                this.a = j0.x(eVar.a);
                this.b = new long[]{jG};
                return;
            } else {
                this.a = j0.z(eVar.a, j0.w());
                this.b = new long[]{jG, eVar.c + jG};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        j0 j0VarE = j0.E(c, list);
        int i = 0;
        for (int i2 = 0; i2 < j0VarE.size(); i2++) {
            e eVar2 = (e) j0VarE.get(i2);
            long jG2 = g(eVar2.b);
            long j = eVar2.c + jG2;
            if (i != 0) {
                int i3 = i - 1;
                long j2 = this.b[i3];
                if (j2 < jG2) {
                    this.b[i] = jG2;
                    arrayList.add(eVar2.a);
                    i++;
                } else if (j2 == jG2 && ((j0) arrayList.get(i3)).isEmpty()) {
                    arrayList.set(i3, eVar2.a);
                } else {
                    z5.v.h("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.b[i3] = jG2;
                    arrayList.set(i3, eVar2.a);
                }
            } else {
                this.b[i] = jG2;
                arrayList.add(eVar2.a);
                i++;
            }
            if (eVar2.c != -9223372036854775807L) {
                this.b[i] = j;
                arrayList.add(j0.w());
                i++;
            }
        }
        this.a = j0.q(arrayList);
    }

    private static long g(long j) {
        if (j == -9223372036854775807L) {
            return 0L;
        }
        return j;
    }

    @Override // b8.k
    public long b(int i) {
        com.google.common.base.p.d(i < this.a.size());
        return this.b[i];
    }

    @Override // b8.k
    public int c() {
        return this.a.size();
    }

    @Override // b8.k
    public int d(long j) {
        int iD = t0.d(this.b, j, false, false);
        if (iD < this.a.size()) {
            return iD;
        }
        return -1;
    }

    @Override // b8.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public j0<y5.a> e(long j) {
        int iH = t0.h(this.b, j, true, false);
        return iH == -1 ? j0.w() : (j0) this.a.get(iH);
    }
}
