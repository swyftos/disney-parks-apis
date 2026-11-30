package e4;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class f extends n {
    private int Y0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    int f11025c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    int f11026d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    int f11027e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    int f11028f1;
    f4.b W0 = new f4.b(this);
    public f4.e X0 = new f4.e(this);
    protected f4.b.InterfaceC0152b Z0 = null;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private boolean f11023a1 = false;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected b4.d f11024b1 = new b4.d();

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f11029g1 = 0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public int f11030h1 = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    c[] f11031i1 = new c[4];

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    c[] f11032j1 = new c[4];

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public boolean f11033k1 = false;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public boolean f11034l1 = false;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public boolean f11035m1 = false;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public int f11036n1 = 0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public int f11037o1 = 0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f11038p1 = 257;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public boolean f11039q1 = false;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private boolean f11040r1 = false;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private boolean f11041s1 = false;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    int f11042t1 = 0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private WeakReference<d> f11043u1 = null;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private WeakReference<d> f11044v1 = null;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private WeakReference<d> f11045w1 = null;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private WeakReference<d> f11046x1 = null;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    HashSet<e> f11047y1 = new HashSet<>();

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public f4.b.a f11048z1 = new f4.b.a();

    private void B1(e eVar) {
        int i6 = this.f11029g1 + 1;
        c[] cVarArr = this.f11032j1;
        if (i6 >= cVarArr.length) {
            this.f11032j1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f11032j1[this.f11029g1] = new c(eVar, 0, U1());
        this.f11029g1++;
    }

    private void E1(d dVar, b4.i iVar) {
        this.f11024b1.h(iVar, this.f11024b1.q(dVar), 0, 5);
    }

    private void F1(d dVar, b4.i iVar) {
        this.f11024b1.h(this.f11024b1.q(dVar), iVar, 0, 5);
    }

    private void G1(e eVar) {
        int i6 = this.f11030h1 + 1;
        c[] cVarArr = this.f11031i1;
        if (i6 >= cVarArr.length) {
            this.f11031i1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f11031i1[this.f11030h1] = new c(eVar, 1, U1());
        this.f11030h1++;
    }

    public static boolean X1(int i6, e eVar, f4.b.InterfaceC0152b interfaceC0152b, f4.b.a aVar, int i7) {
        int i8;
        int i9;
        if (interfaceC0152b == null) {
            return false;
        }
        if (eVar.X() == 8 || (eVar instanceof h) || (eVar instanceof a)) {
            aVar.f11194e = 0;
            aVar.f11195f = 0;
            return false;
        }
        aVar.f11190a = eVar.C();
        aVar.f11191b = eVar.V();
        aVar.f11192c = eVar.Y();
        aVar.f11193d = eVar.z();
        aVar.f11198i = false;
        aVar.f11199j = i7;
        e.b bVar = aVar.f11190a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z5 = bVar == bVar2;
        boolean z6 = aVar.f11191b == bVar2;
        boolean z7 = z5 && eVar.f10980f0 > 0.0f;
        boolean z8 = z6 && eVar.f10980f0 > 0.0f;
        if (z5 && eVar.c0(0) && eVar.f11013w == 0 && !z7) {
            aVar.f11190a = e.b.WRAP_CONTENT;
            if (z6 && eVar.f11015x == 0) {
                aVar.f11190a = e.b.FIXED;
            }
            z5 = false;
        }
        if (z6 && eVar.c0(1) && eVar.f11015x == 0 && !z8) {
            aVar.f11191b = e.b.WRAP_CONTENT;
            if (z5 && eVar.f11013w == 0) {
                aVar.f11191b = e.b.FIXED;
            }
            z6 = false;
        }
        if (eVar.p0()) {
            aVar.f11190a = e.b.FIXED;
            z5 = false;
        }
        if (eVar.q0()) {
            aVar.f11191b = e.b.FIXED;
            z6 = false;
        }
        if (z7) {
            if (eVar.f11017y[0] == 4) {
                aVar.f11190a = e.b.FIXED;
            } else if (!z6) {
                e.b bVar3 = aVar.f11191b;
                e.b bVar4 = e.b.FIXED;
                if (bVar3 == bVar4) {
                    i9 = aVar.f11193d;
                } else {
                    aVar.f11190a = e.b.WRAP_CONTENT;
                    interfaceC0152b.b(eVar, aVar);
                    i9 = aVar.f11195f;
                }
                aVar.f11190a = bVar4;
                aVar.f11192c = (int) (eVar.x() * i9);
            }
        }
        if (z8) {
            if (eVar.f11017y[1] == 4) {
                aVar.f11191b = e.b.FIXED;
            } else if (!z5) {
                e.b bVar5 = aVar.f11190a;
                e.b bVar6 = e.b.FIXED;
                if (bVar5 == bVar6) {
                    i8 = aVar.f11192c;
                } else {
                    aVar.f11191b = e.b.WRAP_CONTENT;
                    interfaceC0152b.b(eVar, aVar);
                    i8 = aVar.f11194e;
                }
                aVar.f11191b = bVar6;
                if (eVar.y() == -1) {
                    aVar.f11193d = (int) (i8 / eVar.x());
                } else {
                    aVar.f11193d = (int) (eVar.x() * i8);
                }
            }
        }
        interfaceC0152b.b(eVar, aVar);
        eVar.o1(aVar.f11194e);
        eVar.P0(aVar.f11195f);
        eVar.O0(aVar.f11197h);
        eVar.E0(aVar.f11196g);
        aVar.f11199j = f4.b.a.f11187k;
        return aVar.f11198i;
    }

    private void Z1() {
        this.f11029g1 = 0;
        this.f11030h1 = 0;
    }

    public boolean A1(b4.d dVar) {
        f fVar;
        b4.d dVar2;
        boolean zY1 = Y1(64);
        g(dVar, zY1);
        int size = this.V0.size();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            e eVar = this.V0.get(i6);
            eVar.W0(0, false);
            eVar.W0(1, false);
            if (eVar instanceof a) {
                z5 = true;
            }
        }
        if (z5) {
            for (int i7 = 0; i7 < size; i7++) {
                e eVar2 = this.V0.get(i7);
                if (eVar2 instanceof a) {
                    ((a) eVar2).C1();
                }
            }
        }
        this.f11047y1.clear();
        for (int i8 = 0; i8 < size; i8++) {
            e eVar3 = this.V0.get(i8);
            if (eVar3.f()) {
                if (eVar3 instanceof m) {
                    this.f11047y1.add(eVar3);
                } else {
                    eVar3.g(dVar, zY1);
                }
            }
        }
        while (this.f11047y1.size() > 0) {
            int size2 = this.f11047y1.size();
            Iterator<e> it = this.f11047y1.iterator();
            while (it.hasNext()) {
                m mVar = (m) it.next();
                if (mVar.z1(this.f11047y1)) {
                    mVar.g(dVar, zY1);
                    this.f11047y1.remove(mVar);
                    break;
                }
            }
            if (size2 == this.f11047y1.size()) {
                Iterator<e> it2 = this.f11047y1.iterator();
                while (it2.hasNext()) {
                    it2.next().g(dVar, zY1);
                }
                this.f11047y1.clear();
            }
        }
        if (b4.d.f8255r) {
            HashSet<e> hashSet = new HashSet<>();
            for (int i9 = 0; i9 < size; i9++) {
                e eVar4 = this.V0.get(i9);
                if (!eVar4.f()) {
                    hashSet.add(eVar4);
                }
            }
            fVar = this;
            dVar2 = dVar;
            fVar.e(this, dVar2, hashSet, C() == e.b.WRAP_CONTENT ? 0 : 1, false);
            for (e eVar5 : hashSet) {
                k.a(fVar, dVar2, eVar5);
                eVar5.g(dVar2, zY1);
            }
        } else {
            fVar = this;
            dVar2 = dVar;
            for (int i10 = 0; i10 < size; i10++) {
                e eVar6 = fVar.V0.get(i10);
                if (eVar6 instanceof f) {
                    e.b[] bVarArr = eVar6.f10972b0;
                    e.b bVar = bVarArr[0];
                    e.b bVar2 = bVarArr[1];
                    e.b bVar3 = e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        eVar6.T0(e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.k1(e.b.FIXED);
                    }
                    eVar6.g(dVar2, zY1);
                    if (bVar == bVar3) {
                        eVar6.T0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.k1(bVar2);
                    }
                } else {
                    k.a(fVar, dVar2, eVar6);
                    if (!eVar6.f()) {
                        eVar6.g(dVar2, zY1);
                    }
                }
            }
        }
        if (fVar.f11029g1 > 0) {
            b.b(fVar, dVar2, null, 0);
        }
        if (fVar.f11030h1 > 0) {
            b.b(fVar, dVar2, null, 1);
        }
        return true;
    }

    public void C1(d dVar) {
        WeakReference<d> weakReference = this.f11046x1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f11046x1.get().e()) {
            this.f11046x1 = new WeakReference<>(dVar);
        }
    }

    public void D1(d dVar) {
        WeakReference<d> weakReference = this.f11044v1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f11044v1.get().e()) {
            this.f11044v1 = new WeakReference<>(dVar);
        }
    }

    void H1(d dVar) {
        WeakReference<d> weakReference = this.f11045w1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f11045w1.get().e()) {
            this.f11045w1 = new WeakReference<>(dVar);
        }
    }

    void I1(d dVar) {
        WeakReference<d> weakReference = this.f11043u1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f11043u1.get().e()) {
            this.f11043u1 = new WeakReference<>(dVar);
        }
    }

    public boolean J1(boolean z5) {
        return this.X0.f(z5);
    }

    public boolean K1(boolean z5) {
        return this.X0.g(z5);
    }

    public boolean L1(boolean z5, int i6) {
        return this.X0.h(z5, i6);
    }

    public void M1(b4.e eVar) {
        this.f11024b1.v(eVar);
    }

    public f4.b.InterfaceC0152b N1() {
        return this.Z0;
    }

    public int O1() {
        return this.f11038p1;
    }

    public b4.d P1() {
        return this.f11024b1;
    }

    @Override // e4.e
    public void Q(StringBuilder sb) {
        sb.append(this.f10997o + ":{\n");
        sb.append("  actualWidth:" + this.f10976d0);
        sb.append("\n");
        sb.append("  actualHeight:" + this.f10978e0);
        sb.append("\n");
        Iterator<e> it = v1().iterator();
        while (it.hasNext()) {
            it.next().Q(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    public boolean Q1() {
        return false;
    }

    public void R1() {
        this.X0.j();
    }

    public void S1() {
        this.X0.k();
    }

    public boolean T1() {
        return this.f11041s1;
    }

    public boolean U1() {
        return this.f11023a1;
    }

    public boolean V1() {
        return this.f11040r1;
    }

    public long W1(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f11025c1 = i13;
        this.f11026d1 = i14;
        return this.W0.d(this, i6, i13, i14, i7, i8, i9, i10, i11, i12);
    }

    public boolean Y1(int i6) {
        return (this.f11038p1 & i6) == i6;
    }

    public void a2(f4.b.InterfaceC0152b interfaceC0152b) {
        this.Z0 = interfaceC0152b;
        this.X0.n(interfaceC0152b);
    }

    public void b2(int i6) {
        this.f11038p1 = i6;
        b4.d.f8255r = Y1(512);
    }

    public void c2(int i6) {
        this.Y0 = i6;
    }

    public void d2(boolean z5) {
        this.f11023a1 = z5;
    }

    public boolean e2(b4.d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean zY1 = Y1(64);
        u1(dVar, zY1);
        int size = this.V0.size();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            e eVar = this.V0.get(i6);
            eVar.u1(dVar, zY1);
            if (eVar.e0()) {
                z5 = true;
            }
        }
        return z5;
    }

    public void f2() {
        this.W0.e(this);
    }

    @Override // e4.e
    public void t1(boolean z5, boolean z6) {
        super.t1(z5, z6);
        int size = this.V0.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.V0.get(i6).t1(z5, z6);
        }
    }

    @Override // e4.n, e4.e
    public void v0() {
        this.f11024b1.E();
        this.f11025c1 = 0;
        this.f11027e1 = 0;
        this.f11026d1 = 0;
        this.f11028f1 = 0;
        this.f11039q1 = false;
        super.v0();
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0214  */
    /* JADX WARN: Code duplicated, block: B:122:0x021d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0226 A[LOOP:5: B:123:0x0224->B:124:0x0226, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:157:0x0308  */
    /* JADX WARN: Code duplicated, block: B:164:0x0329 A[PHI: r13 r19
  0x0329: PHI (r13v9 ??) = (r13v8 ??), (r13v11 ??), (r13v11 ??), (r13v11 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]
  0x0329: PHI (r19v4 ??) = (r19v3 ??), (r19v6 ??), (r19v6 ??), (r19v6 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:166:0x032d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0330  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // e4.n
    public void w1() {
        int i6;
        int i7;
        boolean z5;
        int i8;
        ?? r18;
        char c6;
        ?? A1;
        int i9;
        ?? E2;
        ?? r19;
        int iMax;
        ?? r110;
        ?? r13;
        int iMax2;
        ?? r111;
        ?? r14;
        int i10;
        ?? r112;
        ?? r15;
        ?? r16;
        e.b bVar;
        e.b bVar2;
        ?? r6;
        ?? r17;
        ?? r7;
        e.b bVar3;
        int i11 = 0;
        this.f10984h0 = 0;
        this.f10986i0 = 0;
        this.f11040r1 = false;
        this.f11041s1 = false;
        int size = this.V0.size();
        int iMax3 = Math.max(0, Y());
        int iMax4 = Math.max(0, z());
        e.b[] bVarArr = this.f10972b0;
        boolean z6 = true;
        e.b bVar4 = bVarArr[1];
        e.b bVar5 = bVarArr[0];
        if (this.Y0 == 0 && k.b(this.f11038p1, 1)) {
            f4.h.h(this, N1());
            for (int i12 = 0; i12 < size; i12++) {
                e eVar = this.V0.get(i12);
                if (eVar.o0() && !(eVar instanceof h) && !(eVar instanceof a) && !(eVar instanceof m) && !eVar.n0()) {
                    e.b bVarW = eVar.w(0);
                    e.b bVarW2 = eVar.w(1);
                    e.b bVar6 = e.b.MATCH_CONSTRAINT;
                    if (bVarW != bVar6 || eVar.f11013w == 1 || bVarW2 != bVar6 || eVar.f11015x == 1) {
                        X1(0, eVar, this.Z0, new f4.b.a(), f4.b.a.f11187k);
                    }
                }
            }
        }
        char c7 = 2;
        if (size <= 2 || !((bVar5 == (bVar3 = e.b.WRAP_CONTENT) || bVar4 == bVar3) && k.b(this.f11038p1, 1024) && f4.i.c(this, N1()))) {
            i6 = iMax4;
            i7 = iMax3;
            z5 = false;
        } else {
            if (bVar5 == bVar3) {
                if (iMax3 >= Y() || iMax3 <= 0) {
                    iMax3 = Y();
                } else {
                    o1(iMax3);
                    this.f11040r1 = true;
                }
            }
            if (bVar4 == bVar3) {
                if (iMax4 >= z() || iMax4 <= 0) {
                    iMax4 = z();
                } else {
                    P0(iMax4);
                    this.f11041s1 = true;
                }
            }
            i6 = iMax4;
            i7 = iMax3;
            z5 = true;
        }
        boolean z7 = Y1(64) || Y1(128);
        b4.d dVar = this.f11024b1;
        dVar.f8270h = false;
        dVar.f8271i = false;
        if (this.f11038p1 != 0 && z7) {
            dVar.f8271i = true;
        }
        ArrayList<e> arrayList = this.V0;
        e.b bVarC = C();
        e.b bVar7 = e.b.WRAP_CONTENT;
        boolean z8 = bVarC == bVar7 || V() == bVar7;
        Z1();
        for (int i13 = 0; i13 < size; i13++) {
            e eVar2 = this.V0.get(i13);
            if (eVar2 instanceof n) {
                ((n) eVar2).w1();
            }
        }
        boolean zY1 = Y1(64);
        ?? r113 = z5;
        int i14 = 0;
        ?? r114 = 1;
        while (r114 != 0) {
            int i15 = i14 + 1;
            try {
                this.f11024b1.E();
                Z1();
                o(this.f11024b1);
                int i16 = i11;
                while (i16 < size) {
                    i8 = i11;
                    try {
                        c6 = c7;
                        try {
                            this.V0.get(i16).o(this.f11024b1);
                            i16++;
                            i11 = i8;
                            c7 = c6;
                        } catch (Exception e6) {
                            e = e6;
                            r18 = z6;
                            A1 = r114;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            if (A1 != 0) {
                                E2 = e2(this.f11024b1, k.f11087a);
                            } else {
                                u1(this.f11024b1, zY1);
                                for (i9 = i8; i9 < size; i9++) {
                                    this.V0.get(i9).u1(this.f11024b1, zY1);
                                }
                                E2 = i8;
                            }
                            if (z8) {
                                r19 = E2 == true ? 1 : 0;
                            } else {
                                r19 = E2 == true ? 1 : 0;
                            }
                            iMax = Math.max(this.f10998o0, Y());
                            r13 = r113;
                            r110 = r19;
                            if (iMax > Y()) {
                                o1(iMax);
                                this.f10972b0[i8] = e.b.FIXED;
                                ?? r115 = r18;
                                r110 = r115 == true ? 1 : 0;
                                r13 = r115;
                            }
                            iMax2 = Math.max(this.f11000p0, z());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > z()) {
                                P0(iMax2);
                                this.f10972b0[r18] = e.b.FIXED;
                                r17 = r18;
                                r111 = r17 == true ? 1 : 0;
                            }
                            if (r14 == 0) {
                                bVar = this.f10972b0[i8];
                                bVar2 = e.b.WRAP_CONTENT;
                                if (bVar == bVar2) {
                                    r14 = r17;
                                    r6 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                } else {
                                    r14 = r17;
                                    r6 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                }
                                if (this.f10972b0[r6] == bVar2) {
                                    r14 = r17;
                                    i10 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                } else {
                                    r14 = r17;
                                    i10 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                }
                            } else {
                                r14 = r17;
                                i10 = 8;
                                r15 = r14;
                                r112 = r111;
                            }
                            if (i15 > i10) {
                                r16 = i8;
                            } else {
                                r16 = r112;
                            }
                            i14 = i15;
                            i11 = i8;
                            c7 = c6;
                            z6 = true;
                            r113 = r15;
                            r114 = r16;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        c6 = c7;
                    }
                }
                i8 = i11;
                c6 = c7;
                A1 = A1(this.f11024b1);
                WeakReference<d> weakReference = this.f11043u1;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z6;
                } else {
                    boolean z9 = z6;
                    try {
                        F1(this.f11043u1.get(), this.f11024b1.q(this.R));
                        this.f11043u1 = null;
                        r18 = z9;
                    } catch (Exception e8) {
                        e = e8;
                        A1 = A1;
                        r18 = z9;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                    }
                }
                WeakReference<d> weakReference2 = this.f11045w1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    E1(this.f11045w1.get(), this.f11024b1.q(this.T));
                    this.f11045w1 = null;
                }
                WeakReference<d> weakReference3 = this.f11044v1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    F1(this.f11044v1.get(), this.f11024b1.q(this.Q));
                    this.f11044v1 = null;
                }
                WeakReference<d> weakReference4 = this.f11046x1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    E1(this.f11046x1.get(), this.f11024b1.q(this.S));
                    this.f11046x1 = null;
                }
                if (A1 != 0) {
                    this.f11024b1.A();
                }
            } catch (Exception e9) {
                e = e9;
                i8 = i11;
                r18 = z6;
                c6 = c7;
                A1 = r114;
            }
            if (A1 != 0) {
                E2 = e2(this.f11024b1, k.f11087a);
            } else {
                u1(this.f11024b1, zY1);
                while (i9 < size) {
                    this.V0.get(i9).u1(this.f11024b1, zY1);
                }
                E2 = i8;
            }
            if (z8 || i15 >= 8 || !k.f11087a[c6]) {
                r19 = E2 == true ? 1 : 0;
            } else {
                int i17 = i8;
                int iMax5 = i17;
                int iMax6 = iMax5;
                while (i17 < size) {
                    r7 = E2;
                    e eVar3 = this.V0.get(i17);
                    iMax5 = Math.max(iMax5, eVar3.f10984h0 + eVar3.Y());
                    iMax6 = Math.max(iMax6, eVar3.f10986i0 + eVar3.z());
                    i17++;
                    r7 = r7 == true ? 1 : 0;
                }
                r7 = E2;
                ?? r116 = r7;
                int iMax7 = Math.max(this.f10998o0, iMax5);
                int iMax8 = Math.max(this.f11000p0, iMax6);
                e.b bVar8 = e.b.WRAP_CONTENT;
                r113 = r113;
                r19 = r116;
                if (bVar5 == bVar8 && Y() < iMax7) {
                    r113 = r113;
                    r19 = r116;
                    o1(iMax7);
                    this.f10972b0[i8] = bVar8;
                    ?? r117 = r18;
                    r19 = r117 == true ? 1 : 0;
                    r113 = r117;
                }
                if (bVar4 == bVar8 && z() < iMax8) {
                    P0(iMax8);
                    this.f10972b0[r18] = bVar8;
                    r113 = r18;
                    r19 = r113 == true ? 1 : 0;
                }
            }
            iMax = Math.max(this.f10998o0, Y());
            r13 = r113;
            r110 = r19;
            if (iMax > Y()) {
                o1(iMax);
                this.f10972b0[i8] = e.b.FIXED;
                ?? r118 = r18;
                r110 = r118 == true ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.f11000p0, z());
            r14 = r13;
            r111 = r110;
            if (iMax2 > z()) {
                P0(iMax2);
                this.f10972b0[r18] = e.b.FIXED;
                r17 = r18;
                r111 = r17 == true ? 1 : 0;
            }
            if (r14 == 0) {
                bVar = this.f10972b0[i8];
                bVar2 = e.b.WRAP_CONTENT;
                if (bVar == bVar2 || i7 <= 0 || Y() <= i7) {
                    r14 = r17;
                    r6 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    ?? r8 = r18;
                    this.f11040r1 = r8;
                    this.f10972b0[i8] = e.b.FIXED;
                    o1(i7);
                    boolean z10 = r8 == true ? 1 : 0;
                    r111 = z10 ? 1 : 0;
                    r6 = r8;
                    r14 = z10;
                }
                if (this.f10972b0[r6] == bVar2 || i6 <= 0 || z() <= i6) {
                    r14 = r17;
                    i10 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.f11041s1 = r6;
                    this.f10972b0[r6] = e.b.FIXED;
                    P0(i6);
                    i10 = 8;
                    r15 = 1;
                    r112 = 1;
                }
            } else {
                r14 = r17;
                i10 = 8;
                r15 = r14;
                r112 = r111;
            }
            if (i15 > i10) {
                r16 = i8;
            } else {
                r16 = r112;
            }
            i14 = i15;
            i11 = i8;
            c7 = c6;
            z6 = true;
            r113 = r15;
            r114 = r16;
        }
        int i18 = i11;
        this.V0 = arrayList;
        if (r113 != 0) {
            e.b[] bVarArr2 = this.f10972b0;
            bVarArr2[i18] = bVar5;
            bVarArr2[1] = bVar4;
        }
        z0(this.f11024b1.w());
    }

    void z1(e eVar, int i6) {
        if (i6 == 0) {
            B1(eVar);
        } else if (i6 == 1) {
            G1(eVar);
        }
    }
}
