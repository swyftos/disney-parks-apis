package a4;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class f extends n {
    private int Y0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    int f476c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    int f477d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    int f478e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    int f479f1;
    b4.b W0 = new b4.b(this);
    public b4.e X0 = new b4.e(this);
    protected b4.b.InterfaceC0143b Z0 = null;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private boolean f474a1 = false;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    protected x3.d f475b1 = new x3.d();

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f480g1 = 0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public int f481h1 = 0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    c[] f482i1 = new c[4];

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    c[] f483j1 = new c[4];

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public boolean f484k1 = false;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public boolean f485l1 = false;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public boolean f486m1 = false;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public int f487n1 = 0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public int f488o1 = 0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f489p1 = 257;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public boolean f490q1 = false;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private boolean f491r1 = false;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private boolean f492s1 = false;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    int f493t1 = 0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private WeakReference<d> f494u1 = null;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private WeakReference<d> f495v1 = null;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private WeakReference<d> f496w1 = null;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private WeakReference<d> f497x1 = null;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    HashSet<e> f498y1 = new HashSet<>();

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public b4.b.a f499z1 = new b4.b.a();

    private void B1(e eVar) {
        int i6 = this.f480g1 + 1;
        c[] cVarArr = this.f483j1;
        if (i6 >= cVarArr.length) {
            this.f483j1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f483j1[this.f480g1] = new c(eVar, 0, U1());
        this.f480g1++;
    }

    private void E1(d dVar, x3.i iVar) {
        this.f475b1.h(iVar, this.f475b1.q(dVar), 0, 5);
    }

    private void F1(d dVar, x3.i iVar) {
        this.f475b1.h(this.f475b1.q(dVar), iVar, 0, 5);
    }

    private void G1(e eVar) {
        int i6 = this.f481h1 + 1;
        c[] cVarArr = this.f482i1;
        if (i6 >= cVarArr.length) {
            this.f482i1 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f482i1[this.f481h1] = new c(eVar, 1, U1());
        this.f481h1++;
    }

    public static boolean X1(int i6, e eVar, b4.b.InterfaceC0143b interfaceC0143b, b4.b.a aVar, int i7) {
        int i8;
        int i9;
        if (interfaceC0143b == null) {
            return false;
        }
        if (eVar.X() == 8 || (eVar instanceof h) || (eVar instanceof a)) {
            aVar.f9959e = 0;
            aVar.f9960f = 0;
            return false;
        }
        aVar.f9955a = eVar.C();
        aVar.f9956b = eVar.V();
        aVar.f9957c = eVar.Y();
        aVar.f9958d = eVar.z();
        aVar.f9963i = false;
        aVar.f9964j = i7;
        e.b bVar = aVar.f9955a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z6 = bVar == bVar2;
        boolean z7 = aVar.f9956b == bVar2;
        boolean z8 = z6 && eVar.f431f0 > 0.0f;
        boolean z9 = z7 && eVar.f431f0 > 0.0f;
        if (z6 && eVar.c0(0) && eVar.f464w == 0 && !z8) {
            aVar.f9955a = e.b.WRAP_CONTENT;
            if (z7 && eVar.f466x == 0) {
                aVar.f9955a = e.b.FIXED;
            }
            z6 = false;
        }
        if (z7 && eVar.c0(1) && eVar.f466x == 0 && !z9) {
            aVar.f9956b = e.b.WRAP_CONTENT;
            if (z6 && eVar.f464w == 0) {
                aVar.f9956b = e.b.FIXED;
            }
            z7 = false;
        }
        if (eVar.p0()) {
            aVar.f9955a = e.b.FIXED;
            z6 = false;
        }
        if (eVar.q0()) {
            aVar.f9956b = e.b.FIXED;
            z7 = false;
        }
        if (z8) {
            if (eVar.f468y[0] == 4) {
                aVar.f9955a = e.b.FIXED;
            } else if (!z7) {
                e.b bVar3 = aVar.f9956b;
                e.b bVar4 = e.b.FIXED;
                if (bVar3 == bVar4) {
                    i9 = aVar.f9958d;
                } else {
                    aVar.f9955a = e.b.WRAP_CONTENT;
                    interfaceC0143b.a(eVar, aVar);
                    i9 = aVar.f9960f;
                }
                aVar.f9955a = bVar4;
                aVar.f9957c = (int) (eVar.x() * i9);
            }
        }
        if (z9) {
            if (eVar.f468y[1] == 4) {
                aVar.f9956b = e.b.FIXED;
            } else if (!z6) {
                e.b bVar5 = aVar.f9955a;
                e.b bVar6 = e.b.FIXED;
                if (bVar5 == bVar6) {
                    i8 = aVar.f9957c;
                } else {
                    aVar.f9956b = e.b.WRAP_CONTENT;
                    interfaceC0143b.a(eVar, aVar);
                    i8 = aVar.f9959e;
                }
                aVar.f9956b = bVar6;
                if (eVar.y() == -1) {
                    aVar.f9958d = (int) (i8 / eVar.x());
                } else {
                    aVar.f9958d = (int) (eVar.x() * i8);
                }
            }
        }
        interfaceC0143b.a(eVar, aVar);
        eVar.o1(aVar.f9959e);
        eVar.P0(aVar.f9960f);
        eVar.O0(aVar.f9962h);
        eVar.E0(aVar.f9961g);
        aVar.f9964j = b4.b.a.f9952k;
        return aVar.f9963i;
    }

    private void Z1() {
        this.f480g1 = 0;
        this.f481h1 = 0;
    }

    public boolean A1(x3.d dVar) {
        f fVar;
        x3.d dVar2;
        boolean zY1 = Y1(64);
        g(dVar, zY1);
        int size = this.V0.size();
        boolean z6 = false;
        for (int i6 = 0; i6 < size; i6++) {
            e eVar = this.V0.get(i6);
            eVar.W0(0, false);
            eVar.W0(1, false);
            if (eVar instanceof a) {
                z6 = true;
            }
        }
        if (z6) {
            for (int i7 = 0; i7 < size; i7++) {
                e eVar2 = this.V0.get(i7);
                if (eVar2 instanceof a) {
                    ((a) eVar2).C1();
                }
            }
        }
        this.f498y1.clear();
        for (int i8 = 0; i8 < size; i8++) {
            e eVar3 = this.V0.get(i8);
            if (eVar3.f()) {
                if (eVar3 instanceof m) {
                    this.f498y1.add(eVar3);
                } else {
                    eVar3.g(dVar, zY1);
                }
            }
        }
        while (this.f498y1.size() > 0) {
            int size2 = this.f498y1.size();
            Iterator<e> it = this.f498y1.iterator();
            while (it.hasNext()) {
                m mVar = (m) it.next();
                if (mVar.z1(this.f498y1)) {
                    mVar.g(dVar, zY1);
                    this.f498y1.remove(mVar);
                    break;
                }
            }
            if (size2 == this.f498y1.size()) {
                Iterator<e> it2 = this.f498y1.iterator();
                while (it2.hasNext()) {
                    it2.next().g(dVar, zY1);
                }
                this.f498y1.clear();
            }
        }
        if (x3.d.f22818r) {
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
                    e.b[] bVarArr = eVar6.f423b0;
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
        if (fVar.f480g1 > 0) {
            b.b(fVar, dVar2, null, 0);
        }
        if (fVar.f481h1 > 0) {
            b.b(fVar, dVar2, null, 1);
        }
        return true;
    }

    public void C1(d dVar) {
        WeakReference<d> weakReference = this.f497x1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f497x1.get().e()) {
            this.f497x1 = new WeakReference<>(dVar);
        }
    }

    public void D1(d dVar) {
        WeakReference<d> weakReference = this.f495v1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f495v1.get().e()) {
            this.f495v1 = new WeakReference<>(dVar);
        }
    }

    void H1(d dVar) {
        WeakReference<d> weakReference = this.f496w1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f496w1.get().e()) {
            this.f496w1 = new WeakReference<>(dVar);
        }
    }

    void I1(d dVar) {
        WeakReference<d> weakReference = this.f494u1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > this.f494u1.get().e()) {
            this.f494u1 = new WeakReference<>(dVar);
        }
    }

    public boolean J1(boolean z6) {
        return this.X0.f(z6);
    }

    public boolean K1(boolean z6) {
        return this.X0.g(z6);
    }

    public boolean L1(boolean z6, int i6) {
        return this.X0.h(z6, i6);
    }

    public void M1(x3.e eVar) {
        this.f475b1.v(eVar);
    }

    public b4.b.InterfaceC0143b N1() {
        return this.Z0;
    }

    public int O1() {
        return this.f489p1;
    }

    public x3.d P1() {
        return this.f475b1;
    }

    @Override // a4.e
    public void Q(StringBuilder sb) {
        sb.append(this.f448o + ":{\n");
        sb.append("  actualWidth:" + this.f427d0);
        sb.append("\n");
        sb.append("  actualHeight:" + this.f429e0);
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
        return this.f492s1;
    }

    public boolean U1() {
        return this.f474a1;
    }

    public boolean V1() {
        return this.f491r1;
    }

    public long W1(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f476c1 = i13;
        this.f477d1 = i14;
        return this.W0.d(this, i6, i13, i14, i7, i8, i9, i10, i11, i12);
    }

    public boolean Y1(int i6) {
        return (this.f489p1 & i6) == i6;
    }

    public void a2(b4.b.InterfaceC0143b interfaceC0143b) {
        this.Z0 = interfaceC0143b;
        this.X0.n(interfaceC0143b);
    }

    public void b2(int i6) {
        this.f489p1 = i6;
        x3.d.f22818r = Y1(512);
    }

    public void c2(int i6) {
        this.Y0 = i6;
    }

    public void d2(boolean z6) {
        this.f474a1 = z6;
    }

    public boolean e2(x3.d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean zY1 = Y1(64);
        u1(dVar, zY1);
        int size = this.V0.size();
        boolean z6 = false;
        for (int i6 = 0; i6 < size; i6++) {
            e eVar = this.V0.get(i6);
            eVar.u1(dVar, zY1);
            if (eVar.e0()) {
                z6 = true;
            }
        }
        return z6;
    }

    public void f2() {
        this.W0.e(this);
    }

    @Override // a4.e
    public void t1(boolean z6, boolean z7) {
        super.t1(z6, z7);
        int size = this.V0.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.V0.get(i6).t1(z6, z7);
        }
    }

    @Override // a4.n, a4.e
    public void v0() {
        this.f475b1.E();
        this.f476c1 = 0;
        this.f478e1 = 0;
        this.f477d1 = 0;
        this.f479f1 = 0;
        this.f490q1 = false;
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
    @Override // a4.n
    public void w1() {
        int i6;
        int i7;
        boolean z6;
        int i8;
        ?? r18;
        char c7;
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
        this.f435h0 = 0;
        this.f437i0 = 0;
        this.f491r1 = false;
        this.f492s1 = false;
        int size = this.V0.size();
        int iMax3 = Math.max(0, Y());
        int iMax4 = Math.max(0, z());
        e.b[] bVarArr = this.f423b0;
        boolean z7 = true;
        e.b bVar4 = bVarArr[1];
        e.b bVar5 = bVarArr[0];
        if (this.Y0 == 0 && k.b(this.f489p1, 1)) {
            b4.h.h(this, N1());
            for (int i12 = 0; i12 < size; i12++) {
                e eVar = this.V0.get(i12);
                if (eVar.o0() && !(eVar instanceof h) && !(eVar instanceof a) && !(eVar instanceof m) && !eVar.n0()) {
                    e.b bVarW = eVar.w(0);
                    e.b bVarW2 = eVar.w(1);
                    e.b bVar6 = e.b.MATCH_CONSTRAINT;
                    if (bVarW != bVar6 || eVar.f464w == 1 || bVarW2 != bVar6 || eVar.f466x == 1) {
                        X1(0, eVar, this.Z0, new b4.b.a(), b4.b.a.f9952k);
                    }
                }
            }
        }
        char c8 = 2;
        if (size <= 2 || !((bVar5 == (bVar3 = e.b.WRAP_CONTENT) || bVar4 == bVar3) && k.b(this.f489p1, 1024) && b4.i.c(this, N1()))) {
            i6 = iMax4;
            i7 = iMax3;
            z6 = false;
        } else {
            if (bVar5 == bVar3) {
                if (iMax3 >= Y() || iMax3 <= 0) {
                    iMax3 = Y();
                } else {
                    o1(iMax3);
                    this.f491r1 = true;
                }
            }
            if (bVar4 == bVar3) {
                if (iMax4 >= z() || iMax4 <= 0) {
                    iMax4 = z();
                } else {
                    P0(iMax4);
                    this.f492s1 = true;
                }
            }
            i6 = iMax4;
            i7 = iMax3;
            z6 = true;
        }
        boolean z8 = Y1(64) || Y1(128);
        x3.d dVar = this.f475b1;
        dVar.f22833h = false;
        dVar.f22834i = false;
        if (this.f489p1 != 0 && z8) {
            dVar.f22834i = true;
        }
        ArrayList<e> arrayList = this.V0;
        e.b bVarC = C();
        e.b bVar7 = e.b.WRAP_CONTENT;
        boolean z9 = bVarC == bVar7 || V() == bVar7;
        Z1();
        for (int i13 = 0; i13 < size; i13++) {
            e eVar2 = this.V0.get(i13);
            if (eVar2 instanceof n) {
                ((n) eVar2).w1();
            }
        }
        boolean zY1 = Y1(64);
        ?? r113 = z6;
        int i14 = 0;
        ?? r114 = 1;
        while (r114 != 0) {
            int i15 = i14 + 1;
            try {
                this.f475b1.E();
                Z1();
                o(this.f475b1);
                int i16 = i11;
                while (i16 < size) {
                    i8 = i11;
                    try {
                        c7 = c8;
                        try {
                            this.V0.get(i16).o(this.f475b1);
                            i16++;
                            i11 = i8;
                            c8 = c7;
                        } catch (Exception e7) {
                            e = e7;
                            r18 = z7;
                            A1 = r114;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            if (A1 != 0) {
                                E2 = e2(this.f475b1, k.f538a);
                            } else {
                                u1(this.f475b1, zY1);
                                for (i9 = i8; i9 < size; i9++) {
                                    this.V0.get(i9).u1(this.f475b1, zY1);
                                }
                                E2 = i8;
                            }
                            if (z9) {
                                r19 = E2 == true ? 1 : 0;
                            } else {
                                r19 = E2 == true ? 1 : 0;
                            }
                            iMax = Math.max(this.f449o0, Y());
                            r13 = r113;
                            r110 = r19;
                            if (iMax > Y()) {
                                o1(iMax);
                                this.f423b0[i8] = e.b.FIXED;
                                ?? r115 = r18;
                                r110 = r115 == true ? 1 : 0;
                                r13 = r115;
                            }
                            iMax2 = Math.max(this.f451p0, z());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > z()) {
                                P0(iMax2);
                                this.f423b0[r18] = e.b.FIXED;
                                r17 = r18;
                                r111 = r17 == true ? 1 : 0;
                            }
                            if (r14 == 0) {
                                bVar = this.f423b0[i8];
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
                                if (this.f423b0[r6] == bVar2) {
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
                            c8 = c7;
                            z7 = true;
                            r113 = r15;
                            r114 = r16;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        c7 = c8;
                    }
                }
                i8 = i11;
                c7 = c8;
                A1 = A1(this.f475b1);
                WeakReference<d> weakReference = this.f494u1;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z7;
                } else {
                    boolean z10 = z7;
                    try {
                        F1(this.f494u1.get(), this.f475b1.q(this.R));
                        this.f494u1 = null;
                        r18 = z10;
                    } catch (Exception e9) {
                        e = e9;
                        A1 = A1;
                        r18 = z10;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                    }
                }
                WeakReference<d> weakReference2 = this.f496w1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    E1(this.f496w1.get(), this.f475b1.q(this.T));
                    this.f496w1 = null;
                }
                WeakReference<d> weakReference3 = this.f495v1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    F1(this.f495v1.get(), this.f475b1.q(this.Q));
                    this.f495v1 = null;
                }
                WeakReference<d> weakReference4 = this.f497x1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    E1(this.f497x1.get(), this.f475b1.q(this.S));
                    this.f497x1 = null;
                }
                if (A1 != 0) {
                    this.f475b1.A();
                }
            } catch (Exception e10) {
                e = e10;
                i8 = i11;
                r18 = z7;
                c7 = c8;
                A1 = r114;
            }
            if (A1 != 0) {
                E2 = e2(this.f475b1, k.f538a);
            } else {
                u1(this.f475b1, zY1);
                while (i9 < size) {
                    this.V0.get(i9).u1(this.f475b1, zY1);
                }
                E2 = i8;
            }
            if (z9 || i15 >= 8 || !k.f538a[c7]) {
                r19 = E2 == true ? 1 : 0;
            } else {
                int i17 = i8;
                int iMax5 = i17;
                int iMax6 = iMax5;
                while (i17 < size) {
                    r7 = E2;
                    e eVar3 = this.V0.get(i17);
                    iMax5 = Math.max(iMax5, eVar3.f435h0 + eVar3.Y());
                    iMax6 = Math.max(iMax6, eVar3.f437i0 + eVar3.z());
                    i17++;
                    r7 = r7 == true ? 1 : 0;
                }
                r7 = E2;
                ?? r116 = r7;
                int iMax7 = Math.max(this.f449o0, iMax5);
                int iMax8 = Math.max(this.f451p0, iMax6);
                e.b bVar8 = e.b.WRAP_CONTENT;
                r113 = r113;
                r19 = r116;
                if (bVar5 == bVar8 && Y() < iMax7) {
                    r113 = r113;
                    r19 = r116;
                    o1(iMax7);
                    this.f423b0[i8] = bVar8;
                    ?? r117 = r18;
                    r19 = r117 == true ? 1 : 0;
                    r113 = r117;
                }
                if (bVar4 == bVar8 && z() < iMax8) {
                    P0(iMax8);
                    this.f423b0[r18] = bVar8;
                    r113 = r18;
                    r19 = r113 == true ? 1 : 0;
                }
            }
            iMax = Math.max(this.f449o0, Y());
            r13 = r113;
            r110 = r19;
            if (iMax > Y()) {
                o1(iMax);
                this.f423b0[i8] = e.b.FIXED;
                ?? r118 = r18;
                r110 = r118 == true ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.f451p0, z());
            r14 = r13;
            r111 = r110;
            if (iMax2 > z()) {
                P0(iMax2);
                this.f423b0[r18] = e.b.FIXED;
                r17 = r18;
                r111 = r17 == true ? 1 : 0;
            }
            if (r14 == 0) {
                bVar = this.f423b0[i8];
                bVar2 = e.b.WRAP_CONTENT;
                if (bVar == bVar2 || i7 <= 0 || Y() <= i7) {
                    r14 = r17;
                    r6 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    ?? r8 = r18;
                    this.f491r1 = r8;
                    this.f423b0[i8] = e.b.FIXED;
                    o1(i7);
                    boolean z11 = r8 == true ? 1 : 0;
                    r111 = z11 ? 1 : 0;
                    r6 = r8;
                    r14 = z11;
                }
                if (this.f423b0[r6] == bVar2 || i6 <= 0 || z() <= i6) {
                    r14 = r17;
                    i10 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.f492s1 = r6;
                    this.f423b0[r6] = e.b.FIXED;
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
            c8 = c7;
            z7 = true;
            r113 = r15;
            r114 = r16;
        }
        int i18 = i11;
        this.V0 = arrayList;
        if (r113 != 0) {
            e.b[] bVarArr2 = this.f423b0;
            bVarArr2[i18] = bVar5;
            bVarArr2[1] = bVar4;
        }
        z0(this.f475b1.w());
    }

    void z1(e eVar, int i6) {
        if (i6 == 0) {
            B1(eVar);
        } else if (i6 == 1) {
            G1(eVar);
        }
    }
}
