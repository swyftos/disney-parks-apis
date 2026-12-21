package androidx.camera.core.impl;

import java.util.Set;

/* JADX INFO: compiled from: ReadableConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface v extends k {
    @Override // androidx.camera.core.impl.k
    default <ValueT> ValueT a(k.a<ValueT> aVar) {
        return (ValueT) m().a(aVar);
    }

    @Override // androidx.camera.core.impl.k
    default boolean b(k.a<?> aVar) {
        return m().b(aVar);
    }

    @Override // androidx.camera.core.impl.k
    default void c(String str, k.b bVar) {
        m().c(str, bVar);
    }

    @Override // androidx.camera.core.impl.k
    default <ValueT> ValueT d(k.a<ValueT> aVar, k.c cVar) {
        return (ValueT) m().d(aVar, cVar);
    }

    @Override // androidx.camera.core.impl.k
    default Set<k.a<?>> e() {
        return m().e();
    }

    @Override // androidx.camera.core.impl.k
    default Set<k.c> f(k.a<?> aVar) {
        return m().f(aVar);
    }

    @Override // androidx.camera.core.impl.k
    default <ValueT> ValueT g(k.a<ValueT> aVar, ValueT valuet) {
        return (ValueT) m().g(aVar, valuet);
    }

    @Override // androidx.camera.core.impl.k
    default k.c h(k.a<?> aVar) {
        return m().h(aVar);
    }

    k m();
}
