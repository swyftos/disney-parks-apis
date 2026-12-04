package io.realm;

import io.realm.internal.core.NativeRealmAny;
import java.util.Collections;

/* JADX INFO: renamed from: io.realm.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class C1484b0 extends Q {
    private final Class<? extends Z> c;
    private final Z d;

    C1484b0(Z z) {
        super(N.a.OBJECT);
        this.d = z;
        this.c = z.getClass();
    }

    private static <T extends Z> T h(AbstractC1477a abstractC1477a, Class<T> cls, NativeRealmAny nativeRealmAny) {
        return (T) abstractC1477a.Q(cls, nativeRealmAny.getRealmModelRowKey(), false, Collections.EMPTY_LIST);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        if (this.d instanceof io.realm.internal.o) {
            return new NativeRealmAny((io.realm.internal.o) g(io.realm.internal.o.class));
        }
        throw new IllegalStateException("Native RealmAny instances only allow managed Realm objects or primitives");
    }

    public boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        C1484b0 c1484b0 = (C1484b0) obj;
        Z z = this.d;
        if (z == null) {
            return c1484b0.d == null;
        }
        return z.equals(c1484b0.d);
    }

    @Override // io.realm.Q
    Class<?> f() {
        boolean zIsAssignableFrom = io.realm.internal.o.class.isAssignableFrom(this.c);
        Class<? extends Z> cls = this.c;
        return zIsAssignableFrom ? cls.getSuperclass() : cls;
    }

    @Override // io.realm.Q
    <T> T g(Class<T> cls) {
        return cls.cast(this.d);
    }

    public int hashCode() {
        return this.d.hashCode();
    }

    public String toString() {
        return this.d.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T extends Z> C1484b0(AbstractC1477a abstractC1477a, NativeRealmAny nativeRealmAny, Class<T> cls) {
        super(N.a.OBJECT, nativeRealmAny);
        this.c = cls;
        this.d = h(abstractC1477a, cls, nativeRealmAny);
    }
}
