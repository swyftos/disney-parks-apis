package Y0;

import M0.C1466a;
import java.util.ArrayList;
import java.util.List;
import p267u5.AbstractC5173t;
import p267u5.L;

/* JADX INFO: compiled from: MergingCuesResolver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final L<A1.e> f13553b = L.c().d(new p254t5.g() { // from class: Y0.c
        @Override // p254t5.g
        public final Object apply(Object obj) {
            return Long.valueOf(((A1.e) obj).f55b);
        }
    }).a(L.c().e().d(new p254t5.g() { // from class: Y0.d
        @Override // p254t5.g
        public final Object apply(Object obj) {
            return Long.valueOf(((A1.e) obj).f56c);
        }
    }));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<A1.e> f13554a = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Y0.a
    public AbstractC5173t<L0.a> a(long j10) {
        if (!this.f13554a.isEmpty()) {
            if (j10 >= this.f13554a.get(0).f55b) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f13554a.size(); i10++) {
                    A1.e eVar = this.f13554a.get(i10);
                    if (j10 >= eVar.f55b && j10 < eVar.f57d) {
                        arrayList.add(eVar);
                    }
                    if (j10 < eVar.f55b) {
                        break;
                    }
                }
                AbstractC5173t abstractC5173tK = AbstractC5173t.K(f13553b, arrayList);
                AbstractC5173t.a aVarS = AbstractC5173t.s();
                for (int i11 = 0; i11 < abstractC5173tK.size(); i11++) {
                    aVarS.j(((A1.e) abstractC5173tK.get(i11)).f54a);
                }
                return aVarS.k();
            }
        }
        return AbstractC5173t.B();
    }

    @Override // Y0.a
    public long b(long j10) {
        if (this.f13554a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j10 < this.f13554a.get(0).f55b) {
            return -9223372036854775807L;
        }
        long jMax = this.f13554a.get(0).f55b;
        for (int i10 = 0; i10 < this.f13554a.size(); i10++) {
            long j11 = this.f13554a.get(i10).f55b;
            long j12 = this.f13554a.get(i10).f57d;
            if (j12 > j10) {
                if (j11 > j10) {
                    break;
                }
                jMax = Math.max(jMax, j11);
            } else {
                jMax = Math.max(jMax, j12);
            }
        }
        return jMax;
    }

    @Override // Y0.a
    public boolean c(A1.e eVar, long j10) {
        C1466a.a(eVar.f55b != -9223372036854775807L);
        C1466a.a(eVar.f56c != -9223372036854775807L);
        boolean z10 = eVar.f55b <= j10 && j10 < eVar.f57d;
        for (int size = this.f13554a.size() - 1; size >= 0; size--) {
            if (eVar.f55b >= this.f13554a.get(size).f55b) {
                this.f13554a.add(size + 1, eVar);
                return z10;
            }
        }
        this.f13554a.add(0, eVar);
        return z10;
    }

    @Override // Y0.a
    public void clear() {
        this.f13554a.clear();
    }

    @Override // Y0.a
    public long d(long j10) {
        long jMin = -9223372036854775807L;
        for (int i10 = 0; i10 < this.f13554a.size(); i10++) {
            long j11 = this.f13554a.get(i10).f55b;
            long j12 = this.f13554a.get(i10).f57d;
            if (j10 < j11) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j11);
                    break;
                }
                jMin = j11;
                break;
            }
            if (j10 < j12) {
                jMin = jMin == -9223372036854775807L ? j12 : Math.min(jMin, j12);
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // Y0.a
    public void e(long j10) {
        int i10 = 0;
        while (i10 < this.f13554a.size()) {
            long j11 = this.f13554a.get(i10).f55b;
            if (j10 > j11 && j10 > this.f13554a.get(i10).f57d) {
                this.f13554a.remove(i10);
                i10--;
            } else if (j10 < j11) {
                return;
            }
            i10++;
        }
    }
}
