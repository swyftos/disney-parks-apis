package org.chromium.net;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class f0 {

    public static abstract class a {
        private final Executor a;

        public a(Executor executor) {
            if (executor == null) {
                throw new IllegalStateException("Executor must not be null");
            }
            this.a = executor;
        }

        public abstract Executor a();

        public abstract void b(f0 f0Var);
    }

    public static abstract class b {
    }
}
