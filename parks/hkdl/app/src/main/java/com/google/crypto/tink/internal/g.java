package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.j0;
import java.security.GeneralSecurityException;
import ob0.g;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class g<KeyT extends ob0.g, SerializationT extends j0> {
    private final Class<KeyT> a;
    private final Class<SerializationT> b;

    class a extends g<KeyT, SerializationT> {
        final /* synthetic */ b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.c = bVar;
        }

        @Override // com.google.crypto.tink.internal.g
        public SerializationT d(KeyT keyt, ob0.v vVar) throws GeneralSecurityException {
            return (SerializationT) this.c.a(keyt, vVar);
        }
    }

    public interface b<KeyT extends ob0.g, SerializationT extends j0> {
        SerializationT a(KeyT keyt, ob0.v vVar) throws GeneralSecurityException;
    }

    /* synthetic */ g(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static <KeyT extends ob0.g, SerializationT extends j0> g<KeyT, SerializationT> a(b<KeyT, SerializationT> bVar, Class<KeyT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    public Class<KeyT> b() {
        return this.a;
    }

    public Class<SerializationT> c() {
        return this.b;
    }

    public abstract SerializationT d(KeyT keyt, ob0.v vVar) throws GeneralSecurityException;

    private g(Class<KeyT> cls, Class<SerializationT> cls2) {
        this.a = cls;
        this.b = cls2;
    }
}
