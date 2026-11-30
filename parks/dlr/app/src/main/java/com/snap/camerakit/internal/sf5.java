package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sf5 implements md {
    public static final sf5 a = new sf5();

    @Override // com.snap.camerakit.internal.md
    public final boolean a(Object obj, Object obj2) {
        qa0 qa0Var = (qa0) obj;
        qa0 qa0Var2 = (qa0) obj2;
        vc0.j(qa0Var, "old");
        vc0.j(qa0Var2, "new");
        if (qa0Var instanceof m00) {
            return qa0Var.getClass() == qa0Var2.getClass();
        }
        if (qa0Var instanceof xp) {
            return (qa0Var2 instanceof xp) && vc0.f(((xp) qa0Var).a(), ((xp) qa0Var2).a());
        }
        throw new vh3();
    }
}
