package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ki1 {
    public static final Closeable a = new Closeable() { // from class: com.snap.camerakit.internal.gi1
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            ki1.d();
        }
    };

    public static final nj1 a(nj1 nj1Var, gc0... gc0VarArr) {
        vc0.j(nj1Var, "<this>");
        nj1 nj1Var2 = new nj1((gc0[]) Arrays.copyOf(gc0VarArr, gc0VarArr.length));
        nj1Var.a(nj1Var2);
        return nj1Var2;
    }

    public static final j95 b(final Closeable closeable) {
        vc0.j(closeable, "<this>");
        return gc0.i(new jz4() { // from class: com.snap.camerakit.internal.ii1
            @Override // com.snap.camerakit.internal.jz4
            public final void run() throws IOException {
                ki1.f(closeable);
            }
        });
    }

    public static final Closeable c(final gc0 gc0Var) {
        return new Closeable() { // from class: com.snap.camerakit.internal.ji1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                ki1.e(gc0Var);
            }
        };
    }

    public static final void d() {
    }

    public static final void e(gc0 gc0Var) {
        vc0.j(gc0Var, "$this_toCloseable");
        gc0Var.c();
    }

    public static final void f(Closeable closeable) throws IOException {
        vc0.j(closeable, "$this_toDisposable");
        closeable.close();
    }
}
