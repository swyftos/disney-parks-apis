package K0;

import N0.C0574a;
import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: FlagSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f1846a;

    /* JADX INFO: compiled from: FlagSet.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f1847a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f1848b;

        public b a(int i5) {
            C0574a.g(!this.f1848b);
            this.f1847a.append(i5, true);
            return this;
        }

        public b b(q qVar) {
            for (int i5 = 0; i5 < qVar.d(); i5++) {
                a(qVar.c(i5));
            }
            return this;
        }

        public b c(int... iArr) {
            for (int i5 : iArr) {
                a(i5);
            }
            return this;
        }

        public b d(int i5, boolean z4) {
            return z4 ? a(i5) : this;
        }

        public q e() {
            C0574a.g(!this.f1848b);
            this.f1848b = true;
            return new q(this.f1847a);
        }
    }

    public boolean a(int i5) {
        return this.f1846a.get(i5);
    }

    public boolean b(int... iArr) {
        for (int i5 : iArr) {
            if (a(i5)) {
                return true;
            }
        }
        return false;
    }

    public int c(int i5) {
        C0574a.c(i5, 0, d());
        return this.f1846a.keyAt(i5);
    }

    public int d() {
        return this.f1846a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (N0.G.f3052a >= 24) {
            return this.f1846a.equals(qVar.f1846a);
        }
        if (d() != qVar.d()) {
            return false;
        }
        for (int i5 = 0; i5 < d(); i5++) {
            if (c(i5) != qVar.c(i5)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (N0.G.f3052a >= 24) {
            return this.f1846a.hashCode();
        }
        int iD = d();
        for (int i5 = 0; i5 < d(); i5++) {
            iD = (iD * 31) + c(i5);
        }
        return iD;
    }

    private q(SparseBooleanArray sparseBooleanArray) {
        this.f1846a = sparseBooleanArray;
    }
}
