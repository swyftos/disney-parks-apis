package d7;

import com.google.common.base.s;
import com.google.common.collect.h1;
import com.google.common.collect.v0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
final class f implements a {
    private final ArrayList<g8.e> a = new ArrayList<>();

    private int f(long j) {
        for (int i = 0; i < this.a.size(); i++) {
            if (j < this.a.get(i).b) {
                return i;
            }
        }
        return this.a.size();
    }

    @Override // d7.a
    public v0<g6.a> a(long j) {
        int iF = f(j);
        if (iF == 0) {
            return v0.y();
        }
        g8.e eVar = this.a.get(iF - 1);
        long j2 = eVar.d;
        return (j2 == -9223372036854775807L || j < j2) ? eVar.a : v0.y();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // d7.a
    public boolean b(g8.e eVar, long j) {
        boolean z;
        s.d(eVar.b != -9223372036854775807L);
        if (eVar.b <= j) {
            long j2 = eVar.d;
            if (j2 == -9223372036854775807L || j < j2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (eVar.b >= this.a.get(size).b) {
                this.a.add(size + 1, eVar);
                return z;
            }
            if (this.a.get(size).b <= j) {
                z = false;
            }
        }
        this.a.add(0, eVar);
        return z;
    }

    @Override // d7.a
    public long c(long j) {
        if (this.a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < this.a.get(0).b) {
            return this.a.get(0).b;
        }
        for (int i = 1; i < this.a.size(); i++) {
            g8.e eVar = this.a.get(i);
            if (j < eVar.b) {
                long j2 = this.a.get(i - 1).d;
                return (j2 == -9223372036854775807L || j2 <= j || j2 >= eVar.b) ? eVar.b : j2;
            }
        }
        long j3 = ((g8.e) h1.i(this.a)).d;
        if (j3 == -9223372036854775807L || j >= j3) {
            return Long.MIN_VALUE;
        }
        return j3;
    }

    @Override // d7.a
    public void clear() {
        this.a.clear();
    }

    @Override // d7.a
    public void d(long j) {
        int iF = f(j);
        if (iF == 0) {
            return;
        }
        long j2 = this.a.get(iF - 1).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            iF--;
        }
        this.a.subList(0, iF).clear();
    }

    @Override // d7.a
    public long e(long j) {
        if (this.a.isEmpty() || j < this.a.get(0).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < this.a.size(); i++) {
            long j2 = this.a.get(i).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                g8.e eVar = this.a.get(i - 1);
                long j3 = eVar.d;
                return (j3 == -9223372036854775807L || j3 > j) ? eVar.b : j3;
            }
        }
        g8.e eVar2 = (g8.e) h1.i(this.a);
        long j4 = eVar2.d;
        return (j4 == -9223372036854775807L || j < j4) ? eVar2.b : j4;
    }
}
