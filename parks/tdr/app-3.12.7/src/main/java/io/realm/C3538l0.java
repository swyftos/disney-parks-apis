package io.realm;

import io.realm.internal.OsList;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: renamed from: io.realm.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3538l0 extends AbstractC3606x<UUID> {
    C3538l0(AbstractC3452a abstractC3452a, OsList osList, Class<UUID> cls) {
        super(abstractC3452a, osList, cls);
    }

    @Override // io.realm.AbstractC3606x
    public void c(Object obj) {
        this.f37509b.m((UUID) obj);
    }

    @Override // io.realm.AbstractC3606x
    protected void e(Object obj) {
        if (obj != null && !(obj instanceof UUID)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "java.util.UUID", obj.getClass().getName()));
        }
    }

    @Override // io.realm.AbstractC3606x
    public boolean g() {
        return false;
    }

    @Override // io.realm.AbstractC3606x
    public void l(int i10, Object obj) {
        this.f37509b.G(i10, (UUID) obj);
    }

    @Override // io.realm.AbstractC3606x
    protected void s(int i10, Object obj) {
        this.f37509b.X(i10, (UUID) obj);
    }

    @Override // io.realm.AbstractC3606x
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public UUID h(int i10) {
        return (UUID) this.f37509b.t(i10);
    }
}
