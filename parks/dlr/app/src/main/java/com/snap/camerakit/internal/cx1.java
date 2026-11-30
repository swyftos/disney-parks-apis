package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cx1 extends ec2 implements hx {
    public static final cx1 b = new cx1();

    public cx1() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        sz0 sz0Var = (sz0) obj;
        vc0.j(sz0Var, "filterLifecycle");
        if (sz0Var instanceof ca) {
            return bd4.j0(new jp0(new jk2(((ca) sz0Var).a, "Anonymous"), false));
        }
        if (sz0Var instanceof k50) {
            return bd4.j0(new jp0(new jk2(((k50) sz0Var).a, "Anonymous"), false));
        }
        if (sz0Var instanceof l0) {
            return bd4.j0(new jp0(new jk2(((l0) sz0Var).a, "Anonymous"), true));
        }
        if (sz0Var instanceof gk) {
            return bd4.j0(new jp0(new jk2(((gk) sz0Var).a, "Anonymous"), true));
        }
        if (sz0Var instanceof wu) {
            return lt5.a;
        }
        if (sz0Var instanceof up0) {
            return bd4.j0(new jp0(new fg1(3, false), false));
        }
        throw new vh3();
    }
}
