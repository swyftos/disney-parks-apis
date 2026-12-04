package p032kotlin.collections;

import Pa.f;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: kotlin.collections.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayDeque.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\r\b\u0007\u0018\u0000 @*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001LB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ%\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\u0007J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00028\u0000¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00028\u0000¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b(\u0010%J\u0015\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00028\u0000¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\t2\u0006\u0010)\u001a\u00028\u0000¢\u0006\u0004\b,\u0010+J\r\u0010-\u001a\u00028\u0000¢\u0006\u0004\b-\u0010%J\u000f\u0010.\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b.\u0010%J\r\u0010/\u001a\u00028\u0000¢\u0006\u0004\b/\u0010%J\u000f\u00100\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b0\u0010%J\u0017\u00101\u001a\u00020!2\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00101\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0004\b1\u00103J\u001d\u00104\u001a\u00020!2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b4\u00105J%\u00104\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b4\u00106J\u0018\u00107\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b7\u00108J \u00109\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010)\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b9\u0010:J\u0018\u0010;\u001a\u00020!2\u0006\u0010)\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b;\u00102J\u0017\u0010<\u001a\u00020\u00032\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00032\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0004\b>\u0010=J\u0017\u0010?\u001a\u00020!2\u0006\u0010)\u001a\u00028\u0000H\u0016¢\u0006\u0004\b?\u00102J\u0017\u0010@\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b@\u00108J\u001d\u0010A\u001a\u00020!2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\bA\u00105J\u001d\u0010B\u001a\u00020!2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\bB\u00105J\u000f\u0010C\u001a\u00020\tH\u0016¢\u0006\u0004\bC\u0010\u0007J)\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00010E\"\u0004\b\u0001\u0010D2\f\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0EH\u0016¢\u0006\u0004\bG\u0010JJ\u001f\u0010K\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0014¢\u0006\u0004\bK\u0010\u001bR\u0016\u0010N\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001e\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR$\u0010U\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bS\u0010M\u001a\u0004\bL\u0010T¨\u0006V"}, d2 = {"Lkotlin/collections/i;", "E", "Lkotlin/collections/f;", "", "initialCapacity", "<init>", "(I)V", "()V", "minCapacity", "Lza/G;", "k", "newCapacity", "h", "index", "v", "(I)I", "t", "r", "i", "internalIndex", "", "elements", "g", "(ILjava/util/Collection;)V", "fromIndex", "toIndex", "z", "(II)V", "C", "internalFromIndex", "internalToIndex", "u", "w", "", "isEmpty", "()Z", "first", "()Ljava/lang/Object;", "n", "last", "s", "element", "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "x", "removeLast", "y", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "d", "removeAll", "retainAll", "clear", "T", "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "removeRange", "a", "I", "head", "b", "[Ljava/lang/Object;", "elementData", "value", "c", "()I", "size", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1313i<E> extends AbstractC1310f<E> {
    private static final Object[] e = new Object[0];

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int head;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Object[] elementData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int size;

    public C1313i(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = e;
        } else {
            if (i <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i);
            }
            objArr = new Object[i];
        }
        this.elementData = objArr;
    }

    private final void C(int fromIndex, int toIndex) {
        int iV = v(this.head + toIndex);
        int iV2 = v(this.head + fromIndex);
        int size = size();
        while (true) {
            size -= toIndex;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.elementData;
            toIndex = Math.min(size, Math.min(objArr.length - iV, objArr.length - iV2));
            Object[] objArr2 = this.elementData;
            int i = iV + toIndex;
            C1317m.h(objArr2, objArr2, iV2, iV, i);
            iV = v(i);
            iV2 = v(iV2 + toIndex);
        }
    }

    private final void g(int internalIndex, Collection<? extends E> elements) {
        Iterator<? extends E> it = elements.iterator();
        int length = this.elementData.length;
        while (internalIndex < length && it.hasNext()) {
            this.elementData[internalIndex] = it.next();
            internalIndex++;
        }
        int i = this.head;
        for (int i2 = 0; i2 < i && it.hasNext(); i2++) {
            this.elementData[i2] = it.next();
        }
        this.size = size() + elements.size();
    }

    private final void h(int newCapacity) {
        Object[] objArr = new Object[newCapacity];
        Object[] objArr2 = this.elementData;
        C1317m.h(objArr2, objArr, 0, this.head, objArr2.length);
        Object[] objArr3 = this.elementData;
        int length = objArr3.length;
        int i = this.head;
        C1317m.h(objArr3, objArr, length - i, 0, i);
        this.head = 0;
        this.elementData = objArr;
    }

    private final int i(int index) {
        return index == 0 ? C1319o.H(this.elementData) : index - 1;
    }

    private final void k(int minCapacity) {
        if (minCapacity < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.elementData;
        if (minCapacity <= objArr.length) {
            return;
        }
        if (objArr == e) {
            this.elementData = new Object[f.c(minCapacity, 10)];
        } else {
            h(AbstractC1308d.INSTANCE.e(objArr.length, minCapacity));
        }
    }

    private final int r(int index) {
        if (index == C1319o.H(this.elementData)) {
            return 0;
        }
        return index + 1;
    }

    private final int t(int index) {
        return index < 0 ? index + this.elementData.length : index;
    }

    private final void u(int internalFromIndex, int internalToIndex) {
        if (internalFromIndex < internalToIndex) {
            C1317m.n(this.elementData, null, internalFromIndex, internalToIndex);
            return;
        }
        Object[] objArr = this.elementData;
        C1317m.n(objArr, null, internalFromIndex, objArr.length);
        C1317m.n(this.elementData, null, 0, internalToIndex);
    }

    private final int v(int index) {
        Object[] objArr = this.elementData;
        return index >= objArr.length ? index - objArr.length : index;
    }

    private final void w() {
        ((AbstractList) this).modCount++;
    }

    private final void z(int fromIndex, int toIndex) {
        int iV = v(this.head + (fromIndex - 1));
        int iV2 = v(this.head + (toIndex - 1));
        while (fromIndex > 0) {
            int i = iV + 1;
            int iMin = Math.min(fromIndex, Math.min(i, iV2 + 1));
            Object[] objArr = this.elementData;
            int i2 = iV2 - iMin;
            int i3 = iV - iMin;
            C1317m.h(objArr, objArr, i2 + 1, i3 + 1, i);
            iV = t(i3);
            iV2 = t(i2);
            fromIndex -= iMin;
        }
    }

    @Override // p032kotlin.collections.AbstractC1310f
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        addLast(element);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        C1346t.f(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        w();
        k(size() + elements.size());
        g(v(this.head + size()), elements);
        return true;
    }

    public final void addFirst(E element) {
        w();
        k(size() + 1);
        int i = i(this.head);
        this.head = i;
        this.elementData[i] = element;
        this.size = size() + 1;
    }

    public final void addLast(E element) {
        w();
        k(size() + 1);
        this.elementData[v(this.head + size())] = element;
        this.size = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            w();
            u(this.head, v(this.head + size()));
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    @Override // p032kotlin.collections.AbstractC1310f
    public E d(int index) {
        AbstractC1308d.INSTANCE.b(index, size());
        if (index == C1322s.m(this)) {
            return removeLast();
        }
        if (index == 0) {
            return removeFirst();
        }
        w();
        int iV = v(this.head + index);
        E e2 = (E) this.elementData[iV];
        if (index < (size() >> 1)) {
            int i = this.head;
            if (iV >= i) {
                Object[] objArr = this.elementData;
                C1317m.h(objArr, objArr, i + 1, i, iV);
            } else {
                Object[] objArr2 = this.elementData;
                C1317m.h(objArr2, objArr2, 1, 0, iV);
                Object[] objArr3 = this.elementData;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i2 = this.head;
                C1317m.h(objArr3, objArr3, i2 + 1, i2, objArr3.length - 1);
            }
            Object[] objArr4 = this.elementData;
            int i3 = this.head;
            objArr4[i3] = null;
            this.head = r(i3);
        } else {
            int iV2 = v(this.head + C1322s.m(this));
            if (iV <= iV2) {
                Object[] objArr5 = this.elementData;
                C1317m.h(objArr5, objArr5, iV, iV + 1, iV2 + 1);
            } else {
                Object[] objArr6 = this.elementData;
                C1317m.h(objArr6, objArr6, iV, iV + 1, objArr6.length);
                Object[] objArr7 = this.elementData;
                objArr7[objArr7.length - 1] = objArr7[0];
                C1317m.h(objArr7, objArr7, 0, 1, iV2 + 1);
            }
            this.elementData[iV2] = null;
        }
        this.size = size() - 1;
        return e2;
    }

    public final E first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[this.head];
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        AbstractC1308d.INSTANCE.b(index, size());
        return (E) this.elementData[v(this.head + index)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        int i;
        int iV = v(this.head + size());
        int length = this.head;
        if (length < iV) {
            while (length < iV) {
                if (C1346t.a(element, this.elementData[length])) {
                    i = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iV) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (length < length2) {
            if (C1346t.a(element, this.elementData[length])) {
                i = this.head;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iV; i2++) {
            if (C1346t.a(element, this.elementData[i2])) {
                length = i2 + this.elementData.length;
                i = this.head;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final E last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[v(this.head + C1322s.m(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        int iH;
        int i;
        int iV = v(this.head + size());
        int i2 = this.head;
        if (i2 < iV) {
            iH = iV - 1;
            if (i2 <= iH) {
                while (!C1346t.a(element, this.elementData[iH])) {
                    if (iH != i2) {
                        iH--;
                    }
                }
                i = this.head;
                return iH - i;
            }
            return -1;
        }
        if (i2 > iV) {
            for (int i3 = iV - 1; -1 < i3; i3--) {
                if (C1346t.a(element, this.elementData[i3])) {
                    iH = i3 + this.elementData.length;
                    i = this.head;
                    return iH - i;
                }
            }
            iH = C1319o.H(this.elementData);
            int i4 = this.head;
            if (i4 <= iH) {
                while (!C1346t.a(element, this.elementData[iH])) {
                    if (iH != i4) {
                        iH--;
                    }
                }
                i = this.head;
                return iH - i;
            }
        }
        return -1;
    }

    public final E n() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[this.head];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> elements) {
        int iV;
        C1346t.f(elements, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iV2 = v(this.head + size());
            int i = this.head;
            if (i < iV2) {
                iV = i;
                while (i < iV2) {
                    Object obj = this.elementData[i];
                    if (elements.contains(obj)) {
                        z = true;
                    } else {
                        this.elementData[iV] = obj;
                        iV++;
                    }
                    i++;
                }
                C1317m.n(this.elementData, null, iV, iV2);
            } else {
                int length = this.elementData.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (elements.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.elementData[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iV = v(i2);
                for (int i3 = 0; i3 < iV2; i3++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (elements.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.elementData[iV] = obj3;
                        iV = r(iV);
                    }
                }
                z = z2;
            }
            if (z) {
                w();
                this.size = t(iV - this.head);
            }
        }
        return z;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        w();
        Object[] objArr = this.elementData;
        int i = this.head;
        E e2 = (E) objArr[i];
        objArr[i] = null;
        this.head = r(i);
        this.size = size() - 1;
        return e2;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        w();
        int iV = v(this.head + C1322s.m(this));
        Object[] objArr = this.elementData;
        E e2 = (E) objArr[iV];
        objArr[iV] = null;
        this.size = size() - 1;
        return e2;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        AbstractC1308d.INSTANCE.d(fromIndex, toIndex, size());
        int i = toIndex - fromIndex;
        if (i == 0) {
            return;
        }
        if (i == size()) {
            clear();
            return;
        }
        if (i == 1) {
            remove(fromIndex);
            return;
        }
        w();
        if (fromIndex < size() - toIndex) {
            z(fromIndex, toIndex);
            int iV = v(this.head + i);
            u(this.head, iV);
            this.head = iV;
        } else {
            C(fromIndex, toIndex);
            int iV2 = v(this.head + size());
            u(t(iV2 - i), iV2);
        }
        this.size = size() - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> elements) {
        int iV;
        C1346t.f(elements, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iV2 = v(this.head + size());
            int i = this.head;
            if (i < iV2) {
                iV = i;
                while (i < iV2) {
                    Object obj = this.elementData[i];
                    if (elements.contains(obj)) {
                        this.elementData[iV] = obj;
                        iV++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                C1317m.n(this.elementData, null, iV, iV2);
            } else {
                int length = this.elementData.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (elements.contains(obj2)) {
                        this.elementData[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iV = v(i2);
                for (int i3 = 0; i3 < iV2; i3++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (elements.contains(obj3)) {
                        this.elementData[iV] = obj3;
                        iV = r(iV);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                w();
                this.size = t(iV - this.head);
            }
        }
        return z;
    }

    public final E s() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[v(this.head + C1322s.m(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        AbstractC1308d.INSTANCE.b(index, size());
        int iV = v(this.head + index);
        Object[] objArr = this.elementData;
        E e2 = (E) objArr[iV];
        objArr[iV] = element;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] array) {
        C1346t.f(array, "array");
        if (array.length < size()) {
            array = (T[]) C1315k.a(array, size());
        }
        T[] tArr = array;
        int iV = v(this.head + size());
        int i = this.head;
        if (i < iV) {
            C1317m.k(this.elementData, tArr, 0, i, iV, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            C1317m.h(objArr, tArr, 0, this.head, objArr.length);
            Object[] objArr2 = this.elementData;
            C1317m.h(objArr2, tArr, objArr2.length - this.head, 0, iV);
        }
        return (T[]) r.f(size(), tArr);
    }

    public final E x() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final E y() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        AbstractC1308d.INSTANCE.c(index, size());
        if (index == size()) {
            addLast(element);
            return;
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        w();
        k(size() + 1);
        int iV = v(this.head + index);
        if (index < ((size() + 1) >> 1)) {
            int i = i(iV);
            int i2 = i(this.head);
            int i3 = this.head;
            if (i >= i3) {
                Object[] objArr = this.elementData;
                objArr[i2] = objArr[i3];
                C1317m.h(objArr, objArr, i3, i3 + 1, i + 1);
            } else {
                Object[] objArr2 = this.elementData;
                C1317m.h(objArr2, objArr2, i3 - 1, i3, objArr2.length);
                Object[] objArr3 = this.elementData;
                objArr3[objArr3.length - 1] = objArr3[0];
                C1317m.h(objArr3, objArr3, 0, 1, i + 1);
            }
            this.elementData[i] = element;
            this.head = i2;
        } else {
            int iV2 = v(this.head + size());
            if (iV < iV2) {
                Object[] objArr4 = this.elementData;
                C1317m.h(objArr4, objArr4, iV + 1, iV, iV2);
            } else {
                Object[] objArr5 = this.elementData;
                C1317m.h(objArr5, objArr5, 1, 0, iV2);
                Object[] objArr6 = this.elementData;
                objArr6[0] = objArr6[objArr6.length - 1];
                C1317m.h(objArr6, objArr6, iV + 1, iV, objArr6.length - 1);
            }
            this.elementData[iV] = element;
        }
        this.size = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends E> elements) {
        C1346t.f(elements, "elements");
        AbstractC1308d.INSTANCE.c(index, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (index == size()) {
            return addAll(elements);
        }
        w();
        k(size() + elements.size());
        int iV = v(this.head + size());
        int iV2 = v(this.head + index);
        int size = elements.size();
        if (index < ((size() + 1) >> 1)) {
            int i = this.head;
            int length = i - size;
            if (iV2 < i) {
                Object[] objArr = this.elementData;
                C1317m.h(objArr, objArr, length, i, objArr.length);
                if (size >= iV2) {
                    Object[] objArr2 = this.elementData;
                    C1317m.h(objArr2, objArr2, objArr2.length - size, 0, iV2);
                } else {
                    Object[] objArr3 = this.elementData;
                    C1317m.h(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.elementData;
                    C1317m.h(objArr4, objArr4, 0, size, iV2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.elementData;
                C1317m.h(objArr5, objArr5, length, i, iV2);
            } else {
                Object[] objArr6 = this.elementData;
                length += objArr6.length;
                int i2 = iV2 - i;
                int length2 = objArr6.length - length;
                if (length2 >= i2) {
                    C1317m.h(objArr6, objArr6, length, i, iV2);
                } else {
                    C1317m.h(objArr6, objArr6, length, i, i + length2);
                    Object[] objArr7 = this.elementData;
                    C1317m.h(objArr7, objArr7, 0, this.head + length2, iV2);
                }
            }
            this.head = length;
            g(t(iV2 - size), elements);
        } else {
            int i3 = iV2 + size;
            if (iV2 < iV) {
                int i4 = size + iV;
                Object[] objArr8 = this.elementData;
                if (i4 <= objArr8.length) {
                    C1317m.h(objArr8, objArr8, i3, iV2, iV);
                } else if (i3 >= objArr8.length) {
                    C1317m.h(objArr8, objArr8, i3 - objArr8.length, iV2, iV);
                } else {
                    int length3 = iV - (i4 - objArr8.length);
                    C1317m.h(objArr8, objArr8, 0, length3, iV);
                    Object[] objArr9 = this.elementData;
                    C1317m.h(objArr9, objArr9, i3, iV2, length3);
                }
            } else {
                Object[] objArr10 = this.elementData;
                C1317m.h(objArr10, objArr10, size, 0, iV);
                Object[] objArr11 = this.elementData;
                if (i3 >= objArr11.length) {
                    C1317m.h(objArr11, objArr11, i3 - objArr11.length, iV2, objArr11.length);
                } else {
                    C1317m.h(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.elementData;
                    C1317m.h(objArr12, objArr12, i3, iV2, objArr12.length - size);
                }
            }
            g(iV2, elements);
        }
        return true;
    }

    public C1313i() {
        this.elementData = e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
