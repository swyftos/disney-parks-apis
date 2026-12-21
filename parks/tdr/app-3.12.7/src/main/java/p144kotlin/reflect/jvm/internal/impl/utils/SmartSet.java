package p144kotlin.reflect.jvm.internal.impl.utils;

import La.a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import p144kotlin.collections.AbstractC4413g;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4432c;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.V;

/* JADX INFO: compiled from: SmartSet.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class SmartSet<T> extends AbstractC4413g<T> {
    public static final Companion Companion = new Companion(null);
    private Object data;
    private int size;

    /* JADX INFO: compiled from: SmartSet.kt */
    private static final class ArrayIterator<T> implements Iterator<T>, a {
        private final Iterator<T> arrayIterator;

        public ArrayIterator(T[] array) {
            C4448t.f(array, "array");
            this.arrayIterator = C4432c.a(array);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.arrayIterator.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.arrayIterator.next();
        }

        @Override // java.util.Iterator
        public Void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: SmartSet.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final <T> SmartSet<T> create() {
            return new SmartSet<>(null);
        }

        private Companion() {
        }

        public final <T> SmartSet<T> create(Collection<? extends T> set) {
            C4448t.f(set, "set");
            SmartSet<T> smartSet = new SmartSet<>(null);
            smartSet.addAll(set);
            return smartSet;
        }
    }

    /* JADX INFO: compiled from: SmartSet.kt */
    private static final class SingletonIterator<T> implements Iterator<T>, a {
        private final T element;
        private boolean hasNext = true;

        public SingletonIterator(T t10) {
            this.element = t10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.hasNext;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }
            this.hasNext = false;
            return this.element;
        }

        @Override // java.util.Iterator
        public Void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public /* synthetic */ SmartSet(C4440k c4440k) {
        this();
    }

    public static final <T> SmartSet<T> create() {
        return Companion.create();
    }

    @Override // p144kotlin.collections.AbstractC4413g, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(T t10) {
        Object obj;
        if (size() == 0) {
            this.data = t10;
        } else if (size() == 1) {
            if (C4448t.a(this.data, t10)) {
                return false;
            }
            this.data = new Object[]{this.data, t10};
        } else if (size() < 5) {
            Object obj2 = this.data;
            C4448t.d(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj2;
            if (C4416j.y(objArr, t10)) {
                return false;
            }
            if (size() == 4) {
                LinkedHashSet linkedHashSetE = U.e(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetE.add(t10);
                obj = linkedHashSetE;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
                C4448t.e(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = t10;
                obj = objArrCopyOf;
            }
            this.data = obj;
        } else {
            Object obj3 = this.data;
            C4448t.d(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!V.e(obj3).add(t10)) {
                return false;
            }
        }
        setSize(size() + 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.data = null;
        setSize(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return C4448t.a(this.data, obj);
        }
        if (size() < 5) {
            Object obj2 = this.data;
            C4448t.d(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return C4416j.y((Object[]) obj2, obj);
        }
        Object obj3 = this.data;
        C4448t.d(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // p144kotlin.collections.AbstractC4413g
    public int getSize() {
        return this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<T> iterator() {
        if (size() == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (size() == 1) {
            return new SingletonIterator(this.data);
        }
        if (size() < 5) {
            Object obj = this.data;
            C4448t.d(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new ArrayIterator((Object[]) obj);
        }
        Object obj2 = this.data;
        C4448t.d(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return V.e(obj2).iterator();
    }

    public void setSize(int i10) {
        this.size = i10;
    }

    private SmartSet() {
    }
}
