package org.altbeacon.beacon.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jivesoftware.smackx.message_fastening.element.FasteningElement;

/* JADX INFO: compiled from: ChangeAwareCopyOnWriteArrayList.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u001d\u0010\u000e\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00062\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lorg/altbeacon/beacon/utils/ChangeAwareCopyOnWriteArrayList;", "E", "Ljava/util/ArrayList;", "<init>", "()V", "element", HttpUrl.FRAGMENT_ENCODE_SET, "add", "(Ljava/lang/Object;)Z", "remove", HttpUrl.FRAGMENT_ENCODE_SET, FasteningElement.ATTR_CLEAR, HttpUrl.FRAGMENT_ENCODE_SET, "elements", "addAll", "(Ljava/util/Collection;)Z", "removeAll", "Ljava/util/function/Predicate;", "filter", "removeIf", "(Ljava/util/function/Predicate;)Z", HttpUrl.FRAGMENT_ENCODE_SET, "fromIndex", "toIndex", "removeRange", "(II)V", "index", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "Lorg/altbeacon/beacon/utils/ChangeAwareCopyOnWriteArrayListNotifier;", "notifier", "Lorg/altbeacon/beacon/utils/ChangeAwareCopyOnWriteArrayListNotifier;", "getNotifier", "()Lorg/altbeacon/beacon/utils/ChangeAwareCopyOnWriteArrayListNotifier;", "setNotifier", "(Lorg/altbeacon/beacon/utils/ChangeAwareCopyOnWriteArrayListNotifier;)V", "android-beacon-library_release"}, k = 1, mv = {1, 4, 2})
public final class ChangeAwareCopyOnWriteArrayList<E> extends ArrayList<E> {
    private ChangeAwareCopyOnWriteArrayListNotifier notifier;

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i) {
        return (E) removeAt(i);
    }

    public /* bridge */ Object removeAt(int i) {
        return super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public final void setNotifier(ChangeAwareCopyOnWriteArrayListNotifier changeAwareCopyOnWriteArrayListNotifier) {
        this.notifier = changeAwareCopyOnWriteArrayListNotifier;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        boolean zAdd = super.add(element);
        ChangeAwareCopyOnWriteArrayListNotifier changeAwareCopyOnWriteArrayListNotifier = this.notifier;
        if (changeAwareCopyOnWriteArrayListNotifier != null) {
            changeAwareCopyOnWriteArrayListNotifier.onChange();
        }
        return zAdd;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        boolean zRemove = super.remove(element);
        ChangeAwareCopyOnWriteArrayListNotifier changeAwareCopyOnWriteArrayListNotifier = this.notifier;
        if (changeAwareCopyOnWriteArrayListNotifier != null) {
            changeAwareCopyOnWriteArrayListNotifier.onChange();
        }
        return zRemove;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        super.clear();
        ChangeAwareCopyOnWriteArrayListNotifier changeAwareCopyOnWriteArrayListNotifier = this.notifier;
        if (changeAwareCopyOnWriteArrayListNotifier != null) {
            changeAwareCopyOnWriteArrayListNotifier.onChange();
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean zAddAll = super.addAll(elements);
        ChangeAwareCopyOnWriteArrayListNotifier changeAwareCopyOnWriteArrayListNotifier = this.notifier;
        if (changeAwareCopyOnWriteArrayListNotifier != null) {
            changeAwareCopyOnWriteArrayListNotifier.onChange();
        }
        return zAddAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean zRemoveAll = super.removeAll(elements);
        ChangeAwareCopyOnWriteArrayListNotifier changeAwareCopyOnWriteArrayListNotifier = this.notifier;
        if (changeAwareCopyOnWriteArrayListNotifier != null) {
            changeAwareCopyOnWriteArrayListNotifier.onChange();
        }
        return zRemoveAll;
    }

    @Override // java.util.ArrayList, java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        boolean zRemoveIf = super.removeIf(filter);
        ChangeAwareCopyOnWriteArrayListNotifier changeAwareCopyOnWriteArrayListNotifier = this.notifier;
        if (changeAwareCopyOnWriteArrayListNotifier != null) {
            changeAwareCopyOnWriteArrayListNotifier.onChange();
        }
        return zRemoveIf;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        super.removeRange(fromIndex, toIndex);
        ChangeAwareCopyOnWriteArrayListNotifier changeAwareCopyOnWriteArrayListNotifier = this.notifier;
        if (changeAwareCopyOnWriteArrayListNotifier != null) {
            changeAwareCopyOnWriteArrayListNotifier.onChange();
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        E e = (E) super.set(index, element);
        ChangeAwareCopyOnWriteArrayListNotifier changeAwareCopyOnWriteArrayListNotifier = this.notifier;
        if (changeAwareCopyOnWriteArrayListNotifier != null) {
            changeAwareCopyOnWriteArrayListNotifier.onChange();
        }
        return e;
    }
}
