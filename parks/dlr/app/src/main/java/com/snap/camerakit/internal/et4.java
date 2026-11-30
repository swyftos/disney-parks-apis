package com.snap.camerakit.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class et4 implements sc2, Serializable {
    public hc a;
    public volatile Object b;
    public final Object c;

    public et4(hc hcVar) {
        vc0.j(hcVar, "initializer");
        this.a = hcVar;
        this.b = fg.a;
        this.c = this;
    }

    public final boolean a() {
        return this.b != fg.a;
    }

    @Override // com.snap.camerakit.internal.sc2
    public final Object getValue() {
        Object objA;
        Object obj = this.b;
        fg fgVar = fg.a;
        if (obj != fgVar) {
            return obj;
        }
        synchronized (this.c) {
            objA = this.b;
            if (objA == fgVar) {
                hc hcVar = this.a;
                vc0.d(hcVar);
                objA = hcVar.a();
                this.b = objA;
                this.a = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
