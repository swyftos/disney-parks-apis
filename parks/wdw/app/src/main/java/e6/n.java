package e6;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes13.dex */
public final class n {
    private final SparseBooleanArray a;

    public static final class b {
        private final SparseBooleanArray a = new SparseBooleanArray();
        private boolean b;

        public b a(int i) {
            com.google.common.base.s.y(!this.b);
            this.a.append(i, true);
            return this;
        }

        public b b(n nVar) {
            for (int i = 0; i < nVar.d(); i++) {
                a(nVar.c(i));
            }
            return this;
        }

        public b c(int... iArr) {
            for (int i : iArr) {
                a(i);
            }
            return this;
        }

        public b d(int i, boolean z) {
            return z ? a(i) : this;
        }

        public n e() {
            com.google.common.base.s.y(!this.b);
            this.b = true;
            return new n(this.a);
        }
    }

    public boolean a(int i) {
        return this.a.get(i);
    }

    public boolean b(int... iArr) {
        for (int i : iArr) {
            if (a(i)) {
                return true;
            }
        }
        return false;
    }

    public int c(int i) {
        com.google.common.base.s.q(i, d());
        return this.a.keyAt(i);
    }

    public int d() {
        return this.a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            return this.a.equals(((n) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    private n(SparseBooleanArray sparseBooleanArray) {
        this.a = sparseBooleanArray;
    }
}
