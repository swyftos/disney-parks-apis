package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class m92 {
    public final Object a;
    public final Object b;
    public final tg3[] c;
    public boolean d;
    public boolean e;
    public vt2 f;
    public boolean g;
    public final boolean[] h;
    public final k80[] i;
    public final ve5 j;
    public final aa2 k;
    public m92 l;
    public ct2 m;
    public so5 n;
    public long o;

    public m92(k80[] k80VarArr, long j, ve5 ve5Var, si3 si3Var, aa2 aa2Var, vt2 vt2Var, so5 so5Var) {
        this.i = k80VarArr;
        this.o = j;
        this.j = ve5Var;
        this.k = aa2Var;
        i6 i6Var = vt2Var.a;
        this.b = i6Var.a;
        this.f = vt2Var;
        this.m = ct2.d;
        this.n = so5Var;
        this.c = new tg3[k80VarArr.length];
        this.h = new boolean[k80VarArr.length];
        long j2 = vt2Var.b;
        long j3 = vt2Var.d;
        aa2Var.getClass();
        Object objV = xh3.v(i6Var.a);
        i6 i6VarB = i6Var.b(xh3.t(i6Var.a));
        xz1 xz1Var = (xz1) aa2Var.c.get(objV);
        xz1Var.getClass();
        aa2Var.h.add(xz1Var);
        yp1 yp1Var = (yp1) aa2Var.g.get(xz1Var);
        if (yp1Var != null) {
            yp1Var.a.i(yp1Var.b);
        }
        xz1Var.c.add(i6VarB);
        ge5 ge5VarA = xz1Var.a.a(i6VarB, si3Var, j2);
        aa2Var.b.put(ge5VarA, xz1Var);
        Iterator it = aa2Var.h.iterator();
        while (it.hasNext()) {
            xz1 xz1Var2 = (xz1) it.next();
            if (xz1Var2.c.isEmpty()) {
                yp1 yp1Var2 = (yp1) aa2Var.g.get(xz1Var2);
                if (yp1Var2 != null) {
                    yp1Var2.a.c(yp1Var2.b);
                }
                it.remove();
            }
        }
        this.a = j3 != -9223372036854775807L ? new k26(ge5VarA, j3) : ge5VarA;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    public final long a(so5 so5Var, long j, boolean z, boolean[] zArr) {
        so5 so5Var2;
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= so5Var.a) {
                break;
            }
            boolean[] zArr2 = this.h;
            if (z || (so5Var2 = this.n) == null || !up3.p(so5Var.b[i2], so5Var2.b[i2]) || !up3.p(so5Var.c[i2], so5Var2.c[i2])) {
                z2 = false;
            }
            zArr2[i2] = z2;
            i2++;
        }
        tg3[] tg3VarArr = this.c;
        int i3 = 0;
        while (true) {
            k80[] k80VarArr = this.i;
            if (i3 >= k80VarArr.length) {
                break;
            }
            if (k80VarArr[i3].a == -2) {
                tg3VarArr[i3] = null;
            }
            i3++;
        }
        b();
        this.n = so5Var;
        if (this.l == null) {
            int i4 = 0;
            while (true) {
                so5 so5Var3 = this.n;
                if (i4 >= so5Var3.a) {
                    break;
                }
                so5Var3.a(i4);
                ji0 ji0Var = this.n.c[i4];
                i4++;
            }
        }
        long jG = this.a.g(so5Var.c, this.h, this.c, zArr, j);
        tg3[] tg3VarArr2 = this.c;
        int i5 = 0;
        while (true) {
            k80[] k80VarArr2 = this.i;
            if (i5 >= k80VarArr2.length) {
                break;
            }
            if (k80VarArr2[i5].a == -2 && this.n.a(i5)) {
                tg3VarArr2[i5] = new os();
            }
            i5++;
        }
        this.e = false;
        while (true) {
            tg3[] tg3VarArr3 = this.c;
            if (i >= tg3VarArr3.length) {
                return jG;
            }
            if (tg3VarArr3[i] != null) {
                if (!so5Var.a(i)) {
                    throw new IllegalStateException();
                }
                if (this.i[i].a != -2) {
                    this.e = true;
                }
            } else if (so5Var.c[i] != null) {
                throw new IllegalStateException();
            }
            i++;
        }
    }

    public final void b() {
        if (this.l != null) {
            return;
        }
        int i = 0;
        while (true) {
            so5 so5Var = this.n;
            if (i >= so5Var.a) {
                return;
            }
            so5Var.a(i);
            ji0 ji0Var = this.n.c[i];
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.snap.camerakit.internal.kz1, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c() {
        b();
        aa2 aa2Var = this.k;
        ?? r4 = this.a;
        try {
            if (!(r4 instanceof k26)) {
                xz1 xz1Var = (xz1) aa2Var.b.remove(r4);
                xz1Var.getClass();
                xz1Var.a.e(r4);
                xz1Var.c.remove(((ge5) r4).a);
                if (!aa2Var.b.isEmpty()) {
                    Iterator it = aa2Var.h.iterator();
                    while (it.hasNext()) {
                        xz1 xz1Var2 = (xz1) it.next();
                        if (xz1Var2.c.isEmpty()) {
                            yp1 yp1Var = (yp1) aa2Var.g.get(xz1Var2);
                            if (yp1Var != null) {
                                yp1Var.a.c(yp1Var.b);
                            }
                            it.remove();
                        }
                    }
                }
                if (xz1Var.e && xz1Var.c.isEmpty()) {
                    yp1 yp1Var2 = (yp1) aa2Var.g.remove(xz1Var);
                    yp1Var2.getClass();
                    yp1Var2.a.k(yp1Var2.b);
                    yp1Var2.a.d(yp1Var2.c);
                    yp1Var2.a.g(yp1Var2.c);
                    aa2Var.h.remove(xz1Var);
                    return;
                }
                return;
            }
            ge5 ge5Var = ((k26) r4).a;
            xz1 xz1Var3 = (xz1) aa2Var.b.remove(ge5Var);
            xz1Var3.getClass();
            xz1Var3.a.e(ge5Var);
            xz1Var3.c.remove(ge5Var.a);
            if (!aa2Var.b.isEmpty()) {
                Iterator it2 = aa2Var.h.iterator();
                while (it2.hasNext()) {
                    xz1 xz1Var4 = (xz1) it2.next();
                    if (xz1Var4.c.isEmpty()) {
                        yp1 yp1Var3 = (yp1) aa2Var.g.get(xz1Var4);
                        if (yp1Var3 != null) {
                            yp1Var3.a.c(yp1Var3.b);
                        }
                        it2.remove();
                    }
                }
            }
            if (xz1Var3.e && xz1Var3.c.isEmpty()) {
                yp1 yp1Var4 = (yp1) aa2Var.g.remove(xz1Var3);
                yp1Var4.getClass();
                yp1Var4.a.k(yp1Var4.b);
                yp1Var4.a.d(yp1Var4.c);
                yp1Var4.a.g(yp1Var4.c);
                aa2Var.h.remove(xz1Var3);
            }
        } catch (RuntimeException e) {
            LogInstrumentation.e("MediaPeriodHolder", bn5.a("Period release failed.", e));
        }
    }
}
