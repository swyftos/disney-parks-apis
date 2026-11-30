package com.google.crypto.tink.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class l {
    public static final l b = b().a();
    private final Map<String, String> a;

    public static final class b {
        private HashMap<String, String> a = new HashMap<>();

        public l a() {
            if (this.a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            l lVar = new l(Collections.unmodifiableMap(this.a));
            this.a = null;
            return lVar;
        }
    }

    public static b b() {
        return new b();
    }

    public boolean a() {
        return this.a.isEmpty();
    }

    public boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.a.equals(((l) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }

    private l(Map<String, String> map) {
        this.a = map;
    }
}
