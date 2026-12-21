package io.realm;

import io.realm.internal.core.NativeRealmAny;
import java.util.Collections;

/* JADX INFO: renamed from: io.realm.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RealmAnyOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C3459b0 extends Q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<? extends Z> f34674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Z f34675d;

    C3459b0(Z z10) {
        super(N.a.OBJECT);
        this.f34675d = z10;
        this.f34674c = z10.getClass();
    }

    private static <T extends Z> T h(AbstractC3452a abstractC3452a, Class<T> cls, NativeRealmAny nativeRealmAny) {
        return (T) abstractC3452a.R(cls, nativeRealmAny.getRealmModelRowKey(), false, Collections.EMPTY_LIST);
    }

    @Override // io.realm.Q
    protected NativeRealmAny a() {
        if (this.f34675d instanceof io.realm.internal.o) {
            return new NativeRealmAny((io.realm.internal.o) g(io.realm.internal.o.class));
        }
        throw new IllegalStateException("Native RealmAny instances only allow managed Realm objects or primitives");
    }

    public boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        C3459b0 c3459b0 = (C3459b0) obj;
        Z z10 = this.f34675d;
        if (z10 == null) {
            return c3459b0.f34675d == null;
        }
        return z10.equals(c3459b0.f34675d);
    }

    @Override // io.realm.Q
    Class<?> f() {
        boolean zIsAssignableFrom = io.realm.internal.o.class.isAssignableFrom(this.f34674c);
        Class<? extends Z> cls = this.f34674c;
        return zIsAssignableFrom ? cls.getSuperclass() : cls;
    }

    @Override // io.realm.Q
    <T> T g(Class<T> cls) {
        return cls.cast(this.f34675d);
    }

    public int hashCode() {
        return this.f34675d.hashCode();
    }

    public String toString() {
        return this.f34675d.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T extends Z> C3459b0(AbstractC3452a abstractC3452a, NativeRealmAny nativeRealmAny, Class<T> cls) {
        super(N.a.OBJECT, nativeRealmAny);
        this.f34674c = cls;
        this.f34675d = h(abstractC3452a, cls, nativeRealmAny);
    }
}
