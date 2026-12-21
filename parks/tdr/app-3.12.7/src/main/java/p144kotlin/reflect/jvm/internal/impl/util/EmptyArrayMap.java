package p144kotlin.reflect.jvm.internal.impl.util;

import La.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class EmptyArrayMap extends ArrayMap {
    public static final EmptyArrayMap INSTANCE = new EmptyArrayMap();

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.util.EmptyArrayMap$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class AnonymousClass1 implements Iterator, a {
        AnonymousClass1() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Iterator
        public Void next() {
            throw new NoSuchElementException();
        }
    }

    private EmptyArrayMap() {
        super(null);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public Void get(int i10) {
        return null;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public int getSize() {
        return 0;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.util.ArrayMap, java.lang.Iterable
    public Iterator iterator() {
        return new AnonymousClass1();
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public void set(int i10, Void value) {
        C4448t.f(value, "value");
        throw new IllegalStateException();
    }
}
