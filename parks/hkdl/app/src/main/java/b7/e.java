package b7;

import com.google.common.base.p;
import com.google.common.collect.i1;
import com.google.common.collect.j0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class e implements a {
    private static final i1<b8.e> b = i1.d().h(new com.google.common.base.h() { // from class: b7.c
        public final Object apply(Object obj) {
            return Long.valueOf(((b8.e) obj).b);
        }
    }).a(i1.d().i().h(new com.google.common.base.h() { // from class: b7.d
        public final Object apply(Object obj) {
            return Long.valueOf(((b8.e) obj).c);
        }
    }));
    private final List<b8.e> a = new ArrayList();

    @Override // b7.a
    public j0<y5.a> a(long j) {
        if (!this.a.isEmpty()) {
            if (j >= this.a.get(0).b) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.a.size(); i++) {
                    b8.e eVar = this.a.get(i);
                    if (j >= eVar.b && j < eVar.d) {
                        arrayList.add(eVar);
                    }
                    if (j < eVar.b) {
                        break;
                    }
                }
                j0 j0VarE = j0.E(b, arrayList);
                j0.a aVarM = j0.m();
                for (int i2 = 0; i2 < j0VarE.size(); i2++) {
                    aVarM.k(((b8.e) j0VarE.get(i2)).a);
                }
                return aVarM.m();
            }
        }
        return j0.w();
    }

    @Override // b7.a
    public long b(long j) {
        long jMin = -9223372036854775807L;
        for (int i = 0; i < this.a.size(); i++) {
            long j2 = this.a.get(i).b;
            long j3 = this.a.get(i).d;
            if (j < j2) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j2);
                    break;
                }
                jMin = j2;
                break;
            }
            if (j < j3) {
                jMin = jMin == -9223372036854775807L ? j3 : Math.min(jMin, j3);
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // b7.a
    public void c(long j) {
        int i = 0;
        while (i < this.a.size()) {
            long j2 = this.a.get(i).b;
            if (j > j2 && j > this.a.get(i).d) {
                this.a.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }

    @Override // b7.a
    public void clear() {
        this.a.clear();
    }

    @Override // b7.a
    public long d(long j) {
        if (this.a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < this.a.get(0).b) {
            return -9223372036854775807L;
        }
        long jMax = this.a.get(0).b;
        for (int i = 0; i < this.a.size(); i++) {
            long j2 = this.a.get(i).b;
            long j3 = this.a.get(i).d;
            if (j3 > j) {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            } else {
                jMax = Math.max(jMax, j3);
            }
        }
        return jMax;
    }

    @Override // b7.a
    public boolean e(b8.e eVar, long j) {
        p.d(eVar.b != -9223372036854775807L);
        p.d(eVar.c != -9223372036854775807L);
        boolean z = eVar.b <= j && j < eVar.d;
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (eVar.b >= this.a.get(size).b) {
                this.a.add(size + 1, eVar);
                return z;
            }
        }
        this.a.add(0, eVar);
        return z;
    }
}
