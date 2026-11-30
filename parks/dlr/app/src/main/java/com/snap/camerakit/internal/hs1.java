package com.snap.camerakit.internal;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hs1 implements ic2 {
    @Override // com.snap.camerakit.internal.ic2
    public final String a() {
        return "gzip";
    }

    @Override // com.snap.camerakit.internal.ic2
    public final InputStream b(sp spVar) {
        return new GZIPInputStream(spVar);
    }

    @Override // com.snap.camerakit.internal.ic2
    public final OutputStream a(re3 re3Var) {
        return new GZIPOutputStream(re3Var);
    }
}
