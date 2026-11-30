package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes34.dex */
public final class w {
    private static final w b = (w) l0.a(new l0.a() { // from class: com.google.crypto.tink.internal.u
        @Override // com.google.crypto.tink.internal.l0.a
        public final Object get() {
            return w.b();
        }
    });
    private final AtomicReference<k0> a = new AtomicReference<>(new k0.b().e());

    /* JADX INFO: Access modifiers changed from: private */
    public static w b() throws GeneralSecurityException {
        w wVar = new w();
        wVar.k(g.a(new g.b() { // from class: com.google.crypto.tink.internal.v
            @Override // com.google.crypto.tink.internal.g.b
            public final j0 a(vb0.g gVar, vb0.v vVar) {
                return ((j) gVar).e(vVar);
            }
        }, j.class, f0.class));
        return wVar;
    }

    public static w c() {
        return b;
    }

    public <SerializationT extends j0> boolean d(SerializationT serializationt) {
        return this.a.get().e(serializationt);
    }

    public <SerializationT extends j0> boolean e(SerializationT serializationt) {
        return this.a.get().f(serializationt);
    }

    public <SerializationT extends j0> vb0.g f(SerializationT serializationt, vb0.v vVar) throws GeneralSecurityException {
        return this.a.get().g(serializationt, vVar);
    }

    public vb0.g g(f0 f0Var, vb0.v vVar) throws GeneralSecurityException {
        return !d(f0Var) ? new j(f0Var, vVar) : f(f0Var, vVar);
    }

    public <SerializationT extends j0> vb0.t h(SerializationT serializationt) throws GeneralSecurityException {
        return this.a.get().h(serializationt);
    }

    public vb0.t i(g0 g0Var) throws GeneralSecurityException {
        return !e(g0Var) ? new k(g0Var) : h(g0Var);
    }

    public synchronized <SerializationT extends j0> void j(f<SerializationT> fVar) throws GeneralSecurityException {
        this.a.set(new k0.b(this.a.get()).f(fVar).e());
    }

    public synchronized <KeyT extends vb0.g, SerializationT extends j0> void k(g<KeyT, SerializationT> gVar) throws GeneralSecurityException {
        this.a.set(new k0.b(this.a.get()).g(gVar).e());
    }

    public synchronized <SerializationT extends j0> void l(y<SerializationT> yVar) throws GeneralSecurityException {
        this.a.set(new k0.b(this.a.get()).h(yVar).e());
    }

    public synchronized <ParametersT extends vb0.t, SerializationT extends j0> void m(z<ParametersT, SerializationT> zVar) throws GeneralSecurityException {
        this.a.set(new k0.b(this.a.get()).i(zVar).e());
    }

    public <KeyT extends vb0.g, SerializationT extends j0> SerializationT n(KeyT keyt, Class<SerializationT> cls, vb0.v vVar) throws GeneralSecurityException {
        return (SerializationT) this.a.get().i(keyt, cls, vVar);
    }

    public <ParametersT extends vb0.t, SerializationT extends j0> SerializationT o(ParametersT parameterst, Class<SerializationT> cls) throws GeneralSecurityException {
        return (SerializationT) this.a.get().j(parameterst, cls);
    }
}
