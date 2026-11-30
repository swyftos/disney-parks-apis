package q8;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import h6.q0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class k0 implements j7.q {

    @Deprecated
    public static final j7.v v = new j7.v() { // from class: q8.j0
        @Override // j7.v
        public final j7.q[] createExtractors() {
            return k0.a();
        }
    };
    private final int a;
    private final int b;
    private final int c;
    private final List<h6.l0> d;
    private final h6.c0 e;
    private final SparseIntArray f;
    private final l0.c g;
    private final g8.s.a h;
    private final SparseArray<l0> i;
    private final SparseBooleanArray j;
    private final SparseBooleanArray k;
    private final i0 l;
    private h0 m;
    private j7.s n;
    private int o;
    private boolean p;
    private boolean q;
    private boolean r;
    private l0 s;
    private int t;
    private int u;

    private class a implements d0 {
        private final h6.b0 a = new h6.b0(new byte[4]);

        public a() {
        }

        @Override // q8.d0
        public void a(h6.c0 c0Var) {
            if (c0Var.Q() == 0 && (c0Var.Q() & 128) != 0) {
                c0Var.g0(6);
                int iA = c0Var.a() / 4;
                for (int i = 0; i < iA; i++) {
                    c0Var.t(this.a, 4);
                    int iH = this.a.h(16);
                    this.a.r(3);
                    if (iH == 0) {
                        this.a.r(13);
                    } else {
                        int iH2 = this.a.h(13);
                        if (k0.this.i.get(iH2) == null) {
                            k0.this.i.put(iH2, new e0(k0.this.new b(iH2)));
                            k0.l(k0.this);
                        }
                    }
                }
                if (k0.this.a != 2) {
                    k0.this.i.remove(0);
                }
            }
        }

        @Override // q8.d0
        public void b(h6.l0 l0Var, j7.s sVar, l0.d dVar) {
        }
    }

    private class b implements d0 {
        private final h6.b0 a = new h6.b0(new byte[5]);
        private final SparseArray<l0> b = new SparseArray<>();
        private final SparseIntArray c = new SparseIntArray();
        private final int d;

        public b(int i) {
            this.d = i;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0047  */
        /* JADX WARN: Code duplicated, block: B:24:0x0059  */
        /* JADX WARN: Code duplicated, block: B:27:0x0060  */
        private l0.b c(h6.c0 c0Var, int i) {
            int i2;
            int iG = c0Var.g();
            int i3 = i + iG;
            int i4 = -1;
            String str = null;
            ArrayList arrayList = null;
            int iQ = 0;
            while (c0Var.g() < i3) {
                int iQ2 = c0Var.Q();
                int iG2 = c0Var.g() + c0Var.Q();
                if (iG2 > i3) {
                    break;
                }
                if (iQ2 == 5) {
                    long jS = c0Var.S();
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
                    int iQ3 = c0Var.Q();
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
                        String strTrim = c0Var.N(3).trim();
                        iQ = c0Var.Q();
                        str = strTrim;
                    } else if (iQ2 == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (c0Var.g() < iG2) {
                            String strTrim2 = c0Var.N(3).trim();
                            int iQ4 = c0Var.Q();
                            byte[] bArr = new byte[4];
                            c0Var.u(bArr, 0, 4);
                            arrayList2.add(new l0.a(strTrim2, iQ4, bArr));
                        }
                        arrayList = arrayList2;
                        i4 = 89;
                    } else if (iQ2 == 111) {
                        i2 = 257;
                    }
                    i4 = i2;
                }
                c0Var.g0(iG2 - c0Var.g());
            }
            c0Var.f0(i3);
            return new l0.b(i4, str, iQ, arrayList, Arrays.copyOfRange(c0Var.f(), iG, i3));
        }

        @Override // q8.d0
        public void a(h6.c0 c0Var) {
            h6.l0 l0Var;
            if (c0Var.Q() != 2) {
                return;
            }
            if (k0.this.a == 1 || k0.this.a == 2 || k0.this.o == 1) {
                l0Var = (h6.l0) k0.this.d.get(0);
            } else {
                l0Var = new h6.l0(((h6.l0) k0.this.d.get(0)).d());
                k0.this.d.add(l0Var);
            }
            if ((c0Var.Q() & 128) == 0) {
                return;
            }
            c0Var.g0(1);
            int iY = c0Var.Y();
            int i = 3;
            c0Var.g0(3);
            c0Var.t(this.a, 2);
            this.a.r(3);
            int i2 = 13;
            k0.this.u = this.a.h(13);
            c0Var.t(this.a, 2);
            int i3 = 4;
            this.a.r(4);
            c0Var.g0(this.a.h(12));
            if (k0.this.a == 2 && k0.this.s == null) {
                l0.b bVar = new l0.b(21, null, 0, null, q0.f);
                k0 k0Var = k0.this;
                k0Var.s = k0Var.g.a(21, bVar);
                if (k0.this.s != null) {
                    k0.this.s.b(l0Var, k0.this.n, new l0.d(iY, 21, 8192));
                }
            }
            this.b.clear();
            this.c.clear();
            int iA = c0Var.a();
            while (iA > 0) {
                c0Var.t(this.a, 5);
                int iH = this.a.h(8);
                this.a.r(i);
                int iH2 = this.a.h(i2);
                this.a.r(i3);
                int iH3 = this.a.h(12);
                l0.b bVarC = c(c0Var, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarC.a;
                }
                iA -= iH3 + 5;
                int i4 = k0.this.a == 2 ? iH : iH2;
                if (!k0.this.j.get(i4)) {
                    l0 l0VarA = (k0.this.a == 2 && iH == 21) ? k0.this.s : k0.this.g.a(iH, bVarC);
                    if (k0.this.a != 2 || iH2 < this.c.get(i4, 8192)) {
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
                        l0VarValueAt.b(l0Var, k0.this.n, new l0.d(iY, iKeyAt, 8192));
                    }
                    k0.this.i.put(iValueAt, l0VarValueAt);
                }
            }
            if (k0.this.a == 2) {
                if (k0.this.p) {
                    return;
                }
                k0.this.n.endTracks();
                k0.this.o = 0;
                k0.this.p = true;
                return;
            }
            k0.this.i.remove(this.d);
            k0 k0Var2 = k0.this;
            k0Var2.o = k0Var2.a == 1 ? 0 : k0.this.o - 1;
            if (k0.this.o == 0) {
                k0.this.n.endTracks();
                k0.this.p = true;
            }
        }

        @Override // q8.d0
        public void b(h6.l0 l0Var, j7.s sVar, l0.d dVar) {
        }
    }

    public k0(int i, g8.s.a aVar) {
        this(1, i, aVar, new h6.l0(0L), new j(0), 112800);
    }

    public static /* synthetic */ j7.q[] a() {
        return new j7.q[]{new k0(1, g8.s.a.a)};
    }

    static /* synthetic */ int l(k0 k0Var) {
        int i = k0Var.o;
        k0Var.o = i + 1;
        return i;
    }

    private boolean v(j7.r rVar) throws IOException {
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

    private int w() throws e6.w {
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
        throw e6.w.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
    }

    private void x(long j) {
        if (this.q) {
            return;
        }
        this.q = true;
        if (this.l.b() == -9223372036854775807L) {
            this.n.e(new j7.n0.b(this.l.b()));
            return;
        }
        h0 h0Var = new h0(this.l.c(), this.l.b(), j, this.u, this.c);
        this.m = h0Var;
        this.n.e(h0Var.b());
    }

    private void y() {
        this.j.clear();
        this.i.clear();
        SparseArray<l0> sparseArrayCreateInitialPayloadReaders = this.g.createInitialPayloadReaders();
        int size = sparseArrayCreateInitialPayloadReaders.size();
        for (int i = 0; i < size; i++) {
            this.i.put(sparseArrayCreateInitialPayloadReaders.keyAt(i), sparseArrayCreateInitialPayloadReaders.valueAt(i));
        }
        this.i.put(0, new e0(new a()));
        this.s = null;
    }

    private boolean z(int i) {
        return this.a == 2 || this.p || !this.k.get(i, false);
    }

    @Override // j7.q
    public void b(j7.s sVar) {
        if ((this.b & 1) == 0) {
            sVar = new g8.t(sVar, this.h);
        }
        this.n = sVar;
    }

    @Override // j7.q
    public int e(j7.r rVar, j7.m0 m0Var) throws IOException {
        int i;
        long length = rVar.getLength();
        boolean z = this.a == 2;
        if (this.p) {
            if (length != -1 && !z && !this.l.d()) {
                return this.l.e(rVar, m0Var, this.u);
            }
            x(length);
            if (this.r) {
                this.r = false;
                seek(0L, 0L);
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
        if (!v(rVar)) {
            for (int i2 = 0; i2 < this.i.size(); i2++) {
                l0 l0VarValueAt = this.i.valueAt(i2);
                if (l0VarValueAt instanceof y) {
                    y yVar = (y) l0VarValueAt;
                    if (yVar.c(z)) {
                        yVar.a(new h6.c0(), 1);
                    }
                }
            }
            return -1;
        }
        int iW = w();
        int iJ = this.e.j();
        if (iW > iJ) {
            return 0;
        }
        int iZ = this.e.z();
        if ((8388608 & iZ) != 0) {
            this.e.f0(iW);
            return 0;
        }
        int i3 = (4194304 & iZ) != 0 ? 1 : 0;
        int i4 = (2096896 & iZ) >> 8;
        boolean z2 = (iZ & 32) != 0;
        l0 l0Var = (iZ & 16) != 0 ? this.i.get(i4) : null;
        if (l0Var == null) {
            this.e.f0(iW);
            return 0;
        }
        if (this.a != 2) {
            int i5 = iZ & 15;
            i = 0;
            int i10 = this.f.get(i4, i5 - 1);
            this.f.put(i4, i5);
            if (i10 == i5) {
                this.e.f0(iW);
                return 0;
            }
            if (i5 != ((i10 + 1) & 15)) {
                l0Var.seek();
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
        if (z(i4)) {
            this.e.e0(iW);
            l0Var.a(this.e, i3);
            this.e.e0(iJ);
        }
        if (this.a != 2 && !z3 && this.p && length != -1) {
            this.r = true;
        }
        this.e.f0(iW);
        return i;
    }

    @Override // j7.q
    public boolean f(j7.r rVar) throws IOException {
        byte[] bArrF = this.e.f();
        rVar.peekFully(bArrF, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    rVar.skipFully(i);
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

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        h0 h0Var;
        com.google.common.base.s.y(this.a != 2);
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            h6.l0 l0Var = this.d.get(i);
            boolean z = l0Var.f() == -9223372036854775807L;
            if (!z) {
                long jD = l0Var.d();
                z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
            }
            if (z) {
                l0Var.i(j2);
            }
        }
        if (j2 != 0 && (h0Var = this.m) != null) {
            h0Var.h(j2);
        }
        this.e.b0(0);
        this.f.clear();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.i.valueAt(i2).seek();
        }
        this.t = 0;
    }

    public k0(int i, int i2, g8.s.a aVar, h6.l0 l0Var, l0.c cVar, int i3) {
        this.g = (l0.c) com.google.common.base.s.s(cVar);
        this.c = i3;
        this.a = i;
        this.b = i2;
        this.h = aVar;
        if (i == 1 || i == 2) {
            this.d = Collections.singletonList(l0Var);
        } else {
            ArrayList arrayList = new ArrayList();
            this.d = arrayList;
            arrayList.add(l0Var);
        }
        this.e = new h6.c0(new byte[9400], 0);
        this.j = new SparseBooleanArray();
        this.k = new SparseBooleanArray();
        this.i = new SparseArray<>();
        this.f = new SparseIntArray();
        this.l = new i0(i3);
        this.n = j7.s.d0;
        this.u = -1;
        y();
    }
}
