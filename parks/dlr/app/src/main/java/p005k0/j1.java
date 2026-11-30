package p005k0;

import g0.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1.c;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\u00100\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\tR \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR$\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00058\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010 ¨\u0006\""}, d2 = {"Lk0/j1;", "T", "Lk0/g;", "<init>", "()V", "", "itemIndex", "Lk0/g$a;", "d", "(I)Lk0/g$a;", "index", "", "c", "(Lk0/g$a;I)Z", "size", "value", "", "b", "(ILjava/lang/Object;)V", "fromIndex", "toIndex", "Lkotlin/Function1;", "block", "a", "(IILkotlin/jvm/functions/Function1;)V", "get", "Lp1/c;", "Lp1/c;", "intervals", "I", "getSize", "()I", "Lk0/g$a;", "lastInterval", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntervalList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/MutableIntervalList\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n165#1,4:212\n165#1,4:216\n165#1,4:226\n1107#2:205\n1085#2,2:206\n97#3,4:208\n97#3,4:220\n472#4:224\n472#4:225\n472#4:230\n1#5:231\n*S KotlinDebug\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/MutableIntervalList\n*L\n133#1:212,4\n134#1:216,4\n150#1:226,4\n94#1:205\n94#1:206,2\n112#1:208,4\n135#1:220,4\n140#1:224\n142#1:225\n159#1:230\n*E\n"})
public final class j1<T> implements g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c<g.a<T>> intervals = new c<>(new g.a[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private g.a<? extends T> lastInterval;

    private final boolean c(g.a<? extends T> aVar, int i6) {
        return i6 < aVar.getStartIndex() + aVar.getSize() && aVar.getStartIndex() <= i6;
    }

    private final g.a<T> d(int itemIndex) {
        g.a<? extends T> aVar = this.lastInterval;
        if (aVar != null && c(aVar, itemIndex)) {
            return aVar;
        }
        c<g.a<T>> cVar = this.intervals;
        g.a aVar2 = (g.a<? extends T>) cVar.content[h.b(cVar, itemIndex)];
        this.lastInterval = aVar2;
        return aVar2;
    }

    @Override // p005k0.g
    public void a(int fromIndex, int toIndex, @NotNull Function1<? super g.a<? extends T>, Unit> block) {
        if (fromIndex < 0 || fromIndex >= getSize()) {
            e.e("Index " + fromIndex + ", size " + getSize());
        }
        if (toIndex < 0 || toIndex >= getSize()) {
            e.e("Index " + toIndex + ", size " + getSize());
        }
        if (!(toIndex >= fromIndex)) {
            e.a("toIndex (" + toIndex + ") should be not smaller than fromIndex (" + fromIndex + ')');
        }
        int iB = h.b(this.intervals, fromIndex);
        int startIndex = this.intervals.content[iB].getStartIndex();
        while (startIndex <= toIndex) {
            g.a<T> aVar = this.intervals.content[iB];
            block.invoke(aVar);
            startIndex += aVar.getSize();
            iB++;
        }
    }

    public final void b(int size, T value) {
        if (!(size >= 0)) {
            e.a("size should be >=0");
        }
        if (size == 0) {
            return;
        }
        g.a<T> aVar = new g.a<>(getSize(), size, value);
        this.size = getSize() + size;
        this.intervals.d(aVar);
    }

    @Override // p005k0.g
    @NotNull
    public g.a<T> get(int index) {
        if (index < 0 || index >= getSize()) {
            e.e("Index " + index + ", size " + getSize());
        }
        return d(index);
    }

    @Override // p005k0.g
    public int getSize() {
        return this.size;
    }
}
