package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h54 implements n3 {
    public final /* synthetic */ h15 a;

    public h54(h15 h15Var) {
        this.a = h15Var;
    }

    @Override // com.snap.camerakit.internal.n3
    public final Object a(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        y56 y56Var = (y56) obj2;
        vc0.j(y56Var, "lifecycles");
        sz0 sz0Var = (sz0) y56Var.a;
        Boolean bool = (Boolean) y56Var.b;
        if (!zBooleanValue) {
            if ((sz0Var instanceof hf0) && !(sz0Var instanceof wu)) {
                vc0.i(bool, "modifyAudio");
                zBooleanValue = h15.b(this.a, (hf0) sz0Var, bool.booleanValue());
            }
            return Boolean.valueOf(zBooleanValue);
        }
        if ((sz0Var instanceof up0) || (sz0Var instanceof wu)) {
            zBooleanValue = false;
        } else if (sz0Var instanceof hf0) {
            vc0.i(bool, "modifyAudio");
            zBooleanValue = h15.b(this.a, (hf0) sz0Var, bool.booleanValue());
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
