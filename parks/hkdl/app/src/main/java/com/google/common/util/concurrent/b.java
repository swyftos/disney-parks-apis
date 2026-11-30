package com.google.common.util.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class b<I, O, F, T> extends f.a<O> implements Runnable {
    p<? extends I> h;
    F i;

    private static final class a<I, O> extends b<I, O, com.google.common.base.h<? super I, ? extends O>, O> {
        a(p<? extends I> pVar, com.google.common.base.h<? super I, ? extends O> hVar) {
            super(pVar, hVar);
        }

        @Override // com.google.common.util.concurrent.b
        void H(O o) {
            B(o);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.b
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public O G(com.google.common.base.h<? super I, ? extends O> hVar, I i) {
            return hVar.apply(i);
        }
    }

    b(p<? extends I> pVar, F f) {
        this.h = (p) com.google.common.base.p.s(pVar);
        this.i = (F) com.google.common.base.p.s(f);
    }

    static <I, O> p<O> F(p<I> pVar, com.google.common.base.h<? super I, ? extends O> hVar, Executor executor) {
        com.google.common.base.p.s(hVar);
        a aVar = new a(pVar, hVar);
        pVar.addListener(aVar, r.b(executor, aVar));
        return aVar;
    }

    abstract T G(F f, I i) throws Exception;

    abstract void H(T t);

    @Override // com.google.common.util.concurrent.a
    protected final void m() {
        x(this.h);
        this.h = null;
        this.i = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        p<? extends I> pVar = this.h;
        F f = this.i;
        if ((isCancelled() | (pVar == null)) || (f == null)) {
            return;
        }
        this.h = null;
        if (pVar.isCancelled()) {
            D(pVar);
            return;
        }
        try {
            try {
                Object objG = G(f, i.b(pVar));
                this.i = null;
                H(objG);
            } catch (Throwable th) {
                try {
                    u.a(th);
                    C(th);
                } finally {
                    this.i = null;
                }
            }
        } catch (Error e) {
            C(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            C(e2.getCause());
        } catch (Exception e3) {
            C(e3);
        }
    }

    @Override // com.google.common.util.concurrent.a
    protected String y() {
        String str;
        p<? extends I> pVar = this.h;
        F f = this.i;
        String strY = super.y();
        if (pVar != null) {
            str = "inputFuture=[" + pVar + "], ";
        } else {
            str = "";
        }
        if (f != null) {
            return str + "function=[" + f + "]";
        }
        if (strY == null) {
            return null;
        }
        return str + strY;
    }
}
