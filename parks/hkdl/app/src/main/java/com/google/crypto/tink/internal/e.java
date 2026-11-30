package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e {
    private static final Logger c = Logger.getLogger(e.class.getName());
    private static final e d = new e();
    private ConcurrentMap<String, ob0.h<?>> a = new ConcurrentHashMap();
    private ConcurrentMap<String, Boolean> b = new ConcurrentHashMap();

    private synchronized ob0.h<?> b(String str) throws GeneralSecurityException {
        if (!this.a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str + ", see https://developers.google.com/tink/faq/registration_errors");
        }
        return this.a.get(str);
    }

    public static e d() {
        return d;
    }

    private synchronized void e(ob0.h<?> hVar, boolean z, boolean z2) throws GeneralSecurityException {
        try {
            String strD = hVar.d();
            if (z2 && this.b.containsKey(strD) && !this.b.get(strD).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type " + strD);
            }
            ob0.h<?> hVar2 = this.a.get(strD);
            if (hVar2 != null && !hVar2.getClass().equals(hVar.getClass())) {
                c.warning("Attempted overwrite of a registered key manager for key type " + strD);
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strD, hVar2.getClass().getName(), hVar.getClass().getName()));
            }
            if (z) {
                this.a.put(strD, hVar);
            } else {
                this.a.putIfAbsent(strD, hVar);
            }
            this.b.put(strD, Boolean.valueOf(z2));
        } catch (Throwable th) {
            throw th;
        }
    }

    public <P> ob0.h<P> a(String str, Class<P> cls) throws GeneralSecurityException {
        ob0.h<P> hVar = (ob0.h<P>) b(str);
        if (hVar.a().equals(cls)) {
            return hVar;
        }
        throw new GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + hVar.getClass() + ", which only supports: " + hVar.a());
    }

    public ob0.h<?> c(String str) throws GeneralSecurityException {
        return b(str);
    }

    public boolean f(String str) {
        return this.b.get(str).booleanValue();
    }

    public synchronized <P> void g(ob0.h<P> hVar, boolean z) throws GeneralSecurityException {
        h(hVar, com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS, z);
    }

    public synchronized <P> void h(ob0.h<P> hVar, com.google.crypto.tink.config.internal.b.EnumC0027b enumC0027b, boolean z) throws GeneralSecurityException {
        if (!enumC0027b.isCompatible()) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        e(hVar, false, z);
    }
}
