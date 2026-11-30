package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public final class q {
    private static final q b = new q();
    private final Map<Class<? extends vb0.t>, a<? extends vb0.t>> a = new HashMap();

    public interface a<ParametersT extends vb0.t> {
    }

    public static q b() {
        return b;
    }

    public synchronized <ParametersT extends vb0.t> void a(a<ParametersT> aVar, Class<ParametersT> cls) throws GeneralSecurityException {
        try {
            a<? extends vb0.t> aVar2 = this.a.get(cls);
            if (aVar2 != null && !aVar2.equals(aVar)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            this.a.put(cls, aVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
