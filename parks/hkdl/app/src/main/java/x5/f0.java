package x5;

import java.util.Collections;
import java.util.List;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f23025c = t0.F0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f23026d = t0.F0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f23027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.common.collect.j0<Integer> f23028b;

    public f0(e0 e0Var, int i6) {
        this(e0Var, (List<Integer>) com.google.common.collect.j0.x(Integer.valueOf(i6)));
    }

    public int a() {
        return this.f23027a.f23017c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f0.class == obj.getClass()) {
            f0 f0Var = (f0) obj;
            if (this.f23027a.equals(f0Var.f23027a) && this.f23028b.equals(f0Var.f23028b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f23027a.hashCode() + (this.f23028b.hashCode() * 31);
    }

    public f0(e0 e0Var, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= e0Var.f23015a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f23027a = e0Var;
        this.f23028b = com.google.common.collect.j0.q(list);
    }
}
