package a7;

import android.util.SparseArray;
import e7.m0;
import e7.n0;
import e7.q;
import e7.r;
import e7.s;
import e7.u0;
import g6.k2;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import x5.v;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d implements s, g {

    @Deprecated
    public static final c k = new c();
    private static final m0 l = new m0();
    private final q a;
    private final int b;
    private final androidx.media3.common.a c;
    private final SparseArray<b> d;
    private final InterfaceC0000d e;
    private boolean f;
    private g.b g;
    private long h;
    private n0 i;
    private androidx.media3.common.a[] j;

    private static final class b implements u0 {
        private final int a;
        private final int b;
        private final androidx.media3.common.a c;
        private final e7.o d;
        private final InterfaceC0000d e;
        public androidx.media3.common.a f;
        private u0 g;
        private long h;

        @Override // e7.u0
        public void b(long j, int i, int i2, int i3, u0.a aVar) {
            long j2 = this.h;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.g = this.d;
            }
            ((u0) t0.i(this.g)).b(j, i, i2, i3, aVar);
        }

        @Override // e7.u0
        public void c(e0 e0Var, int i, int i2) {
            ((u0) t0.i(this.g)).a(e0Var, i);
        }

        @Override // e7.u0
        public int f(x5.h hVar, int i, boolean z, int i2) throws IOException {
            return ((u0) t0.i(this.g)).d(hVar, i, z);
        }

        @Override // e7.u0
        public void g(androidx.media3.common.a aVar) {
            this.f = this.e.a(aVar, this.c);
            ((u0) t0.i(this.g)).g(this.f);
        }

        public void h(g.b bVar, long j) {
            if (bVar == null) {
                this.g = this.d;
                return;
            }
            this.h = j;
            u0 u0VarD = bVar.d(this.a, this.b);
            this.g = u0VarD;
            androidx.media3.common.a aVar = this.f;
            if (aVar != null) {
                u0VarD.g(aVar);
            }
        }

        private b(int i, int i2, androidx.media3.common.a aVar, InterfaceC0000d interfaceC0000d) {
            this.a = i;
            this.b = i2;
            this.c = aVar;
            this.d = new e7.o();
            this.e = interfaceC0000d;
        }
    }

    public static final class c implements g.a {
        private b8.s.a a = new b8.h();
        private boolean b;
        private int c;

        @Override // a7.g.a
        public androidx.media3.common.a d(androidx.media3.common.a aVar) {
            String str;
            if (!this.b || !this.a.a(aVar)) {
                return aVar;
            }
            androidx.media3.common.a.b bVarY = aVar.b().y0("application/x-media3-cues").Y(this.a.b(aVar));
            StringBuilder sb = new StringBuilder();
            sb.append(aVar.o);
            if (aVar.k != null) {
                str = " " + aVar.k;
            } else {
                str = "";
            }
            sb.append(str);
            return bVarY.U(sb.toString()).C0(Long.MAX_VALUE).P();
        }

        @Override // a7.g.a
        public g e(int i, androidx.media3.common.a aVar, boolean z, List<androidx.media3.common.a> list, u0 u0Var, k2 k2Var) {
            q hVar;
            String str = aVar.n;
            if (!v.s(str)) {
                if (v.r(str)) {
                    hVar = new w7.e(this.a, this.b ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    hVar = new m7.a(1);
                } else if (Objects.equals(str, "image/png")) {
                    hVar = new a8.a();
                } else {
                    int i2 = z ? 4 : 0;
                    if (!this.b) {
                        i2 |= 32;
                    }
                    hVar = new y7.h(this.a, i2 | y7.h.k(this.c), null, null, list, u0Var);
                }
            } else {
                if (!this.b) {
                    return null;
                }
                hVar = new b8.o(this.a.c(aVar), aVar);
            }
            return new d(hVar, i, aVar);
        }

        @Override // a7.g.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public c b(boolean z) {
            this.b = z;
            return this;
        }

        @Override // a7.g.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public c c(int i) {
            this.c = i;
            return this;
        }

        @Override // a7.g.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public c a(b8.s.a aVar) {
            this.a = (b8.s.a) com.google.common.base.p.s(aVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: a7.d$d, reason: collision with other inner class name */
    public interface InterfaceC0000d {
        public static final InterfaceC0000d a = new InterfaceC0000d() { // from class: a7.e
            @Override // a7.d.InterfaceC0000d
            public final androidx.media3.common.a a(androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
                return d.InterfaceC0000d.b(aVar, aVar2);
            }
        };

        static /* synthetic */ androidx.media3.common.a b(androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
            return aVar2 != null ? aVar.i(aVar2) : aVar;
        }

        androidx.media3.common.a a(androidx.media3.common.a aVar, androidx.media3.common.a aVar2);
    }

    public d(q qVar, int i, androidx.media3.common.a aVar) {
        this(qVar, i, aVar, InterfaceC0000d.a);
    }

    @Override // a7.g
    public boolean a(r rVar) throws IOException {
        int iC = this.a.c(rVar, l);
        com.google.common.base.p.y(iC != 1);
        return iC == 0;
    }

    @Override // a7.g
    public e7.g b() {
        n0 n0Var = this.i;
        if (n0Var instanceof e7.g) {
            return (e7.g) n0Var;
        }
        if (n0Var instanceof e7.i) {
            return ((e7.i) n0Var).b();
        }
        return null;
    }

    @Override // a7.g
    public void c(g.b bVar, long j, long j2) {
        this.g = bVar;
        this.h = j2;
        if (!this.f) {
            this.a.b(this);
            if (j != -9223372036854775807L) {
                this.a.a(0L, j);
            }
            this.f = true;
            return;
        }
        q qVar = this.a;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        qVar.a(0L, j);
        for (int i = 0; i < this.d.size(); i++) {
            this.d.valueAt(i).h(bVar, j2);
        }
    }

    @Override // e7.s
    public u0 d(int i, int i2) {
        b bVar = this.d.get(i);
        if (bVar != null) {
            return bVar;
        }
        com.google.common.base.p.y(this.j == null);
        b bVar2 = new b(i, i2, i2 == this.b ? this.c : null, this.e);
        bVar2.h(this.g, this.h);
        this.d.put(i, bVar2);
        return bVar2;
    }

    @Override // a7.g
    public androidx.media3.common.a[] e() {
        return this.j;
    }

    @Override // e7.s
    public void k(n0 n0Var) {
        this.i = n0Var;
    }

    @Override // e7.s
    public void p() {
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[this.d.size()];
        for (int i = 0; i < this.d.size(); i++) {
            aVarArr[i] = (androidx.media3.common.a) com.google.common.base.p.s(this.d.valueAt(i).f);
        }
        this.j = aVarArr;
    }

    @Override // a7.g
    public void release() {
        this.a.release();
    }

    public d(q qVar, int i, androidx.media3.common.a aVar, InterfaceC0000d interfaceC0000d) {
        this.a = qVar;
        this.b = i;
        this.c = aVar;
        this.d = new SparseArray<>();
        this.e = interfaceC0000d;
    }
}
