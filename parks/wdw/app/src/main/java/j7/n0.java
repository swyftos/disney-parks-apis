package j7;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;

/* JADX INFO: loaded from: classes13.dex */
public interface n0 {

    public static final class a {
        public final o0 a;
        public final o0 b;

        public a(o0 o0Var) {
            this(o0Var, o0Var);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.a.equals(aVar.a) && this.b.equals(aVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.a);
            if (this.a.equals(this.b)) {
                str = ResidentOffersDataFactory.EMPTY_STRING;
            } else {
                str = ", " + this.b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public a(o0 o0Var, o0 o0Var2) {
            this.a = (o0) com.google.common.base.s.s(o0Var);
            this.b = (o0) com.google.common.base.s.s(o0Var2);
        }
    }

    public static class b implements n0 {
        private final long a;
        private final a b;

        public b(long j) {
            this(j, 0L);
        }

        @Override // j7.n0
        public long getDurationUs() {
            return this.a;
        }

        @Override // j7.n0
        public a getSeekPoints(long j) {
            return this.b;
        }

        @Override // j7.n0
        public boolean isSeekable() {
            return false;
        }

        public b(long j, long j2) {
            this.a = j;
            this.b = new a(j2 == 0 ? o0.c : new o0(0L, j2));
        }
    }

    default boolean b() {
        return false;
    }

    long getDurationUs();

    a getSeekPoints(long j);

    boolean isSeekable();
}
