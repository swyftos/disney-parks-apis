package io.realm;

import io.realm.internal.OsList;
import java.util.Locale;

/* JADX INFO: renamed from: io.realm.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3601w<T> extends AbstractC3606x<T> {
    C3601w(AbstractC3452a abstractC3452a, OsList osList, Class<T> cls) {
        super(abstractC3452a, osList, cls);
    }

    @Override // io.realm.AbstractC3606x
    public void c(Object obj) {
        this.f37509b.g(((Number) obj).longValue());
    }

    @Override // io.realm.AbstractC3606x
    protected void e(Object obj) {
        if (obj != null && !(obj instanceof Number)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.lang.Long, java.lang.Integer, java.lang.Short, java.lang.Byte", obj.getClass().getName()));
        }
    }

    @Override // io.realm.AbstractC3606x
    public boolean g() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Long] */
    @Override // io.realm.AbstractC3606x
    public T h(int i10) {
        ?? r10 = (T) ((Long) this.f37509b.t(i10));
        if (r10 == 0) {
            return null;
        }
        Class<T> cls = this.f37510c;
        if (cls == Long.class) {
            return r10;
        }
        if (cls == Integer.class) {
            return cls.cast(Integer.valueOf(r10.intValue()));
        }
        if (cls == Short.class) {
            return cls.cast(Short.valueOf(r10.shortValue()));
        }
        if (cls == Byte.class) {
            return cls.cast(Byte.valueOf(r10.byteValue()));
        }
        throw new IllegalStateException("Unexpected element type: " + this.f37510c.getName());
    }

    @Override // io.realm.AbstractC3606x
    public void l(int i10, Object obj) {
        this.f37509b.A(i10, ((Number) obj).longValue());
    }

    @Override // io.realm.AbstractC3606x
    protected void s(int i10, Object obj) {
        this.f37509b.R(i10, ((Number) obj).longValue());
    }
}
