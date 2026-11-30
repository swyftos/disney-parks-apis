package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.j0;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class f<SerializationT extends j0> {
    private final cb0.a a;
    private final Class<SerializationT> b;

    class a extends f<SerializationT> {
        final /* synthetic */ b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(cb0.a aVar, Class cls, b bVar) {
            super(aVar, cls, null);
            this.c = bVar;
        }

        @Override // com.google.crypto.tink.internal.f
        public na0.g d(SerializationT serializationt, na0.v vVar) throws GeneralSecurityException {
            return this.c.a(serializationt, vVar);
        }
    }

    public interface b<SerializationT extends j0> {
        na0.g a(SerializationT serializationt, na0.v vVar) throws GeneralSecurityException;
    }

    /* synthetic */ f(cb0.a aVar, Class cls, a aVar2) {
        this(aVar, cls);
    }

    public static <SerializationT extends j0> f<SerializationT> a(b<SerializationT> bVar, cb0.a aVar, Class<SerializationT> cls) {
        return new a(aVar, cls, bVar);
    }

    public final cb0.a b() {
        return this.a;
    }

    public final Class<SerializationT> c() {
        return this.b;
    }

    public abstract na0.g d(SerializationT serializationt, na0.v vVar) throws GeneralSecurityException;

    private f(cb0.a aVar, Class<SerializationT> cls) {
        this.a = aVar;
        this.b = cls;
    }
}
