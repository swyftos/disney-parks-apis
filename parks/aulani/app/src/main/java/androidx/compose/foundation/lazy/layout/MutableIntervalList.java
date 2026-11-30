package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: IntervalList.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0002\u0010\u0010J2\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\u000f0\u0015H\u0016J\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0017\u001a\u00020\tH\u0096\u0002J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u0011\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\tH\u0082\bJ\u001a\u0010\u001b\u001a\u00020\u001c*\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\u0017\u001a\u00020\tH\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "T", "Landroidx/compose/foundation/lazy/layout/IntervalList;", "<init>", "()V", "intervals", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/IntervalList$Interval;", "value", "", "size", "getSize", "()I", "lastInterval", "addInterval", "", "(ILjava/lang/Object;)V", "forEach", "fromIndex", "toIndex", "block", "Lkotlin/Function1;", "get", "index", "getIntervalForIndex", "itemIndex", "checkIndexBounds", "contains", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MutableIntervalList<T> implements IntervalList<T> {
    public static final int $stable = 8;
    private final MutableVector<IntervalList.Interval<T>> intervals;
    private IntervalList.Interval<? extends T> lastInterval;
    private int size;

    static {
    }

    public MutableIntervalList() {
        this.intervals = new MutableVector(new IntervalList.Interval[16], 0);
    }

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    public int getSize() {
        return this.size;
    }

    public final void addInterval(int r3, T r4) {
        if (r3 < 0) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == true) goto L7;
        InlineClassHelperKt.throwIllegalArgumentException("size should be >=0");
    L7:
        if (r3 != 0) goto L9;
        return;
    L9:
        IntervalList.Interval r1 = new IntervalList.Interval(getSize(), r3, r4);
        this.size = getSize() + r3;
        this.intervals.add(r1);
        return;
    L4:
        r0 = false;
        goto L5
    }

    private final IntervalList.Interval<T> getIntervalForIndex(int r3) {
        IntervalList.Interval<? extends T> r0 = this.lastInterval;
        if (r0 != null) goto L5;
    L7:
        MutableVector<IntervalList.Interval<T>> r1 = this.intervals;
        int r4 = IntervalListKt.access$binarySearch(r1, r3);
        IntervalList.Interval r5 = (IntervalList.Interval<? extends T>) ((IntervalList.Interval) r1.content[r4]);
        this.lastInterval = r5;
        return r5;
    L5:
        if (contains(r0, r3) == false) goto L7;
        return r0;
    }

    private final void checkIndexBounds(int r3) {
        if (r3 >= 0) goto L4;
    L6:
        InlineClassHelperKt.throwIndexOutOfBoundsException("Index " + r3 + ", size " + getSize());
        return;
    L4:
        if (r3 >= getSize()) goto L6;
    }

    private final boolean contains(IntervalList.Interval<? extends T> r2, int r3) {
        int r1 = r2.getStartIndex();
        if (r3 >= (r2.getStartIndex() + r2.getSize())) goto L7;
        if (r1 > r3) goto L7;
        return true;
    L7:
        return false;
    }

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    public void forEach(int r5, int r6, Function1<? super IntervalList.Interval<? extends T>, Unit> r7) {
        if (r5 >= 0) goto L5;
    L7:
        InlineClassHelperKt.throwIndexOutOfBoundsException("Index " + r5 + ", size " + getSize());
    L8:
        if (r6 >= 0) goto L10;
    L12:
        InlineClassHelperKt.throwIndexOutOfBoundsException("Index " + r6 + ", size " + getSize());
    L14:
        if (r6 < r5) goto L16;
        boolean r1 = true;
    L17:
        if (r1 == true) goto L19;
        InlineClassHelperKt.throwIllegalArgumentException("toIndex (" + r6 + ") should be not smaller than fromIndex (" + r5 + ')');
    L19:
        int r8 = IntervalListKt.access$binarySearch(this.intervals, r5);
        int r2 = ((IntervalList.Interval) this.intervals.content[r8]).getStartIndex();
    L20:
        if (r2 > r6) goto L22;
        IntervalList.Interval r3 = (IntervalList.Interval) this.intervals.content[r8];
        r7.invoke(r3);
        r2 = r2 + r3.getSize();
        r8 = r8 + 1;
        goto L20
    L22:
        return;
    L16:
        r1 = false;
        goto L17
    L10:
        if (r6 >= getSize()) goto L12;
    L5:
        if (r5 >= getSize()) goto L7;
        goto L7
    }

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    public IntervalList.Interval<T> get(int r3) {
        if (r3 >= 0) goto L4;
    L6:
        InlineClassHelperKt.throwIndexOutOfBoundsException("Index " + r3 + ", size " + getSize());
    L8:
        return getIntervalForIndex(r3);
    L4:
        if (r3 >= getSize()) goto L6;
        goto L6
    }
}
