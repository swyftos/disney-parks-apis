package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d46 extends hq4 {
    public d46(ku3 ku3Var) {
        super(ku3Var);
    }

    @Override // com.snap.camerakit.internal.p75
    public final void a(Object obj) {
        long j;
        if (g()) {
            return;
        }
        if (obj == null) {
            d(z14.a("onNext called with a null value."));
            return;
        }
        this.a.a(obj);
        do {
            j = get();
            if (j == 0) {
                return;
            }
        } while (!compareAndSet(j, j - 1));
    }
}
