package X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: ConstraintWidgetContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f extends l {

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private int f4878O0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    int f4882S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    int f4883T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    int f4884U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    int f4885V0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    Y.b f4876M0 = new Y.b(this);

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public Y.e f4877N0 = new Y.e(this);

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    protected Y.b.InterfaceC0061b f4879P0 = null;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private boolean f4880Q0 = false;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    protected U.d f4881R0 = new U.d();

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f4886W0 = 0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public int f4887X0 = 0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    c[] f4888Y0 = new c[4];

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    c[] f4889Z0 = new c[4];

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public boolean f4890a1 = false;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f4891b1 = false;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public boolean f4892c1 = false;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public int f4893d1 = 0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public int f4894e1 = 0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private int f4895f1 = 257;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public boolean f4896g1 = false;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private boolean f4897h1 = false;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f4898i1 = false;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    int f4899j1 = 0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private WeakReference<d> f4900k1 = null;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private WeakReference<d> f4901l1 = null;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private WeakReference<d> f4902m1 = null;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private WeakReference<d> f4903n1 = null;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    HashSet<e> f4904o1 = new HashSet<>();

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public Y.b.a f4905p1 = new Y.b.a();

    public static boolean O1(int i5, e eVar, Y.b.InterfaceC0061b interfaceC0061b, Y.b.a aVar, int i6) {
        int i7;
        int i8;
        if (interfaceC0061b == null) {
            return false;
        }
        if (eVar.T() == 8 || (eVar instanceof g) || (eVar instanceof a)) {
            aVar.f5171e = 0;
            aVar.f5172f = 0;
            return false;
        }
        aVar.f5167a = eVar.y();
        aVar.f5168b = eVar.R();
        aVar.f5169c = eVar.U();
        aVar.f5170d = eVar.v();
        aVar.f5175i = false;
        aVar.f5176j = i6;
        e.b bVar = aVar.f5167a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z4 = bVar == bVar2;
        boolean z5 = aVar.f5168b == bVar2;
        boolean z6 = z4 && eVar.f4824d0 > 0.0f;
        boolean z7 = z5 && eVar.f4824d0 > 0.0f;
        if (z4 && eVar.Y(0) && eVar.f4861w == 0 && !z6) {
            aVar.f5167a = e.b.WRAP_CONTENT;
            if (z5 && eVar.f4863x == 0) {
                aVar.f5167a = e.b.FIXED;
            }
            z4 = false;
        }
        if (z5 && eVar.Y(1) && eVar.f4863x == 0 && !z7) {
            aVar.f5168b = e.b.WRAP_CONTENT;
            if (z4 && eVar.f4861w == 0) {
                aVar.f5168b = e.b.FIXED;
            }
            z5 = false;
        }
        if (eVar.l0()) {
            aVar.f5167a = e.b.FIXED;
            z4 = false;
        }
        if (eVar.m0()) {
            aVar.f5168b = e.b.FIXED;
            z5 = false;
        }
        if (z6) {
            if (eVar.f4865y[0] == 4) {
                aVar.f5167a = e.b.FIXED;
            } else if (!z5) {
                e.b bVar3 = aVar.f5168b;
                e.b bVar4 = e.b.FIXED;
                if (bVar3 == bVar4) {
                    i8 = aVar.f5170d;
                } else {
                    aVar.f5167a = e.b.WRAP_CONTENT;
                    interfaceC0061b.b(eVar, aVar);
                    i8 = aVar.f5172f;
                }
                aVar.f5167a = bVar4;
                aVar.f5169c = (int) (eVar.t() * i8);
            }
        }
        if (z7) {
            if (eVar.f4865y[1] == 4) {
                aVar.f5168b = e.b.FIXED;
            } else if (!z4) {
                e.b bVar5 = aVar.f5167a;
                e.b bVar6 = e.b.FIXED;
                if (bVar5 == bVar6) {
                    i7 = aVar.f5169c;
                } else {
                    aVar.f5168b = e.b.WRAP_CONTENT;
                    interfaceC0061b.b(eVar, aVar);
                    i7 = aVar.f5171e;
                }
                aVar.f5168b = bVar6;
                if (eVar.u() == -1) {
                    aVar.f5170d = (int) (i7 / eVar.t());
                } else {
                    aVar.f5170d = (int) (eVar.t() * i7);
                }
            }
        }
        interfaceC0061b.b(eVar, aVar);
        eVar.h1(aVar.f5171e);
        eVar.I0(aVar.f5172f);
        eVar.H0(aVar.f5174h);
        eVar.x0(aVar.f5173g);
        aVar.f5176j = Y.b.a.f5164k;
        return aVar.f5175i;
    }

    private void Q1() {
        this.f4886W0 = 0;
        this.f4887X0 = 0;
    }

    private void u1(e eVar) {
        int i5 = this.f4886W0 + 1;
        c[] cVarArr = this.f4889Z0;
        if (i5 >= cVarArr.length) {
            this.f4889Z0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f4889Z0[this.f4886W0] = new c(eVar, 0, L1());
        this.f4886W0++;
    }

    private void x1(d dVar, U.i iVar) {
        this.f4881R0.h(iVar, this.f4881R0.q(dVar), 0, 5);
    }

    private void y1(d dVar, U.i iVar) {
        this.f4881R0.h(this.f4881R0.q(dVar), iVar, 0, 5);
    }

    private void z1(e eVar) {
        int i5 = this.f4887X0 + 1;
        c[] cVarArr = this.f4888Y0;
        if (i5 >= cVarArr.length) {
            this.f4888Y0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f4888Y0[this.f4887X0] = new c(eVar, 1, L1());
        this.f4887X0++;
    }

    void A1(d dVar) {
        WeakReference<d> weakReference = this.f4902m1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f4902m1.get().d()) {
            this.f4902m1 = new WeakReference<>(dVar);
        }
    }

    void B1(d dVar) {
        WeakReference<d> weakReference = this.f4900k1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f4900k1.get().d()) {
            this.f4900k1 = new WeakReference<>(dVar);
        }
    }

    public boolean C1(boolean z4) {
        return this.f4877N0.f(z4);
    }

    public boolean D1(boolean z4) {
        return this.f4877N0.g(z4);
    }

    public boolean E1(boolean z4, int i5) {
        return this.f4877N0.h(z4, i5);
    }

    public Y.b.InterfaceC0061b F1() {
        return this.f4879P0;
    }

    public int G1() {
        return this.f4895f1;
    }

    public U.d H1() {
        return this.f4881R0;
    }

    public void I1() {
        this.f4877N0.j();
    }

    public void J1() {
        this.f4877N0.k();
    }

    public boolean K1() {
        return this.f4898i1;
    }

    public boolean L1() {
        return this.f4880Q0;
    }

    @Override // X.e
    public void M(StringBuilder sb) {
        sb.append(this.f4845o + ":{\n");
        sb.append("  actualWidth:" + this.f4820b0);
        sb.append("\n");
        sb.append("  actualHeight:" + this.f4822c0);
        sb.append("\n");
        Iterator<e> it = o1().iterator();
        while (it.hasNext()) {
            it.next().M(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    public boolean M1() {
        return this.f4897h1;
    }

    public long N1(int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f4882S0 = i12;
        this.f4883T0 = i13;
        return this.f4876M0.d(this, i5, i12, i13, i6, i7, i8, i9, i10, i11);
    }

    public boolean P1(int i5) {
        return (this.f4895f1 & i5) == i5;
    }

    public void R1(Y.b.InterfaceC0061b interfaceC0061b) {
        this.f4879P0 = interfaceC0061b;
        this.f4877N0.n(interfaceC0061b);
    }

    public void S1(int i5) {
        this.f4895f1 = i5;
        U.d.f4371r = P1(512);
    }

    public void T1(int i5) {
        this.f4878O0 = i5;
    }

    public void U1(boolean z4) {
        this.f4880Q0 = z4;
    }

    public boolean V1(U.d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean zP1 = P1(64);
        n1(dVar, zP1);
        int size = this.f4931L0.size();
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            e eVar = this.f4931L0.get(i5);
            eVar.n1(dVar, zP1);
            if (eVar.a0()) {
                z4 = true;
            }
        }
        return z4;
    }

    public void W1() {
        this.f4876M0.e(this);
    }

    @Override // X.e
    public void m1(boolean z4, boolean z5) {
        super.m1(z4, z5);
        int size = this.f4931L0.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f4931L0.get(i5).m1(z4, z5);
        }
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
    @Override // X.l
    public void p1() {
        int i5;
        int i6;
        boolean z4;
        int i7;
        ?? r18;
        char c5;
        ?? T4;
        int i8;
        ?? V4;
        ?? r19;
        int iMax;
        ?? r110;
        ?? r13;
        int iMax2;
        ?? r111;
        ?? r14;
        int i9;
        ?? r112;
        ?? r15;
        ?? r16;
        e.b bVar;
        e.b bVar2;
        ?? r6;
        ?? r17;
        ?? r5;
        e.b bVar3;
        int i10 = 0;
        this.f4828f0 = 0;
        this.f4830g0 = 0;
        this.f4897h1 = false;
        this.f4898i1 = false;
        int size = this.f4931L0.size();
        int iMax3 = Math.max(0, U());
        int iMax4 = Math.max(0, v());
        e.b[] bVarArr = this.f4816Z;
        boolean z5 = true;
        e.b bVar4 = bVarArr[1];
        e.b bVar5 = bVarArr[0];
        if (this.f4878O0 == 0 && j.b(this.f4895f1, 1)) {
            Y.h.h(this, F1());
            for (int i11 = 0; i11 < size; i11++) {
                e eVar = this.f4931L0.get(i11);
                if (eVar.k0() && !(eVar instanceof g) && !(eVar instanceof a) && !(eVar instanceof k) && !eVar.j0()) {
                    e.b bVarS = eVar.s(0);
                    e.b bVarS2 = eVar.s(1);
                    e.b bVar6 = e.b.MATCH_CONSTRAINT;
                    if (bVarS != bVar6 || eVar.f4861w == 1 || bVarS2 != bVar6 || eVar.f4863x == 1) {
                        O1(0, eVar, this.f4879P0, new Y.b.a(), Y.b.a.f5164k);
                    }
                }
            }
        }
        char c6 = 2;
        if (size <= 2 || !((bVar5 == (bVar3 = e.b.WRAP_CONTENT) || bVar4 == bVar3) && j.b(this.f4895f1, 1024) && Y.i.c(this, F1()))) {
            i5 = iMax4;
            i6 = iMax3;
            z4 = false;
        } else {
            if (bVar5 == bVar3) {
                if (iMax3 >= U() || iMax3 <= 0) {
                    iMax3 = U();
                } else {
                    h1(iMax3);
                    this.f4897h1 = true;
                }
            }
            if (bVar4 == bVar3) {
                if (iMax4 >= v() || iMax4 <= 0) {
                    iMax4 = v();
                } else {
                    I0(iMax4);
                    this.f4898i1 = true;
                }
            }
            i5 = iMax4;
            i6 = iMax3;
            z4 = true;
        }
        boolean z6 = P1(64) || P1(128);
        U.d dVar = this.f4881R0;
        dVar.f4386h = false;
        dVar.f4387i = false;
        if (this.f4895f1 != 0 && z6) {
            dVar.f4387i = true;
        }
        ArrayList<e> arrayList = this.f4931L0;
        e.b bVarY = y();
        e.b bVar7 = e.b.WRAP_CONTENT;
        boolean z7 = bVarY == bVar7 || R() == bVar7;
        Q1();
        for (int i12 = 0; i12 < size; i12++) {
            e eVar2 = this.f4931L0.get(i12);
            if (eVar2 instanceof l) {
                ((l) eVar2).p1();
            }
        }
        boolean zP1 = P1(64);
        ?? r113 = z4;
        int i13 = 0;
        ?? r114 = 1;
        while (r114 != 0) {
            int i14 = i13 + 1;
            try {
                this.f4881R0.D();
                Q1();
                k(this.f4881R0);
                int i15 = i10;
                while (i15 < size) {
                    i7 = i10;
                    try {
                        c5 = c6;
                        try {
                            this.f4931L0.get(i15).k(this.f4881R0);
                            i15++;
                            i10 = i7;
                            c6 = c5;
                        } catch (Exception e5) {
                            e = e5;
                            r18 = z5;
                            T4 = r114;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            if (T4 != 0) {
                                V4 = V1(this.f4881R0, j.f4917a);
                            } else {
                                n1(this.f4881R0, zP1);
                                for (i8 = i7; i8 < size; i8++) {
                                    this.f4931L0.get(i8).n1(this.f4881R0, zP1);
                                }
                                V4 = i7;
                            }
                            if (z7) {
                                r19 = V4 == true ? 1 : 0;
                            } else {
                                r19 = V4 == true ? 1 : 0;
                            }
                            iMax = Math.max(this.f4842m0, U());
                            r13 = r113;
                            r110 = r19;
                            if (iMax > U()) {
                                h1(iMax);
                                this.f4816Z[i7] = e.b.FIXED;
                                ?? r115 = r18;
                                r110 = r115 == true ? 1 : 0;
                                r13 = r115;
                            }
                            iMax2 = Math.max(this.f4844n0, v());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > v()) {
                                I0(iMax2);
                                this.f4816Z[r18] = e.b.FIXED;
                                r17 = r18;
                                r111 = r17 == true ? 1 : 0;
                            }
                            if (r14 == 0) {
                                bVar = this.f4816Z[i7];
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
                                if (this.f4816Z[r6] == bVar2) {
                                    r14 = r17;
                                    i9 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                } else {
                                    r14 = r17;
                                    i9 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                }
                            } else {
                                r14 = r17;
                                i9 = 8;
                                r15 = r14;
                                r112 = r111;
                            }
                            if (i14 > i9) {
                                r16 = i7;
                            } else {
                                r16 = r112;
                            }
                            i13 = i14;
                            i10 = i7;
                            c6 = c5;
                            z5 = true;
                            r113 = r15;
                            r114 = r16;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        c5 = c6;
                    }
                }
                i7 = i10;
                c5 = c6;
                T4 = t1(this.f4881R0);
                WeakReference<d> weakReference = this.f4900k1;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z5;
                } else {
                    boolean z8 = z5;
                    try {
                        y1(this.f4900k1.get(), this.f4881R0.q(this.f4806P));
                        this.f4900k1 = null;
                        r18 = z8;
                    } catch (Exception e7) {
                        e = e7;
                        T4 = T4;
                        r18 = z8;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                    }
                }
                WeakReference<d> weakReference2 = this.f4902m1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    x1(this.f4902m1.get(), this.f4881R0.q(this.f4808R));
                    this.f4902m1 = null;
                }
                WeakReference<d> weakReference3 = this.f4901l1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    y1(this.f4901l1.get(), this.f4881R0.q(this.f4805O));
                    this.f4901l1 = null;
                }
                WeakReference<d> weakReference4 = this.f4903n1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    x1(this.f4903n1.get(), this.f4881R0.q(this.f4807Q));
                    this.f4903n1 = null;
                }
                if (T4 != 0) {
                    this.f4881R0.z();
                }
            } catch (Exception e8) {
                e = e8;
                i7 = i10;
                r18 = z5;
                c5 = c6;
                T4 = r114;
            }
            if (T4 != 0) {
                V4 = V1(this.f4881R0, j.f4917a);
            } else {
                n1(this.f4881R0, zP1);
                while (i8 < size) {
                    this.f4931L0.get(i8).n1(this.f4881R0, zP1);
                }
                V4 = i7;
            }
            if (z7 || i14 >= 8 || !j.f4917a[c5]) {
                r19 = V4 == true ? 1 : 0;
            } else {
                int i16 = i7;
                int iMax5 = i16;
                int iMax6 = iMax5;
                while (i16 < size) {
                    r5 = V4;
                    e eVar3 = this.f4931L0.get(i16);
                    iMax5 = Math.max(iMax5, eVar3.f4828f0 + eVar3.U());
                    iMax6 = Math.max(iMax6, eVar3.f4830g0 + eVar3.v());
                    i16++;
                    r5 = r5 == true ? 1 : 0;
                }
                r5 = V4;
                ?? r116 = r5;
                int iMax7 = Math.max(this.f4842m0, iMax5);
                int iMax8 = Math.max(this.f4844n0, iMax6);
                e.b bVar8 = e.b.WRAP_CONTENT;
                r113 = r113;
                r19 = r116;
                if (bVar5 == bVar8 && U() < iMax7) {
                    r113 = r113;
                    r19 = r116;
                    h1(iMax7);
                    this.f4816Z[i7] = bVar8;
                    ?? r117 = r18;
                    r19 = r117 == true ? 1 : 0;
                    r113 = r117;
                }
                if (bVar4 == bVar8 && v() < iMax8) {
                    I0(iMax8);
                    this.f4816Z[r18] = bVar8;
                    r113 = r18;
                    r19 = r113 == true ? 1 : 0;
                }
            }
            iMax = Math.max(this.f4842m0, U());
            r13 = r113;
            r110 = r19;
            if (iMax > U()) {
                h1(iMax);
                this.f4816Z[i7] = e.b.FIXED;
                ?? r118 = r18;
                r110 = r118 == true ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.f4844n0, v());
            r14 = r13;
            r111 = r110;
            if (iMax2 > v()) {
                I0(iMax2);
                this.f4816Z[r18] = e.b.FIXED;
                r17 = r18;
                r111 = r17 == true ? 1 : 0;
            }
            if (r14 == 0) {
                bVar = this.f4816Z[i7];
                bVar2 = e.b.WRAP_CONTENT;
                if (bVar == bVar2 || i6 <= 0 || U() <= i6) {
                    r14 = r17;
                    r6 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    ?? r7 = r18;
                    this.f4897h1 = r7;
                    this.f4816Z[i7] = e.b.FIXED;
                    h1(i6);
                    boolean z9 = r7 == true ? 1 : 0;
                    r111 = z9 ? 1 : 0;
                    r6 = r7;
                    r14 = z9;
                }
                if (this.f4816Z[r6] == bVar2 || i5 <= 0 || v() <= i5) {
                    r14 = r17;
                    i9 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.f4898i1 = r6;
                    this.f4816Z[r6] = e.b.FIXED;
                    I0(i5);
                    i9 = 8;
                    r15 = 1;
                    r112 = 1;
                }
            } else {
                r14 = r17;
                i9 = 8;
                r15 = r14;
                r112 = r111;
            }
            if (i14 > i9) {
                r16 = i7;
            } else {
                r16 = r112;
            }
            i13 = i14;
            i10 = i7;
            c6 = c5;
            z5 = true;
            r113 = r15;
            r114 = r16;
        }
        int i17 = i10;
        this.f4931L0 = arrayList;
        if (r113 != 0) {
            e.b[] bVarArr2 = this.f4816Z;
            bVarArr2[i17] = bVar5;
            bVarArr2[1] = bVar4;
        }
        t0(this.f4881R0.v());
    }

    @Override // X.l, X.e
    public void r0() {
        this.f4881R0.D();
        this.f4882S0 = 0;
        this.f4884U0 = 0;
        this.f4883T0 = 0;
        this.f4885V0 = 0;
        this.f4896g1 = false;
        super.r0();
    }

    void s1(e eVar, int i5) {
        if (i5 == 0) {
            u1(eVar);
        } else if (i5 == 1) {
            z1(eVar);
        }
    }

    public boolean t1(U.d dVar) {
        f fVar;
        U.d dVar2;
        boolean zP1 = P1(64);
        g(dVar, zP1);
        int size = this.f4931L0.size();
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            e eVar = this.f4931L0.get(i5);
            eVar.P0(0, false);
            eVar.P0(1, false);
            if (eVar instanceof a) {
                z4 = true;
            }
        }
        if (z4) {
            for (int i6 = 0; i6 < size; i6++) {
                e eVar2 = this.f4931L0.get(i6);
                if (eVar2 instanceof a) {
                    ((a) eVar2).v1();
                }
            }
        }
        this.f4904o1.clear();
        for (int i7 = 0; i7 < size; i7++) {
            e eVar3 = this.f4931L0.get(i7);
            if (eVar3.f()) {
                if (eVar3 instanceof k) {
                    this.f4904o1.add(eVar3);
                } else {
                    eVar3.g(dVar, zP1);
                }
            }
        }
        while (this.f4904o1.size() > 0) {
            int size2 = this.f4904o1.size();
            Iterator<e> it = this.f4904o1.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                if (kVar.r1(this.f4904o1)) {
                    kVar.g(dVar, zP1);
                    this.f4904o1.remove(kVar);
                    break;
                }
            }
            if (size2 == this.f4904o1.size()) {
                Iterator<e> it2 = this.f4904o1.iterator();
                while (it2.hasNext()) {
                    it2.next().g(dVar, zP1);
                }
                this.f4904o1.clear();
            }
        }
        if (U.d.f4371r) {
            HashSet<e> hashSet = new HashSet<>();
            for (int i8 = 0; i8 < size; i8++) {
                e eVar4 = this.f4931L0.get(i8);
                if (!eVar4.f()) {
                    hashSet.add(eVar4);
                }
            }
            fVar = this;
            dVar2 = dVar;
            fVar.e(this, dVar2, hashSet, y() == e.b.WRAP_CONTENT ? 0 : 1, false);
            for (e eVar5 : hashSet) {
                j.a(fVar, dVar2, eVar5);
                eVar5.g(dVar2, zP1);
            }
        } else {
            fVar = this;
            dVar2 = dVar;
            for (int i9 = 0; i9 < size; i9++) {
                e eVar6 = fVar.f4931L0.get(i9);
                if (eVar6 instanceof f) {
                    e.b[] bVarArr = eVar6.f4816Z;
                    e.b bVar = bVarArr[0];
                    e.b bVar2 = bVarArr[1];
                    e.b bVar3 = e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        eVar6.M0(e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.d1(e.b.FIXED);
                    }
                    eVar6.g(dVar2, zP1);
                    if (bVar == bVar3) {
                        eVar6.M0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.d1(bVar2);
                    }
                } else {
                    j.a(fVar, dVar2, eVar6);
                    if (!eVar6.f()) {
                        eVar6.g(dVar2, zP1);
                    }
                }
            }
        }
        if (fVar.f4886W0 > 0) {
            b.b(fVar, dVar2, null, 0);
        }
        if (fVar.f4887X0 > 0) {
            b.b(fVar, dVar2, null, 1);
        }
        return true;
    }

    public void v1(d dVar) {
        WeakReference<d> weakReference = this.f4903n1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f4903n1.get().d()) {
            this.f4903n1 = new WeakReference<>(dVar);
        }
    }

    public void w1(d dVar) {
        WeakReference<d> weakReference = this.f4901l1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f4901l1.get().d()) {
            this.f4901l1 = new WeakReference<>(dVar);
        }
    }
}
