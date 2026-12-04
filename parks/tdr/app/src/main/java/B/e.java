package B;

import p098u.q0;

/* JADX INFO: compiled from: ImmutableZoomState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class e implements q0 {
    public static q0 e(float f5, float f6, float f7, float f8) {
        return new a(f5, f6, f7, f8);
    }

    public static q0 f(q0 q0Var) {
        return new a(q0Var.d(), q0Var.a(), q0Var.c(), q0Var.b());
    }

    @Override // p098u.q0
    public abstract float a();

    @Override // p098u.q0
    public abstract float b();

    @Override // p098u.q0
    public abstract float c();

    @Override // p098u.q0
    public abstract float d();
}
