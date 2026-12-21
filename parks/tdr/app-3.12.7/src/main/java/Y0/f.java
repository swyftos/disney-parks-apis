package Y0;

import M0.C1466a;
import java.util.ArrayList;
import p267u5.AbstractC5173t;
import p267u5.C5176w;

/* JADX INFO: compiled from: ReplacingCuesResolver.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<A1.e> f13555a = new ArrayList<>();

    private int f(long j10) {
        for (int i10 = 0; i10 < this.f13555a.size(); i10++) {
            if (j10 < this.f13555a.get(i10).f55b) {
                return i10;
            }
        }
        return this.f13555a.size();
    }

    @Override // Y0.a
    public AbstractC5173t<L0.a> a(long j10) {
        int iF = f(j10);
        if (iF == 0) {
            return AbstractC5173t.B();
        }
        A1.e eVar = this.f13555a.get(iF - 1);
        long j11 = eVar.f57d;
        return (j11 == -9223372036854775807L || j10 < j11) ? eVar.f54a : AbstractC5173t.B();
    }

    @Override // Y0.a
    public long b(long j10) {
        if (this.f13555a.isEmpty() || j10 < this.f13555a.get(0).f55b) {
            return -9223372036854775807L;
        }
        for (int i10 = 1; i10 < this.f13555a.size(); i10++) {
            long j11 = this.f13555a.get(i10).f55b;
            if (j10 == j11) {
                return j11;
            }
            if (j10 < j11) {
                A1.e eVar = this.f13555a.get(i10 - 1);
                long j12 = eVar.f57d;
                return (j12 == -9223372036854775807L || j12 > j10) ? eVar.f55b : j12;
            }
        }
        A1.e eVar2 = (A1.e) C5176w.d(this.f13555a);
        long j13 = eVar2.f57d;
        return (j13 == -9223372036854775807L || j10 < j13) ? eVar2.f55b : j13;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // Y0.a
    public boolean c(A1.e eVar, long j10) {
        boolean z10;
        C1466a.a(eVar.f55b != -9223372036854775807L);
        if (eVar.f55b <= j10) {
            long j11 = eVar.f57d;
            if (j11 == -9223372036854775807L || j10 < j11) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        for (int size = this.f13555a.size() - 1; size >= 0; size--) {
            if (eVar.f55b >= this.f13555a.get(size).f55b) {
                this.f13555a.add(size + 1, eVar);
                return z10;
            }
            if (this.f13555a.get(size).f55b <= j10) {
                z10 = false;
            }
        }
        this.f13555a.add(0, eVar);
        return z10;
    }

    @Override // Y0.a
    public void clear() {
        this.f13555a.clear();
    }

    @Override // Y0.a
    public long d(long j10) {
        if (this.f13555a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j10 < this.f13555a.get(0).f55b) {
            return this.f13555a.get(0).f55b;
        }
        for (int i10 = 1; i10 < this.f13555a.size(); i10++) {
            A1.e eVar = this.f13555a.get(i10);
            if (j10 < eVar.f55b) {
                long j11 = this.f13555a.get(i10 - 1).f57d;
                return (j11 == -9223372036854775807L || j11 <= j10 || j11 >= eVar.f55b) ? eVar.f55b : j11;
            }
        }
        long j12 = ((A1.e) C5176w.d(this.f13555a)).f57d;
        if (j12 == -9223372036854775807L || j10 >= j12) {
            return Long.MIN_VALUE;
        }
        return j12;
    }

    @Override // Y0.a
    public void e(long j10) {
        int iF = f(j10);
        if (iF > 0) {
            this.f13555a.subList(0, iF).clear();
        }
    }
}
