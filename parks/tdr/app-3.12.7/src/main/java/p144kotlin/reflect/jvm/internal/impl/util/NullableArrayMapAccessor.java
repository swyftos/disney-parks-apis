package p144kotlin.reflect.jvm.internal.impl.util;

import Qa.m;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.properties.c;

/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class NullableArrayMapAccessor<K, V, T extends V> extends AbstractArrayMapOwner.AbstractArrayMapAccessor<K, V, T> implements c<AbstractArrayMapOwner<K, V>, V> {
    public NullableArrayMapAccessor(int i10) {
        super(i10);
    }

    @Override // p144kotlin.properties.c
    public /* bridge */ /* synthetic */ Object getValue(Object obj, m mVar) {
        return getValue((AbstractArrayMapOwner) obj, (m<?>) mVar);
    }

    public T getValue(AbstractArrayMapOwner<K, V> thisRef, m<?> property) {
        C4448t.f(thisRef, "thisRef");
        C4448t.f(property, "property");
        return extractValue(thisRef);
    }
}
