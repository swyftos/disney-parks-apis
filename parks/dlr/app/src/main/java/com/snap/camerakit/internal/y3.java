package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y3 extends xi4 {
    public final wv3 a;

    public y3(Throwable th) {
        lg2 lg2VarB = lg2.n.e("Panic! This is a bug!").b(th);
        wv3 wv3Var = wv3.d;
        if (lg2VarB.f()) {
            throw new IllegalArgumentException("drop status shouldn't be OK");
        }
        this.a = new wv3(null, lg2VarB, true);
    }

    @Override // com.snap.camerakit.internal.xi4
    public final wv3 a(ab3 ab3Var) {
        return this.a;
    }

    public final String toString() {
        return new lx0(y3.class.getSimpleName()).a(this.a, "panicPickResult").toString();
    }
}
