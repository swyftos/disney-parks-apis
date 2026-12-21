package io.realm;

import io.realm.internal.OsList;
import java.util.Locale;
import org.bson.types.Decimal128;

/* JADX INFO: renamed from: io.realm.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3525j extends AbstractC3606x<Decimal128> {
    C3525j(AbstractC3452a abstractC3452a, OsList osList, Class<Decimal128> cls) {
        super(abstractC3452a, osList, cls);
    }

    @Override // io.realm.AbstractC3606x
    public void c(Object obj) {
        this.f37509b.d((Decimal128) obj);
    }

    @Override // io.realm.AbstractC3606x
    protected void e(Object obj) {
        if (obj != null && !(obj instanceof Decimal128)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "org.bson.types.Decimal128", obj.getClass().getName()));
        }
    }

    @Override // io.realm.AbstractC3606x
    public boolean g() {
        return false;
    }

    @Override // io.realm.AbstractC3606x
    public void l(int i10, Object obj) {
        this.f37509b.x(i10, (Decimal128) obj);
    }

    @Override // io.realm.AbstractC3606x
    protected void s(int i10, Object obj) {
        this.f37509b.O(i10, (Decimal128) obj);
    }

    @Override // io.realm.AbstractC3606x
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Decimal128 h(int i10) {
        return (Decimal128) this.f37509b.t(i10);
    }
}
