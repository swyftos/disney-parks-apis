package io.realm;

import io.realm.internal.OsList;
import java.util.Locale;

/* JADX INFO: renamed from: io.realm.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1495d extends AbstractC1625x<Boolean> {
    C1495d(AbstractC1477a abstractC1477a, OsList osList, Class<Boolean> cls) {
        super(abstractC1477a, osList, cls);
    }

    @Override // io.realm.AbstractC1625x
    public void c(Object obj) {
        this.b.b(((Boolean) obj).booleanValue());
    }

    @Override // io.realm.AbstractC1625x
    protected void e(Object obj) {
        if (obj != null && !(obj instanceof Boolean)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.lang.Boolean", obj.getClass().getName()));
        }
    }

    @Override // io.realm.AbstractC1625x
    public boolean g() {
        return false;
    }

    @Override // io.realm.AbstractC1625x
    public void l(int i, Object obj) {
        this.b.v(i, ((Boolean) obj).booleanValue());
    }

    @Override // io.realm.AbstractC1625x
    protected void s(int i, Object obj) {
        this.b.M(i, ((Boolean) obj).booleanValue());
    }

    @Override // io.realm.AbstractC1625x
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Boolean h(int i) {
        return (Boolean) this.b.t(i);
    }
}
