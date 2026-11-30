package com.snap.camerakit.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pb0 implements sc2, Serializable {
    public ec2 a;
    public Object b = fg.a;

    /* JADX WARN: Multi-variable type inference failed */
    public pb0(hc hcVar) {
        this.a = (ec2) hcVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc, java.lang.Object] */
    @Override // com.snap.camerakit.internal.sc2
    public final Object getValue() {
        if (this.b == fg.a) {
            ?? r0 = this.a;
            vc0.d(r0);
            this.b = r0.a();
            this.a = null;
        }
        return this.b;
    }

    public final String toString() {
        return this.b != fg.a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
