package com.snap.camerakit.internal;

import java.io.OutputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f8 implements ss1 {
    public final /* synthetic */ d85 a;

    public f8(d85 d85Var) {
        this.a = d85Var;
    }

    @Override // com.snap.camerakit.internal.ss1
    public final Object a(byte[] bArr) {
        vc0.j(bArr, "source");
        return this.a.b.a(bArr);
    }

    @Override // com.snap.camerakit.internal.ss1
    public final void a(Object obj, OutputStream outputStream) {
        vc0.j(obj, "value");
        vc0.j(outputStream, "sink");
        this.a.b.a(obj, outputStream);
    }
}
