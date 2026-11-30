package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.j0;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public abstract class f<SerializationT extends j0> {
    private final kc0.a a;
    private final Class<SerializationT> b;

    class a extends f<SerializationT> {
        final /* synthetic */ b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kc0.a aVar, Class cls, b bVar) {
            super(aVar, cls, null);
            this.c = bVar;
        }

        @Override // com.google.crypto.tink.internal.f
        public vb0.g d(SerializationT serializationt, vb0.v vVar) throws GeneralSecurityException {
            return this.c.a(serializationt, vVar);
        }
    }

    public interface b<SerializationT extends j0> {
        vb0.g a(SerializationT serializationt, vb0.v vVar) throws GeneralSecurityException;
    }

    /* synthetic */ f(kc0.a aVar, Class cls, a aVar2) {
        this(aVar, cls);
    }

    public static <SerializationT extends j0> f<SerializationT> a(b<SerializationT> bVar, kc0.a aVar, Class<SerializationT> cls) {
        return new a(aVar, cls, bVar);
    }

    public final kc0.a b() {
        return this.a;
    }

    public final Class<SerializationT> c() {
        return this.b;
    }

    public abstract vb0.g d(SerializationT serializationt, vb0.v vVar) throws GeneralSecurityException;

    private f(kc0.a aVar, Class<SerializationT> cls) {
        this.a = aVar;
        this.b = cls;
    }
}
