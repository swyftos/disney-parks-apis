package io.realm;

import io.realm.internal.OsList;
import java.util.Locale;

/* JADX INFO: renamed from: io.realm.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1483b extends AbstractC1625x<byte[]> {
    C1483b(AbstractC1477a abstractC1477a, OsList osList, Class<byte[]> cls) {
        super(abstractC1477a, osList, cls);
    }

    @Override // io.realm.AbstractC1625x
    public void c(Object obj) {
        this.b.a((byte[]) obj);
    }

    @Override // io.realm.AbstractC1625x
    protected void e(Object obj) {
        if (obj != null && !(obj instanceof byte[])) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "byte[]", obj.getClass().getName()));
        }
    }

    @Override // io.realm.AbstractC1625x
    public boolean g() {
        return false;
    }

    @Override // io.realm.AbstractC1625x
    public void l(int i, Object obj) {
        this.b.u(i, (byte[]) obj);
    }

    @Override // io.realm.AbstractC1625x
    protected void s(int i, Object obj) {
        this.b.L(i, (byte[]) obj);
    }

    @Override // io.realm.AbstractC1625x
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public byte[] h(int i) {
        return (byte[]) this.b.t(i);
    }
}
