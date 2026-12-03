package io.realm;

import io.realm.internal.OsList;
import java.util.Locale;
import org.bson.types.ObjectId;

/* JADX INFO: compiled from: ManagedListOperator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class D extends AbstractC1625x<ObjectId> {
    D(AbstractC1477a abstractC1477a, OsList osList, Class<ObjectId> cls) {
        super(abstractC1477a, osList, cls);
    }

    @Override // io.realm.AbstractC1625x
    public void c(Object obj) {
        this.b.i((ObjectId) obj);
    }

    @Override // io.realm.AbstractC1625x
    protected void e(Object obj) {
        if (obj != null && !(obj instanceof ObjectId)) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Unacceptable value type. Acceptable: %1$s, actual: %2$s .", "org.bson.types.ObjectId", obj.getClass().getName()));
        }
    }

    @Override // io.realm.AbstractC1625x
    public boolean g() {
        return false;
    }

    @Override // io.realm.AbstractC1625x
    public void l(int i, Object obj) {
        this.b.C(i, (ObjectId) obj);
    }

    @Override // io.realm.AbstractC1625x
    protected void s(int i, Object obj) {
        this.b.T(i, (ObjectId) obj);
    }

    @Override // io.realm.AbstractC1625x
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public ObjectId h(int i) {
        return (ObjectId) this.b.t(i);
    }
}
