package J0;

import M0.C1466a;
import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: FlagSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f3401a;

    /* JADX INFO: compiled from: FlagSet.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f3402a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3403b;

        public b a(int i10) {
            C1466a.g(!this.f3403b);
            this.f3402a.append(i10, true);
            return this;
        }

        public b b(q qVar) {
            for (int i10 = 0; i10 < qVar.d(); i10++) {
                a(qVar.c(i10));
            }
            return this;
        }

        public b c(int... iArr) {
            for (int i10 : iArr) {
                a(i10);
            }
            return this;
        }

        public b d(int i10, boolean z10) {
            return z10 ? a(i10) : this;
        }

        public q e() {
            C1466a.g(!this.f3403b);
            this.f3403b = true;
            return new q(this.f3402a);
        }
    }

    public boolean a(int i10) {
        return this.f3401a.get(i10);
    }

    public boolean b(int... iArr) {
        for (int i10 : iArr) {
            if (a(i10)) {
                return true;
            }
        }
        return false;
    }

    public int c(int i10) {
        C1466a.c(i10, 0, d());
        return this.f3401a.keyAt(i10);
    }

    public int d() {
        return this.f3401a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (M0.G.f7399a >= 24) {
            return this.f3401a.equals(qVar.f3401a);
        }
        if (d() != qVar.d()) {
            return false;
        }
        for (int i10 = 0; i10 < d(); i10++) {
            if (c(i10) != qVar.c(i10)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (M0.G.f7399a >= 24) {
            return this.f3401a.hashCode();
        }
        int iD = d();
        for (int i10 = 0; i10 < d(); i10++) {
            iD = (iD * 31) + c(i10);
        }
        return iD;
    }

    private q(SparseBooleanArray sparseBooleanArray) {
        this.f3401a = sparseBooleanArray;
    }
}
