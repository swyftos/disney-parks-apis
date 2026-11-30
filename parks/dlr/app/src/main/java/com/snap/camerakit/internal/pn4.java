package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pn4 implements hc, mo2 {
    public volatile Object a;

    public pn4(Object obj) {
        this.a = obj;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j(obj, "arg");
        this.a = obj;
    }
}
