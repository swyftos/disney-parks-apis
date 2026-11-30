package com.snap.camerakit.internal;

import android.os.Looper;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rv extends ec2 implements hc {
    public final /* synthetic */ nk1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv(nk1 nk1Var) {
        super(0);
        this.b = nk1Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() throws IOException {
        mr mrVar = mz3.a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && looperMyLooper.equals(Looper.getMainLooper())) {
            throw new IllegalStateException("Expected to be called not on the main thread");
        }
        File file = (File) this.b.k.a();
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        throw new IOException("Failed to create cache directory in [" + file + ']');
    }
}
