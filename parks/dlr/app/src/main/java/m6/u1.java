package m6;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class u1 implements i2 {
    public static final com.google.common.base.z<String> i = new com.google.common.base.z() { // from class: m6.t1
        public final Object get() {
            return u1.l();
        }
    };
    private static final Random j = new Random();
    private final e6.d0.c a;
    private final e6.d0.b b;
    private final HashMap<String, a> c;
    private final com.google.common.base.z<String> d;
    private i2.a e;
    private e6.d0 f;
    private String g;
    private long h;

    private final class a {
        private final String a;
        private int b;
        private long c;
        private b7.d0.b d;
        private boolean e;
        private boolean f;

        public a(String str, int i, b7.d0.b bVar) {
            this.a = str;
            this.b = i;
            this.c = bVar == null ? -1L : bVar.d;
            if (bVar == null || !bVar.b()) {
                return;
            }
            this.d = bVar;
        }

        private int l(e6.d0 d0Var, e6.d0 d0Var2, int i) {
            if (i >= d0Var.p()) {
                if (i < d0Var2.p()) {
                    return i;
                }
                return -1;
            }
            d0Var.n(i, u1.this.a);
            for (int i2 = u1.this.a.n; i2 <= u1.this.a.o; i2++) {
                int iB = d0Var2.b(d0Var.m(i2));
                if (iB != -1) {
                    return d0Var2.f(iB, u1.this.b).c;
                }
            }
            return -1;
        }

        public boolean i(int i, b7.d0.b bVar) {
            if (bVar != null) {
                long j = bVar.d;
                if (j != -1) {
                    b7.d0.b bVar2 = this.d;
                    if (bVar2 == null) {
                        return !bVar.b() && bVar.d == this.c;
                    }
                    return j == bVar2.d && bVar.b == bVar2.b && bVar.c == bVar2.c;
                }
            }
            return i == this.b;
        }

        public boolean j(b.a aVar) {
            b7.d0.b bVar = aVar.d;
            if (bVar == null) {
                return this.b != aVar.c;
            }
            long j = this.c;
            if (j == -1) {
                return false;
            }
            if (bVar.d > j) {
                return true;
            }
            if (this.d == null) {
                return false;
            }
            int iB = aVar.b.b(bVar.a);
            int iB2 = aVar.b.b(this.d.a);
            b7.d0.b bVar2 = aVar.d;
            if (bVar2.d < this.d.d || iB < iB2) {
                return false;
            }
            if (iB > iB2) {
                return true;
            }
            if (!bVar2.b()) {
                int i = aVar.d.e;
                return i == -1 || i > this.d.b;
            }
            b7.d0.b bVar3 = aVar.d;
            int i2 = bVar3.b;
            int i3 = bVar3.c;
            b7.d0.b bVar4 = this.d;
            int i4 = bVar4.b;
            return i2 > i4 || (i2 == i4 && i3 > bVar4.c);
        }

        public void k(int i, b7.d0.b bVar) {
            if (this.c != -1 || i != this.b || bVar == null || bVar.d < u1.this.m()) {
                return;
            }
            this.c = bVar.d;
        }

        public boolean m(e6.d0 d0Var, e6.d0 d0Var2) {
            int iL = l(d0Var, d0Var2, this.b);
            this.b = iL;
            if (iL == -1) {
                return false;
            }
            b7.d0.b bVar = this.d;
            return bVar == null || d0Var2.b(bVar.a) != -1;
        }
    }

    public u1() {
        this(i);
    }

    private void k(a aVar) {
        if (aVar.c != -1 && aVar.e) {
            this.h = aVar.c;
        }
        this.g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String l() {
        byte[] bArr = new byte[12];
        j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long m() {
        a aVar = this.c.get(this.g);
        return (aVar == null || aVar.c == -1) ? this.h + 1 : aVar.c;
    }

    private a n(int i2, b7.d0.b bVar) {
        a aVar = null;
        long j2 = Long.MAX_VALUE;
        for (a aVar2 : this.c.values()) {
            aVar2.k(i2, bVar);
            if (aVar2.i(i2, bVar)) {
                long j3 = aVar2.c;
                if (j3 == -1 || j3 < j2) {
                    aVar = aVar2;
                    j2 = j3;
                } else if (j3 == j2 && ((a) h6.q0.i(aVar)).d != null && aVar2.d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = (String) this.d.get();
        a aVar3 = new a(str, i2, bVar);
        this.c.put(str, aVar3);
        return aVar3;
    }

    private void o(b.a aVar) {
        if (aVar.b.q()) {
            String str = this.g;
            if (str != null) {
                k((a) com.google.common.base.s.s(this.c.get(str)));
                return;
            }
            return;
        }
        a aVar2 = this.c.get(this.g);
        a aVarN = n(aVar.c, aVar.d);
        this.g = aVarN.a;
        d(aVar);
        b7.d0.b bVar = aVar.d;
        if (bVar == null || !bVar.b()) {
            return;
        }
        if (aVar2 != null && aVar2.c == aVar.d.d && aVar2.d != null && aVar2.d.b == aVar.d.b && aVar2.d.c == aVar.d.c) {
            return;
        }
        b7.d0.b bVar2 = aVar.d;
        this.e.i(aVar, n(aVar.c, new b7.d0.b(bVar2.a, bVar2.d)).a, aVarN.a);
    }

    @Override // m6.i2
    public synchronized String a(e6.d0 d0Var, b7.d0.b bVar) {
        return n(d0Var.h(bVar.a, this.b).c, bVar).a;
    }

    @Override // m6.i2
    public synchronized void b(b.a aVar) {
        i2.a aVar2;
        try {
            String str = this.g;
            if (str != null) {
                k((a) com.google.common.base.s.s(this.c.get(str)));
            }
            Iterator<a> it = this.c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                it.remove();
                if (next.e && (aVar2 = this.e) != null) {
                    aVar2.T(aVar, next.a, false);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // m6.i2
    public synchronized void c(b.a aVar, int i2) {
        try {
            com.google.common.base.s.s(this.e);
            boolean z = i2 == 0;
            Iterator<a> it = this.c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.j(aVar)) {
                    it.remove();
                    boolean zEquals = next.a.equals(this.g);
                    if (zEquals) {
                        k(next);
                    }
                    if (next.e) {
                        this.e.T(aVar, next.a, z && zEquals && next.f);
                    }
                }
            }
            o(aVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // m6.i2
    public synchronized void d(b.a aVar) {
        com.google.common.base.s.s(this.e);
        if (aVar.b.q()) {
            return;
        }
        b7.d0.b bVar = aVar.d;
        if (bVar != null) {
            long j2 = bVar.d;
            if (j2 != -1 && j2 < m()) {
                return;
            }
            a aVar2 = this.c.get(this.g);
            if (aVar2 != null && aVar2.c == -1 && aVar2.b != aVar.c) {
                return;
            }
        }
        a aVarN = n(aVar.c, aVar.d);
        if (this.g == null) {
            this.g = aVarN.a;
        }
        b7.d0.b bVar2 = aVar.d;
        if (bVar2 != null && bVar2.b()) {
            b7.d0.b bVar3 = aVar.d;
            b7.d0.b bVar4 = new b7.d0.b(bVar3.a, bVar3.d, bVar3.b);
            a aVarN2 = n(aVar.c, bVar4);
            if (!aVarN2.e) {
                aVarN2.e = true;
                aVar.b.h(aVar.d.a, this.b);
                this.e.c(new b.a(aVar.a, aVar.b, aVar.c, bVar4, Math.max(0L, h6.q0.A1(this.b.f(aVar.d.b)) + this.b.n()), aVar.f, aVar.g, aVar.h, aVar.i, aVar.j), aVarN2.a);
            }
        }
        if (!aVarN.e) {
            aVarN.e = true;
            this.e.c(aVar, aVarN.a);
        }
        if (aVarN.a.equals(this.g) && !aVarN.f) {
            aVarN.f = true;
            this.e.m0(aVar, aVarN.a);
        }
    }

    @Override // m6.i2
    public synchronized void e(b.a aVar) {
        try {
            com.google.common.base.s.s(this.e);
            e6.d0 d0Var = this.f;
            this.f = aVar.b;
            Iterator<a> it = this.c.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (!next.m(d0Var, this.f) || next.j(aVar)) {
                    it.remove();
                    if (next.a.equals(this.g)) {
                        k(next);
                    }
                    if (next.e) {
                        this.e.T(aVar, next.a, false);
                    }
                }
            }
            o(aVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // m6.i2
    public void f(i2.a aVar) {
        this.e = aVar;
    }

    @Override // m6.i2
    public synchronized String getActiveSessionId() {
        return this.g;
    }

    public u1(com.google.common.base.z<String> zVar) {
        this.d = zVar;
        this.a = new e6.d0.c();
        this.b = new e6.d0.b();
        this.c = new HashMap<>();
        this.f = e6.d0.a;
        this.h = -1L;
    }
}
