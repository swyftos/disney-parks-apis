package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class k0 {
    private final Map<d, g<?, ?>> a;
    private final Map<c, f<?>> b;
    private final Map<d, z<?, ?>> c;
    private final Map<c, y<?>> d;

    private static class c {
        private final Class<? extends j0> a;
        private final dc0.a b;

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
            return this.a.getSimpleName() + ", object identifier: " + this.b;
        }

        private c(Class<? extends j0> cls, dc0.a aVar) {
            this.a = cls;
            this.b = aVar;
        }
    }

    private static class d {
        private final Class<?> a;
        private final Class<? extends j0> b;

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return dVar.a.equals(this.a) && dVar.b.equals(this.b);
        }

        public int hashCode() {
            return Objects.hash(this.a, this.b);
        }

        public String toString() {
            return this.a.getSimpleName() + " with serialization type: " + this.b.getSimpleName();
        }

        private d(Class<?> cls, Class<? extends j0> cls2) {
            this.a = cls;
            this.b = cls2;
        }
    }

    public <SerializationT extends j0> boolean e(SerializationT serializationt) {
        return this.b.containsKey(new c(serializationt.getClass(), serializationt.a()));
    }

    public <SerializationT extends j0> boolean f(SerializationT serializationt) {
        return this.d.containsKey(new c(serializationt.getClass(), serializationt.a()));
    }

    public <SerializationT extends j0> ob0.g g(SerializationT serializationt, ob0.v vVar) throws GeneralSecurityException {
        c cVar = new c(serializationt.getClass(), serializationt.a());
        if (this.b.containsKey(cVar)) {
            return this.b.get(cVar).d(serializationt, vVar);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + cVar + " available");
    }

    public <SerializationT extends j0> ob0.t h(SerializationT serializationt) throws GeneralSecurityException {
        c cVar = new c(serializationt.getClass(), serializationt.a());
        if (this.d.containsKey(cVar)) {
            return this.d.get(cVar).d(serializationt);
        }
        throw new GeneralSecurityException("No Parameters Parser for requested key type " + cVar + " available");
    }

    public <KeyT extends ob0.g, SerializationT extends j0> SerializationT i(KeyT keyt, Class<SerializationT> cls, ob0.v vVar) throws GeneralSecurityException {
        d dVar = new d(keyt.getClass(), cls);
        if (this.a.containsKey(dVar)) {
            return (SerializationT) this.a.get(dVar).d(keyt, vVar);
        }
        throw new GeneralSecurityException("No Key serializer for " + dVar + " available");
    }

    public <ParametersT extends ob0.t, SerializationT extends j0> SerializationT j(ParametersT parameterst, Class<SerializationT> cls) throws GeneralSecurityException {
        d dVar = new d(parameterst.getClass(), cls);
        if (this.c.containsKey(dVar)) {
            return (SerializationT) this.c.get(dVar).d(parameterst);
        }
        throw new GeneralSecurityException("No Key Format serializer for " + dVar + " available");
    }

    private k0(b bVar) {
        this.a = new HashMap(bVar.a);
        this.b = new HashMap(bVar.b);
        this.c = new HashMap(bVar.c);
        this.d = new HashMap(bVar.d);
    }

    public static final class b {
        private final Map<d, g<?, ?>> a;
        private final Map<c, f<?>> b;
        private final Map<d, z<?, ?>> c;
        private final Map<c, y<?>> d;

        public b() {
            this.a = new HashMap();
            this.b = new HashMap();
            this.c = new HashMap();
            this.d = new HashMap();
        }

        public k0 e() {
            return new k0(this);
        }

        public <SerializationT extends j0> b f(f<SerializationT> fVar) throws GeneralSecurityException {
            c cVar = new c(fVar.c(), fVar.b());
            if (!this.b.containsKey(cVar)) {
                this.b.put(cVar, fVar);
                return this;
            }
            f<?> fVar2 = this.b.get(cVar);
            if (fVar2.equals(fVar) && fVar.equals(fVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        public <KeyT extends ob0.g, SerializationT extends j0> b g(g<KeyT, SerializationT> gVar) throws GeneralSecurityException {
            d dVar = new d(gVar.b(), gVar.c());
            if (!this.a.containsKey(dVar)) {
                this.a.put(dVar, gVar);
                return this;
            }
            g<?, ?> gVar2 = this.a.get(dVar);
            if (gVar2.equals(gVar) && gVar.equals(gVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public <SerializationT extends j0> b h(y<SerializationT> yVar) throws GeneralSecurityException {
            c cVar = new c(yVar.c(), yVar.b());
            if (!this.d.containsKey(cVar)) {
                this.d.put(cVar, yVar);
                return this;
            }
            y<?> yVar2 = this.d.get(cVar);
            if (yVar2.equals(yVar) && yVar.equals(yVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        public <ParametersT extends ob0.t, SerializationT extends j0> b i(z<ParametersT, SerializationT> zVar) throws GeneralSecurityException {
            d dVar = new d(zVar.b(), zVar.c());
            if (!this.c.containsKey(dVar)) {
                this.c.put(dVar, zVar);
                return this;
            }
            z<?, ?> zVar2 = this.c.get(dVar);
            if (zVar2.equals(zVar) && zVar.equals(zVar2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public b(k0 k0Var) {
            this.a = new HashMap(k0Var.a);
            this.b = new HashMap(k0Var.b);
            this.c = new HashMap(k0Var.c);
            this.d = new HashMap(k0Var.d);
        }
    }
}
