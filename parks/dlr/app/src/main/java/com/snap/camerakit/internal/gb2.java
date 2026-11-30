package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gb2 implements qy2, gc0 {
    public final r3 A;
    public final mw5 B;
    public final sc3 a;
    public final boolean b;
    public final rb6 c;
    public final nj1 d;
    public final nj1 e;
    public final ReentrantLock f;
    public final LinkedHashMap g;
    public long h;
    public volatile boolean i;
    public final yn1 j;
    public final lg5 k;
    public final ao2 l;
    public final uk4 m;
    public final ue1 n;
    public final ze5 o;
    public final mx p;
    public final hm1 q;
    public final v35 r;
    public final rw2 s;
    public final de3 t;
    public final b80 u;
    public final k9 v;
    public final nh2 w;
    public final px1 x;
    public final t64 y;
    public final iu2 z;

    /* JADX WARN: Code duplicated, block: B:107:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:10:0x0076  */
    /* JADX WARN: Code duplicated, block: B:119:0x0221  */
    /* JADX WARN: Code duplicated, block: B:131:0x0250  */
    /* JADX WARN: Code duplicated, block: B:143:0x027f  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:167:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:179:0x030c  */
    /* JADX WARN: Code duplicated, block: B:191:0x033b  */
    /* JADX WARN: Code duplicated, block: B:203:0x036a  */
    /* JADX WARN: Code duplicated, block: B:215:0x0399  */
    /* JADX WARN: Code duplicated, block: B:227:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:47:0x0107  */
    /* JADX WARN: Code duplicated, block: B:59:0x0136  */
    /* JADX WARN: Code duplicated, block: B:71:0x0165  */
    /* JADX WARN: Code duplicated, block: B:83:0x0194  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c3  */
    public gb2(sx0 sx0Var, fc2 fc2Var, sc3 sc3Var, boolean z) {
        Object objA;
        Object objA2;
        Object objA3;
        Object objA4;
        Object objA5;
        Object objA6;
        Object objA7;
        Object objA8;
        Object objA9;
        Object objA10;
        Object objA11;
        Object objA12;
        Object objA13;
        Object objA14;
        Object objA15;
        Object objA16;
        Object objA17;
        Object objA18;
        Object objA19;
        vc0.j(fc2Var, "nativeExceptionHandler");
        vc0.j(sc3Var, "qualifiedSchedulers");
        this.a = sc3Var;
        this.b = z;
        fu0.a.a("DefaultLensCore", "init, multiComponentFactory: [" + sx0Var + ']', new Object[0]);
        this.c = new rb6(this, sx0Var, z);
        this.d = new nj1();
        this.e = new nj1();
        this.f = new ReentrantLock();
        this.g = new LinkedHashMap();
        Object objA20 = null;
        if (this.i) {
            hc hcVar = (hc) sx0Var.b.get(yn1.class);
            if (hcVar != null) {
                objA = hcVar.a();
            } else {
                objA = null;
            }
        } else {
            hx hxVar = (hx) sx0Var.a.get(yn1.class);
            if (hxVar != null) {
                objA = hxVar.a(this);
            } else {
                objA = null;
            }
        }
        if (objA == null) {
            throw new IllegalArgumentException(mg.a(yn1.class, "No factory defined to create component for: "));
        }
        if (!(objA instanceof yn1)) {
            throw new IllegalArgumentException(sa2.a(objA, rk2.a("Component type mismatch. Expected [", yn1.class, "] but was ["), ']'));
        }
        this.j = (yn1) objA;
        if (this.i) {
            hc hcVar2 = (hc) sx0Var.b.get(fz4.class);
            if (hcVar2 != null) {
                objA2 = hcVar2.a();
            } else {
                objA2 = null;
            }
        } else {
            hx hxVar2 = (hx) sx0Var.a.get(fz4.class);
            if (hxVar2 != null) {
                objA2 = hxVar2.a(this);
            } else {
                objA2 = null;
            }
        }
        if (objA2 == null) {
            throw new IllegalArgumentException(mg.a(fz4.class, "No factory defined to create component for: "));
        }
        if (!(objA2 instanceof fz4)) {
            throw new IllegalArgumentException(sa2.a(objA2, rk2.a("Component type mismatch. Expected [", fz4.class, "] but was ["), ']'));
        }
        if (this.i) {
            hc hcVar3 = (hc) sx0Var.b.get(lg5.class);
            if (hcVar3 != null) {
                objA3 = hcVar3.a();
            } else {
                objA3 = null;
            }
        } else {
            hx hxVar3 = (hx) sx0Var.a.get(lg5.class);
            if (hxVar3 != null) {
                objA3 = hxVar3.a(this);
            } else {
                objA3 = null;
            }
        }
        if (objA3 == null) {
            throw new IllegalArgumentException(mg.a(lg5.class, "No factory defined to create component for: "));
        }
        if (!(objA3 instanceof lg5)) {
            throw new IllegalArgumentException(sa2.a(objA3, rk2.a("Component type mismatch. Expected [", lg5.class, "] but was ["), ']'));
        }
        this.k = (lg5) objA3;
        if (this.i) {
            hc hcVar4 = (hc) sx0Var.b.get(ao2.class);
            if (hcVar4 != null) {
                objA4 = hcVar4.a();
            } else {
                objA4 = null;
            }
        } else {
            hx hxVar4 = (hx) sx0Var.a.get(ao2.class);
            if (hxVar4 != null) {
                objA4 = hxVar4.a(this);
            } else {
                objA4 = null;
            }
        }
        if (objA4 == null) {
            throw new IllegalArgumentException(mg.a(ao2.class, "No factory defined to create component for: "));
        }
        if (!(objA4 instanceof ao2)) {
            throw new IllegalArgumentException(sa2.a(objA4, rk2.a("Component type mismatch. Expected [", ao2.class, "] but was ["), ']'));
        }
        this.l = (ao2) objA4;
        if (this.i) {
            hc hcVar5 = (hc) sx0Var.b.get(uk4.class);
            if (hcVar5 != null) {
                objA5 = hcVar5.a();
            } else {
                objA5 = null;
            }
        } else {
            hx hxVar5 = (hx) sx0Var.a.get(uk4.class);
            if (hxVar5 != null) {
                objA5 = hxVar5.a(this);
            } else {
                objA5 = null;
            }
        }
        if (objA5 == null) {
            throw new IllegalArgumentException(mg.a(uk4.class, "No factory defined to create component for: "));
        }
        if (!(objA5 instanceof uk4)) {
            throw new IllegalArgumentException(sa2.a(objA5, rk2.a("Component type mismatch. Expected [", uk4.class, "] but was ["), ']'));
        }
        this.m = (uk4) objA5;
        if (this.i) {
            hc hcVar6 = (hc) sx0Var.b.get(ue1.class);
            if (hcVar6 != null) {
                objA6 = hcVar6.a();
            } else {
                objA6 = null;
            }
        } else {
            hx hxVar6 = (hx) sx0Var.a.get(ue1.class);
            if (hxVar6 != null) {
                objA6 = hxVar6.a(this);
            } else {
                objA6 = null;
            }
        }
        if (objA6 == null) {
            throw new IllegalArgumentException(mg.a(ue1.class, "No factory defined to create component for: "));
        }
        if (!(objA6 instanceof ue1)) {
            throw new IllegalArgumentException(sa2.a(objA6, rk2.a("Component type mismatch. Expected [", ue1.class, "] but was ["), ']'));
        }
        this.n = (ue1) objA6;
        if (this.i) {
            hc hcVar7 = (hc) sx0Var.b.get(ze5.class);
            if (hcVar7 != null) {
                objA7 = hcVar7.a();
            } else {
                objA7 = null;
            }
        } else {
            hx hxVar7 = (hx) sx0Var.a.get(ze5.class);
            if (hxVar7 != null) {
                objA7 = hxVar7.a(this);
            } else {
                objA7 = null;
            }
        }
        if (objA7 == null) {
            throw new IllegalArgumentException(mg.a(ze5.class, "No factory defined to create component for: "));
        }
        if (!(objA7 instanceof ze5)) {
            throw new IllegalArgumentException(sa2.a(objA7, rk2.a("Component type mismatch. Expected [", ze5.class, "] but was ["), ']'));
        }
        this.o = (ze5) objA7;
        if (this.i) {
            hc hcVar8 = (hc) sx0Var.b.get(mx.class);
            if (hcVar8 != null) {
                objA8 = hcVar8.a();
            } else {
                objA8 = null;
            }
        } else {
            hx hxVar8 = (hx) sx0Var.a.get(mx.class);
            if (hxVar8 != null) {
                objA8 = hxVar8.a(this);
            } else {
                objA8 = null;
            }
        }
        if (objA8 == null) {
            throw new IllegalArgumentException(mg.a(mx.class, "No factory defined to create component for: "));
        }
        if (!(objA8 instanceof mx)) {
            throw new IllegalArgumentException(sa2.a(objA8, rk2.a("Component type mismatch. Expected [", mx.class, "] but was ["), ']'));
        }
        this.p = (mx) objA8;
        if (this.i) {
            hc hcVar9 = (hc) sx0Var.b.get(hm1.class);
            if (hcVar9 != null) {
                objA9 = hcVar9.a();
            } else {
                objA9 = null;
            }
        } else {
            hx hxVar9 = (hx) sx0Var.a.get(hm1.class);
            if (hxVar9 != null) {
                objA9 = hxVar9.a(this);
            } else {
                objA9 = null;
            }
        }
        if (objA9 == null) {
            throw new IllegalArgumentException(mg.a(hm1.class, "No factory defined to create component for: "));
        }
        if (!(objA9 instanceof hm1)) {
            throw new IllegalArgumentException(sa2.a(objA9, rk2.a("Component type mismatch. Expected [", hm1.class, "] but was ["), ']'));
        }
        this.q = (hm1) objA9;
        if (this.i) {
            hc hcVar10 = (hc) sx0Var.b.get(v35.class);
            if (hcVar10 != null) {
                objA10 = hcVar10.a();
            } else {
                objA10 = null;
            }
        } else {
            hx hxVar10 = (hx) sx0Var.a.get(v35.class);
            if (hxVar10 != null) {
                objA10 = hxVar10.a(this);
            } else {
                objA10 = null;
            }
        }
        if (objA10 == null) {
            throw new IllegalArgumentException(mg.a(v35.class, "No factory defined to create component for: "));
        }
        if (!(objA10 instanceof v35)) {
            throw new IllegalArgumentException(sa2.a(objA10, rk2.a("Component type mismatch. Expected [", v35.class, "] but was ["), ']'));
        }
        this.r = (v35) objA10;
        if (this.i) {
            hc hcVar11 = (hc) sx0Var.b.get(rw2.class);
            if (hcVar11 != null) {
                objA11 = hcVar11.a();
            } else {
                objA11 = null;
            }
        } else {
            hx hxVar11 = (hx) sx0Var.a.get(rw2.class);
            if (hxVar11 != null) {
                objA11 = hxVar11.a(this);
            } else {
                objA11 = null;
            }
        }
        if (objA11 == null) {
            throw new IllegalArgumentException(mg.a(rw2.class, "No factory defined to create component for: "));
        }
        if (!(objA11 instanceof rw2)) {
            throw new IllegalArgumentException(sa2.a(objA11, rk2.a("Component type mismatch. Expected [", rw2.class, "] but was ["), ']'));
        }
        this.s = (rw2) objA11;
        if (this.i) {
            hc hcVar12 = (hc) sx0Var.b.get(de3.class);
            if (hcVar12 != null) {
                objA12 = hcVar12.a();
            } else {
                objA12 = null;
            }
        } else {
            hx hxVar12 = (hx) sx0Var.a.get(de3.class);
            if (hxVar12 != null) {
                objA12 = hxVar12.a(this);
            } else {
                objA12 = null;
            }
        }
        if (objA12 == null) {
            throw new IllegalArgumentException(mg.a(de3.class, "No factory defined to create component for: "));
        }
        if (!(objA12 instanceof de3)) {
            throw new IllegalArgumentException(sa2.a(objA12, rk2.a("Component type mismatch. Expected [", de3.class, "] but was ["), ']'));
        }
        this.t = (de3) objA12;
        if (this.i) {
            hc hcVar13 = (hc) sx0Var.b.get(b80.class);
            if (hcVar13 != null) {
                objA13 = hcVar13.a();
            } else {
                objA13 = null;
            }
        } else {
            hx hxVar13 = (hx) sx0Var.a.get(b80.class);
            if (hxVar13 != null) {
                objA13 = hxVar13.a(this);
            } else {
                objA13 = null;
            }
        }
        if (objA13 == null) {
            throw new IllegalArgumentException(mg.a(b80.class, "No factory defined to create component for: "));
        }
        if (!(objA13 instanceof b80)) {
            throw new IllegalArgumentException(sa2.a(objA13, rk2.a("Component type mismatch. Expected [", b80.class, "] but was ["), ']'));
        }
        this.u = (b80) objA13;
        if (this.i) {
            hc hcVar14 = (hc) sx0Var.b.get(k9.class);
            if (hcVar14 != null) {
                objA14 = hcVar14.a();
            } else {
                objA14 = null;
            }
        } else {
            hx hxVar14 = (hx) sx0Var.a.get(k9.class);
            if (hxVar14 != null) {
                objA14 = hxVar14.a(this);
            } else {
                objA14 = null;
            }
        }
        if (objA14 == null) {
            throw new IllegalArgumentException(mg.a(k9.class, "No factory defined to create component for: "));
        }
        if (!(objA14 instanceof k9)) {
            throw new IllegalArgumentException(sa2.a(objA14, rk2.a("Component type mismatch. Expected [", k9.class, "] but was ["), ']'));
        }
        this.v = (k9) objA14;
        if (this.i) {
            hc hcVar15 = (hc) sx0Var.b.get(nh2.class);
            if (hcVar15 != null) {
                objA15 = hcVar15.a();
            } else {
                objA15 = null;
            }
        } else {
            hx hxVar15 = (hx) sx0Var.a.get(nh2.class);
            if (hxVar15 != null) {
                objA15 = hxVar15.a(this);
            } else {
                objA15 = null;
            }
        }
        if (objA15 == null) {
            throw new IllegalArgumentException(mg.a(nh2.class, "No factory defined to create component for: "));
        }
        if (!(objA15 instanceof nh2)) {
            throw new IllegalArgumentException(sa2.a(objA15, rk2.a("Component type mismatch. Expected [", nh2.class, "] but was ["), ']'));
        }
        this.w = (nh2) objA15;
        if (this.i) {
            hc hcVar16 = (hc) sx0Var.b.get(px1.class);
            if (hcVar16 != null) {
                objA16 = hcVar16.a();
            } else {
                objA16 = null;
            }
        } else {
            hx hxVar16 = (hx) sx0Var.a.get(px1.class);
            if (hxVar16 != null) {
                objA16 = hxVar16.a(this);
            } else {
                objA16 = null;
            }
        }
        if (objA16 == null) {
            throw new IllegalArgumentException(mg.a(px1.class, "No factory defined to create component for: "));
        }
        if (!(objA16 instanceof px1)) {
            throw new IllegalArgumentException(sa2.a(objA16, rk2.a("Component type mismatch. Expected [", px1.class, "] but was ["), ']'));
        }
        this.x = (px1) objA16;
        if (this.i) {
            hc hcVar17 = (hc) sx0Var.b.get(t64.class);
            if (hcVar17 != null) {
                objA17 = hcVar17.a();
            } else {
                objA17 = null;
            }
        } else {
            hx hxVar17 = (hx) sx0Var.a.get(t64.class);
            if (hxVar17 != null) {
                objA17 = hxVar17.a(this);
            } else {
                objA17 = null;
            }
        }
        if (objA17 == null) {
            throw new IllegalArgumentException(mg.a(t64.class, "No factory defined to create component for: "));
        }
        if (!(objA17 instanceof t64)) {
            throw new IllegalArgumentException(sa2.a(objA17, rk2.a("Component type mismatch. Expected [", t64.class, "] but was ["), ']'));
        }
        this.y = (t64) objA17;
        if (this.i) {
            hc hcVar18 = (hc) sx0Var.b.get(iu2.class);
            if (hcVar18 != null) {
                objA18 = hcVar18.a();
            } else {
                objA18 = null;
            }
        } else {
            hx hxVar18 = (hx) sx0Var.a.get(iu2.class);
            if (hxVar18 != null) {
                objA18 = hxVar18.a(this);
            } else {
                objA18 = null;
            }
        }
        if (objA18 == null) {
            throw new IllegalArgumentException(mg.a(iu2.class, "No factory defined to create component for: "));
        }
        if (!(objA18 instanceof iu2)) {
            throw new IllegalArgumentException(sa2.a(objA18, rk2.a("Component type mismatch. Expected [", iu2.class, "] but was ["), ']'));
        }
        this.z = (iu2) objA18;
        if (this.i) {
            hc hcVar19 = (hc) sx0Var.b.get(r3.class);
            if (hcVar19 != null) {
                objA19 = hcVar19.a();
            } else {
                objA19 = null;
            }
        } else {
            hx hxVar19 = (hx) sx0Var.a.get(r3.class);
            if (hxVar19 != null) {
                objA19 = hxVar19.a(this);
            } else {
                objA19 = null;
            }
        }
        if (objA19 == null) {
            throw new IllegalArgumentException(mg.a(r3.class, "No factory defined to create component for: "));
        }
        if (!(objA19 instanceof r3)) {
            throw new IllegalArgumentException(sa2.a(objA19, rk2.a("Component type mismatch. Expected [", r3.class, "] but was ["), ']'));
        }
        this.A = (r3) objA19;
        if (this.i) {
            hc hcVar20 = (hc) sx0Var.b.get(mw5.class);
            if (hcVar20 != null) {
                objA20 = hcVar20.a();
            }
        } else {
            hx hxVar20 = (hx) sx0Var.a.get(mw5.class);
            if (hxVar20 != null) {
                objA20 = hxVar20.a(this);
            }
        }
        if (objA20 == null) {
            throw new IllegalArgumentException(mg.a(mw5.class, "No factory defined to create component for: "));
        }
        if (!(objA20 instanceof mw5)) {
            throw new IllegalArgumentException(sa2.a(objA20, rk2.a("Component type mismatch. Expected [", mw5.class, "] but was ["), ']'));
        }
        this.B = (mw5) objA20;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final ue1 a() {
        return this.n;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final nh2 b() {
        return this.w;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        boolean z = this.i;
        this.i = true;
        if (!z) {
            this.d.k();
        }
        boolean z2 = !z && this.c.e.a();
        rb6 rb6Var = this.c;
        if (z2) {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            LSCoreManagerWrapper lSCoreManagerWrapper = zsVar.a;
            rb6.b(rb6Var, lSCoreManagerWrapper);
            fu0.a.a("DefaultLensCore", "dispose, releasing LSCoreManagerWrapper: [" + lSCoreManagerWrapper + ']', new Object[0]);
            lSCoreManagerWrapper.release();
            this.e.k();
        }
    }

    @Override // com.snap.camerakit.internal.qy2
    public final b80 e() {
        return this.u;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final r3 f() {
        return this.A;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final t64 g() {
        return this.y;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final ao2 h() {
        return this.l;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final hm1 i() {
        return this.q;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final iu2 k() {
        return this.z;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final px1 l() {
        return this.x;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final rw2 n() {
        return this.s;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.i;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final mx p() {
        return this.p;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final yn1 q() {
        return this.j;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final k9 r() {
        return this.v;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final uk4 s() {
        return this.m;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final v35 t() {
        return this.r;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final ze5 u() {
        return this.o;
    }

    @Override // com.snap.camerakit.internal.qy2
    public final de3 v() {
        return this.t;
    }

    public static final long a(gb2 gb2Var) {
        ReentrantLock reentrantLock = gb2Var.f;
        reentrantLock.lock();
        try {
            long j = gb2Var.h;
            gb2Var.h = 1 + j;
            if (gb2Var.g.isEmpty()) {
                LinkedHashMap linkedHashMap = gb2Var.g;
                Long lValueOf = Long.valueOf(j);
                if (linkedHashMap.get(lValueOf) == null) {
                    linkedHashMap.put(lValueOf, yc5.A0(u92.a));
                }
            } else {
                LinkedHashMap linkedHashMap2 = gb2Var.g;
                Long lValueOf2 = Long.valueOf(j);
                if (linkedHashMap2.get(lValueOf2) == null) {
                    linkedHashMap2.put(lValueOf2, new yc5(null));
                }
            }
            return j;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final gp1 b(hx hxVar) {
        if (this.i) {
            return gc0.d();
        }
        if (this.b) {
            hxVar = new i12(this, hxVar);
        }
        return this.c.a(hxVar);
    }

    public static final void c(gb2 gb2Var, long j) {
        Object next;
        ReentrantLock reentrantLock = gb2Var.f;
        reentrantLock.lock();
        try {
            gy gyVar = null;
            obj = null;
            Object obj = null;
            if (((gy) gb2Var.g.remove(Long.valueOf(j))) != null) {
                Collection collectionValues = gb2Var.g.values();
                vc0.i(collectionValues, "fairOperationTriggers.values");
                if (collectionValues instanceof List) {
                    List list = (List) collectionValues;
                    if (!list.isEmpty()) {
                        next = list.get(0);
                        obj = next;
                    }
                } else {
                    Iterator it = collectionValues.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        obj = next;
                    }
                }
                gyVar = (gy) obj;
            }
            reentrantLock.unlock();
            if (gyVar != null) {
                gyVar.a(u92.a);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
