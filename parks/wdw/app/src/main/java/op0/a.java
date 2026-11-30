package op0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u001d\u0010\u000e\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00062\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lop0/a;", "E", "Ljava/util/ArrayList;", "<init>", "()V", "element", _UrlKt.FRAGMENT_ENCODE_SET, "add", "(Ljava/lang/Object;)Z", "remove", _UrlKt.FRAGMENT_ENCODE_SET, "clear", _UrlKt.FRAGMENT_ENCODE_SET, "elements", "addAll", "(Ljava/util/Collection;)Z", "removeAll", "Ljava/util/function/Predicate;", "filter", "removeIf", "(Ljava/util/function/Predicate;)Z", _UrlKt.FRAGMENT_ENCODE_SET, "fromIndex", "toIndex", "removeRange", "(II)V", "index", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "Lop0/b;", "a", "Lop0/b;", "getNotifier", "()Lop0/b;", "e", "(Lop0/b;)V", "notifier", "android-beacon-library_release"}, k = 1, mv = {1, 4, 2})
public final class a<E> extends ArrayList<E> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private b notifier;

    public /* bridge */ int a() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        boolean zAdd = super.add(element);
        b bVar = this.notifier;
        if (bVar != null) {
            bVar.a();
        }
        return zAdd;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@NotNull Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean zAddAll = super.addAll(elements);
        b bVar = this.notifier;
        if (bVar != null) {
            bVar.a();
        }
        return zAddAll;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        super.clear();
        b bVar = this.notifier;
        if (bVar != null) {
            bVar.a();
        }
    }

    public /* bridge */ Object d(int i) {
        return super.remove(i);
    }

    public final void e(@Nullable b bVar) {
        this.notifier = bVar;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i) {
        return (E) d(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@NotNull Collection<? extends Object> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        boolean zRemoveAll = super.removeAll(elements);
        b bVar = this.notifier;
        if (bVar != null) {
            bVar.a();
        }
        return zRemoveAll;
    }

    @Override // java.util.ArrayList, java.util.Collection
    public boolean removeIf(@NotNull Predicate<? super E> filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        boolean zRemoveIf = super.removeIf(filter);
        b bVar = this.notifier;
        if (bVar != null) {
            bVar.a();
        }
        return zRemoveIf;
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        super.removeRange(fromIndex, toIndex);
        b bVar = this.notifier;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        E e = (E) super.set(index, element);
        b bVar = this.notifier;
        if (bVar != null) {
            bVar.a();
        }
        return e;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return a();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        boolean zRemove = super.remove(element);
        b bVar = this.notifier;
        if (bVar != null) {
            bVar.a();
        }
        return zRemove;
    }
}
