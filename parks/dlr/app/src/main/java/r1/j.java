package r1;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001b¨\u0006#"}, d2 = {"Lr1/j;", "T", "", "Lr1/a;", "Lr1/h;", "builder", "", "index", "<init>", "(Lr1/h;I)V", "", "k", "()V", "l", "i", "j", "previous", "()Ljava/lang/Object;", "next", "element", "add", "(Ljava/lang/Object;)V", "remove", "set", "c", "Lr1/h;", "d", "I", "expectedModCount", "Lr1/m;", "e", "Lr1/m;", "trieIterator", "f", "lastIteratedIndex", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j<T> extends a<T> implements ListIterator<T>, KMutableListIterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final h<T> builder;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int expectedModCount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private m<? extends T> trieIterator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int lastIteratedIndex;

    public j(@NotNull h<T> hVar, int i6) {
        super(i6, hVar.size());
        this.builder = hVar;
        this.expectedModCount = hVar.h();
        this.lastIteratedIndex = -1;
        l();
    }

    private final void i() {
        if (this.expectedModCount != this.builder.h()) {
            throw new ConcurrentModificationException();
        }
    }

    private final void j() {
        if (this.lastIteratedIndex == -1) {
            throw new IllegalStateException();
        }
    }

    private final void k() {
        h(this.builder.size());
        this.expectedModCount = this.builder.h();
        this.lastIteratedIndex = -1;
        l();
    }

    private final void l() {
        Object[] objArrI = this.builder.getRoot();
        if (objArrI == null) {
            this.trieIterator = null;
            return;
        }
        int iD = n.d(this.builder.size());
        int iCoerceAtMost = RangesKt.coerceAtMost(getIndex(), iD);
        int iJ = (this.builder.getRootShift() / 5) + 1;
        m<? extends T> mVar = this.trieIterator;
        if (mVar == null) {
            this.trieIterator = new m<>(objArrI, iCoerceAtMost, iD, iJ);
        } else {
            Intrinsics.checkNotNull(mVar);
            mVar.l(objArrI, iCoerceAtMost, iD, iJ);
        }
    }

    @Override // r1.a, java.util.ListIterator
    public void add(T element) {
        i();
        this.builder.add(getIndex(), element);
        g(getIndex() + 1);
        k();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
        i();
        b();
        this.lastIteratedIndex = getIndex();
        m<? extends T> mVar = this.trieIterator;
        if (mVar == null) {
            Object[] objArrK = this.builder.getTail();
            int index = getIndex();
            g(index + 1);
            return (T) objArrK[index];
        }
        if (mVar.hasNext()) {
            g(getIndex() + 1);
            return mVar.next();
        }
        Object[] objArrK2 = this.builder.getTail();
        int index2 = getIndex();
        g(index2 + 1);
        return (T) objArrK2[index2 - mVar.getSize()];
    }

    @Override // java.util.ListIterator
    public T previous() {
        i();
        c();
        this.lastIteratedIndex = getIndex() - 1;
        m<? extends T> mVar = this.trieIterator;
        if (mVar == null) {
            Object[] objArrK = this.builder.getTail();
            g(getIndex() - 1);
            return (T) objArrK[getIndex()];
        }
        if (getIndex() <= mVar.getSize()) {
            g(getIndex() - 1);
            return mVar.previous();
        }
        Object[] objArrK2 = this.builder.getTail();
        g(getIndex() - 1);
        return (T) objArrK2[getIndex() - mVar.getSize()];
    }

    @Override // r1.a, java.util.ListIterator, java.util.Iterator
    public void remove() {
        i();
        j();
        this.builder.remove(this.lastIteratedIndex);
        if (this.lastIteratedIndex < getIndex()) {
            g(this.lastIteratedIndex);
        }
        k();
    }

    @Override // r1.a, java.util.ListIterator
    public void set(T element) {
        i();
        j();
        this.builder.set(this.lastIteratedIndex, element);
        this.expectedModCount = this.builder.h();
        l();
    }
}
