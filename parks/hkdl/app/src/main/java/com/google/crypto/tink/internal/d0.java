package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class d0 {
    private final Map<c, b0<?, ?>> a;
    private final Map<Class<?>, e0<?, ?>> b;

    private static final class c {
        private final Class<?> a;
        private final Class<?> b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.a.equals(this.a) && cVar.b.equals(this.b);
        }

        public int hashCode() {
            return Objects.hash(this.a, this.b);
        }

        public String toString() {
            return this.a.getSimpleName() + " with primitive type: " + this.b.getSimpleName();
        }

        private c(Class<?> cls, Class<?> cls2) {
            this.a = cls;
            this.b = cls2;
        }
    }

    public static /* synthetic */ Object a(d0 d0Var, e0 e0Var, h.a aVar) {
        d0Var.getClass();
        return d0Var.f(aVar.getKey(), e0Var.b());
    }

    public static b d() {
        return new b();
    }

    public static b e(d0 d0Var) {
        return new b();
    }

    private <InnerPrimitiveT, WrappedPrimitiveT> WrappedPrimitiveT h(h hVar, l lVar, final e0<InnerPrimitiveT, WrappedPrimitiveT> e0Var) throws GeneralSecurityException {
        return e0Var.c(hVar, lVar, new e0.a() { // from class: com.google.crypto.tink.internal.c0
            @Override // com.google.crypto.tink.internal.e0.a
            public final Object a(h.a aVar) {
                return d0.a(this.a, e0Var, aVar);
            }
        });
    }

    public <KeyT extends ob0.g, PrimitiveT> PrimitiveT f(KeyT keyt, Class<PrimitiveT> cls) throws GeneralSecurityException {
        c cVar = new c(keyt.getClass(), cls);
        if (this.a.containsKey(cVar)) {
            return (PrimitiveT) this.a.get(cVar).a(keyt);
        }
        throw new GeneralSecurityException("No PrimitiveConstructor for " + cVar + " available, see https://developers.google.com/tink/faq/registration_errors");
    }

    public <WrappedPrimitiveT> WrappedPrimitiveT g(h hVar, l lVar, Class<WrappedPrimitiveT> cls) throws GeneralSecurityException {
        if (this.b.containsKey(cls)) {
            return (WrappedPrimitiveT) h(hVar, lVar, this.b.get(cls));
        }
        throw new GeneralSecurityException("No wrapper found for " + cls);
    }

    public static final class b {
        private final Map<c, b0<?, ?>> a;
        private final Map<Class<?>, e0<?, ?>> b;

        public d0 c() {
            return new d0(this);
        }

        public <KeyT extends ob0.g, PrimitiveT> b d(b0<KeyT, PrimitiveT> b0Var) throws GeneralSecurityException {
            if (b0Var == null) {
                throw new NullPointerException("primitive constructor must be non-null");
            }
            c cVar = new c(b0Var.c(), b0Var.d());
            if (!this.a.containsKey(cVar)) {
                this.a.put(cVar, b0Var);
                return this;
            }
            b0<?, ?> b0Var2 = this.a.get(cVar);
            if (b0Var2.equals(b0Var) && b0Var.equals(b0Var2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + cVar);
        }

        public <InputPrimitiveT, WrapperPrimitiveT> b e(e0<InputPrimitiveT, WrapperPrimitiveT> e0Var) throws GeneralSecurityException {
            if (e0Var == null) {
                throw new NullPointerException("wrapper must be non-null");
            }
            Class<WrapperPrimitiveT> clsA = e0Var.a();
            if (!this.b.containsKey(clsA)) {
                this.b.put(clsA, e0Var);
                return this;
            }
            e0<?, ?> e0Var2 = this.b.get(clsA);
            if (e0Var2.equals(e0Var) && e0Var.equals(e0Var2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + clsA);
        }

        private b() {
            this.a = new HashMap();
            this.b = new HashMap();
        }

        private b(d0 d0Var) {
            this.a = new HashMap(d0Var.a);
            this.b = new HashMap(d0Var.b);
        }
    }

    private d0(b bVar) {
        this.a = new HashMap(bVar.a);
        this.b = new HashMap(bVar.b);
    }
}
