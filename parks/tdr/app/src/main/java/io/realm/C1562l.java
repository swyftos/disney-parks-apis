package io.realm;

import io.realm.internal.OsList;
import java.util.Locale;

/* JADX INFO: renamed from: io.realm.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1562l extends AbstractC1625x<Double> {
    C1562l(AbstractC1477a abstractC1477a, OsList osList, Class<Double> cls) {
        super(abstractC1477a, osList, cls);
    }

    @Override // io.realm.AbstractC1625x
    public void c(Object obj) {
        this.b.e(((Number) obj).doubleValue());
    }

    @Override // io.realm.AbstractC1625x
    protected void e(Object obj) {
        if (obj != null && !(obj instanceof Number)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.lang.Number", obj.getClass().getName()));
        }
    }

    @Override // io.realm.AbstractC1625x
    public boolean g() {
        return false;
    }

    @Override // io.realm.AbstractC1625x
    public void l(int i, Object obj) {
        this.b.y(i, ((Number) obj).doubleValue());
    }

    @Override // io.realm.AbstractC1625x
    protected void s(int i, Object obj) {
        this.b.P(i, ((Number) obj).doubleValue());
    }

    @Override // io.realm.AbstractC1625x
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Double h(int i) {
        return (Double) this.b.t(i);
    }
}
