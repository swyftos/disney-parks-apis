package p144kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Iterator;
import p144kotlin.collections.AbstractC4409c;
import p144kotlin.collections.C4416j;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class ArrayMapImpl<T> extends ArrayMap<T> {
    public static final Companion Companion = new Companion(null);
    private Object[] data;
    private int size;

    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private Companion() {
        }
    }

    private ArrayMapImpl(Object[] objArr, int i10) {
        super(null);
        this.data = objArr;
        this.size = i10;
    }

    private final void ensureCapacity(int i10) {
        Object[] objArr = this.data;
        if (objArr.length > i10) {
            return;
        }
        int length = objArr.length;
        do {
            length *= 2;
        } while (length <= i10);
        Object[] objArrCopyOf = Arrays.copyOf(this.data, length);
        C4448t.e(objArrCopyOf, "copyOf(...)");
        this.data = objArrCopyOf;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public T get(int i10) {
        return (T) C4416j.J(this.data, i10);
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public int getSize() {
        return this.size;
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.util.ArrayMap, java.lang.Iterable
    public Iterator<T> iterator() {
        return new AbstractC4409c<T>(this) { // from class: kotlin.reflect.jvm.internal.impl.util.ArrayMapImpl.iterator.1
            private int index = -1;
            final /* synthetic */ ArrayMapImpl<T> this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p144kotlin.collections.AbstractC4409c
            protected void computeNext() {
                do {
                    int i10 = this.index + 1;
                    this.index = i10;
                    if (i10 >= ((ArrayMapImpl) this.this$0).data.length) {
                        break;
                    }
                } while (((ArrayMapImpl) this.this$0).data[this.index] == null);
                if (this.index >= ((ArrayMapImpl) this.this$0).data.length) {
                    done();
                    return;
                }
                Object obj = ((ArrayMapImpl) this.this$0).data[this.index];
                C4448t.d(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
                setNext(obj);
            }
        };
    }

    @Override // p144kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public void set(int i10, T value) {
        C4448t.f(value, "value");
        ensureCapacity(i10);
        if (this.data[i10] == null) {
            this.size = getSize() + 1;
        }
        this.data[i10] = value;
    }

    public ArrayMapImpl() {
        this(new Object[20], 0);
    }
}
