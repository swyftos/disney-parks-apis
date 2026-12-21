package p144kotlin.reflect.jvm.internal.impl.util;

import La.a;
import Qa.d;
import java.util.Iterator;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class AbstractArrayMapOwner<K, V> implements Iterable<V>, a {

    /* JADX INFO: compiled from: ArrayMapOwner.kt */
    public static abstract class AbstractArrayMapAccessor<K, V, T extends V> {
        private final int id;

        public AbstractArrayMapAccessor(int i10) {
            this.id = i10;
        }

        protected final T extractValue(AbstractArrayMapOwner<K, V> thisRef) {
            C4448t.f(thisRef, "thisRef");
            return thisRef.getArrayMap().get(this.id);
        }
    }

    protected abstract ArrayMap<V> getArrayMap();

    protected abstract TypeRegistry<K, V> getTypeRegistry();

    public final boolean isEmpty() {
        return getArrayMap().getSize() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<V> iterator() {
        return getArrayMap().iterator();
    }

    protected final void registerComponent(d<? extends K> tClass, V value) {
        C4448t.f(tClass, "tClass");
        C4448t.f(value, "value");
        String qualifiedName = tClass.getQualifiedName();
        C4448t.c(qualifiedName);
        registerComponent(qualifiedName, value);
    }

    protected abstract void registerComponent(String str, V v10);
}
