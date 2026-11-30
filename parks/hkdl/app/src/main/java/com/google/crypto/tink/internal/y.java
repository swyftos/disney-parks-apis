package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.j0;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class y<SerializationT extends j0> {
    private final dc0.a a;
    private final Class<SerializationT> b;

    class a extends y<SerializationT> {
        final /* synthetic */ b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(dc0.a aVar, Class cls, b bVar) {
            super(aVar, cls, null);
            this.c = bVar;
        }

        @Override // com.google.crypto.tink.internal.y
        public ob0.t d(SerializationT serializationt) throws GeneralSecurityException {
            return this.c.a(serializationt);
        }
    }

    public interface b<SerializationT extends j0> {
        ob0.t a(SerializationT serializationt) throws GeneralSecurityException;
    }

    /* synthetic */ y(dc0.a aVar, Class cls, a aVar2) {
        this(aVar, cls);
    }

    public static <SerializationT extends j0> y<SerializationT> a(b<SerializationT> bVar, dc0.a aVar, Class<SerializationT> cls) {
        return new a(aVar, cls, bVar);
    }

    public final dc0.a b() {
        return this.a;
    }

    public final Class<SerializationT> c() {
        return this.b;
    }

    public abstract ob0.t d(SerializationT serializationt) throws GeneralSecurityException;

    private y(dc0.a aVar, Class<SerializationT> cls) {
        this.a = aVar;
        this.b = cls;
    }
}
