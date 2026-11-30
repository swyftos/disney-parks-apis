package com.snap.camerakit.internal;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v76 extends ec2 implements hc {
    public final /* synthetic */ cu0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v76(cu0 cu0Var) {
        super(0);
        this.b = cu0Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() throws IOException {
        File file = (File) this.b.a.a();
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        throw new IOException("Failed to create cache directory in [" + file + ']');
    }
}
