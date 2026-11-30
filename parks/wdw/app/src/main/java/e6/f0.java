package e6;

import com.google.common.collect.y0;
import h6.q0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class f0 {
    private static final String c = q0.F0(0);
    private static final String d = q0.F0(1);
    public final e0 a;
    public final y0<Integer> b;

    public f0(e0 e0Var, int i) {
        this(e0Var, (List<Integer>) y0.y(Integer.valueOf(i)));
    }

    public int a() {
        return this.a.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f0.class == obj.getClass()) {
            f0 f0Var = (f0) obj;
            if (this.a.equals(f0Var.a) && this.b.equals(f0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public f0(e0 e0Var, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= e0Var.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = e0Var;
        this.b = y0.s(list);
    }
}
