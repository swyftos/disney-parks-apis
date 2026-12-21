package B;

import p261u.q0;

/* JADX INFO: compiled from: ImmutableZoomState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class e implements q0 {
    public static q0 e(float f10, float f11, float f12, float f13) {
        return new a(f10, f11, f12, f13);
    }

    public static q0 f(q0 q0Var) {
        return new a(q0Var.d(), q0Var.a(), q0Var.c(), q0Var.b());
    }

    @Override // p261u.q0
    public abstract float a();

    @Override // p261u.q0
    public abstract float b();

    @Override // p261u.q0
    public abstract float c();

    @Override // p261u.q0
    public abstract float d();
}
