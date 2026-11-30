package org.chromium.net.impl;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
class q0 {

    interface a<T, E extends Exception> {
        T run() throws Exception;
    }

    public static <T, E extends Exception> T a(a<T, E> aVar, Class<E> cls) throws Exception {
        try {
            return aVar.run();
        } catch (Exception e) {
            if (c(e)) {
                throw e(e);
            }
            if (b(e)) {
                throw d(e);
            }
            if (cls.isInstance(e)) {
                throw e;
            }
            throw e;
        }
    }

    public static boolean b(Exception exc) {
        return o0.a(exc);
    }

    public static boolean c(Exception exc) {
        return i0.a(exc);
    }

    public static org.chromium.net.f d(Exception exc) {
        if (!b(exc)) {
            throw new IllegalArgumentException("Not an Android Cronet exception", exc);
        }
        if (k.a(exc)) {
            return new o(j0.a(exc));
        }
        if (k0.a(exc)) {
            return new l(l0.a(exc));
        }
        if (m0.a(exc)) {
            return new org.chromium.net.impl.a(n0.a(exc));
        }
        if (o0.a(exc)) {
            return new j(p0.a(exc));
        }
        throw new UnsupportedOperationException("Checked exception translation discrepancy", exc);
    }

    public static RuntimeException e(Exception exc) {
        if (!c(exc)) {
            throw new IllegalArgumentException("Not an Android Cronet exception", exc);
        }
        if (!i0.a(exc)) {
            throw new UnsupportedOperationException("Unchecked exception translation discrepancy", exc);
        }
        org.chromium.net.n nVar = new org.chromium.net.n();
        nVar.initCause(exc);
        return nVar;
    }
}
