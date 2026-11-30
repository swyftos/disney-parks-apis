package b7;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.collect.q1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes13.dex */
final class o0 implements c0, c0.a {
    private final c0[] a;
    private final boolean[] b;
    private final j d;
    private c0.a g;
    private l1 h;
    private c1 j;
    private final ArrayList<c0> e = new ArrayList<>();
    private final HashMap<e6.e0, e6.e0> f = new HashMap<>();
    private final IdentityHashMap<b1, Integer> c = new IdentityHashMap<>();
    private c0[] i = new c0[0];

    private static final class a extends e7.t {
        private final e6.e0 b;

        public a(e7.r rVar, e6.e0 e0Var) {
            super(rVar);
            this.b = e0Var;
        }

        @Override // e7.v
        public int e(androidx.media3.common.a aVar) {
            return f().indexOf(this.b.b(aVar));
        }

        @Override // e7.t
        public boolean equals(Object obj) {
            if (super.equals(obj) && (obj instanceof a)) {
                return this.b.equals(((a) obj).b);
            }
            return false;
        }

        @Override // e7.v
        public androidx.media3.common.a getFormat(int i) {
            return this.b.a(f().getIndexInTrackGroup(i));
        }

        @Override // e7.r
        public androidx.media3.common.a getSelectedFormat() {
            return this.b.a(f().getSelectedIndexInTrackGroup());
        }

        @Override // e7.v
        public e6.e0 getTrackGroup() {
            return this.b;
        }

        @Override // e7.t
        public int hashCode() {
            return (super.hashCode() * 31) + this.b.hashCode();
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

    @Override // b7.c0
    public long a(long j, l6.f0 f0Var) {
        c0[] c0VarArr = this.i;
        return (c0VarArr.length > 0 ? c0VarArr[0] : this.a[0]).a(j, f0Var);
    }

    @Override // b7.c0, b7.c1
    public boolean b(androidx.media3.exoplayer.k1 k1Var) {
        if (this.e.isEmpty()) {
            return this.j.b(k1Var);
        }
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.get(i).b(k1Var);
        }
        return false;
    }

    @Override // b7.c0
    public void c(c0.a aVar, long j) {
        this.g = aVar;
        Collections.addAll(this.e, this.a);
        for (c0 c0Var : this.a) {
            c0Var.c(this, j);
        }
    }

    @Override // b7.c0
    public void discardBuffer(long j, boolean z) {
        for (c0 c0Var : this.i) {
            c0Var.discardBuffer(j, z);
        }
    }

    @Override // b7.c0.a
    public void f(c0 c0Var) {
        this.e.remove(c0Var);
        if (!this.e.isEmpty()) {
            return;
        }
        int i = 0;
        for (c0 c0Var2 : this.a) {
            i += c0Var2.getTrackGroups().a;
        }
        e6.e0[] e0VarArr = new e6.e0[i];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            c0[] c0VarArr = this.a;
            if (i2 >= c0VarArr.length) {
                this.h = new l1(e0VarArr);
                ((c0.a) com.google.common.base.s.s(this.g)).f(this);
                return;
            }
            l1 trackGroups = c0VarArr[i2].getTrackGroups();
            int i4 = trackGroups.a;
            int i5 = 0;
            while (i5 < i4) {
                e6.e0 e0VarB = trackGroups.b(i5);
                androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[e0VarB.a];
                for (int i10 = 0; i10 < e0VarB.a; i10++) {
                    androidx.media3.common.a aVarA = e0VarB.a(i10);
                    androidx.media3.common.a.b bVarB = aVarA.b();
                    StringBuilder sb = new StringBuilder();
                    sb.append(i2);
                    sb.append(":");
                    String str = aVarA.a;
                    if (str == null) {
                        str = ResidentOffersDataFactory.EMPTY_STRING;
                    }
                    sb.append(str);
                    aVarArr[i10] = bVarB.j0(sb.toString()).P();
                }
                e6.e0 e0Var = new e6.e0(i2 + ":" + e0VarB.b, aVarArr);
                this.f.put(e0Var, e0VarB);
                e0VarArr[i3] = e0Var;
                i5++;
                i3++;
            }
            i2++;
        }
    }

    @Override // b7.c0
    public long g(e7.r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        int[] iArr = new int[rVarArr.length];
        int[] iArr2 = new int[rVarArr.length];
        int i = 0;
        for (int i2 = 0; i2 < rVarArr.length; i2++) {
            b1 b1Var = b1VarArr[i2];
            Integer num = b1Var == null ? null : this.c.get(b1Var);
            iArr[i2] = num == null ? -1 : num.intValue();
            e7.r rVar = rVarArr[i2];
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
        e7.r[] rVarArr2 = new e7.r[rVarArr.length];
        ArrayList arrayList = new ArrayList(this.a.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.a.length) {
            for (int i4 = i; i4 < rVarArr.length; i4++) {
                b1VarArr3[i4] = iArr[i4] == i3 ? b1VarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    e7.r rVar2 = (e7.r) com.google.common.base.s.s(rVarArr[i4]);
                    rVarArr2[i4] = new a(rVar2, (e6.e0) com.google.common.base.s.s(this.f.get(rVar2.getTrackGroup())));
                } else {
                    rVarArr2[i4] = null;
                }
            }
            int i5 = i3;
            long jG = this.a[i3].g(rVarArr2, zArr, b1VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jG;
            } else if (jG != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i10 = 0; i10 < rVarArr.length; i10++) {
                if (iArr2[i10] == i5) {
                    b1 b1Var2 = (b1) com.google.common.base.s.s(b1VarArr3[i10]);
                    b1VarArr2[i10] = b1VarArr3[i10];
                    this.c.put(b1Var2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i10] == i5) {
                    com.google.common.base.s.y(b1VarArr3[i10] == null);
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
        this.j = this.d.a(arrayList, q1.o(arrayList, new com.google.common.base.k() { // from class: b7.n0
            public final Object apply(Object obj) {
                return ((c0) obj).getTrackGroups().c();
            }
        }));
        return j2;
    }

    @Override // b7.c0, b7.c1
    public long getBufferedPositionUs() {
        return this.j.getBufferedPositionUs();
    }

    @Override // b7.c0, b7.c1
    public long getNextLoadPositionUs() {
        return this.j.getNextLoadPositionUs();
    }

    @Override // b7.c0
    public l1 getTrackGroups() {
        return (l1) com.google.common.base.s.s(this.h);
    }

    public c0 i(int i) {
        return this.b[i] ? ((i1) this.a[i]).e() : this.a[i];
    }

    @Override // b7.c0, b7.c1
    public boolean isLoading() {
        return this.j.isLoading();
    }

    @Override // b7.c1.a
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(c0 c0Var) {
        ((c0.a) com.google.common.base.s.s(this.g)).d(this);
    }

    @Override // b7.c0
    public void maybeThrowPrepareError() throws IOException {
        for (c0 c0Var : this.a) {
            c0Var.maybeThrowPrepareError();
        }
    }

    @Override // b7.c0
    public long readDiscontinuity() {
        long j = -9223372036854775807L;
        for (c0 c0Var : this.i) {
            long discontinuity = c0Var.readDiscontinuity();
            if (discontinuity == -9223372036854775807L) {
                if (j != -9223372036854775807L && c0Var.seekToUs(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (c0 c0Var2 : this.i) {
                    if (c0Var2 == c0Var) {
                        break;
                    }
                    if (c0Var2.seekToUs(discontinuity) != discontinuity) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = discontinuity;
            } else if (discontinuity != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // b7.c0, b7.c1
    public void reevaluateBuffer(long j) {
        this.j.reevaluateBuffer(j);
    }

    @Override // b7.c0
    public long seekToUs(long j) {
        long jSeekToUs = this.i[0].seekToUs(j);
        int i = 1;
        while (true) {
            c0[] c0VarArr = this.i;
            if (i >= c0VarArr.length) {
                return jSeekToUs;
            }
            if (c0VarArr[i].seekToUs(jSeekToUs) != jSeekToUs) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }
}
