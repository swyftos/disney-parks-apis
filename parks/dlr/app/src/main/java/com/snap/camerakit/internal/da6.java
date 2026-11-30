package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class da6 implements f32 {
    public final t40 a;
    public final c43 b;
    public final yo0 c;

    public da6(c43 c43Var, yo0 yo0Var, t40 t40Var) {
        this.b = c43Var;
        yo0Var.getClass();
        this.c = yo0Var;
        this.a = t40Var;
    }

    @Override // com.snap.camerakit.internal.f32
    public final sm1 a() {
        t40 t40Var = this.a;
        if (t40Var instanceof sm1) {
            return ((sm1) t40Var).r();
        }
        os0 os0Var = (os0) ((sm1) t40Var).h(lc1.NEW_BUILDER);
        if (!os0Var.b.o()) {
            return os0Var.b;
        }
        os0Var.b.p();
        return os0Var.b;
    }

    @Override // com.snap.camerakit.internal.f32
    public final void b(Object obj) {
        this.b.getClass();
        c43.d(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.snap.camerakit.internal.f32
    public final void c(Object obj, h hVar) {
        this.c.getClass();
        lr3.a(obj);
        throw null;
    }

    @Override // com.snap.camerakit.internal.f32
    public final void d(Object obj, qc4 qc4Var, lj ljVar) {
        c43 c43Var = this.b;
        yo0 yo0Var = this.c;
        c43Var.getClass();
        c43.a(obj);
        yo0Var.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.snap.camerakit.internal.f32
    public final boolean e(sm1 sm1Var, Object obj) {
        this.b.getClass();
        du2 du2Var = sm1Var.unknownFields;
        this.b.getClass();
        return du2Var.equals(((sm1) obj).unknownFields);
    }

    @Override // com.snap.camerakit.internal.f32
    public final int f(sm1 sm1Var) {
        this.b.getClass();
        du2 du2Var = sm1Var.unknownFields;
        int i = du2Var.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < du2Var.a; i3++) {
            int i4 = du2Var.b[i3] >>> 3;
            i2 += l26.i((cy3) du2Var.c[i3]) + l26.P(3) + l26.Q(i4) + l26.P(2) + (l26.P(1) * 2);
        }
        du2Var.d = i2;
        return i2;
    }

    @Override // com.snap.camerakit.internal.f32
    public final int g(sm1 sm1Var) {
        this.b.getClass();
        return sm1Var.unknownFields.hashCode();
    }

    @Override // com.snap.camerakit.internal.f32
    public final void h(Object obj, byte[] bArr, int i, int i2, b60 b60Var) {
        sm1 sm1Var = (sm1) obj;
        if (sm1Var.unknownFields == du2.f) {
            sm1Var.unknownFields = du2.f();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.snap.camerakit.internal.f32
    public final void a(Object obj, Object obj2) {
        uc2.j(this.b, obj, obj2);
    }

    @Override // com.snap.camerakit.internal.f32
    public final boolean a(Object obj) {
        this.c.getClass();
        lr3.a(obj);
        throw null;
    }
}
