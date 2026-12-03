package B1;

import N0.C0574a;
import N0.G;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import v5.L;
import v5.w;

/* JADX INFO: compiled from: CuesWithTimingSubtitle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final L<e> f164c = L.c().d(new u5.g() { // from class: B1.f
        public final Object apply(Object obj) {
            return Long.valueOf(g.e(((e) obj).f161b));
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v5.t<v5.t<M0.a>> f165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f166b;

    /* JADX WARN: Code duplicated, block: B:24:0x00b4  */
    public g(List<e> list) {
        if (list.size() == 1) {
            e eVar = (e) w.f(list);
            long jE = e(eVar.f161b);
            if (eVar.f162c == -9223372036854775807L) {
                this.f165a = v5.t.C(eVar.f160a);
                this.f166b = new long[]{jE};
                return;
            } else {
                this.f165a = v5.t.D(eVar.f160a, v5.t.z());
                this.f166b = new long[]{jE, eVar.f162c + jE};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.f166b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        v5.t tVarK = v5.t.K(f164c, list);
        int i5 = 0;
        for (int i6 = 0; i6 < tVarK.size(); i6++) {
            e eVar2 = (e) tVarK.get(i6);
            long jE2 = e(eVar2.f161b);
            long j5 = eVar2.f162c + jE2;
            if (i5 != 0) {
                int i7 = i5 - 1;
                long j6 = this.f166b[i7];
                if (j6 < jE2) {
                    this.f166b[i5] = jE2;
                    arrayList.add(eVar2.f160a);
                    i5++;
                } else if (j6 == jE2 && ((v5.t) arrayList.get(i7)).isEmpty()) {
                    arrayList.set(i7, eVar2.f160a);
                } else {
                    N0.m.h("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f166b[i7] = jE2;
                    arrayList.set(i7, eVar2.f160a);
                }
            } else {
                this.f166b[i5] = jE2;
                arrayList.add(eVar2.f160a);
                i5++;
            }
            if (eVar2.f162c != -9223372036854775807L) {
                this.f166b[i5] = j5;
                arrayList.add(v5.t.z());
                i5++;
            }
        }
        this.f165a = v5.t.v(arrayList);
    }

    private static long e(long j5) {
        if (j5 == -9223372036854775807L) {
            return 0L;
        }
        return j5;
    }

    @Override // B1.k
    public int a(long j5) {
        int iD = G.d(this.f166b, j5, false, false);
        if (iD < this.f165a.size()) {
            return iD;
        }
        return -1;
    }

    @Override // B1.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public v5.t<M0.a> b(long j5) {
        int iG = G.g(this.f166b, j5, true, false);
        return iG == -1 ? v5.t.z() : (v5.t) this.f165a.get(iG);
    }

    @Override // B1.k
    public long g(int i5) {
        C0574a.a(i5 < this.f165a.size());
        return this.f166b[i5];
    }

    @Override // B1.k
    public int i() {
        return this.f165a.size();
    }
}
