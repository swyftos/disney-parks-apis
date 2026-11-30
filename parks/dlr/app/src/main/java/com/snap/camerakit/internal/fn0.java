package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class fn0 implements Closeable {
    public final byte[] b() throws IllegalAccessException, IOException, InvocationTargetException {
        long jN = n();
        if (jN > 2147483647L) {
            throw new IOException(jx.a("Cannot buffer entire body for content length: ", jN));
        }
        lu4 lu4VarQ = q();
        try {
            byte[] bArrH = lu4VarQ.h();
            wd0.a(lu4VarQ, null);
            int length = bArrH.length;
            if (jN == -1 || jN == length) {
                return bArrH;
            }
            throw new IOException("Content-Length (" + jN + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wd0.a(lu4VarQ, th);
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        bf3.o(q());
    }

    public abstract long n();

    public abstract lu4 q();
}
