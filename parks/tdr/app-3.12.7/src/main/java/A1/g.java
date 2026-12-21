package A1;

import M0.C1466a;
import M0.G;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p267u5.AbstractC5173t;
import p267u5.C5176w;
import p267u5.L;

/* JADX INFO: compiled from: CuesWithTimingSubtitle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final L<e> f58c = L.c().d(new p254t5.g() { // from class: A1.f
        @Override // p254t5.g
        public final Object apply(Object obj) {
            return Long.valueOf(g.e(((e) obj).f55b));
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC5173t<AbstractC5173t<L0.a>> f59a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f60b;

    /* JADX WARN: Code duplicated, block: B:24:0x00b4  */
    /* JADX WARN: Multi-variable type inference failed */
    public g(List<e> list) {
        if (list.size() == 1) {
            e eVar = (e) C5176w.f(list);
            long jE = e(eVar.f55b);
            if (eVar.f56c == -9223372036854775807L) {
                this.f59a = AbstractC5173t.C(eVar.f54a);
                this.f60b = new long[]{jE};
                return;
            } else {
                this.f59a = AbstractC5173t.D(eVar.f54a, AbstractC5173t.B());
                this.f60b = new long[]{jE, eVar.f56c + jE};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.f60b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        AbstractC5173t abstractC5173tK = AbstractC5173t.K(f58c, list);
        int i10 = 0;
        for (int i11 = 0; i11 < abstractC5173tK.size(); i11++) {
            e eVar2 = (e) abstractC5173tK.get(i11);
            long jE2 = e(eVar2.f55b);
            long j10 = eVar2.f56c + jE2;
            if (i10 != 0) {
                int i12 = i10 - 1;
                long j11 = this.f60b[i12];
                if (j11 < jE2) {
                    this.f60b[i10] = jE2;
                    arrayList.add(eVar2.f54a);
                    i10++;
                } else if (j11 == jE2 && ((AbstractC5173t) arrayList.get(i12)).isEmpty()) {
                    arrayList.set(i12, eVar2.f54a);
                } else {
                    M0.m.h("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f60b[i12] = jE2;
                    arrayList.set(i12, eVar2.f54a);
                }
            } else {
                this.f60b[i10] = jE2;
                arrayList.add(eVar2.f54a);
                i10++;
            }
            if (eVar2.f56c != -9223372036854775807L) {
                this.f60b[i10] = j10;
                arrayList.add(AbstractC5173t.B());
                i10++;
            }
        }
        this.f59a = AbstractC5173t.v(arrayList);
    }

    private static long e(long j10) {
        if (j10 == -9223372036854775807L) {
            return 0L;
        }
        return j10;
    }

    @Override // A1.k
    public int a(long j10) {
        int iD = G.d(this.f60b, j10, false, false);
        if (iD < this.f59a.size()) {
            return iD;
        }
        return -1;
    }

    @Override // A1.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public AbstractC5173t<L0.a> b(long j10) {
        int iG = G.g(this.f60b, j10, true, false);
        return iG == -1 ? AbstractC5173t.B() : this.f59a.get(iG);
    }

    @Override // A1.k
    public long g(int i10) {
        C1466a.a(i10 < this.f59a.size());
        return this.f60b[i10];
    }

    @Override // A1.k
    public int i() {
        return this.f59a.size();
    }
}
