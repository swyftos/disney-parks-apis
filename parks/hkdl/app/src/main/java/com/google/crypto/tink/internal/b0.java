package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import ob0.g;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class b0<KeyT extends ob0.g, PrimitiveT> {
    private final Class<KeyT> a;
    private final Class<PrimitiveT> b;

    class a extends b0<KeyT, PrimitiveT> {
        final /* synthetic */ b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.c = bVar;
        }

        @Override // com.google.crypto.tink.internal.b0
        public PrimitiveT a(KeyT keyt) throws GeneralSecurityException {
            return (PrimitiveT) this.c.a(keyt);
        }
    }

    public interface b<KeyT extends ob0.g, PrimitiveT> {
        PrimitiveT a(KeyT keyt) throws GeneralSecurityException;
    }

    /* synthetic */ b0(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static <KeyT extends ob0.g, PrimitiveT> b0<KeyT, PrimitiveT> b(b<KeyT, PrimitiveT> bVar, Class<KeyT> cls, Class<PrimitiveT> cls2) {
        return new a(cls, cls2, bVar);
    }

    public abstract PrimitiveT a(KeyT keyt) throws GeneralSecurityException;

    public Class<KeyT> c() {
        return this.a;
    }

    public Class<PrimitiveT> d() {
        return this.b;
    }

    private b0(Class<KeyT> cls, Class<PrimitiveT> cls2) {
        this.a = cls;
        this.b = cls2;
    }
}
