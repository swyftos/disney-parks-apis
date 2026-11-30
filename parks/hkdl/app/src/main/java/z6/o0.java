package z6;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class o0 implements c0, c0.a {
    private final c0[] a;
    private final boolean[] b;
    private final j d;
    private c0.a g;
    private l1 h;
    private c1 j;
    private final ArrayList<c0> e = new ArrayList<>();
    private final HashMap<x5.e0, x5.e0> f = new HashMap<>();
    private final IdentityHashMap<b1, Integer> c = new IdentityHashMap<>();
    private c0[] i = new c0[0];

    private static final class a extends androidx.media3.exoplayer.trackselection.t {
        private final x5.e0 b;

        public a(androidx.media3.exoplayer.trackselection.r rVar, x5.e0 e0Var) {
            super(rVar);
            this.b = e0Var;
        }

        @Override // androidx.media3.exoplayer.trackselection.t
        public boolean equals(Object obj) {
            if (super.equals(obj) && (obj instanceof a)) {
                return this.b.equals(((a) obj).b);
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.trackselection.v
        public androidx.media3.common.a getFormat(int i) {
            return this.b.a(a().getIndexInTrackGroup(i));
        }

        @Override // androidx.media3.exoplayer.trackselection.r
        public androidx.media3.common.a getSelectedFormat() {
            return this.b.a(a().getSelectedIndexInTrackGroup());
        }

        @Override // androidx.media3.exoplayer.trackselection.v
        public x5.e0 getTrackGroup() {
            return this.b;
        }

        @Override // androidx.media3.exoplayer.trackselection.t
        public int hashCode() {
            return (super.hashCode() * 31) + this.b.hashCode();
        }

        @Override // androidx.media3.exoplayer.trackselection.v
        public int indexOf(androidx.media3.common.a aVar) {
            return a().indexOf(this.b.b(aVar));
        }
    }

    public o0(j jVar, long[] jArr, c0... c0VarArr) {
        this.d = jVar;
        this.a = c0VarArr;
        this.j = jVar.empty();
        this.b = new boolean[c0VarArr.length];
        for (int i = 0; i < c0VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new i1(c0VarArr[i], j);
            }
        }
    }

    @Override // z6.c0, z6.c1
    public boolean b() {
        return this.j.b();
    }

    @Override // z6.c0
    public long c(long j, f6.l0 l0Var) {
        c0[] c0VarArr = this.i;
        return (c0VarArr.length > 0 ? c0VarArr[0] : this.a[0]).c(j, l0Var);
    }

    @Override // z6.c0, z6.c1
    public long e() {
        return this.j.e();
    }

    @Override // z6.c0, z6.c1
    public void f(long j) {
        this.j.f(j);
    }

    @Override // z6.c0, z6.c1
    public boolean g(androidx.media3.exoplayer.k1 k1Var) {
        if (this.e.isEmpty()) {
            return this.j.g(k1Var);
        }
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.get(i).g(k1Var);
        }
        return false;
    }

    @Override // z6.c0, z6.c1
    public long h() {
        return this.j.h();
    }

    @Override // z6.c0.a
    public void i(c0 c0Var) {
        this.e.remove(c0Var);
        if (!this.e.isEmpty()) {
            return;
        }
        int i = 0;
        for (c0 c0Var2 : this.a) {
            i += c0Var2.q().a;
        }
        x5.e0[] e0VarArr = new x5.e0[i];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            c0[] c0VarArr = this.a;
            if (i2 >= c0VarArr.length) {
                this.h = new l1(e0VarArr);
                ((c0.a) com.google.common.base.p.s(this.g)).i(this);
                return;
            }
            l1 l1VarQ = c0VarArr[i2].q();
            int i4 = l1VarQ.a;
            int i5 = 0;
            while (i5 < i4) {
                x5.e0 e0VarB = l1VarQ.b(i5);
                androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[e0VarB.a];
                for (int i10 = 0; i10 < e0VarB.a; i10++) {
                    androidx.media3.common.a aVarA = e0VarB.a(i10);
                    androidx.media3.common.a.b bVarB = aVarA.b();
                    StringBuilder sb = new StringBuilder();
                    sb.append(i2);
                    sb.append(":");
                    String str = aVarA.a;
                    if (str == null) {
                        str = "";
                    }
                    sb.append(str);
                    aVarArr[i10] = bVarB.j0(sb.toString()).P();
                }
                x5.e0 e0Var = new x5.e0(i2 + ":" + e0VarB.b, aVarArr);
                this.f.put(e0Var, e0VarB);
                e0VarArr[i3] = e0Var;
                i5++;
                i3++;
            }
            i2++;
        }
    }

    @Override // z6.c0
    public long l(long j) {
        long jL = this.i[0].l(j);
        int i = 1;
        while (true) {
            c0[] c0VarArr = this.i;
            if (i >= c0VarArr.length) {
                return jL;
            }
            if (c0VarArr[i].l(jL) != jL) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // z6.c0
    public long m() {
        long j = -9223372036854775807L;
        for (c0 c0Var : this.i) {
            long jM = c0Var.m();
            if (jM == -9223372036854775807L) {
                if (j != -9223372036854775807L && c0Var.l(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (c0 c0Var2 : this.i) {
                    if (c0Var2 == c0Var) {
                        break;
                    }
                    if (c0Var2.l(jM) != jM) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = jM;
            } else if (jM != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    public c0 o(int i) {
        return this.b[i] ? ((i1) this.a[i]).d() : this.a[i];
    }

    @Override // z6.c1.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void k(c0 c0Var) {
        ((c0.a) com.google.common.base.p.s(this.g)).k(this);
    }

    @Override // z6.c0
    public l1 q() {
        return (l1) com.google.common.base.p.s(this.h);
    }

    @Override // z6.c0
    public void s(c0.a aVar, long j) {
        this.g = aVar;
        Collections.addAll(this.e, this.a);
        for (c0 c0Var : this.a) {
            c0Var.s(this, j);
        }
    }

    @Override // z6.c0
    public void u() throws IOException {
        for (c0 c0Var : this.a) {
            c0Var.u();
        }
    }

    @Override // z6.c0
    public long w(androidx.media3.exoplayer.trackselection.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        int[] iArr = new int[rVarArr.length];
        int[] iArr2 = new int[rVarArr.length];
        int i = 0;
        for (int i2 = 0; i2 < rVarArr.length; i2++) {
            b1 b1Var = b1VarArr[i2];
            Integer num = b1Var == null ? null : this.c.get(b1Var);
            iArr[i2] = num == null ? -1 : num.intValue();
            androidx.media3.exoplayer.trackselection.r rVar = rVarArr[i2];
            if (rVar != null) {
                String str = rVar.getTrackGroup().b;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i2] = -1;
            }
        }
        this.c.clear();
        int length = rVarArr.length;
        b1[] b1VarArr2 = new b1[length];
        b1[] b1VarArr3 = new b1[rVarArr.length];
        androidx.media3.exoplayer.trackselection.r[] rVarArr2 = new androidx.media3.exoplayer.trackselection.r[rVarArr.length];
        ArrayList arrayList = new ArrayList(this.a.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.a.length) {
            for (int i4 = i; i4 < rVarArr.length; i4++) {
                b1VarArr3[i4] = iArr[i4] == i3 ? b1VarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    androidx.media3.exoplayer.trackselection.r rVar2 = (androidx.media3.exoplayer.trackselection.r) com.google.common.base.p.s(rVarArr[i4]);
                    rVarArr2[i4] = new a(rVar2, (x5.e0) com.google.common.base.p.s(this.f.get(rVar2.getTrackGroup())));
                } else {
                    rVarArr2[i4] = null;
                }
            }
            int i5 = i3;
            long jW = this.a[i3].w(rVarArr2, zArr, b1VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jW;
            } else if (jW != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i10 = 0; i10 < rVarArr.length; i10++) {
                if (iArr2[i10] == i5) {
                    b1 b1Var2 = (b1) com.google.common.base.p.s(b1VarArr3[i10]);
                    b1VarArr2[i10] = b1VarArr3[i10];
                    this.c.put(b1Var2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i10] == i5) {
                    com.google.common.base.p.y(b1VarArr3[i10] == null);
                }
            }
            if (z) {
                arrayList.add(this.a[i5]);
            }
            i3 = i5 + 1;
            i = 0;
        }
        int i11 = i;
        System.arraycopy(b1VarArr2, i11, b1VarArr, i11, length);
        this.i = (c0[]) arrayList.toArray(new c0[i11]);
        this.j = this.d.a(arrayList, com.google.common.collect.u0.n(arrayList, new com.google.common.base.h() { // from class: z6.n0
            public final Object apply(Object obj) {
                return ((c0) obj).q().c();
            }
        }));
        return j2;
    }

    @Override // z6.c0
    public void x(long j, boolean z) {
        for (c0 c0Var : this.i) {
            c0Var.x(j, z);
        }
    }
}
