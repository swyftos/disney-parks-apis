package d7;

import com.google.common.base.k;
import com.google.common.base.s;
import com.google.common.collect.d2;
import com.google.common.collect.v0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
final class e implements a {
    private static final d2<g8.e> b = d2.natural().onResultOf(new k() { // from class: d7.c
        public final Object apply(Object obj) {
            return Long.valueOf(((g8.e) obj).b);
        }
    }).compound(d2.natural().reverse().onResultOf(new k() { // from class: d7.d
        public final Object apply(Object obj) {
            return Long.valueOf(((g8.e) obj).c);
        }
    }));
    private final List<g8.e> a = new ArrayList();

    @Override // d7.a
    public v0<g6.a> a(long j) {
        if (!this.a.isEmpty()) {
            if (j >= this.a.get(0).b) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.a.size(); i++) {
                    g8.e eVar = this.a.get(i);
                    if (j >= eVar.b && j < eVar.d) {
                        arrayList.add(eVar);
                    }
                    if (j < eVar.b) {
                        break;
                    }
                }
                v0 v0VarG = v0.G(b, arrayList);
                v0.a aVarM = v0.m();
                for (int i2 = 0; i2 < v0VarG.size(); i2++) {
                    aVarM.k(((g8.e) v0VarG.get(i2)).a);
                }
                return aVarM.m();
            }
        }
        return v0.y();
    }

    @Override // d7.a
    public boolean b(g8.e eVar, long j) {
        s.d(eVar.b != -9223372036854775807L);
        s.d(eVar.c != -9223372036854775807L);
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

    @Override // d7.a
    public long c(long j) {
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

    @Override // d7.a
    public void clear() {
        this.a.clear();
    }

    @Override // d7.a
    public void d(long j) {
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

    @Override // d7.a
    public long e(long j) {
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
}
