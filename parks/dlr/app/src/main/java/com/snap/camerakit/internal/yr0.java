package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yr0 implements Consumer {
    public final /* synthetic */ xx4 a;

    public yr0(xx4 xx4Var) {
        this.a = xx4Var;
    }

    public final void accept(Object obj) {
        byte[] bArr = (byte[]) obj;
        xx4 xx4Var = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "timeUnit");
        long jConvert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
        vc0.i(bArr, "bytes");
        xx4Var.a(new zc4(jConvert, bArr));
    }
}
