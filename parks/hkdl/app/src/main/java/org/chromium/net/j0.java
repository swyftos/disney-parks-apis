package org.chromium.net;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class j0 {

    public static abstract class a {
        public abstract a a(String str, String str2);

        public abstract j0 b();

        public abstract a c(String str);

        public abstract a d(int i);

        public abstract a e(h0 h0Var, Executor executor);
    }

    public static abstract class b {
        public void a(j0 j0Var, k0 k0Var) {
        }

        public abstract void b(j0 j0Var, k0 k0Var, f fVar);

        public abstract void c(j0 j0Var, k0 k0Var, ByteBuffer byteBuffer) throws Exception;

        public abstract void d(j0 j0Var, k0 k0Var, String str) throws Exception;

        public abstract void e(j0 j0Var, k0 k0Var) throws Exception;

        public abstract void f(j0 j0Var, k0 k0Var);
    }

    public static abstract class c {
        public abstract void a(int i);
    }

    public abstract void a();

    public abstract void b();

    public abstract void c(ByteBuffer byteBuffer);

    public abstract void d();
}
