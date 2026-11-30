package se0;

import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class o {
    private b a;
    private final LDContext b;

    static final class a {
        long a;
        final LDValue b;

        a(long j, LDValue lDValue) {
            this.a = j;
            this.b = lDValue;
        }

        void a() {
            this.a++;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a == aVar.a && Objects.equals(this.b, aVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return "(" + this.a + "," + this.b + ")";
        }
    }

    static final class b {
        final Map<String, c> a;
        long b;
        long c;
        final LDContext d;

        b() {
            this(null);
        }

        void a(String str, int i, int i2, LDValue lDValue, LDValue lDValue2, LDContext lDContext) {
            c cVar = this.a.get(str);
            if (cVar == null) {
                cVar = new c(lDValue2, new d(), new HashSet());
                this.a.put(str, cVar);
            }
            for (int i3 = 0; i3 < lDContext.m(); i3++) {
                cVar.c.add(lDContext.k(i3).o().toString());
            }
            d<a> dVarA = cVar.b.a(i);
            if (dVarA == null) {
                dVarA = new d<>();
                cVar.b.c(i, dVarA);
            }
            a aVarA = dVarA.a(i2);
            if (aVarA == null) {
                dVarA.c(i2, new a(1L, lDValue));
            } else {
                aVarA.a();
            }
        }

        boolean b() {
            return this.a.isEmpty();
        }

        void c(long j) {
            long j2 = this.b;
            if (j2 == 0 || j < j2) {
                this.b = j;
            }
            if (j > this.c) {
                this.c = j;
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (bVar.a.equals(this.a) && this.b == bVar.b && this.c == bVar.c && Objects.equals(this.d, bVar.d)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return 0;
        }

        b(LDContext lDContext) {
            this.a = new HashMap();
            this.d = lDContext;
        }
    }

    static final class c {
        final LDValue a;
        final d<d<a>> b;
        final Set<String> c;

        c(LDValue lDValue, d<d<a>> dVar, Set<String> set) {
            this.a = lDValue;
            this.b = dVar;
            this.c = set;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.a.equals(this.a) && cVar.b.equals(this.b) && cVar.c.equals(this.c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode() + (this.b.hashCode() * 31);
        }

        public String toString() {
            return "(default=" + this.a + ", counters=" + this.b + ", contextKinds=" + String.join(",", this.c) + ")";
        }
    }

    static final class d<T> {
        private int[] a = new int[4];
        private Object[] b = new Object[4];
        private int c;

        d() {
        }

        T a(int i) {
            for (int i2 = 0; i2 < this.c; i2++) {
                if (this.a[i2] == i) {
                    return (T) this.b[i2];
                }
            }
            return null;
        }

        int b(int i) {
            return this.a[i];
        }

        d<T> c(int i, T t) {
            int i2 = 0;
            while (true) {
                int i3 = this.c;
                if (i2 >= i3) {
                    int[] iArr = this.a;
                    if (i3 == iArr.length) {
                        int[] iArr2 = new int[iArr.length * 2];
                        System.arraycopy(iArr, 0, iArr2, 0, i3);
                        Object[] objArr = new Object[this.a.length * 2];
                        System.arraycopy(this.b, 0, objArr, 0, this.c);
                        this.a = iArr2;
                        this.b = objArr;
                    }
                    int[] iArr3 = this.a;
                    int i4 = this.c;
                    iArr3[i4] = i;
                    this.b[i4] = t;
                    this.c = i4 + 1;
                    return this;
                }
                if (this.a[i2] == i) {
                    this.b[i2] = t;
                    return this;
                }
                i2++;
            }
        }

        int d() {
            return this.c;
        }

        T e(int i) {
            return (T) this.b[i];
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.c == dVar.c) {
                    for (int i = 0; i < this.c; i++) {
                        if (!Objects.equals(this.b[i], dVar.a(this.a[i]))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            for (int i = 0; i < this.c; i++) {
                sb.append(this.a[i]);
                sb.append("=");
                Object obj = this.b[i];
                sb.append(obj == null ? SafeJsonPrimitive.NULL_STRING : obj.toString());
            }
            sb.append("}");
            return sb.toString();
        }
    }

    o() {
        this(null);
    }

    void a() {
        this.a = new b(this.b);
    }

    b b() {
        b bVar = this.a;
        a();
        return bVar;
    }

    boolean c() {
        return this.a.b();
    }

    void d(b bVar) {
        this.a = bVar;
    }

    void e(long j, String str, int i, int i2, LDValue lDValue, LDValue lDValue2, LDContext lDContext) {
        this.a.a(str, i, i2, lDValue, lDValue2, lDContext);
        this.a.c(j);
    }

    o(LDContext lDContext) {
        this.b = lDContext;
        this.a = new b(lDContext);
    }
}
