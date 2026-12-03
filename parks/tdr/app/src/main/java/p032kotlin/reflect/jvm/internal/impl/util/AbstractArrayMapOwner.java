package p032kotlin.reflect.jvm.internal.impl.util;

import La.a;
import Qa.d;
import java.util.Iterator;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class AbstractArrayMapOwner<K, V> implements Iterable<V>, a {

    /* JADX INFO: compiled from: ArrayMapOwner.kt */
    public static abstract class AbstractArrayMapAccessor<K, V, T extends V> {
        private final int id;

        public AbstractArrayMapAccessor(int i) {
            this.id = i;
        }

        protected final T extractValue(AbstractArrayMapOwner<K, V> thisRef) {
            C1346t.f(thisRef, "thisRef");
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
        C1346t.f(tClass, "tClass");
        C1346t.f(value, "value");
        String qualifiedName = tClass.getQualifiedName();
        C1346t.c(qualifiedName);
        registerComponent(qualifiedName, value);
    }

    protected abstract void registerComponent(String str, V v);
}
