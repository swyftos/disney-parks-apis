package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ba2 extends ec2 implements hc {
    public final /* synthetic */ hc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba2(hc hcVar) {
        super(0);
        this.b = hcVar;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        int i = yz1.a[((ny0) this.b.a()).ordinal()];
        boolean z = true;
        if (i != 1 && i != 2 && i != 3) {
            if (i != 4) {
                throw new vh3();
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
