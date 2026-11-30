package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yi extends ec2 implements hx {
    public static final yi b = new yi();

    public yi() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        int i;
        so0 so0Var = (so0) obj;
        vc0.j(so0Var, "layerRequest");
        if (!(so0Var instanceof j40)) {
            if (so0Var instanceof ge0) {
                return 1;
            }
            throw new vh3();
        }
        y83 y83Var = ((j40) so0Var).c;
        if (y83Var instanceof wo2) {
            i = 2;
        } else {
            if (!(y83Var instanceof ez2)) {
                throw new vh3();
            }
            i = 0;
        }
        return Integer.valueOf(i);
    }
}
