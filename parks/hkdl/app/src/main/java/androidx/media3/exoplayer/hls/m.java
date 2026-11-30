package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.exoplayer.k1;
import androidx.media3.exoplayer.trackselection.r;
import androidx.media3.exoplayer.trackselection.w;
import com.google.common.base.p;
import com.google.common.collect.j0;
import com.google.common.collect.r0;
import e7.n0;
import e7.o;
import e7.s;
import e7.u0;
import f6.d0;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import l6.t;
import l6.u;
import x5.e0;
import z5.t0;
import z5.v;
import z6.a1;
import z6.b0;
import z6.b1;
import z6.c1;
import z6.l0;
import z6.l1;
import z6.y;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m implements androidx.media3.exoplayer.upstream.m.b<a7.f>, androidx.media3.exoplayer.upstream.m.f, c1, s, a1.d {
    private static final Set<Integer> Y = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    private int A;
    private int B;
    private boolean C;
    private boolean D;
    private int E;
    private androidx.media3.common.a F;
    private androidx.media3.common.a G;
    private boolean H;
    private l1 I;
    private Set<e0> J;
    private int[] K;
    private int L;
    private boolean M;
    private boolean[] N;
    private boolean[] O;
    private long P;
    private long Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean U;
    private long V;
    private DrmInitData W;
    private f X;
    private final String a;
    private final int b;
    private final b c;
    private final androidx.media3.exoplayer.hls.c d;
    private final androidx.media3.exoplayer.upstream.b e;
    private final androidx.media3.common.a f;
    private final u g;
    private final t.a h;
    private final androidx.media3.exoplayer.upstream.k i;
    private final androidx.media3.exoplayer.upstream.m j;
    private final l0.a k;
    private final int l;
    private final androidx.media3.exoplayer.hls.c.b m;
    private final ArrayList<f> n;
    private final List<f> o;
    private final Runnable p;
    private final Runnable q;
    private final Handler r;
    private final ArrayList<i> s;
    private final Map<String, DrmInitData> t;
    private a7.f u;
    private d[] v;
    private int[] w;
    private Set<Integer> x;
    private SparseIntArray y;
    private u0 z;

    public interface b extends c1.a<m> {
        void a();

        void n(Uri uri);
    }

    private static class c implements u0 {
        private static final androidx.media3.common.a g = new androidx.media3.common.a.b().y0("application/id3").P();
        private static final androidx.media3.common.a h = new androidx.media3.common.a.b().y0("application/x-emsg").P();
        private final p7.b a = new p7.b();
        private final u0 b;
        private final androidx.media3.common.a c;
        private androidx.media3.common.a d;
        private byte[] e;
        private int f;

        public c(u0 u0Var, int i) {
            this.b = u0Var;
            if (i == 1) {
                this.c = g;
            } else {
                if (i != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i);
                }
                this.c = h;
            }
            this.e = new byte[0];
            this.f = 0;
        }

        private boolean h(p7.a aVar) {
            androidx.media3.common.a aVarB = aVar.b();
            return aVarB != null && Objects.equals(this.c.o, aVarB.o);
        }

        private void i(int i) {
            byte[] bArr = this.e;
            if (bArr.length < i) {
                this.e = Arrays.copyOf(bArr, i + (i / 2));
            }
        }

        private z5.e0 j(int i, int i2) {
            int i3 = this.f - i2;
            z5.e0 e0Var = new z5.e0(Arrays.copyOfRange(this.e, i3 - i, i3));
            byte[] bArr = this.e;
            System.arraycopy(bArr, i3, bArr, 0, i2);
            this.f = i2;
            return e0Var;
        }

        @Override // e7.u0
        public void b(long j, int i, int i2, int i3, u0.a aVar) {
            p.s(this.d);
            z5.e0 e0VarJ = j(i2, i3);
            if (!Objects.equals(this.d.o, this.c.o)) {
                if (!"application/x-emsg".equals(this.d.o)) {
                    v.h("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.d.o);
                    return;
                }
                p7.a aVarC = this.a.c(e0VarJ);
                if (!h(aVarC)) {
                    v.h("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.c.o, aVarC.b()));
                    return;
                }
                e0VarJ = new z5.e0((byte[]) p.s(aVarC.a()));
            }
            int iA = e0VarJ.a();
            this.b.a(e0VarJ, iA);
            this.b.b(j, i, iA, 0, aVar);
        }

        @Override // e7.u0
        public void c(z5.e0 e0Var, int i, int i2) {
            i(this.f + i);
            e0Var.u(this.e, this.f, i);
            this.f += i;
        }

        @Override // e7.u0
        public int f(x5.h hVar, int i, boolean z, int i2) throws IOException {
            i(this.f + i);
            int i3 = hVar.read(this.e, this.f, i);
            if (i3 != -1) {
                this.f += i3;
                return i3;
            }
            if (z) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // e7.u0
        public void g(androidx.media3.common.a aVar) {
            this.d = aVar;
            this.b.g(this.c);
        }
    }

    private static final class d extends a1 {
        private final Map<String, DrmInitData> H;
        private DrmInitData I;

        private x5.u j0(x5.u uVar) {
            if (uVar == null) {
                return null;
            }
            int iJ = uVar.j();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= iJ) {
                    i2 = -1;
                    break;
                }
                x5.u.a aVarE = uVar.e(i2);
                if ((aVarE instanceof s7.m) && "com.apple.streaming.transportStreamTimestamp".equals(((s7.m) aVarE).b)) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return uVar;
            }
            if (iJ == 1) {
                return null;
            }
            x5.u.a[] aVarArr = new x5.u.a[iJ - 1];
            while (i < iJ) {
                if (i != i2) {
                    aVarArr[i < i2 ? i : i - 1] = uVar.e(i);
                }
                i++;
            }
            return new x5.u(aVarArr);
        }

        @Override // z6.a1, e7.u0
        public void b(long j, int i, int i2, int i3, u0.a aVar) {
            super.b(j, i, i2, i3, aVar);
        }

        public void k0(DrmInitData drmInitData) {
            this.I = drmInitData;
            L();
        }

        public void l0(f fVar) {
            h0(fVar.k);
        }

        @Override // z6.a1
        public androidx.media3.common.a z(androidx.media3.common.a aVar) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.I;
            if (drmInitData2 == null) {
                drmInitData2 = aVar.s;
            }
            if (drmInitData2 != null && (drmInitData = this.H.get(drmInitData2.c)) != null) {
                drmInitData2 = drmInitData;
            }
            x5.u uVarJ0 = j0(aVar.l);
            if (drmInitData2 != aVar.s || uVarJ0 != aVar.l) {
                aVar = aVar.b().c0(drmInitData2).r0(uVarJ0).P();
            }
            return super.z(aVar);
        }

        private d(androidx.media3.exoplayer.upstream.b bVar, u uVar, t.a aVar, Map<String, DrmInitData> map) {
            super(bVar, uVar, aVar);
            this.H = map;
        }
    }

    public m(String str, int i, b bVar, androidx.media3.exoplayer.hls.c cVar, Map<String, DrmInitData> map, androidx.media3.exoplayer.upstream.b bVar2, long j, androidx.media3.common.a aVar, u uVar, t.a aVar2, androidx.media3.exoplayer.upstream.k kVar, l0.a aVar3, int i2, androidx.media3.exoplayer.util.b bVar3) {
        this.a = str;
        this.b = i;
        this.c = bVar;
        this.d = cVar;
        this.t = map;
        this.e = bVar2;
        this.f = aVar;
        this.g = uVar;
        this.h = aVar2;
        this.i = kVar;
        this.k = aVar3;
        this.l = i2;
        this.j = bVar3 != null ? new androidx.media3.exoplayer.upstream.m(bVar3) : new androidx.media3.exoplayer.upstream.m("Loader:HlsSampleStreamWrapper");
        this.m = new androidx.media3.exoplayer.hls.c.b();
        this.w = new int[0];
        Set<Integer> set = Y;
        this.x = new HashSet(set.size());
        this.y = new SparseIntArray(set.size());
        this.v = new d[0];
        this.O = new boolean[0];
        this.N = new boolean[0];
        ArrayList<f> arrayList = new ArrayList<>();
        this.n = arrayList;
        this.o = Collections.unmodifiableList(arrayList);
        this.s = new ArrayList<>();
        this.p = new Runnable() { // from class: androidx.media3.exoplayer.hls.j
            @Override // java.lang.Runnable
            public final void run() {
                this.a.Y();
            }
        };
        this.q = new Runnable() { // from class: androidx.media3.exoplayer.hls.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i0();
            }
        };
        this.r = t0.z();
        this.P = j;
        this.Q = j;
    }

    private void A() {
        p.y(this.D);
        p.s(this.I);
        p.s(this.J);
    }

    private void C() {
        androidx.media3.common.a aVar;
        int length = this.v.length;
        int i = -2;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int i4 = 2;
            if (i3 >= length) {
                break;
            }
            String str = ((androidx.media3.common.a) p.s(this.v[i3].I())).o;
            if (!x5.v.t(str)) {
                i4 = x5.v.o(str) ? 1 : x5.v.s(str) ? 3 : -2;
            }
            if (Q(i4) > Q(i)) {
                i2 = i3;
                i = i4;
            } else if (i4 == i && i2 != -1) {
                i2 = -1;
            }
            i3++;
        }
        e0 e0VarL = this.d.l();
        int i5 = e0VarL.a;
        this.L = -1;
        this.K = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            this.K[i10] = i10;
        }
        e0[] e0VarArr = new e0[length];
        int i11 = 0;
        while (i11 < length) {
            androidx.media3.common.a aVar2 = (androidx.media3.common.a) p.s(this.v[i11].I());
            if (i11 == i2) {
                androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[i5];
                for (int i12 = 0; i12 < i5; i12++) {
                    androidx.media3.common.a aVarA = e0VarL.a(i12);
                    if (i == 1 && (aVar = this.f) != null) {
                        aVarA = aVarA.i(aVar);
                    }
                    aVarArr[i12] = i5 == 1 ? aVar2.i(aVarA) : I(aVarA, aVar2, true);
                }
                e0VarArr[i11] = new e0(this.a, aVarArr);
                this.L = i11;
            } else {
                androidx.media3.common.a aVar3 = (i == 2 && x5.v.o(aVar2.o)) ? this.f : null;
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append(":muxed:");
                sb.append(i11 < i2 ? i11 : i11 - 1);
                e0VarArr[i11] = new e0(sb.toString(), new androidx.media3.common.a[]{I(aVar3, aVar2, false)});
            }
            i11++;
        }
        this.I = H(e0VarArr);
        p.y(this.J == null);
        this.J = Collections.EMPTY_SET;
    }

    private boolean D(int i) {
        for (int i2 = i; i2 < this.n.size(); i2++) {
            if (this.n.get(i2).y()) {
                return false;
            }
        }
        f fVar = this.n.get(i);
        for (int i3 = 0; i3 < this.v.length; i3++) {
            if (this.v[i3].F() > fVar.o(i3)) {
                return false;
            }
        }
        return true;
    }

    private static o F(int i, int i2) {
        v.h("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new o();
    }

    private a1 G(int i, int i2) {
        int length = this.v.length;
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        d dVar = new d(this.e, this.g, this.h, this.t);
        dVar.d0(this.P);
        if (z) {
            dVar.k0(this.W);
        }
        dVar.c0(this.V);
        f fVar = this.X;
        if (fVar != null) {
            dVar.l0(fVar);
        }
        dVar.f0(this);
        int i3 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.w, i3);
        this.w = iArrCopyOf;
        iArrCopyOf[length] = i;
        this.v = (d[]) t0.Y0(this.v, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.O, i3);
        this.O = zArrCopyOf;
        zArrCopyOf[length] = z;
        this.M |= z;
        this.x.add(Integer.valueOf(i2));
        this.y.append(i2, length);
        if (Q(i2) > Q(this.A)) {
            this.B = length;
            this.A = i2;
        }
        this.N = Arrays.copyOf(this.N, i3);
        return dVar;
    }

    private l1 H(e0[] e0VarArr) {
        for (int i = 0; i < e0VarArr.length; i++) {
            e0 e0Var = e0VarArr[i];
            androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[e0Var.a];
            for (int i2 = 0; i2 < e0Var.a; i2++) {
                androidx.media3.common.a aVarA = e0Var.a(i2);
                aVarArr[i2] = aVarA.c(this.g.i(aVarA));
            }
            e0VarArr[i] = new e0(e0Var.b, aVarArr);
        }
        return new l1(e0VarArr);
    }

    private static androidx.media3.common.a I(androidx.media3.common.a aVar, androidx.media3.common.a aVar2, boolean z) {
        String strD;
        String strG;
        if (aVar == null) {
            return aVar2;
        }
        int iK = x5.v.k(aVar2.o);
        if (t0.S(aVar.k, iK) == 1) {
            strD = t0.T(aVar.k, iK);
            strG = x5.v.g(strD);
        } else {
            strD = x5.v.d(aVar.k, aVar2.o);
            strG = aVar2.o;
        }
        androidx.media3.common.a.b bVarU = aVar2.b().j0(aVar.a).l0(aVar.b).m0(aVar.c).n0(aVar.d).A0(aVar.e).w0(aVar.f).S(z ? aVar.h : -1).t0(z ? aVar.i : -1).U(strD);
        if (iK == 2) {
            bVarU.F0(aVar.v).h0(aVar.w).f0(aVar.z);
        }
        if (strG != null) {
            bVarU.y0(strG);
        }
        int i = aVar.G;
        if (i != -1 && iK == 1) {
            bVarU.T(i);
        }
        x5.u uVarB = aVar.l;
        if (uVarB != null) {
            x5.u uVar = aVar2.l;
            if (uVar != null) {
                uVarB = uVar.b(uVarB);
            }
            bVarU.r0(uVarB);
        }
        return bVarU.P();
    }

    private void J(int i) {
        p.y(!this.j.j());
        while (true) {
            if (i >= this.n.size()) {
                i = -1;
                break;
            } else if (D(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = N().h;
        f fVarK = K(i);
        if (this.n.isEmpty()) {
            this.Q = this.P;
        } else {
            ((f) r0.h(this.n)).r();
        }
        this.T = false;
        this.k.y(this.A, fVarK.g, j);
    }

    private f K(int i) {
        f fVar = this.n.get(i);
        ArrayList<f> arrayList = this.n;
        t0.i1(arrayList, i, arrayList.size());
        for (int i2 = 0; i2 < this.v.length; i2++) {
            this.v[i2].w(fVar.o(i2));
        }
        return fVar;
    }

    private boolean L(f fVar) {
        int i = fVar.k;
        int length = this.v.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.N[i2] && this.v[i2].S() == i) {
                return false;
            }
        }
        return true;
    }

    private static boolean M(androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        String str = aVar.o;
        String str2 = aVar2.o;
        int iK = x5.v.k(str);
        if (iK != 3) {
            return iK == x5.v.k(str2);
        }
        if (Objects.equals(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || aVar.L == aVar2.L;
        }
        return false;
    }

    private f N() {
        ArrayList<f> arrayList = this.n;
        return arrayList.get(arrayList.size() - 1);
    }

    private u0 O(int i, int i2) {
        p.d(Y.contains(Integer.valueOf(i2)));
        int i3 = this.y.get(i2, -1);
        if (i3 == -1) {
            return null;
        }
        if (this.x.add(Integer.valueOf(i2))) {
            this.w[i3] = i;
        }
        return this.w[i3] == i ? this.v[i3] : F(i, i2);
    }

    private static int Q(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    private void R(f fVar) {
        this.X = fVar;
        this.F = fVar.d;
        this.Q = -9223372036854775807L;
        this.n.add(fVar);
        j0.a aVarM = j0.m();
        for (d dVar : this.v) {
            aVarM.i(Integer.valueOf(dVar.J()));
        }
        fVar.q(this, aVarM.m());
        for (d dVar2 : this.v) {
            dVar2.l0(fVar);
            if (fVar.y()) {
                dVar2.i0();
            }
        }
    }

    private static boolean S(a7.f fVar) {
        return fVar instanceof f;
    }

    private boolean T() {
        return this.Q != -9223372036854775807L;
    }

    private void W() {
        int i = this.I.a;
        int[] iArr = new int[i];
        this.K = iArr;
        Arrays.fill(iArr, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                d[] dVarArr = this.v;
                if (i3 >= dVarArr.length) {
                    break;
                }
                if (M((androidx.media3.common.a) p.s(dVarArr[i3].I()), this.I.b(i2).a(0))) {
                    this.K[i2] = i3;
                    break;
                }
                i3++;
            }
        }
        Iterator<i> it = this.s.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    private void X(f fVar) {
        if (this.n.isEmpty()) {
            return;
        }
        if (!N().s()) {
            J(this.n.size() - 1);
        }
        if (fVar.n && fVar.y()) {
            for (int size = this.n.size() - 1; size >= 0; size--) {
                long j = this.n.get(size).g;
                long j2 = fVar.g;
                if (j < j2) {
                    return;
                }
                if (j == j2 && D(size)) {
                    J(size);
                    fVar.k();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        if (!this.H && this.K == null && this.C) {
            for (d dVar : this.v) {
                if (dVar.I() == null) {
                    return;
                }
            }
            if (this.I != null) {
                W();
                return;
            }
            C();
            r0();
            this.c.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0() {
        this.C = true;
        Y();
    }

    private void m0() {
        for (d dVar : this.v) {
            dVar.Y(this.R);
        }
        this.R = false;
    }

    private boolean n0(long j, f fVar) throws Throwable {
        boolean zB0;
        int length = this.v.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            d dVar = this.v[i];
            if (fVar != null) {
                zB0 = dVar.a0(fVar.o(i));
            } else {
                long jH = h();
                if (jH != Long.MIN_VALUE && j >= jH) {
                    z = false;
                }
                zB0 = dVar.b0(j, z);
            }
            if (!zB0 && (this.O[i] || !this.M)) {
                return false;
            }
            i++;
        }
    }

    private void r0() {
        this.D = true;
    }

    private void w0(b1[] b1VarArr) {
        this.s.clear();
        for (b1 b1Var : b1VarArr) {
            if (b1Var != null) {
                this.s.add((i) b1Var);
            }
        }
    }

    public int B(int i) {
        A();
        p.s(this.K);
        int i2 = this.K[i];
        if (i2 == -1) {
            return this.J.contains(this.I.b(i)) ? -3 : -2;
        }
        boolean[] zArr = this.N;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    public void E() {
        if (this.D) {
            return;
        }
        g(new k1.b().f(this.P).d());
    }

    public int P() {
        return this.L;
    }

    public boolean U(int i) {
        return !T() && this.v[i].N(this.T);
    }

    public boolean V() {
        return this.A == 2;
    }

    public void Z() throws IOException {
        this.j.a();
        this.d.r();
    }

    public void a0(int i) throws IOException {
        Z();
        this.v[i].P();
    }

    @Override // z6.c1
    public boolean b() {
        return this.j.j();
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void r(a7.f fVar, long j, long j2, boolean z) {
        this.u = null;
        y yVar = new y(fVar.a, fVar.b, fVar.f(), fVar.e(), j, j2, fVar.b());
        this.i.onLoadTaskConcluded(fVar.a);
        this.k.m(yVar, fVar.c, this.b, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h);
        if (z) {
            return;
        }
        if (T() || this.E == 0) {
            m0();
        }
        if (this.E > 0) {
            this.c.k(this);
        }
    }

    public long c(long j, f6.l0 l0Var) {
        return this.d.c(j, l0Var);
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void v(a7.f fVar, long j, long j2) {
        this.u = null;
        this.d.t(fVar);
        y yVar = new y(fVar.a, fVar.b, fVar.f(), fVar.e(), j, j2, fVar.b());
        this.i.onLoadTaskConcluded(fVar.a);
        this.k.p(yVar, fVar.c, this.b, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h);
        if (this.D) {
            this.c.k(this);
        } else {
            g(new k1.b().f(this.P).d());
        }
    }

    @Override // e7.s
    public u0 d(int i, int i2) {
        u0 u0VarG;
        if (!Y.contains(Integer.valueOf(i2))) {
            int i3 = 0;
            while (true) {
                u0[] u0VarArr = this.v;
                if (i3 >= u0VarArr.length) {
                    u0VarG = null;
                    break;
                }
                if (this.w[i3] == i) {
                    u0VarG = u0VarArr[i3];
                    break;
                }
                i3++;
            }
        } else {
            u0VarG = O(i, i2);
        }
        if (u0VarG == null) {
            if (this.U) {
                return F(i, i2);
            }
            u0VarG = G(i, i2);
        }
        if (i2 != 5) {
            return u0VarG;
        }
        if (this.z == null) {
            this.z = new c(u0VarG, this.l);
        }
        return this.z;
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public androidx.media3.exoplayer.upstream.m.c i(a7.f fVar, long j, long j2, IOException iOException, int i) {
        androidx.media3.exoplayer.upstream.m.c cVarH;
        int i2;
        boolean zS = S(fVar);
        if (zS && !((f) fVar).s() && (iOException instanceof c6.u) && ((i2 = ((c6.u) iOException).d) == 410 || i2 == 404)) {
            return androidx.media3.exoplayer.upstream.m.d;
        }
        long jB = fVar.b();
        y yVar = new y(fVar.a, fVar.b, fVar.f(), fVar.e(), j, j2, jB);
        androidx.media3.exoplayer.upstream.k.c cVar = new androidx.media3.exoplayer.upstream.k.c(yVar, new b0(fVar.c, this.b, fVar.d, fVar.e, fVar.f, t0.F1(fVar.g), t0.F1(fVar.h)), iOException, i);
        androidx.media3.exoplayer.upstream.k.b fallbackSelectionFor = this.i.getFallbackSelectionFor(w.c(this.d.m()), cVar);
        boolean zQ = (fallbackSelectionFor == null || fallbackSelectionFor.a != 2) ? false : this.d.q(fVar, fallbackSelectionFor.b);
        if (zQ) {
            if (zS && jB == 0) {
                ArrayList<f> arrayList = this.n;
                p.y(arrayList.remove(arrayList.size() - 1) == fVar);
                if (this.n.isEmpty()) {
                    this.Q = this.P;
                } else {
                    ((f) r0.h(this.n)).r();
                }
            }
            cVarH = androidx.media3.exoplayer.upstream.m.f;
        } else {
            long retryDelayMsFor = this.i.getRetryDelayMsFor(cVar);
            cVarH = retryDelayMsFor != -9223372036854775807L ? androidx.media3.exoplayer.upstream.m.h(false, retryDelayMsFor) : androidx.media3.exoplayer.upstream.m.g;
        }
        androidx.media3.exoplayer.upstream.m.c cVar2 = cVarH;
        boolean zC = cVar2.c();
        this.k.r(yVar, fVar.c, this.b, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h, iOException, !zC);
        if (!zC) {
            this.u = null;
            this.i.onLoadTaskConcluded(fVar.a);
        }
        if (zQ) {
            if (!this.D) {
                g(new k1.b().f(this.P).d());
                return cVar2;
            }
            this.c.k(this);
        }
        return cVar2;
    }

    @Override // z6.c1
    public long e() {
        if (this.T) {
            return Long.MIN_VALUE;
        }
        if (T()) {
            return this.Q;
        }
        long jMax = this.P;
        f fVarN = N();
        if (!fVarN.h()) {
            if (this.n.size() > 1) {
                ArrayList<f> arrayList = this.n;
                fVarN = arrayList.get(arrayList.size() - 2);
            } else {
                fVarN = null;
            }
        }
        if (fVarN != null) {
            jMax = Math.max(jMax, fVarN.h);
        }
        if (this.C) {
            for (d dVar : this.v) {
                jMax = Math.max(jMax, dVar.C());
            }
        }
        return jMax;
    }

    @Override // androidx.media3.exoplayer.upstream.m.b
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void o(a7.f fVar, long j, long j2, int i) {
        this.k.v(i == 0 ? new y(fVar.a, fVar.b, j) : new y(fVar.a, fVar.b, fVar.f(), fVar.e(), j, j2, fVar.b()), fVar.c, this.b, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h, i);
    }

    @Override // z6.c1
    public void f(long j) {
        if (this.j.i() || T()) {
            return;
        }
        if (this.j.j()) {
            p.s(this.u);
            if (this.d.z(j, this.u, this.o)) {
                this.j.f();
                return;
            }
            return;
        }
        int size = this.o.size();
        while (size > 0 && this.d.d(this.o.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.o.size()) {
            J(size);
        }
        int i = this.d.i(j, this.o);
        if (i < this.n.size()) {
            J(i);
        }
    }

    public void f0() {
        this.x.clear();
    }

    @Override // z6.c1
    public boolean g(k1 k1Var) {
        List<f> list;
        long j;
        long j2;
        if (this.T || this.j.j() || this.j.i()) {
            return false;
        }
        if (T()) {
            List<f> list2 = Collections.EMPTY_LIST;
            long j3 = this.Q;
            for (d dVar : this.v) {
                dVar.d0(this.Q);
            }
            list = list2;
            j = j3;
            j2 = j;
        } else {
            List<f> list3 = this.o;
            f fVarN = N();
            long jP = (fVarN.h() && fVarN.s()) ? fVarN.p() : Math.max(this.P, fVarN.g);
            long jMax = this.P;
            if (this.C) {
                for (d dVar2 : this.v) {
                    jMax = Math.max(jMax, dVar2.D());
                }
            }
            list = list3;
            j = jP;
            j2 = jMax;
        }
        this.m.a();
        this.d.f(k1Var, j, j2, list, this.D || !list.isEmpty(), this.m);
        androidx.media3.exoplayer.hls.c.b bVar = this.m;
        boolean z = bVar.b;
        a7.f fVar = bVar.a;
        Uri uri = bVar.c;
        if (z) {
            this.Q = -9223372036854775807L;
            this.T = true;
            return true;
        }
        if (fVar == null) {
            if (uri != null) {
                this.c.n(uri);
            }
            return false;
        }
        if (S(fVar)) {
            f fVar2 = (f) fVar;
            X(fVar2);
            R(fVar2);
        }
        this.u = fVar;
        this.j.n(fVar, this, this.i.getMinimumLoadableRetryCount(fVar.c));
        return true;
    }

    public boolean g0(Uri uri, androidx.media3.exoplayer.upstream.k.c cVar, boolean z) {
        androidx.media3.exoplayer.upstream.k.b fallbackSelectionFor;
        if (this.d.s(uri)) {
            return this.d.u(uri, (z || (fallbackSelectionFor = this.i.getFallbackSelectionFor(w.c(this.d.m()), cVar)) == null || fallbackSelectionFor.a != 2) ? -9223372036854775807L : fallbackSelectionFor.b);
        }
        return true;
    }

    @Override // z6.c1
    public long h() {
        if (T()) {
            return this.Q;
        }
        if (this.T) {
            return Long.MIN_VALUE;
        }
        return N().h;
    }

    public void h0() {
        if (this.n.isEmpty()) {
            return;
        }
        final f fVar = (f) r0.h(this.n);
        int iD = this.d.d(fVar);
        if (iD == 1) {
            if (fVar.s()) {
                return;
            }
            fVar.x(this.d.j(fVar));
        } else if (iD == 0) {
            this.r.post(new Runnable() { // from class: androidx.media3.exoplayer.hls.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c.n(fVar.m);
                }
            });
        } else if (iD == 2 && !this.T && this.j.j()) {
            this.j.f();
        }
    }

    public void j0(e0[] e0VarArr, int i, int... iArr) {
        this.I = H(e0VarArr);
        this.J = new HashSet();
        for (int i2 : iArr) {
            this.J.add(this.I.b(i2));
        }
        this.L = i;
        Handler handler = this.r;
        final b bVar = this.c;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: m6.h
            @Override // java.lang.Runnable
            public final void run() {
                bVar.a();
            }
        });
        r0();
    }

    @Override // e7.s
    public void k(n0 n0Var) {
    }

    public int k0(int i, d0 d0Var, e6.f fVar, int i2) {
        if (T()) {
            return -3;
        }
        int i3 = 0;
        if (!this.n.isEmpty()) {
            int i4 = 0;
            while (i4 < this.n.size() - 1 && L(this.n.get(i4))) {
                i4++;
            }
            t0.i1(this.n, 0, i4);
            f fVar2 = this.n.get(0);
            androidx.media3.common.a aVar = fVar2.d;
            if (!aVar.equals(this.G)) {
                this.k.j(this.b, aVar, fVar2.e, fVar2.f, fVar2.g);
            }
            this.G = aVar;
        }
        if (!this.n.isEmpty() && !this.n.get(0).s()) {
            return -3;
        }
        int iU = this.v[i].U(d0Var, fVar, i2, this.T);
        if (iU == -5) {
            androidx.media3.common.a aVarI = (androidx.media3.common.a) p.s(d0Var.b);
            if (i == this.B) {
                int iE = com.google.common.primitives.g.e(this.v[i].S());
                while (i3 < this.n.size() && this.n.get(i3).k != iE) {
                    i3++;
                }
                aVarI = aVarI.i(i3 < this.n.size() ? this.n.get(i3).d : (androidx.media3.common.a) p.s(this.F));
            }
            d0Var.b = aVarI;
        }
        return iU;
    }

    public void l0() {
        if (this.D) {
            for (d dVar : this.v) {
                dVar.T();
            }
        }
        this.d.v();
        this.j.m(this);
        this.r.removeCallbacksAndMessages(null);
        this.H = true;
        this.s.clear();
    }

    @Override // androidx.media3.exoplayer.upstream.m.f
    public void n() {
        for (d dVar : this.v) {
            dVar.V();
        }
    }

    public boolean o0(long j, boolean z) {
        f fVar;
        this.P = j;
        if (T()) {
            this.Q = j;
            return true;
        }
        if (!this.d.n()) {
            fVar = null;
            break;
        }
        int i = 0;
        while (true) {
            if (i >= this.n.size()) {
                fVar = null;
                break;
            }
            fVar = this.n.get(i);
            if (fVar.g == j) {
                break;
            }
            i++;
        }
        if (this.C && !z && !this.n.isEmpty() && n0(j, fVar)) {
            return false;
        }
        this.Q = j;
        this.T = false;
        this.n.clear();
        if (this.j.j()) {
            if (this.C) {
                for (d dVar : this.v) {
                    dVar.s();
                }
            }
            this.j.f();
        } else {
            this.j.g();
            m0();
        }
        return true;
    }

    @Override // e7.s
    public void p() {
        this.U = true;
        this.r.post(this.q);
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0114  */
    public boolean p0(r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j, boolean z) {
        boolean z2;
        A();
        int i = this.E;
        int i2 = 0;
        for (int i3 = 0; i3 < rVarArr.length; i3++) {
            i iVar = (i) b1VarArr[i3];
            if (iVar != null && (rVarArr[i3] == null || !zArr[i3])) {
                this.E--;
                iVar.e();
                b1VarArr[i3] = null;
            }
        }
        boolean z3 = z || (!this.S ? j == this.P : i != 0);
        r rVarM = this.d.m();
        boolean z4 = z3;
        r rVar = rVarM;
        for (int i4 = 0; i4 < rVarArr.length; i4++) {
            r rVar2 = rVarArr[i4];
            if (rVar2 != null) {
                int iD = this.I.d(rVar2.getTrackGroup());
                if (iD == this.L) {
                    this.d.y(rVar2);
                    rVar = rVar2;
                }
                if (b1VarArr[i4] == null) {
                    this.E++;
                    i iVar2 = new i(this, iD);
                    b1VarArr[i4] = iVar2;
                    zArr2[i4] = true;
                    if (this.K != null) {
                        iVar2.b();
                        if (!z4) {
                            d dVar = this.v[this.K[iD]];
                            z4 = (dVar.F() == 0 || dVar.b0(j, true)) ? false : true;
                        }
                    }
                }
            }
        }
        if (this.E == 0) {
            this.d.v();
            this.G = null;
            this.R = true;
            this.n.clear();
            if (this.j.j()) {
                if (this.C) {
                    d[] dVarArr = this.v;
                    int length = dVarArr.length;
                    while (i2 < length) {
                        dVarArr[i2].s();
                        i2++;
                    }
                }
                this.j.f();
            } else {
                m0();
            }
        } else {
            if (this.n.isEmpty() || Objects.equals(rVar, rVarM)) {
                z2 = z;
            } else {
                if (!this.S) {
                    long j2 = j < 0 ? -j : 0L;
                    f fVarN = N();
                    r rVar3 = rVar;
                    rVar3.updateSelectedTrack(j, j2, -9223372036854775807L, this.o, this.d.a(fVarN, j));
                    if (rVar3.getSelectedIndexInTrackGroup() == this.d.l().b(fVarN.d)) {
                        z2 = z;
                    }
                }
                this.R = true;
                z2 = true;
                z4 = true;
            }
            if (z4) {
                o0(j, z2);
                while (i2 < b1VarArr.length) {
                    if (b1VarArr[i2] != null) {
                        zArr2[i2] = true;
                    }
                    i2++;
                }
            }
        }
        w0(b1VarArr);
        this.S = true;
        return z4;
    }

    public l1 q() {
        A();
        return this.I;
    }

    public void q0(DrmInitData drmInitData) {
        if (Objects.equals(this.W, drmInitData)) {
            return;
        }
        this.W = drmInitData;
        int i = 0;
        while (true) {
            d[] dVarArr = this.v;
            if (i >= dVarArr.length) {
                return;
            }
            if (this.O[i]) {
                dVarArr[i].k0(drmInitData);
            }
            i++;
        }
    }

    public void s0(boolean z) {
        this.d.x(z);
    }

    @Override // z6.a1.d
    public void t(androidx.media3.common.a aVar) {
        this.r.post(this.p);
    }

    public void t0(long j) {
        if (this.V != j) {
            this.V = j;
            for (d dVar : this.v) {
                dVar.c0(j);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public void u() throws x5.w, IOException {
        Z();
        if (this.T && !this.D) {
            throw x5.w.a("Loading finished before preparation is complete.", (Throwable) null);
        }
    }

    public int u0(int i, long j) throws Throwable {
        if (T()) {
            return 0;
        }
        d dVar = this.v[i];
        int iH = dVar.H(j, this.T);
        f fVar = (f) r0.i(this.n, (Object) null);
        if (fVar != null && !fVar.s()) {
            iH = Math.min(iH, fVar.o(i) - dVar.F());
        }
        dVar.g0(iH);
        return iH;
    }

    public void v0(int i) {
        A();
        p.s(this.K);
        int i2 = this.K[i];
        p.y(this.N[i2]);
        this.N[i2] = false;
    }

    public void x(long j, boolean z) {
        if (!this.C || T()) {
            return;
        }
        int length = this.v.length;
        for (int i = 0; i < length; i++) {
            this.v[i].r(j, z, this.N[i]);
        }
    }
}
