package X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: ConstraintWidgetContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f extends l {

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private int f12960O0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    int f12964S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    int f12965T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    int f12966U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    int f12967V0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    Y.b f12958M0 = new Y.b(this);

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public Y.e f12959N0 = new Y.e(this);

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    protected Y.b.InterfaceC0151b f12961P0 = null;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private boolean f12962Q0 = false;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    protected U.d f12963R0 = new U.d();

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f12968W0 = 0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public int f12969X0 = 0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    c[] f12970Y0 = new c[4];

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    c[] f12971Z0 = new c[4];

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public boolean f12972a1 = false;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f12973b1 = false;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public boolean f12974c1 = false;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public int f12975d1 = 0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public int f12976e1 = 0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private int f12977f1 = 257;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public boolean f12978g1 = false;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private boolean f12979h1 = false;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f12980i1 = false;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    int f12981j1 = 0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private WeakReference<d> f12982k1 = null;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private WeakReference<d> f12983l1 = null;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private WeakReference<d> f12984m1 = null;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private WeakReference<d> f12985n1 = null;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    HashSet<e> f12986o1 = new HashSet<>();

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public Y.b.a f12987p1 = new Y.b.a();

    public static boolean O1(int i10, e eVar, Y.b.InterfaceC0151b interfaceC0151b, Y.b.a aVar, int i11) {
        int i12;
        int i13;
        if (interfaceC0151b == null) {
            return false;
        }
        if (eVar.T() == 8 || (eVar instanceof g) || (eVar instanceof a)) {
            aVar.f13466e = 0;
            aVar.f13467f = 0;
            return false;
        }
        aVar.f13462a = eVar.y();
        aVar.f13463b = eVar.R();
        aVar.f13464c = eVar.U();
        aVar.f13465d = eVar.v();
        aVar.f13470i = false;
        aVar.f13471j = i11;
        e.b bVar = aVar.f13462a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar == bVar2;
        boolean z11 = aVar.f13463b == bVar2;
        boolean z12 = z10 && eVar.f12906d0 > 0.0f;
        boolean z13 = z11 && eVar.f12906d0 > 0.0f;
        if (z10 && eVar.Y(0) && eVar.f12943w == 0 && !z12) {
            aVar.f13462a = e.b.WRAP_CONTENT;
            if (z11 && eVar.f12945x == 0) {
                aVar.f13462a = e.b.FIXED;
            }
            z10 = false;
        }
        if (z11 && eVar.Y(1) && eVar.f12945x == 0 && !z13) {
            aVar.f13463b = e.b.WRAP_CONTENT;
            if (z10 && eVar.f12943w == 0) {
                aVar.f13463b = e.b.FIXED;
            }
            z11 = false;
        }
        if (eVar.l0()) {
            aVar.f13462a = e.b.FIXED;
            z10 = false;
        }
        if (eVar.m0()) {
            aVar.f13463b = e.b.FIXED;
            z11 = false;
        }
        if (z12) {
            if (eVar.f12947y[0] == 4) {
                aVar.f13462a = e.b.FIXED;
            } else if (!z11) {
                e.b bVar3 = aVar.f13463b;
                e.b bVar4 = e.b.FIXED;
                if (bVar3 == bVar4) {
                    i13 = aVar.f13465d;
                } else {
                    aVar.f13462a = e.b.WRAP_CONTENT;
                    interfaceC0151b.b(eVar, aVar);
                    i13 = aVar.f13467f;
                }
                aVar.f13462a = bVar4;
                aVar.f13464c = (int) (eVar.t() * i13);
            }
        }
        if (z13) {
            if (eVar.f12947y[1] == 4) {
                aVar.f13463b = e.b.FIXED;
            } else if (!z10) {
                e.b bVar5 = aVar.f13462a;
                e.b bVar6 = e.b.FIXED;
                if (bVar5 == bVar6) {
                    i12 = aVar.f13464c;
                } else {
                    aVar.f13463b = e.b.WRAP_CONTENT;
                    interfaceC0151b.b(eVar, aVar);
                    i12 = aVar.f13466e;
                }
                aVar.f13463b = bVar6;
                if (eVar.u() == -1) {
                    aVar.f13465d = (int) (i12 / eVar.t());
                } else {
                    aVar.f13465d = (int) (eVar.t() * i12);
                }
            }
        }
        interfaceC0151b.b(eVar, aVar);
        eVar.h1(aVar.f13466e);
        eVar.I0(aVar.f13467f);
        eVar.H0(aVar.f13469h);
        eVar.x0(aVar.f13468g);
        aVar.f13471j = Y.b.a.f13459k;
        return aVar.f13470i;
    }

    private void Q1() {
        this.f12968W0 = 0;
        this.f12969X0 = 0;
    }

    private void u1(e eVar) {
        int i10 = this.f12968W0 + 1;
        c[] cVarArr = this.f12971Z0;
        if (i10 >= cVarArr.length) {
            this.f12971Z0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f12971Z0[this.f12968W0] = new c(eVar, 0, L1());
        this.f12968W0++;
    }

    private void x1(d dVar, U.i iVar) {
        this.f12963R0.h(iVar, this.f12963R0.q(dVar), 0, 5);
    }

    private void y1(d dVar, U.i iVar) {
        this.f12963R0.h(this.f12963R0.q(dVar), iVar, 0, 5);
    }

    private void z1(e eVar) {
        int i10 = this.f12969X0 + 1;
        c[] cVarArr = this.f12970Y0;
        if (i10 >= cVarArr.length) {
            this.f12970Y0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f12970Y0[this.f12969X0] = new c(eVar, 1, L1());
        this.f12969X0++;
    }

    void A1(d dVar) {
        WeakReference<d> weakReference = this.f12984m1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f12984m1.get().d()) {
            this.f12984m1 = new WeakReference<>(dVar);
        }
    }

    void B1(d dVar) {
        WeakReference<d> weakReference = this.f12982k1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f12982k1.get().d()) {
            this.f12982k1 = new WeakReference<>(dVar);
        }
    }

    public boolean C1(boolean z10) {
        return this.f12959N0.f(z10);
    }

    public boolean D1(boolean z10) {
        return this.f12959N0.g(z10);
    }

    public boolean E1(boolean z10, int i10) {
        return this.f12959N0.h(z10, i10);
    }

    public Y.b.InterfaceC0151b F1() {
        return this.f12961P0;
    }

    public int G1() {
        return this.f12977f1;
    }

    public U.d H1() {
        return this.f12963R0;
    }

    public void I1() {
        this.f12959N0.j();
    }

    public void J1() {
        this.f12959N0.k();
    }

    public boolean K1() {
        return this.f12980i1;
    }

    public boolean L1() {
        return this.f12962Q0;
    }

    @Override // X.e
    public void M(StringBuilder sb2) {
        sb2.append(this.f12927o + ":{\n");
        sb2.append("  actualWidth:" + this.f12902b0);
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f12904c0);
        sb2.append("\n");
        Iterator<e> it = o1().iterator();
        while (it.hasNext()) {
            it.next().M(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }

    public boolean M1() {
        return this.f12979h1;
    }

    public long N1(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f12964S0 = i17;
        this.f12965T0 = i18;
        return this.f12958M0.d(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    public boolean P1(int i10) {
        return (this.f12977f1 & i10) == i10;
    }

    public void R1(Y.b.InterfaceC0151b interfaceC0151b) {
        this.f12961P0 = interfaceC0151b;
        this.f12959N0.n(interfaceC0151b);
    }

    public void S1(int i10) {
        this.f12977f1 = i10;
        U.d.f11476r = P1(512);
    }

    public void T1(int i10) {
        this.f12960O0 = i10;
    }

    public void U1(boolean z10) {
        this.f12962Q0 = z10;
    }

    public boolean V1(U.d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean zP1 = P1(64);
        n1(dVar, zP1);
        int size = this.f13013L0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = this.f13013L0.get(i10);
            eVar.n1(dVar, zP1);
            if (eVar.a0()) {
                z10 = true;
            }
        }
        return z10;
    }

    public void W1() {
        this.f12958M0.e(this);
    }

    @Override // X.e
    public void m1(boolean z10, boolean z11) {
        super.m1(z10, z11);
        int size = this.f13013L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f13013L0.get(i10).m1(z10, z11);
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
        int i10;
        int i11;
        boolean z10;
        int i12;
        ?? r18;
        char c10;
        ?? T10;
        int i13;
        ?? V10;
        ?? r19;
        int iMax;
        ?? r110;
        ?? r13;
        int iMax2;
        ?? r111;
        ?? r14;
        int i14;
        ?? r112;
        ?? r15;
        ?? r16;
        e.b bVar;
        e.b bVar2;
        ?? r10;
        ?? r17;
        ?? r11;
        e.b bVar3;
        int i15 = 0;
        this.f12910f0 = 0;
        this.f12912g0 = 0;
        this.f12979h1 = false;
        this.f12980i1 = false;
        int size = this.f13013L0.size();
        int iMax3 = Math.max(0, U());
        int iMax4 = Math.max(0, v());
        e.b[] bVarArr = this.f12898Z;
        boolean z11 = true;
        e.b bVar4 = bVarArr[1];
        e.b bVar5 = bVarArr[0];
        if (this.f12960O0 == 0 && j.b(this.f12977f1, 1)) {
            Y.h.h(this, F1());
            for (int i16 = 0; i16 < size; i16++) {
                e eVar = this.f13013L0.get(i16);
                if (eVar.k0() && !(eVar instanceof g) && !(eVar instanceof a) && !(eVar instanceof k) && !eVar.j0()) {
                    e.b bVarS = eVar.s(0);
                    e.b bVarS2 = eVar.s(1);
                    e.b bVar6 = e.b.MATCH_CONSTRAINT;
                    if (bVarS != bVar6 || eVar.f12943w == 1 || bVarS2 != bVar6 || eVar.f12945x == 1) {
                        O1(0, eVar, this.f12961P0, new Y.b.a(), Y.b.a.f13459k);
                    }
                }
            }
        }
        char c11 = 2;
        if (size <= 2 || !((bVar5 == (bVar3 = e.b.WRAP_CONTENT) || bVar4 == bVar3) && j.b(this.f12977f1, 1024) && Y.i.c(this, F1()))) {
            i10 = iMax4;
            i11 = iMax3;
            z10 = false;
        } else {
            if (bVar5 == bVar3) {
                if (iMax3 >= U() || iMax3 <= 0) {
                    iMax3 = U();
                } else {
                    h1(iMax3);
                    this.f12979h1 = true;
                }
            }
            if (bVar4 == bVar3) {
                if (iMax4 >= v() || iMax4 <= 0) {
                    iMax4 = v();
                } else {
                    I0(iMax4);
                    this.f12980i1 = true;
                }
            }
            i10 = iMax4;
            i11 = iMax3;
            z10 = true;
        }
        boolean z12 = P1(64) || P1(128);
        U.d dVar = this.f12963R0;
        dVar.f11491h = false;
        dVar.f11492i = false;
        if (this.f12977f1 != 0 && z12) {
            dVar.f11492i = true;
        }
        ArrayList<e> arrayList = this.f13013L0;
        e.b bVarY = y();
        e.b bVar7 = e.b.WRAP_CONTENT;
        boolean z13 = bVarY == bVar7 || R() == bVar7;
        Q1();
        for (int i17 = 0; i17 < size; i17++) {
            e eVar2 = this.f13013L0.get(i17);
            if (eVar2 instanceof l) {
                ((l) eVar2).p1();
            }
        }
        boolean zP1 = P1(64);
        ?? r113 = z10;
        int i18 = 0;
        ?? r114 = 1;
        while (r114 != 0) {
            int i19 = i18 + 1;
            try {
                this.f12963R0.D();
                Q1();
                k(this.f12963R0);
                int i20 = i15;
                while (i20 < size) {
                    i12 = i15;
                    try {
                        c10 = c11;
                        try {
                            this.f13013L0.get(i20).k(this.f12963R0);
                            i20++;
                            i15 = i12;
                            c11 = c10;
                        } catch (Exception e10) {
                            e = e10;
                            r18 = z11;
                            T10 = r114;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            if (T10 != 0) {
                                V10 = V1(this.f12963R0, j.f12999a);
                            } else {
                                n1(this.f12963R0, zP1);
                                for (i13 = i12; i13 < size; i13++) {
                                    this.f13013L0.get(i13).n1(this.f12963R0, zP1);
                                }
                                V10 = i12;
                            }
                            if (z13) {
                                r19 = V10 == true ? 1 : 0;
                            } else {
                                r19 = V10 == true ? 1 : 0;
                            }
                            iMax = Math.max(this.f12924m0, U());
                            r13 = r113;
                            r110 = r19;
                            if (iMax > U()) {
                                h1(iMax);
                                this.f12898Z[i12] = e.b.FIXED;
                                ?? r115 = r18;
                                r110 = r115 == true ? 1 : 0;
                                r13 = r115;
                            }
                            iMax2 = Math.max(this.f12926n0, v());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > v()) {
                                I0(iMax2);
                                this.f12898Z[r18] = e.b.FIXED;
                                r17 = r18;
                                r111 = r17 == true ? 1 : 0;
                            }
                            if (r14 == 0) {
                                bVar = this.f12898Z[i12];
                                bVar2 = e.b.WRAP_CONTENT;
                                if (bVar == bVar2) {
                                    r14 = r17;
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                } else {
                                    r14 = r17;
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                }
                                if (this.f12898Z[r10] == bVar2) {
                                    r14 = r17;
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                } else {
                                    r14 = r17;
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                }
                            } else {
                                r14 = r17;
                                i14 = 8;
                                r15 = r14;
                                r112 = r111;
                            }
                            if (i19 > i14) {
                                r16 = i12;
                            } else {
                                r16 = r112;
                            }
                            i18 = i19;
                            i15 = i12;
                            c11 = c10;
                            z11 = true;
                            r113 = r15;
                            r114 = r16;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        c10 = c11;
                    }
                }
                i12 = i15;
                c10 = c11;
                T10 = t1(this.f12963R0);
                WeakReference<d> weakReference = this.f12982k1;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z11;
                } else {
                    boolean z14 = z11;
                    try {
                        y1(this.f12982k1.get(), this.f12963R0.q(this.f12888P));
                        this.f12982k1 = null;
                        r18 = z14;
                    } catch (Exception e12) {
                        e = e12;
                        T10 = T10;
                        r18 = z14;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                    }
                }
                WeakReference<d> weakReference2 = this.f12984m1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    x1(this.f12984m1.get(), this.f12963R0.q(this.f12890R));
                    this.f12984m1 = null;
                }
                WeakReference<d> weakReference3 = this.f12983l1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    y1(this.f12983l1.get(), this.f12963R0.q(this.f12887O));
                    this.f12983l1 = null;
                }
                WeakReference<d> weakReference4 = this.f12985n1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    x1(this.f12985n1.get(), this.f12963R0.q(this.f12889Q));
                    this.f12985n1 = null;
                }
                if (T10 != 0) {
                    this.f12963R0.z();
                }
            } catch (Exception e13) {
                e = e13;
                i12 = i15;
                r18 = z11;
                c10 = c11;
                T10 = r114;
            }
            if (T10 != 0) {
                V10 = V1(this.f12963R0, j.f12999a);
            } else {
                n1(this.f12963R0, zP1);
                while (i13 < size) {
                    this.f13013L0.get(i13).n1(this.f12963R0, zP1);
                }
                V10 = i12;
            }
            if (z13 || i19 >= 8 || !j.f12999a[c10]) {
                r19 = V10 == true ? 1 : 0;
            } else {
                int i21 = i12;
                int iMax5 = i21;
                int iMax6 = iMax5;
                while (i21 < size) {
                    r11 = V10;
                    e eVar3 = this.f13013L0.get(i21);
                    iMax5 = Math.max(iMax5, eVar3.f12910f0 + eVar3.U());
                    iMax6 = Math.max(iMax6, eVar3.f12912g0 + eVar3.v());
                    i21++;
                    r11 = r11 == true ? 1 : 0;
                }
                r11 = V10;
                ?? r116 = r11;
                int iMax7 = Math.max(this.f12924m0, iMax5);
                int iMax8 = Math.max(this.f12926n0, iMax6);
                e.b bVar8 = e.b.WRAP_CONTENT;
                r113 = r113;
                r19 = r116;
                if (bVar5 == bVar8 && U() < iMax7) {
                    r113 = r113;
                    r19 = r116;
                    h1(iMax7);
                    this.f12898Z[i12] = bVar8;
                    ?? r117 = r18;
                    r19 = r117 == true ? 1 : 0;
                    r113 = r117;
                }
                if (bVar4 == bVar8 && v() < iMax8) {
                    I0(iMax8);
                    this.f12898Z[r18] = bVar8;
                    r113 = r18;
                    r19 = r113 == true ? 1 : 0;
                }
            }
            iMax = Math.max(this.f12924m0, U());
            r13 = r113;
            r110 = r19;
            if (iMax > U()) {
                h1(iMax);
                this.f12898Z[i12] = e.b.FIXED;
                ?? r118 = r18;
                r110 = r118 == true ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.f12926n0, v());
            r14 = r13;
            r111 = r110;
            if (iMax2 > v()) {
                I0(iMax2);
                this.f12898Z[r18] = e.b.FIXED;
                r17 = r18;
                r111 = r17 == true ? 1 : 0;
            }
            if (r14 == 0) {
                bVar = this.f12898Z[i12];
                bVar2 = e.b.WRAP_CONTENT;
                if (bVar == bVar2 || i11 <= 0 || U() <= i11) {
                    r14 = r17;
                    r10 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    ?? r12 = r18;
                    this.f12979h1 = r12;
                    this.f12898Z[i12] = e.b.FIXED;
                    h1(i11);
                    boolean z15 = r12 == true ? 1 : 0;
                    r111 = z15 ? 1 : 0;
                    r10 = r12;
                    r14 = z15;
                }
                if (this.f12898Z[r10] == bVar2 || i10 <= 0 || v() <= i10) {
                    r14 = r17;
                    i14 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.f12980i1 = r10;
                    this.f12898Z[r10] = e.b.FIXED;
                    I0(i10);
                    i14 = 8;
                    r15 = 1;
                    r112 = 1;
                }
            } else {
                r14 = r17;
                i14 = 8;
                r15 = r14;
                r112 = r111;
            }
            if (i19 > i14) {
                r16 = i12;
            } else {
                r16 = r112;
            }
            i18 = i19;
            i15 = i12;
            c11 = c10;
            z11 = true;
            r113 = r15;
            r114 = r16;
        }
        int i22 = i15;
        this.f13013L0 = arrayList;
        if (r113 != 0) {
            e.b[] bVarArr2 = this.f12898Z;
            bVarArr2[i22] = bVar5;
            bVarArr2[1] = bVar4;
        }
        t0(this.f12963R0.v());
    }

    @Override // X.l, X.e
    public void r0() {
        this.f12963R0.D();
        this.f12964S0 = 0;
        this.f12966U0 = 0;
        this.f12965T0 = 0;
        this.f12967V0 = 0;
        this.f12978g1 = false;
        super.r0();
    }

    void s1(e eVar, int i10) {
        if (i10 == 0) {
            u1(eVar);
        } else if (i10 == 1) {
            z1(eVar);
        }
    }

    public boolean t1(U.d dVar) {
        f fVar;
        U.d dVar2;
        boolean zP1 = P1(64);
        g(dVar, zP1);
        int size = this.f13013L0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = this.f13013L0.get(i10);
            eVar.P0(0, false);
            eVar.P0(1, false);
            if (eVar instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                e eVar2 = this.f13013L0.get(i11);
                if (eVar2 instanceof a) {
                    ((a) eVar2).v1();
                }
            }
        }
        this.f12986o1.clear();
        for (int i12 = 0; i12 < size; i12++) {
            e eVar3 = this.f13013L0.get(i12);
            if (eVar3.f()) {
                if (eVar3 instanceof k) {
                    this.f12986o1.add(eVar3);
                } else {
                    eVar3.g(dVar, zP1);
                }
            }
        }
        while (this.f12986o1.size() > 0) {
            int size2 = this.f12986o1.size();
            Iterator<e> it = this.f12986o1.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                if (kVar.r1(this.f12986o1)) {
                    kVar.g(dVar, zP1);
                    this.f12986o1.remove(kVar);
                    break;
                }
            }
            if (size2 == this.f12986o1.size()) {
                Iterator<e> it2 = this.f12986o1.iterator();
                while (it2.hasNext()) {
                    it2.next().g(dVar, zP1);
                }
                this.f12986o1.clear();
            }
        }
        if (U.d.f11476r) {
            HashSet<e> hashSet = new HashSet<>();
            for (int i13 = 0; i13 < size; i13++) {
                e eVar4 = this.f13013L0.get(i13);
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
            for (int i14 = 0; i14 < size; i14++) {
                e eVar6 = fVar.f13013L0.get(i14);
                if (eVar6 instanceof f) {
                    e.b[] bVarArr = eVar6.f12898Z;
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
        if (fVar.f12968W0 > 0) {
            b.b(fVar, dVar2, null, 0);
        }
        if (fVar.f12969X0 > 0) {
            b.b(fVar, dVar2, null, 1);
        }
        return true;
    }

    public void v1(d dVar) {
        WeakReference<d> weakReference = this.f12985n1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f12985n1.get().d()) {
            this.f12985n1 = new WeakReference<>(dVar);
        }
    }

    public void w1(d dVar) {
        WeakReference<d> weakReference = this.f12983l1;
        if (weakReference == null || weakReference.get() == null || dVar.d() > this.f12983l1.get().d()) {
            this.f12983l1 = new WeakReference<>(dVar);
        }
    }
}
