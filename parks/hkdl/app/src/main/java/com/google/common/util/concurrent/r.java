package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class r {

    class a implements Executor {
        final /* synthetic */ Executor a;
        final /* synthetic */ com.google.common.util.concurrent.a b;

        a(Executor executor, com.google.common.util.concurrent.a aVar) {
            this.a = executor;
            this.b = aVar;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.a.execute(runnable);
            } catch (RejectedExecutionException e) {
                this.b.C(e);
            }
        }
    }

    public static Executor a() {
        return c.INSTANCE;
    }

    static Executor b(Executor executor, com.google.common.util.concurrent.a<?> aVar) {
        com.google.common.base.p.s(executor);
        com.google.common.base.p.s(aVar);
        return executor == a() ? executor : new a(executor, aVar);
    }
}
