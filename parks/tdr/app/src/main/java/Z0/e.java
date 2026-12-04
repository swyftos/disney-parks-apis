package Z0;

import N0.C0574a;
import java.util.ArrayList;
import java.util.List;
import v5.L;
import v5.t;

/* JADX INFO: compiled from: MergingCuesResolver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final L<B1.e> f5386b = L.c().d(new u5.g() { // from class: Z0.c
        public final Object apply(Object obj) {
            return Long.valueOf(((B1.e) obj).f161b);
        }
    }).a(L.c().e().d(new u5.g() { // from class: Z0.d
        public final Object apply(Object obj) {
            return Long.valueOf(((B1.e) obj).f162c);
        }
    }));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<B1.e> f5387a = new ArrayList();

    @Override // Z0.a
    public t<M0.a> a(long j5) {
        if (!this.f5387a.isEmpty()) {
            if (j5 >= this.f5387a.get(0).f161b) {
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < this.f5387a.size(); i5++) {
                    B1.e eVar = this.f5387a.get(i5);
                    if (j5 >= eVar.f161b && j5 < eVar.f163d) {
                        arrayList.add(eVar);
                    }
                    if (j5 < eVar.f161b) {
                        break;
                    }
                }
                t tVarK = t.K(f5386b, arrayList);
                t.a aVarS = t.s();
                for (int i6 = 0; i6 < tVarK.size(); i6++) {
                    aVarS.j(((B1.e) tVarK.get(i6)).f160a);
                }
                return aVarS.k();
            }
        }
        return t.z();
    }

    @Override // Z0.a
    public long b(long j5) {
        if (this.f5387a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j5 < this.f5387a.get(0).f161b) {
            return -9223372036854775807L;
        }
        long jMax = this.f5387a.get(0).f161b;
        for (int i5 = 0; i5 < this.f5387a.size(); i5++) {
            long j6 = this.f5387a.get(i5).f161b;
            long j7 = this.f5387a.get(i5).f163d;
            if (j7 > j5) {
                if (j6 > j5) {
                    break;
                }
                jMax = Math.max(jMax, j6);
            } else {
                jMax = Math.max(jMax, j7);
            }
        }
        return jMax;
    }

    @Override // Z0.a
    public long c(long j5) {
        long jMin = -9223372036854775807L;
        for (int i5 = 0; i5 < this.f5387a.size(); i5++) {
            long j6 = this.f5387a.get(i5).f161b;
            long j7 = this.f5387a.get(i5).f163d;
            if (j5 < j6) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j6);
                    break;
                }
                jMin = j6;
                break;
            }
            if (j5 < j7) {
                jMin = jMin == -9223372036854775807L ? j7 : Math.min(jMin, j7);
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // Z0.a
    public void clear() {
        this.f5387a.clear();
    }

    @Override // Z0.a
    public boolean d(B1.e eVar, long j5) {
        C0574a.a(eVar.f161b != -9223372036854775807L);
        C0574a.a(eVar.f162c != -9223372036854775807L);
        boolean z4 = eVar.f161b <= j5 && j5 < eVar.f163d;
        for (int size = this.f5387a.size() - 1; size >= 0; size--) {
            if (eVar.f161b >= this.f5387a.get(size).f161b) {
                this.f5387a.add(size + 1, eVar);
                return z4;
            }
        }
        this.f5387a.add(0, eVar);
        return z4;
    }

    @Override // Z0.a
    public void e(long j5) {
        int i5 = 0;
        while (i5 < this.f5387a.size()) {
            long j6 = this.f5387a.get(i5).f161b;
            if (j5 > j6 && j5 > this.f5387a.get(i5).f163d) {
                this.f5387a.remove(i5);
                i5--;
            } else if (j5 < j6) {
                return;
            }
            i5++;
        }
    }
}
