package Z0;

import N0.C0574a;
import java.util.ArrayList;
import v5.t;
import v5.w;

/* JADX INFO: compiled from: ReplacingCuesResolver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<B1.e> f5388a = new ArrayList<>();

    private int f(long j5) {
        for (int i5 = 0; i5 < this.f5388a.size(); i5++) {
            if (j5 < this.f5388a.get(i5).f161b) {
                return i5;
            }
        }
        return this.f5388a.size();
    }

    @Override // Z0.a
    public t<M0.a> a(long j5) {
        int iF = f(j5);
        if (iF == 0) {
            return t.z();
        }
        B1.e eVar = this.f5388a.get(iF - 1);
        long j6 = eVar.f163d;
        return (j6 == -9223372036854775807L || j5 < j6) ? eVar.f160a : t.z();
    }

    @Override // Z0.a
    public long b(long j5) {
        if (this.f5388a.isEmpty() || j5 < this.f5388a.get(0).f161b) {
            return -9223372036854775807L;
        }
        for (int i5 = 1; i5 < this.f5388a.size(); i5++) {
            long j6 = this.f5388a.get(i5).f161b;
            if (j5 == j6) {
                return j6;
            }
            if (j5 < j6) {
                B1.e eVar = this.f5388a.get(i5 - 1);
                long j7 = eVar.f163d;
                return (j7 == -9223372036854775807L || j7 > j5) ? eVar.f161b : j7;
            }
        }
        B1.e eVar2 = (B1.e) w.d(this.f5388a);
        long j8 = eVar2.f163d;
        return (j8 == -9223372036854775807L || j5 < j8) ? eVar2.f161b : j8;
    }

    @Override // Z0.a
    public long c(long j5) {
        if (this.f5388a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j5 < this.f5388a.get(0).f161b) {
            return this.f5388a.get(0).f161b;
        }
        for (int i5 = 1; i5 < this.f5388a.size(); i5++) {
            B1.e eVar = this.f5388a.get(i5);
            if (j5 < eVar.f161b) {
                long j6 = this.f5388a.get(i5 - 1).f163d;
                return (j6 == -9223372036854775807L || j6 <= j5 || j6 >= eVar.f161b) ? eVar.f161b : j6;
            }
        }
        long j7 = ((B1.e) w.d(this.f5388a)).f163d;
        if (j7 == -9223372036854775807L || j5 >= j7) {
            return Long.MIN_VALUE;
        }
        return j7;
    }

    @Override // Z0.a
    public void clear() {
        this.f5388a.clear();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // Z0.a
    public boolean d(B1.e eVar, long j5) {
        boolean z4;
        C0574a.a(eVar.f161b != -9223372036854775807L);
        if (eVar.f161b <= j5) {
            long j6 = eVar.f163d;
            if (j6 == -9223372036854775807L || j5 < j6) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        for (int size = this.f5388a.size() - 1; size >= 0; size--) {
            if (eVar.f161b >= this.f5388a.get(size).f161b) {
                this.f5388a.add(size + 1, eVar);
                return z4;
            }
            if (this.f5388a.get(size).f161b <= j5) {
                z4 = false;
            }
        }
        this.f5388a.add(0, eVar);
        return z4;
    }

    @Override // Z0.a
    public void e(long j5) {
        int iF = f(j5);
        if (iF > 0) {
            this.f5388a.subList(0, iF).clear();
        }
    }
}
