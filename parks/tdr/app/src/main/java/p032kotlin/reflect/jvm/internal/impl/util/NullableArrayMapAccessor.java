package p032kotlin.reflect.jvm.internal.impl.util;

import Qa.m;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.properties.c;

/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class NullableArrayMapAccessor<K, V, T extends V> extends AbstractArrayMapOwner.AbstractArrayMapAccessor<K, V, T> implements c<AbstractArrayMapOwner<K, V>, V> {
    public NullableArrayMapAccessor(int i) {
        super(i);
    }

    @Override // p032kotlin.properties.c
    public /* bridge */ /* synthetic */ Object getValue(Object obj, m mVar) {
        return getValue((AbstractArrayMapOwner) obj, (m<?>) mVar);
    }

    public T getValue(AbstractArrayMapOwner<K, V> thisRef, m<?> property) {
        C1346t.f(thisRef, "thisRef");
        C1346t.f(property, "property");
        return extractValue(thisRef);
    }
}
