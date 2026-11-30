package com.snap.camerakit.internal;

import com.snap.camerakit.metrics.BinaryEventSource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hy implements cs1 {
    public final BinaryEventSource a;
    public final ey4 b;
    public final xx4 c;
    public final ThreadLocal d = new ThreadLocal();

    public hy(BinaryEventSource binaryEventSource, ey4 ey4Var, xx4 xx4Var) {
        this.a = binaryEventSource;
        this.b = ey4Var;
        this.c = xx4Var;
    }

    @Override // com.snap.camerakit.internal.cs1
    public final void a(Object obj) {
        this.c.a(obj);
        ThreadLocal threadLocal = this.d;
        Object byteArrayOutputStream = threadLocal.get();
        if (byteArrayOutputStream == null) {
            byteArrayOutputStream = new ByteArrayOutputStream();
            threadLocal.set(byteArrayOutputStream);
        }
        ByteArrayOutputStream byteArrayOutputStream2 = (ByteArrayOutputStream) byteArrayOutputStream;
        try {
            try {
                this.b.a(obj, byteArrayOutputStream2);
                this.a.getObserver().accept(byteArrayOutputStream2.toByteArray());
            } catch (IOException e) {
                fu0.a.d("BinaryEventSourceReporter", e, "Failure while reporting event to a binary source observer", new Object[0]);
            }
        } finally {
            byteArrayOutputStream2.reset();
        }
    }
}
