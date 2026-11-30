package b7;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.collect.q1;

/* JADX INFO: loaded from: classes13.dex */
public final class l1 {
    public static final l1 d = new l1(new e6.e0[0]);
    private static final String e = h6.q0.F0(0);
    public final int a;
    private final com.google.common.collect.y0<e6.e0> b;
    private int c;

    public l1(e6.e0... e0VarArr) {
        this.b = com.google.common.collect.y0.u(e0VarArr);
        this.a = e0VarArr.length;
        e();
    }

    private void e() {
        int i = 0;
        while (i < this.b.size()) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < this.b.size(); i3++) {
                if (((e6.e0) this.b.get(i)).equals(this.b.get(i3))) {
                    h6.t.d("TrackGroupArray", ResidentOffersDataFactory.EMPTY_STRING, new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public e6.e0 b(int i) {
        return (e6.e0) this.b.get(i);
    }

    public com.google.common.collect.y0<Integer> c() {
        return com.google.common.collect.y0.s(q1.o(this.b, new com.google.common.base.k() { // from class: b7.k1
            public final Object apply(Object obj) {
                return Integer.valueOf(((e6.e0) obj).c);
            }
        }));
    }

    public int d(e6.e0 e0Var) {
        int iIndexOf = this.b.indexOf(e0Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l1.class == obj.getClass()) {
            l1 l1Var = (l1) obj;
            if (this.a == l1Var.a && this.b.equals(l1Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.c == 0) {
            this.c = this.b.hashCode();
        }
        return this.c;
    }

    public String toString() {
        return this.b.toString();
    }
}
