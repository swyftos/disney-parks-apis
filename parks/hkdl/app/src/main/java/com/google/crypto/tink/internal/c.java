package com.google.crypto.tink.internal;

import java.lang.Enum;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class c<E extends Enum<E>, O> {
    private final Map<E, O> a;
    private final Map<O, E> b;

    public static final class b<E extends Enum<E>, O> {
        Map<E, O> a;
        Map<O, E> b;

        public b<E, O> a(E e, O o) {
            this.a.put(e, o);
            this.b.put(o, e);
            return this;
        }

        public c<E, O> b() {
            return new c<>(Collections.unmodifiableMap(this.a), Collections.unmodifiableMap(this.b));
        }

        private b() {
            this.a = new HashMap();
            this.b = new HashMap();
        }
    }

    public static <E extends Enum<E>, O> b<E, O> a() {
        return new b<>();
    }

    public O b(E e) throws GeneralSecurityException {
        O o = this.a.get(e);
        if (o != null) {
            return o;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: " + e);
    }

    public E c(O o) throws GeneralSecurityException {
        E e = this.b.get(o);
        if (e != null) {
            return e;
        }
        throw new GeneralSecurityException("Unable to convert object enum: " + o);
    }

    private c(Map<E, O> map, Map<O, E> map2) {
        this.a = map;
        this.b = map2;
    }
}
