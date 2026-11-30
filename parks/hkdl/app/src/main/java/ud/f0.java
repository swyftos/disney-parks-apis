package ud;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class f0<V> {
    private final V a;
    private final Throwable b;

    public f0(V v) {
        this.a = v;
        this.b = null;
    }

    public Throwable a() {
        return this.b;
    }

    public V b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (b() != null && b().equals(f0Var.b())) {
            return true;
        }
        if (a() == null || f0Var.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public f0(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
