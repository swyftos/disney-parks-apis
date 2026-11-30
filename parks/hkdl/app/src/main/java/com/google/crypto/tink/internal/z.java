package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.j0;
import java.security.GeneralSecurityException;
import ob0.t;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class z<ParametersT extends ob0.t, SerializationT extends j0> {
    private final Class<ParametersT> a;
    private final Class<SerializationT> b;

    class a extends z<ParametersT, SerializationT> {
        final /* synthetic */ b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Class cls, Class cls2, b bVar) {
            super(cls, cls2, null);
            this.c = bVar;
        }

        @Override // com.google.crypto.tink.internal.z
        public SerializationT d(ParametersT parameterst) throws GeneralSecurityException {
            return (SerializationT) this.c.a(parameterst);
        }
    }

    public interface b<ParametersT extends ob0.t, SerializationT extends j0> {
        SerializationT a(ParametersT parameterst) throws GeneralSecurityException;
    }

    /* synthetic */ z(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static <ParametersT extends ob0.t, SerializationT extends j0> z<ParametersT, SerializationT> a(b<ParametersT, SerializationT> bVar, Class<ParametersT> cls, Class<SerializationT> cls2) {
        return new a(cls, cls2, bVar);
    }

    public Class<ParametersT> b() {
        return this.a;
    }

    public Class<SerializationT> c() {
        return this.b;
    }

    public abstract SerializationT d(ParametersT parameterst) throws GeneralSecurityException;

    private z(Class<ParametersT> cls, Class<SerializationT> cls2) {
        this.a = cls;
        this.b = cls2;
    }
}
