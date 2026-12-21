package p144kotlin.reflect.jvm.internal.impl.util;

import La.a;
import java.util.Iterator;
import p144kotlin.jvm.internal.C4440k;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class ArrayMap<T> implements Iterable<T>, a {
    public /* synthetic */ ArrayMap(C4440k c4440k) {
        this();
    }

    public abstract T get(int i10);

    public abstract int getSize();

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public abstract void set(int i10, T t10);

    private ArrayMap() {
    }
}
