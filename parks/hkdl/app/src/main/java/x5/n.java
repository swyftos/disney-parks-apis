package x5;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f23171a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f23172a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f23173b;

        public b a(int i6) {
            com.google.common.base.p.y(!this.f23173b);
            this.f23172a.append(i6, true);
            return this;
        }

        public b b(n nVar) {
            for (int i6 = 0; i6 < nVar.d(); i6++) {
                a(nVar.c(i6));
            }
            return this;
        }

        public b c(int... iArr) {
            for (int i6 : iArr) {
                a(i6);
            }
            return this;
        }

        public b d(int i6, boolean z6) {
            return z6 ? a(i6) : this;
        }

        public n e() {
            com.google.common.base.p.y(!this.f23173b);
            this.f23173b = true;
            return new n(this.f23172a);
        }
    }

    public boolean a(int i6) {
        return this.f23171a.get(i6);
    }

    public boolean b(int... iArr) {
        for (int i6 : iArr) {
            if (a(i6)) {
                return true;
            }
        }
        return false;
    }

    public int c(int i6) {
        com.google.common.base.p.q(i6, d());
        return this.f23171a.keyAt(i6);
    }

    public int d() {
        return this.f23171a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            return this.f23171a.equals(((n) obj).f23171a);
        }
        return false;
    }

    public int hashCode() {
        return this.f23171a.hashCode();
    }

    private n(SparseBooleanArray sparseBooleanArray) {
        this.f23171a = sparseBooleanArray;
    }
}
