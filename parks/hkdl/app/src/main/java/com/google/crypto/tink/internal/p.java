package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class p {
    private static final a<k> b = new a() { // from class: com.google.crypto.tink.internal.o
        @Override // com.google.crypto.tink.internal.p.a
        public final ob0.g a(ob0.t tVar, Integer num) {
            return p.e((k) tVar, num);
        }
    };
    private static final p c = g();
    private final Map<Class<? extends ob0.t>, a<? extends ob0.t>> a = new HashMap();

    public interface a<ParametersT extends ob0.t> {
        ob0.g a(ParametersT parameterst, Integer num) throws GeneralSecurityException;
    }

    private synchronized <ParametersT extends ob0.t> ob0.g d(ParametersT parameterst, Integer num) throws GeneralSecurityException {
        a<? extends ob0.t> aVar;
        aVar = this.a.get(parameterst.getClass());
        if (aVar == null) {
            throw new GeneralSecurityException("Cannot create a new key for parameters " + parameterst + ": no key creator for this class was registered.");
        }
        return aVar.a(parameterst, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static j e(k kVar, Integer num) throws GeneralSecurityException {
        zb0.g0 g0VarD = kVar.b().d();
        ob0.h<?> hVarC = e.d().c(g0VarD.W());
        if (!e.d().f(g0VarD.W())) {
            throw new GeneralSecurityException("Creating new keys is not allowed.");
        }
        zb0.e0 e0VarB = hVarC.b(g0VarD.X());
        return new j(f0.b(e0VarB.W(), e0VarB.X(), e0VarB.V(), g0VarD.V(), num), ob0.f.a());
    }

    public static p f() {
        return c;
    }

    private static p g() {
        p pVar = new p();
        try {
            pVar.b(b, k.class);
            return pVar;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("unexpected error.", e);
        }
    }

    public synchronized <ParametersT extends ob0.t> void b(a<ParametersT> aVar, Class<ParametersT> cls) throws GeneralSecurityException {
        try {
            a<? extends ob0.t> aVar2 = this.a.get(cls);
            if (aVar2 != null && !aVar2.equals(aVar)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + cls + " already inserted");
            }
            this.a.put(cls, aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public ob0.g c(ob0.t tVar, Integer num) throws GeneralSecurityException {
        return d(tVar, num);
    }
}
