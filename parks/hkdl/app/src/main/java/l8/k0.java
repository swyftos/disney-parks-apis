package l8;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k0 implements e7.q {

    @Deprecated
    public static final e7.v v = new e7.v() { // from class: l8.j0
        @Override // e7.v
        public final e7.q[] e() {
            return k0.g();
        }
    };
    private final int a;
    private final int b;
    private final int c;
    private final List<z5.o0> d;
    private final z5.e0 e;
    private final SparseIntArray f;
    private final l0.c g;
    private final b8.s.a h;
    private final SparseArray<l0> i;
    private final SparseBooleanArray j;
    private final SparseBooleanArray k;
    private final i0 l;
    private h0 m;
    private e7.s n;
    private int o;
    private boolean p;
    private boolean q;
    private boolean r;
    private l0 s;
    private int t;
    private int u;

    private class a implements d0 {
        private final z5.d0 a = new z5.d0(new byte[4]);

        public a() {
        }

        @Override // l8.d0
        public void a(z5.o0 o0Var, e7.s sVar, l0.d dVar) {
        }

        @Override // l8.d0
        public void b(z5.e0 e0Var) {
            if (e0Var.Q() == 0 && (e0Var.Q() & BmTrackAnimation.TRACK_MOVE_FORWARD) != 0) {
                e0Var.g0(6);
                int iA = e0Var.a() / 4;
                for (int i = 0; i < iA; i++) {
                    e0Var.t(this.a, 4);
                    int iH = this.a.h(16);
                    this.a.r(3);
                    if (iH == 0) {
                        this.a.r(13);
                    } else {
                        int iH2 = this.a.h(13);
                        if (k0.this.i.get(iH2) == null) {
                            k0.this.i.put(iH2, new e0(k0.this.new b(iH2)));
                            k0.m(k0.this);
                        }
                    }
                }
                if (k0.this.a != 2) {
                    k0.this.i.remove(0);
                }
            }
        }
    }

    private class b implements d0 {
        private final z5.d0 a = new z5.d0(new byte[5]);
        private final SparseArray<l0> b = new SparseArray<>();
        private final SparseIntArray c = new SparseIntArray();
        private final int d;

        public b(int i) {
            this.d = i;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0047  */
        /* JADX WARN: Code duplicated, block: B:24:0x0059  */
        /* JADX WARN: Code duplicated, block: B:27:0x0060  */
        private l0.b c(z5.e0 e0Var, int i) {
            int i2;
            int iG = e0Var.g();
            int i3 = i + iG;
            int i4 = -1;
            String str = null;
            ArrayList arrayList = null;
            int iQ = 0;
            while (e0Var.g() < i3) {
                int iQ2 = e0Var.Q();
                int iG2 = e0Var.g() + e0Var.Q();
                if (iG2 > i3) {
                    break;
                }
                if (iQ2 == 5) {
                    long jS = e0Var.S();
                    if (jS == 1094921523) {
                        i4 = 129;
                    } else if (jS == 1161904947) {
                        i4 = 135;
                    } else if (jS == 1094921524) {
                        i4 = 172;
                    } else if (jS == 1212503619) {
                        i4 = 36;
                    }
                } else if (iQ2 == 106) {
                    i4 = 129;
                } else if (iQ2 == 122) {
                    i4 = 135;
                } else if (iQ2 == 127) {
                    int iQ3 = e0Var.Q();
                    if (iQ3 == 21) {
                        i4 = 172;
                    } else if (iQ3 == 14) {
                        i4 = 136;
                    } else if (iQ3 == 33) {
                        i4 = 139;
                    }
                } else {
                    if (iQ2 == 123) {
                        i2 = 138;
                    } else if (iQ2 == 10) {
                        String strTrim = e0Var.N(3).trim();
                        iQ = e0Var.Q();
                        str = strTrim;
                    } else if (iQ2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (e0Var.g() < iG2) {
                            String strTrim2 = e0Var.N(3).trim();
                            int iQ4 = e0Var.Q();
                            byte[] bArr = new byte[4];
                            e0Var.u(bArr, 0, 4);
                            arrayList2.add(new l0.a(strTrim2, iQ4, bArr));
                        }
                        arrayList = arrayList2;
                        i4 = 89;
                    } else if (iQ2 == 111) {
                        i2 = 257;
                    }
                    i4 = i2;
                }
                e0Var.g0(iG2 - e0Var.g());
            }
            e0Var.f0(i3);
            return new l0.b(i4, str, iQ, arrayList, Arrays.copyOfRange(e0Var.f(), iG, i3));
        }

        @Override // l8.d0
        public void a(z5.o0 o0Var, e7.s sVar, l0.d dVar) {
        }

        @Override // l8.d0
        public void b(z5.e0 e0Var) {
            z5.o0 o0Var;
            if (e0Var.Q() != 2) {
                return;
            }
            if (k0.this.a == 1 || k0.this.a == 2 || k0.this.o == 1) {
                o0Var = (z5.o0) k0.this.d.get(0);
            } else {
                o0Var = new z5.o0(((z5.o0) k0.this.d.get(0)).d());
                k0.this.d.add(o0Var);
            }
            if ((e0Var.Q() & BmTrackAnimation.TRACK_MOVE_FORWARD) == 0) {
                return;
            }
            e0Var.g0(1);
            int iY = e0Var.Y();
            int i = 3;
            e0Var.g0(3);
            e0Var.t(this.a, 2);
            this.a.r(3);
            int i2 = 13;
            k0.this.u = this.a.h(13);
            e0Var.t(this.a, 2);
            int i3 = 4;
            this.a.r(4);
            e0Var.g0(this.a.h(12));
            if (k0.this.a == 2 && k0.this.s == null) {
                l0.b bVar = new l0.b(21, null, 0, null, t0.f);
                k0 k0Var = k0.this;
                k0Var.s = k0Var.g.a(21, bVar);
                if (k0.this.s != null) {
                    k0.this.s.a(o0Var, k0.this.n, new l0.d(iY, 21, BmLocated.HALF_RIGHT));
                }
            }
            this.b.clear();
            this.c.clear();
            int iA = e0Var.a();
            while (iA > 0) {
                e0Var.t(this.a, 5);
                int iH = this.a.h(8);
                this.a.r(i);
                int iH2 = this.a.h(i2);
                this.a.r(i3);
                int iH3 = this.a.h(12);
                l0.b bVarC = c(e0Var, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarC.a;
                }
                iA -= iH3 + 5;
                int i4 = k0.this.a == 2 ? iH : iH2;
                if (!k0.this.j.get(i4)) {
                    l0 l0VarA = (k0.this.a == 2 && iH == 21) ? k0.this.s : k0.this.g.a(iH, bVarC);
                    if (k0.this.a != 2 || iH2 < this.c.get(i4, BmLocated.HALF_RIGHT)) {
                        this.c.put(i4, iH2);
                        this.b.put(i4, l0VarA);
                    }
                }
                i = 3;
                i3 = 4;
                i2 = 13;
            }
            int size = this.c.size();
            for (int i5 = 0; i5 < size; i5++) {
                int iKeyAt = this.c.keyAt(i5);
                int iValueAt = this.c.valueAt(i5);
                k0.this.j.put(iKeyAt, true);
                k0.this.k.put(iValueAt, true);
                l0 l0VarValueAt = this.b.valueAt(i5);
                if (l0VarValueAt != null) {
                    if (l0VarValueAt != k0.this.s) {
                        l0VarValueAt.a(o0Var, k0.this.n, new l0.d(iY, iKeyAt, BmLocated.HALF_RIGHT));
                    }
                    k0.this.i.put(iValueAt, l0VarValueAt);
                }
            }
            if (k0.this.a == 2) {
                if (k0.this.p) {
                    return;
                }
                k0.this.n.p();
                k0.this.o = 0;
                k0.this.p = true;
                return;
            }
            k0.this.i.remove(this.d);
            k0 k0Var2 = k0.this;
            k0Var2.o = k0Var2.a == 1 ? 0 : k0.this.o - 1;
            if (k0.this.o == 0) {
                k0.this.n.p();
                k0.this.p = true;
            }
        }
    }

    public k0(int i, b8.s.a aVar) {
        this(1, i, aVar, new z5.o0(0L), new j(0), 112800);
    }

    private boolean A(int i) {
        return this.a == 2 || this.p || !this.k.get(i, false);
    }

    public static /* synthetic */ e7.q[] g() {
        return new e7.q[]{new k0(1, b8.s.a.a)};
    }

    static /* synthetic */ int m(k0 k0Var) {
        int i = k0Var.o;
        k0Var.o = i + 1;
        return i;
    }

    private boolean w(e7.r rVar) throws IOException {
        byte[] bArrF = this.e.f();
        if (9400 - this.e.g() < 188) {
            int iA = this.e.a();
            if (iA > 0) {
                System.arraycopy(bArrF, this.e.g(), bArrF, 0, iA);
            }
            this.e.d0(bArrF, iA);
        }
        while (this.e.a() < 188) {
            int iJ = this.e.j();
            int i = rVar.read(bArrF, iJ, 9400 - iJ);
            if (i == -1) {
                return false;
            }
            this.e.e0(iJ + i);
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private int x() throws x5.w {
        int iG = this.e.g();
        int iJ = this.e.j();
        int iA = m0.a(this.e.f(), iG, iJ);
        this.e.f0(iA);
        int i = iA + 188;
        if (i <= iJ) {
            this.t = 0;
            return i;
        }
        int i2 = this.t + (iA - iG);
        this.t = i2;
        if (this.a != 2 || i2 <= 376) {
            return i;
        }
        throw x5.w.a("Cannot find sync byte. Most likely not a Transport Stream.", (Throwable) null);
    }

    private void y(long j) {
        if (this.q) {
            return;
        }
        this.q = true;
        if (this.l.b() == -9223372036854775807L) {
            this.n.k(new e7.n0.b(this.l.b()));
            return;
        }
        h0 h0Var = new h0(this.l.c(), this.l.b(), j, this.u, this.c);
        this.m = h0Var;
        this.n.k(h0Var.b());
    }

    private void z() {
        this.j.clear();
        this.i.clear();
        SparseArray<l0> sparseArrayB = this.g.b();
        int size = sparseArrayB.size();
        for (int i = 0; i < size; i++) {
            this.i.put(sparseArrayB.keyAt(i), sparseArrayB.valueAt(i));
        }
        this.i.put(0, new e0(new a()));
        this.s = null;
    }

    @Override // e7.q
    public void a(long j, long j2) {
        h0 h0Var;
        com.google.common.base.p.y(this.a != 2);
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            z5.o0 o0Var = this.d.get(i);
            boolean z = o0Var.f() == -9223372036854775807L;
            if (!z) {
                long jD = o0Var.d();
                z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
            }
            if (z) {
                o0Var.i(j2);
            }
        }
        if (j2 != 0 && (h0Var = this.m) != null) {
            h0Var.h(j2);
        }
        this.e.b0(0);
        this.f.clear();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.i.valueAt(i2).c();
        }
        this.t = 0;
    }

    @Override // e7.q
    public void b(e7.s sVar) {
        if ((this.b & 1) == 0) {
            sVar = new b8.t(sVar, this.h);
        }
        this.n = sVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // e7.q
    public int c(e7.r rVar, e7.m0 m0Var) throws x5.w, IOException {
        int i;
        long length = rVar.getLength();
        boolean z = this.a == 2;
        if (this.p) {
            if (length != -1 && !z && !this.l.d()) {
                return this.l.e(rVar, m0Var, this.u);
            }
            y(length);
            if (this.r) {
                this.r = false;
                a(0L, 0L);
                if (rVar.getPosition() != 0) {
                    m0Var.a = 0L;
                    return 1;
                }
            }
            h0 h0Var = this.m;
            if (h0Var != null && h0Var.d()) {
                return this.m.c(rVar, m0Var);
            }
        }
        if (!w(rVar)) {
            for (int i2 = 0; i2 < this.i.size(); i2++) {
                l0 l0VarValueAt = this.i.valueAt(i2);
                if (l0VarValueAt instanceof y) {
                    y yVar = (y) l0VarValueAt;
                    if (yVar.d(z)) {
                        yVar.b(new z5.e0(), 1);
                    }
                }
            }
            return -1;
        }
        int iX = x();
        int iJ = this.e.j();
        if (iX > iJ) {
            return 0;
        }
        int iZ = this.e.z();
        if ((8388608 & iZ) != 0) {
            this.e.f0(iX);
            return 0;
        }
        int i3 = (4194304 & iZ) != 0 ? 1 : 0;
        int i4 = (2096896 & iZ) >> 8;
        boolean z2 = (iZ & 32) != 0;
        l0 l0Var = (iZ & 16) != 0 ? this.i.get(i4) : null;
        if (l0Var == null) {
            this.e.f0(iX);
            return 0;
        }
        if (this.a != 2) {
            int i5 = iZ & 15;
            i = 0;
            int i10 = this.f.get(i4, i5 - 1);
            this.f.put(i4, i5);
            if (i10 == i5) {
                this.e.f0(iX);
                return 0;
            }
            if (i5 != ((i10 + 1) & 15)) {
                l0Var.c();
            }
        } else {
            i = 0;
        }
        if (z2) {
            int iQ = this.e.Q();
            i3 |= (this.e.Q() & 64) != 0 ? 2 : i;
            this.e.g0(iQ - 1);
        }
        boolean z3 = this.p;
        if (A(i4)) {
            this.e.e0(iX);
            l0Var.b(this.e, i3);
            this.e.e0(iJ);
        }
        if (this.a != 2 && !z3 && this.p && length != -1) {
            this.r = true;
        }
        this.e.f0(iX);
        return i;
    }

    @Override // e7.q
    public boolean f(e7.r rVar) throws IOException {
        byte[] bArrF = this.e.f();
        rVar.f(bArrF, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    rVar.o(i);
                    return true;
                }
                if (bArrF[(i2 * 188) + i] != 71) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    @Override // e7.q
    public void release() {
    }

    public k0(int i, int i2, b8.s.a aVar, z5.o0 o0Var, l0.c cVar, int i3) {
        this.g = (l0.c) com.google.common.base.p.s(cVar);
        this.c = i3;
        this.a = i;
        this.b = i2;
        this.h = aVar;
        if (i == 1 || i == 2) {
            this.d = Collections.singletonList(o0Var);
        } else {
            ArrayList arrayList = new ArrayList();
            this.d = arrayList;
            arrayList.add(o0Var);
        }
        this.e = new z5.e0(new byte[9400], 0);
        this.j = new SparseBooleanArray();
        this.k = new SparseBooleanArray();
        this.i = new SparseArray<>();
        this.f = new SparseIntArray();
        this.l = new i0(i3);
        this.n = e7.s.r0;
        this.u = -1;
        z();
    }
}
