package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class q {
    private static final q b = new q();
    private final Map<Class<? extends ob0.t>, a<? extends ob0.t>> a = new HashMap();

    public interface a<ParametersT extends ob0.t> {
    }

    public static q b() {
        return b;
    }

    public synchronized <ParametersT extends ob0.t> void a(a<ParametersT> aVar, Class<ParametersT> cls) throws GeneralSecurityException {
        try {
            a<? extends ob0.t> aVar2 = this.a.get(cls);
            if (aVar2 != null && !aVar2.equals(aVar)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            this.a.put(cls, aVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
