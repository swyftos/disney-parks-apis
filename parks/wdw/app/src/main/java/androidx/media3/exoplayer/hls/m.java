package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.media3.common.DrmInitData;
import b7.a1;
import b7.b0;
import b7.b1;
import b7.c1;
import b7.l0;
import b7.l1;
import b7.y;
import com.google.common.collect.k1;
import com.google.common.collect.y0;
import e6.e0;
import e6.v;
import e7.r;
import e7.w;
import h6.c0;
import h6.q0;
import j7.n0;
import j7.o;
import j7.s;
import j7.u0;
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
import l6.f0;
import q6.t;
import q6.u;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes13.dex */
public final class m implements f7.m.b<c7.f>, f7.m.f, c1, s, a1.d {
    private static final Set<Integer> h0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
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
    private long Q;
    private long R;
    private boolean S;
    private boolean T;
    private boolean V;
    private boolean W;
    private long X;
    private DrmInitData Y;
    private f Z;
    private final String a;
    private final int b;
    private final b c;
    private final androidx.media3.exoplayer.hls.c d;
    private final f7.b e;
    private final androidx.media3.common.a f;
    private final u g;
    private final t.a h;
    private final f7.k i;
    private final f7.m j;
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
    private c7.f u;
    private d[] v;
    private int[] w;
    private Set<Integer> x;
    private SparseIntArray y;
    private u0 z;

    public interface b extends c1.a<m> {
        void h(Uri uri);

        void onPrepared();
    }

    private static class c implements u0 {
        private static final androidx.media3.common.a g = new androidx.media3.common.a.b().y0("application/id3").P();
        private static final androidx.media3.common.a h = new androidx.media3.common.a.b().y0("application/x-emsg").P();
        private final u7.b a = new u7.b();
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

        private boolean h(u7.a aVar) {
            androidx.media3.common.a wrappedMetadataFormat = aVar.getWrappedMetadataFormat();
            return wrappedMetadataFormat != null && Objects.equals(this.c.o, wrappedMetadataFormat.o);
        }

        private void i(int i) {
            byte[] bArr = this.e;
            if (bArr.length < i) {
                this.e = Arrays.copyOf(bArr, i + (i / 2));
            }
        }

        private c0 j(int i, int i2) {
            int i3 = this.f - i2;
            c0 c0Var = new c0(Arrays.copyOfRange(this.e, i3 - i, i3));
            byte[] bArr = this.e;
            System.arraycopy(bArr, i3, bArr, 0, i2);
            this.f = i2;
            return c0Var;
        }

        @Override // j7.u0
        public void a(c0 c0Var, int i, int i2) {
            i(this.f + i);
            c0Var.u(this.e, this.f, i);
            this.f += i;
        }

        @Override // j7.u0
        public void c(long j, int i, int i2, int i3, u0.a aVar) {
            com.google.common.base.s.s(this.d);
            c0 c0VarJ = j(i2, i3);
            if (!Objects.equals(this.d.o, this.c.o)) {
                if (!"application/x-emsg".equals(this.d.o)) {
                    h6.t.h("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.d.o);
                    return;
                }
                u7.a aVarC = this.a.c(c0VarJ);
                if (!h(aVarC)) {
                    h6.t.h("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.c.o, aVarC.getWrappedMetadataFormat()));
                    return;
                }
                c0VarJ = new c0((byte[]) com.google.common.base.s.s(aVarC.getWrappedMetadataBytes()));
            }
            int iA = c0VarJ.a();
            this.b.e(c0VarJ, iA);
            this.b.c(j, i, iA, 0, aVar);
        }

        @Override // j7.u0
        public void d(androidx.media3.common.a aVar) {
            this.d = aVar;
            this.b.d(this.c);
        }

        @Override // j7.u0
        public int f(e6.h hVar, int i, boolean z, int i2) throws IOException {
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
    }

    private static final class d extends a1 {
        private final Map<String, DrmInitData> H;
        private DrmInitData I;

        private e6.u j0(e6.u uVar) {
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
                e6.u.a aVarE = uVar.e(i2);
                if ((aVarE instanceof x7.m) && "com.apple.streaming.transportStreamTimestamp".equals(((x7.m) aVarE).b)) {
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
            e6.u.a[] aVarArr = new e6.u.a[iJ - 1];
            while (i < iJ) {
                if (i != i2) {
                    aVarArr[i < i2 ? i : i - 1] = uVar.e(i);
                }
                i++;
            }
            return new e6.u(aVarArr);
        }

        @Override // b7.a1, j7.u0
        public void c(long j, int i, int i2, int i3, u0.a aVar) {
            super.c(j, i, i2, i3, aVar);
        }

        public void k0(DrmInitData drmInitData) {
            this.I = drmInitData;
            L();
        }

        public void l0(f fVar) {
            h0(fVar.k);
        }

        @Override // b7.a1
        public androidx.media3.common.a z(androidx.media3.common.a aVar) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.I;
            if (drmInitData2 == null) {
                drmInitData2 = aVar.s;
            }
            if (drmInitData2 != null && (drmInitData = this.H.get(drmInitData2.c)) != null) {
                drmInitData2 = drmInitData;
            }
            e6.u uVarJ0 = j0(aVar.l);
            if (drmInitData2 != aVar.s || uVarJ0 != aVar.l) {
                aVar = aVar.b().c0(drmInitData2).r0(uVarJ0).P();
            }
            return super.z(aVar);
        }

        private d(f7.b bVar, u uVar, t.a aVar, Map<String, DrmInitData> map) {
            super(bVar, uVar, aVar);
            this.H = map;
        }
    }

    public m(String str, int i, b bVar, androidx.media3.exoplayer.hls.c cVar, Map<String, DrmInitData> map, f7.b bVar2, long j, androidx.media3.common.a aVar, u uVar, t.a aVar2, f7.k kVar, l0.a aVar3, int i2, g7.a aVar4) {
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
        this.j = aVar4 != null ? new f7.m(aVar4) : new f7.m("Loader:HlsSampleStreamWrapper");
        this.m = new androidx.media3.exoplayer.hls.c.b();
        this.w = new int[0];
        Set<Integer> set = h0;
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
                this.a.K();
            }
        };
        this.q = new Runnable() { // from class: androidx.media3.exoplayer.hls.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.U();
            }
        };
        this.r = q0.z();
        this.Q = j;
        this.R = j;
    }

    private f A() {
        ArrayList<f> arrayList = this.n;
        return arrayList.get(arrayList.size() - 1);
    }

    private u0 B(int i, int i2) {
        com.google.common.base.s.d(h0.contains(Integer.valueOf(i2)));
        int i3 = this.y.get(i2, -1);
        if (i3 == -1) {
            return null;
        }
        if (this.x.add(Integer.valueOf(i2))) {
            this.w[i3] = i;
        }
        return this.w[i3] == i ? this.v[i3] : s(i, i2);
    }

    private static int C(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    private void D(f fVar) {
        this.Z = fVar;
        this.F = fVar.d;
        this.R = -9223372036854775807L;
        this.n.add(fVar);
        y0.a aVarO = y0.o();
        for (d dVar : this.v) {
            aVarO.i(Integer.valueOf(dVar.J()));
        }
        fVar.o(this, aVarO.m());
        for (d dVar2 : this.v) {
            dVar2.l0(fVar);
            if (fVar.w()) {
                dVar2.i0();
            }
        }
    }

    private static boolean E(c7.f fVar) {
        return fVar instanceof f;
    }

    private boolean F() {
        return this.R != -9223372036854775807L;
    }

    private void I() {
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
                if (z((androidx.media3.common.a) com.google.common.base.s.s(dVarArr[i3].I()), this.I.b(i2).a(0))) {
                    this.K[i2] = i3;
                    break;
                }
                i3++;
            }
        }
        Iterator<i> it = this.s.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    private void J(f fVar) {
        if (this.n.isEmpty()) {
            return;
        }
        if (!A().q()) {
            w(this.n.size() - 1);
        }
        if (fVar.n && fVar.w()) {
            for (int size = this.n.size() - 1; size >= 0; size--) {
                long j = this.n.get(size).g;
                long j2 = fVar.g;
                if (j < j2) {
                    return;
                }
                if (j == j2 && q(size)) {
                    w(size);
                    fVar.i();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (!this.H && this.K == null && this.C) {
            for (d dVar : this.v) {
                if (dVar.I() == null) {
                    return;
                }
            }
            if (this.I != null) {
                I();
                return;
            }
            p();
            d0();
            this.c.onPrepared();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        this.C = true;
        K();
    }

    private void Y() {
        for (d dVar : this.v) {
            dVar.Y(this.S);
        }
        this.S = false;
    }

    private boolean Z(long j, f fVar) throws Throwable {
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
                zB0 = dVar.a0(fVar.m(i));
            } else {
                long nextLoadPositionUs = getNextLoadPositionUs();
                if (nextLoadPositionUs != Long.MIN_VALUE && j >= nextLoadPositionUs) {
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

    private void d0() {
        this.D = true;
    }

    private void i0(b1[] b1VarArr) {
        this.s.clear();
        for (b1 b1Var : b1VarArr) {
            if (b1Var != null) {
                this.s.add((i) b1Var);
            }
        }
    }

    private void m() {
        com.google.common.base.s.y(this.D);
        com.google.common.base.s.s(this.I);
        com.google.common.base.s.s(this.J);
    }

    private void p() {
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
            String str = ((androidx.media3.common.a) com.google.common.base.s.s(this.v[i3].I())).o;
            if (!v.t(str)) {
                i4 = v.o(str) ? 1 : v.s(str) ? 3 : -2;
            }
            if (C(i4) > C(i)) {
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
            androidx.media3.common.a aVar2 = (androidx.media3.common.a) com.google.common.base.s.s(this.v[i11].I());
            if (i11 == i2) {
                androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[i5];
                for (int i12 = 0; i12 < i5; i12++) {
                    androidx.media3.common.a aVarA = e0VarL.a(i12);
                    if (i == 1 && (aVar = this.f) != null) {
                        aVarA = aVarA.i(aVar);
                    }
                    aVarArr[i12] = i5 == 1 ? aVar2.i(aVarA) : v(aVarA, aVar2, true);
                }
                e0VarArr[i11] = new e0(this.a, aVarArr);
                this.L = i11;
            } else {
                androidx.media3.common.a aVar3 = (i == 2 && v.o(aVar2.o)) ? this.f : null;
                StringBuilder sb = new StringBuilder();
                sb.append(this.a);
                sb.append(":muxed:");
                sb.append(i11 < i2 ? i11 : i11 - 1);
                e0VarArr[i11] = new e0(sb.toString(), v(aVar3, aVar2, false));
            }
            i11++;
        }
        this.I = u(e0VarArr);
        com.google.common.base.s.y(this.J == null);
        this.J = Collections.EMPTY_SET;
    }

    private boolean q(int i) {
        for (int i2 = i; i2 < this.n.size(); i2++) {
            if (this.n.get(i2).w()) {
                return false;
            }
        }
        f fVar = this.n.get(i);
        for (int i3 = 0; i3 < this.v.length; i3++) {
            if (this.v[i3].F() > fVar.m(i3)) {
                return false;
            }
        }
        return true;
    }

    private static o s(int i, int i2) {
        h6.t.h("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new o();
    }

    private a1 t(int i, int i2) {
        int length = this.v.length;
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        d dVar = new d(this.e, this.g, this.h, this.t);
        dVar.d0(this.Q);
        if (z) {
            dVar.k0(this.Y);
        }
        dVar.c0(this.X);
        f fVar = this.Z;
        if (fVar != null) {
            dVar.l0(fVar);
        }
        dVar.f0(this);
        int i3 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.w, i3);
        this.w = iArrCopyOf;
        iArrCopyOf[length] = i;
        this.v = (d[]) q0.Y0(this.v, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.O, i3);
        this.O = zArrCopyOf;
        zArrCopyOf[length] = z;
        this.M |= z;
        this.x.add(Integer.valueOf(i2));
        this.y.append(i2, length);
        if (C(i2) > C(this.A)) {
            this.B = length;
            this.A = i2;
        }
        this.N = Arrays.copyOf(this.N, i3);
        return dVar;
    }

    private l1 u(e0[] e0VarArr) {
        for (int i = 0; i < e0VarArr.length; i++) {
            e0 e0Var = e0VarArr[i];
            androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[e0Var.a];
            for (int i2 = 0; i2 < e0Var.a; i2++) {
                androidx.media3.common.a aVarA = e0Var.a(i2);
                aVarArr[i2] = aVarA.c(this.g.b(aVarA));
            }
            e0VarArr[i] = new e0(e0Var.b, aVarArr);
        }
        return new l1(e0VarArr);
    }

    private static androidx.media3.common.a v(androidx.media3.common.a aVar, androidx.media3.common.a aVar2, boolean z) {
        String strD;
        String strG;
        if (aVar == null) {
            return aVar2;
        }
        int iK = v.k(aVar2.o);
        if (q0.S(aVar.k, iK) == 1) {
            strD = q0.T(aVar.k, iK);
            strG = v.g(strD);
        } else {
            strD = v.d(aVar.k, aVar2.o);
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
        e6.u uVarB = aVar.l;
        if (uVarB != null) {
            e6.u uVar = aVar2.l;
            if (uVar != null) {
                uVarB = uVar.b(uVarB);
            }
            bVarU.r0(uVarB);
        }
        return bVarU.P();
    }

    private void w(int i) {
        com.google.common.base.s.y(!this.j.i());
        while (true) {
            if (i >= this.n.size()) {
                i = -1;
                break;
            } else if (q(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = A().h;
        f fVarX = x(i);
        if (this.n.isEmpty()) {
            this.R = this.Q;
        } else {
            ((f) k1.i(this.n)).p();
        }
        this.V = false;
        this.k.y(this.A, fVarX.g, j);
    }

    private f x(int i) {
        f fVar = this.n.get(i);
        ArrayList<f> arrayList = this.n;
        q0.h1(arrayList, i, arrayList.size());
        for (int i2 = 0; i2 < this.v.length; i2++) {
            this.v[i2].w(fVar.m(i2));
        }
        return fVar;
    }

    private boolean y(f fVar) {
        int i = fVar.k;
        int length = this.v.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.N[i2] && this.v[i2].S() == i) {
                return false;
            }
        }
        return true;
    }

    private static boolean z(androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        String str = aVar.o;
        String str2 = aVar2.o;
        int iK = v.k(str);
        if (iK != 3) {
            return iK == v.k(str2);
        }
        if (Objects.equals(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || aVar.L == aVar2.L;
        }
        return false;
    }

    public boolean G(int i) {
        return !F() && this.v[i].N(this.V);
    }

    public boolean H() {
        return this.A == 2;
    }

    public void L() throws IOException {
        this.j.maybeThrowError();
        this.d.r();
    }

    public void M(int i) throws IOException {
        L();
        this.v[i].P();
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void f(c7.f fVar, long j, long j2, boolean z) {
        this.u = null;
        y yVar = new y(fVar.a, fVar.b, fVar.d(), fVar.c(), j, j2, fVar.a());
        this.i.onLoadTaskConcluded(fVar.a);
        this.k.m(yVar, fVar.c, this.b, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h);
        if (z) {
            return;
        }
        if (F() || this.E == 0) {
            Y();
        }
        if (this.E > 0) {
            this.c.d(this);
        }
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void n(c7.f fVar, long j, long j2) {
        this.u = null;
        this.d.t(fVar);
        y yVar = new y(fVar.a, fVar.b, fVar.d(), fVar.c(), j, j2, fVar.a());
        this.i.onLoadTaskConcluded(fVar.a);
        this.k.p(yVar, fVar.c, this.b, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h);
        if (this.D) {
            this.c.d(this);
        } else {
            b(new androidx.media3.exoplayer.k1.b().f(this.Q).d());
        }
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public f7.m.c d(c7.f fVar, long j, long j2, IOException iOException, int i) {
        f7.m.c cVarG;
        int i2;
        boolean zE = E(fVar);
        if (zE && !((f) fVar).q() && (iOException instanceof j6.s) && ((i2 = ((j6.s) iOException).d) == 410 || i2 == 404)) {
            return f7.m.d;
        }
        long jA = fVar.a();
        y yVar = new y(fVar.a, fVar.b, fVar.d(), fVar.c(), j, j2, jA);
        f7.k.c cVar = new f7.k.c(yVar, new b0(fVar.c, this.b, fVar.d, fVar.e, fVar.f, q0.A1(fVar.g), q0.A1(fVar.h)), iOException, i);
        f7.k.b bVarA = this.i.a(w.c(this.d.m()), cVar);
        boolean zQ = (bVarA == null || bVarA.a != 2) ? false : this.d.q(fVar, bVarA.b);
        if (zQ) {
            if (zE && jA == 0) {
                ArrayList<f> arrayList = this.n;
                com.google.common.base.s.y(arrayList.remove(arrayList.size() - 1) == fVar);
                if (this.n.isEmpty()) {
                    this.R = this.Q;
                } else {
                    ((f) k1.i(this.n)).p();
                }
            }
            cVarG = f7.m.f;
        } else {
            long jB = this.i.b(cVar);
            cVarG = jB != -9223372036854775807L ? f7.m.g(false, jB) : f7.m.g;
        }
        f7.m.c cVar2 = cVarG;
        boolean zC = cVar2.c();
        this.k.r(yVar, fVar.c, this.b, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h, iOException, !zC);
        if (!zC) {
            this.u = null;
            this.i.onLoadTaskConcluded(fVar.a);
        }
        if (zQ) {
            if (!this.D) {
                b(new androidx.media3.exoplayer.k1.b().f(this.Q).d());
                return cVar2;
            }
            this.c.d(this);
        }
        return cVar2;
    }

    @Override // f7.m.b
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void l(c7.f fVar, long j, long j2, int i) {
        this.k.v(i == 0 ? new y(fVar.a, fVar.b, j) : new y(fVar.a, fVar.b, fVar.d(), fVar.c(), j, j2, fVar.a()), fVar.c, this.b, fVar.d, fVar.e, fVar.f, fVar.g, fVar.h, i);
    }

    public void R() {
        this.x.clear();
    }

    public boolean S(Uri uri, f7.k.c cVar, boolean z) {
        f7.k.b bVarA;
        if (this.d.s(uri)) {
            return this.d.u(uri, (z || (bVarA = this.i.a(w.c(this.d.m()), cVar)) == null || bVarA.a != 2) ? -9223372036854775807L : bVarA.b);
        }
        return true;
    }

    public void T() {
        if (this.n.isEmpty()) {
            return;
        }
        final f fVar = (f) k1.i(this.n);
        int iD = this.d.d(fVar);
        if (iD == 1) {
            if (fVar.q()) {
                return;
            }
            fVar.v(this.d.j(fVar));
        } else if (iD == 0) {
            this.r.post(new Runnable() { // from class: androidx.media3.exoplayer.hls.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c.h(fVar.m);
                }
            });
        } else if (iD == 2 && !this.V && this.j.i()) {
            this.j.e();
        }
    }

    public void V(e0[] e0VarArr, int i, int... iArr) {
        this.I = u(e0VarArr);
        this.J = new HashSet();
        for (int i2 : iArr) {
            this.J.add(this.I.b(i2));
        }
        this.L = i;
        Handler handler = this.r;
        final b bVar = this.c;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: r6.h
            @Override // java.lang.Runnable
            public final void run() {
                bVar.onPrepared();
            }
        });
        d0();
    }

    public int W(int i, l6.y yVar, k6.f fVar, int i2) {
        if (F()) {
            return -3;
        }
        int i3 = 0;
        if (!this.n.isEmpty()) {
            int i4 = 0;
            while (i4 < this.n.size() - 1 && y(this.n.get(i4))) {
                i4++;
            }
            q0.h1(this.n, 0, i4);
            f fVar2 = this.n.get(0);
            androidx.media3.common.a aVar = fVar2.d;
            if (!aVar.equals(this.G)) {
                this.k.j(this.b, aVar, fVar2.e, fVar2.f, fVar2.g);
            }
            this.G = aVar;
        }
        if (!this.n.isEmpty() && !this.n.get(0).q()) {
            return -3;
        }
        int iU = this.v[i].U(yVar, fVar, i2, this.V);
        if (iU == -5) {
            androidx.media3.common.a aVarI = (androidx.media3.common.a) com.google.common.base.s.s(yVar.b);
            if (i == this.B) {
                int iE = com.google.common.primitives.g.e(this.v[i].S());
                while (i3 < this.n.size() && this.n.get(i3).k != iE) {
                    i3++;
                }
                aVarI = aVarI.i(i3 < this.n.size() ? this.n.get(i3).d : (androidx.media3.common.a) com.google.common.base.s.s(this.F));
            }
            yVar.b = aVarI;
        }
        return iU;
    }

    public void X() {
        if (this.D) {
            for (d dVar : this.v) {
                dVar.T();
            }
        }
        this.d.v();
        this.j.l(this);
        this.r.removeCallbacksAndMessages(null);
        this.H = true;
        this.s.clear();
    }

    public long a(long j, f0 f0Var) {
        return this.d.c(j, f0Var);
    }

    public boolean a0(long j, boolean z) {
        f fVar;
        this.Q = j;
        if (F()) {
            this.R = j;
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
        if (this.C && !z && !this.n.isEmpty() && Z(j, fVar)) {
            return false;
        }
        this.R = j;
        this.V = false;
        this.n.clear();
        if (this.j.i()) {
            if (this.C) {
                for (d dVar : this.v) {
                    dVar.s();
                }
            }
            this.j.e();
        } else {
            this.j.f();
            Y();
        }
        return true;
    }

    @Override // b7.c1
    public boolean b(androidx.media3.exoplayer.k1 k1Var) {
        List<f> list;
        long j;
        long j2;
        if (this.V || this.j.i() || this.j.h()) {
            return false;
        }
        if (F()) {
            List<f> list2 = Collections.EMPTY_LIST;
            long j3 = this.R;
            for (d dVar : this.v) {
                dVar.d0(this.R);
            }
            list = list2;
            j = j3;
            j2 = j;
        } else {
            List<f> list3 = this.o;
            f fVarA = A();
            long jN = (fVarA.f() && fVarA.q()) ? fVarA.n() : Math.max(this.Q, fVarA.g);
            long jMax = this.Q;
            if (this.C) {
                for (d dVar2 : this.v) {
                    jMax = Math.max(jMax, dVar2.D());
                }
            }
            list = list3;
            j = jN;
            j2 = jMax;
        }
        this.m.a();
        this.d.f(k1Var, j, j2, list, this.D || !list.isEmpty(), this.m);
        androidx.media3.exoplayer.hls.c.b bVar = this.m;
        boolean z = bVar.b;
        c7.f fVar = bVar.a;
        Uri uri = bVar.c;
        if (z) {
            this.R = -9223372036854775807L;
            this.V = true;
            return true;
        }
        if (fVar == null) {
            if (uri != null) {
                this.c.h(uri);
            }
            return false;
        }
        if (E(fVar)) {
            f fVar2 = (f) fVar;
            J(fVar2);
            D(fVar2);
        }
        this.u = fVar;
        this.j.m(fVar, this, this.i.getMinimumLoadableRetryCount(fVar.c));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0114  */
    public boolean b0(r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j, boolean z) {
        boolean z2;
        m();
        int i = this.E;
        int i2 = 0;
        for (int i3 = 0; i3 < rVarArr.length; i3++) {
            i iVar = (i) b1VarArr[i3];
            if (iVar != null && (rVarArr[i3] == null || !zArr[i3])) {
                this.E--;
                iVar.c();
                b1VarArr[i3] = null;
            }
        }
        boolean z3 = z || (!this.T ? j == this.Q : i != 0);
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
                        iVar2.a();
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
            this.S = true;
            this.n.clear();
            if (this.j.i()) {
                if (this.C) {
                    d[] dVarArr = this.v;
                    int length = dVarArr.length;
                    while (i2 < length) {
                        dVarArr[i2].s();
                        i2++;
                    }
                }
                this.j.e();
            } else {
                Y();
            }
        } else {
            if (this.n.isEmpty() || Objects.equals(rVar, rVarM)) {
                z2 = z;
            } else {
                if (!this.T) {
                    long j2 = j < 0 ? -j : 0L;
                    f fVarA = A();
                    r rVar3 = rVar;
                    rVar3.d(j, j2, -9223372036854775807L, this.o, this.d.a(fVarA, j));
                    if (rVar3.getSelectedIndexInTrackGroup() == this.d.l().b(fVarA.d)) {
                        z2 = z;
                    }
                }
                this.S = true;
                z2 = true;
                z4 = true;
            }
            if (z4) {
                a0(j, z2);
                while (i2 < b1VarArr.length) {
                    if (b1VarArr[i2] != null) {
                        zArr2[i2] = true;
                    }
                    i2++;
                }
            }
        }
        i0(b1VarArr);
        this.T = true;
        return z4;
    }

    public void c0(DrmInitData drmInitData) {
        if (Objects.equals(this.Y, drmInitData)) {
            return;
        }
        this.Y = drmInitData;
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

    public void discardBuffer(long j, boolean z) {
        if (!this.C || F()) {
            return;
        }
        int length = this.v.length;
        for (int i = 0; i < length; i++) {
            this.v[i].r(j, z, this.N[i]);
        }
    }

    @Override // j7.s
    public void e(n0 n0Var) {
    }

    public void e0(boolean z) {
        this.d.x(z);
    }

    @Override // j7.s
    public void endTracks() {
        this.W = true;
        this.r.post(this.q);
    }

    public void f0(long j) {
        if (this.X != j) {
            this.X = j;
            for (d dVar : this.v) {
                dVar.c0(j);
            }
        }
    }

    public int g0(int i, long j) throws Throwable {
        if (F()) {
            return 0;
        }
        d dVar = this.v[i];
        int iH = dVar.H(j, this.V);
        f fVar = (f) k1.j(this.n, (Object) null);
        if (fVar != null && !fVar.q()) {
            iH = Math.min(iH, fVar.m(i) - dVar.F());
        }
        dVar.g0(iH);
        return iH;
    }

    @Override // b7.c1
    public long getBufferedPositionUs() {
        if (this.V) {
            return Long.MIN_VALUE;
        }
        if (F()) {
            return this.R;
        }
        long jMax = this.Q;
        f fVarA = A();
        if (!fVarA.f()) {
            if (this.n.size() > 1) {
                ArrayList<f> arrayList = this.n;
                fVarA = arrayList.get(arrayList.size() - 2);
            } else {
                fVarA = null;
            }
        }
        if (fVarA != null) {
            jMax = Math.max(jMax, fVarA.h);
        }
        if (this.C) {
            for (d dVar : this.v) {
                jMax = Math.max(jMax, dVar.C());
            }
        }
        return jMax;
    }

    @Override // b7.c1
    public long getNextLoadPositionUs() {
        if (F()) {
            return this.R;
        }
        if (this.V) {
            return Long.MIN_VALUE;
        }
        return A().h;
    }

    public l1 getTrackGroups() {
        m();
        return this.I;
    }

    @Override // b7.a1.d
    public void h(androidx.media3.common.a aVar) {
        this.r.post(this.p);
    }

    public void h0(int i) {
        m();
        com.google.common.base.s.s(this.K);
        int i2 = this.K[i];
        com.google.common.base.s.y(this.N[i2]);
        this.N[i2] = false;
    }

    @Override // b7.c1
    public boolean isLoading() {
        return this.j.i();
    }

    public void maybeThrowPrepareError() throws IOException {
        L();
        if (this.V && !this.D) {
            throw e6.w.a("Loading finished before preparation is complete.", null);
        }
    }

    public int o(int i) {
        m();
        com.google.common.base.s.s(this.K);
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

    @Override // f7.m.f
    public void onLoaderReleased() {
        for (d dVar : this.v) {
            dVar.V();
        }
    }

    public void r() {
        if (this.D) {
            return;
        }
        b(new androidx.media3.exoplayer.k1.b().f(this.Q).d());
    }

    @Override // b7.c1
    public void reevaluateBuffer(long j) {
        if (this.j.h() || F()) {
            return;
        }
        if (this.j.i()) {
            com.google.common.base.s.s(this.u);
            if (this.d.z(j, this.u, this.o)) {
                this.j.e();
                return;
            }
            return;
        }
        int size = this.o.size();
        while (size > 0 && this.d.d(this.o.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.o.size()) {
            w(size);
        }
        int i = this.d.i(j, this.o);
        if (i < this.n.size()) {
            w(i);
        }
    }

    @Override // j7.s
    public u0 track(int i, int i2) {
        u0 u0VarT;
        if (!h0.contains(Integer.valueOf(i2))) {
            int i3 = 0;
            while (true) {
                u0[] u0VarArr = this.v;
                if (i3 >= u0VarArr.length) {
                    u0VarT = null;
                    break;
                }
                if (this.w[i3] == i) {
                    u0VarT = u0VarArr[i3];
                    break;
                }
                i3++;
            }
        } else {
            u0VarT = B(i, i2);
        }
        if (u0VarT == null) {
            if (this.W) {
                return s(i, i2);
            }
            u0VarT = t(i, i2);
        }
        if (i2 != 5) {
            return u0VarT;
        }
        if (this.z == null) {
            this.z = new c(u0VarT, this.l);
        }
        return this.z;
    }
}
