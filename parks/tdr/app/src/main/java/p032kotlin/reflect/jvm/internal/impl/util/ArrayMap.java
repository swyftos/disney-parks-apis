package p032kotlin.reflect.jvm.internal.impl.util;

import La.a;
import java.util.Iterator;
import p032kotlin.jvm.internal.C1338k;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class ArrayMap<T> implements Iterable<T>, a {
    public /* synthetic */ ArrayMap(C1338k c1338k) {
        this();
    }

    public abstract T get(int i);

    public abstract int getSize();

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public abstract void set(int i, T t);

    private ArrayMap() {
    }
}
