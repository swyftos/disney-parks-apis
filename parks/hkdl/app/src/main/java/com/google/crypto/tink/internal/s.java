package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class s {
    private static final s b = new s();
    private final Map<String, ob0.t> a = new HashMap();

    s() {
    }

    public static s b() {
        return b;
    }

    public synchronized ob0.t a(String str) throws GeneralSecurityException {
        if (!this.a.containsKey(str)) {
            throw new GeneralSecurityException("Name " + str + " does not exist");
        }
        return this.a.get(str);
    }

    public synchronized void c(String str, ob0.t tVar) throws GeneralSecurityException {
        try {
            if (!this.a.containsKey(str)) {
                this.a.put(str, tVar);
                return;
            }
            if (this.a.get(str).equals(tVar)) {
                return;
            }
            throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + this.a.get(str) + "), cannot insert " + tVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void d(Map<String, ob0.t> map) throws GeneralSecurityException {
        for (Map.Entry<String, ob0.t> entry : map.entrySet()) {
            c(entry.getKey(), entry.getValue());
        }
    }
}
