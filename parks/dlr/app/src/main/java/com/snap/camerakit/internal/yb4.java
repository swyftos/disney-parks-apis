package com.snap.camerakit.internal;

import java.io.File;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yb4 implements yd1 {
    public final pm0 a;

    public yb4(pm0 pm0Var) {
        this.a = pm0Var;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        File file;
        hc hcVar = (hc) this.a.a;
        if (hcVar != null && (file = (File) hcVar.a()) != null) {
            return file;
        }
        File parentFile = File.createTempFile("EventAggregator", null).getParentFile();
        vc0.d(parentFile);
        return parentFile;
    }
}
