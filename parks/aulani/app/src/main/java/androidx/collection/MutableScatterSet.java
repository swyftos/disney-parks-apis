package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: ScatterSet.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rJ\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001b\u0010\u000b\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0002\u0010\u0010J\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011J\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012J\r\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017J\u0006\u0010\u0018\u001a\u00020\u0014J\r\u0010\u0019\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u001aJ\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002J\u0010\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0004H\u0002J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0016\u0010#\u001a\u00020\u00142\u0006\u0010\t\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010$J\u0017\u0010#\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086\u0002J\u0017\u0010#\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0086\u0002J\u0017\u0010#\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002J\u001e\u0010#\u001a\u00020\u00142\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000fH\u0086\u0002¢\u0006\u0002\u0010%J\u0017\u0010#\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0086\u0002J\u0017\u0010#\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0086\u0002J\u0016\u0010&\u001a\u00020\u00142\u0006\u0010\t\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010$J\u0017\u0010&\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086\u0002J\u0017\u0010&\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0086\u0002J\u0017\u0010&\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002J\u001e\u0010&\u001a\u00020\u00142\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000fH\u0086\u0002¢\u0006\u0002\u0010%J\u0017\u0010&\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0086\u0002J\u0017\u0010&\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0086\u0002J\u0013\u0010'\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0002\u0010\nJ\u0014\u0010(\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rJ\u0014\u0010(\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u0014\u0010(\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001b\u0010(\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0002\u0010\u0010J\u0014\u0010(\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011J\u0014\u0010(\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0004H\u0001J \u0010+\u001a\u00020\u00142\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0-H\u0086\bø\u0001\u0000J\u0015\u0010.\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u0004H\u0000¢\u0006\u0002\b0J\u001a\u00101\u001a\u00020\b2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0-J\u0014\u00101\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u0014\u00101\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0014\u00101\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u000002J\b\u00103\u001a\u00020\u0004H\u0007R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00064"}, d2 = {"Landroidx/collection/MutableScatterSet;", "E", "Landroidx/collection/ScatterSet;", "initialCapacity", "", "(I)V", "growthLimit", "add", "", "element", "(Ljava/lang/Object;)Z", "addAll", "elements", "Landroidx/collection/ObjectList;", "Landroidx/collection/OrderedScatterSet;", "", "([Ljava/lang/Object;)Z", "", "Lkotlin/sequences/Sequence;", "adjustStorage", "", "adjustStorage$collection", "asMutableSet", "", "clear", "dropDeletes", "dropDeletes$collection", "findAbsoluteInsertIndex", "(Ljava/lang/Object;)I", "findFirstAvailableSlot", "hash1", "initializeGrowth", "initializeMetadata", "capacity", "initializeStorage", "minusAssign", "(Ljava/lang/Object;)V", "([Ljava/lang/Object;)V", "plusAssign", "remove", "removeAll", "removeElementAt", "index", "removeIf", "predicate", "Lkotlin/Function1;", "resizeStorage", "newCapacity", "resizeStorage$collection", "retainAll", "", "trim", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MutableScatterSet<E> extends ScatterSet<E> {
    private int growthLimit;

    public MutableScatterSet() {
        int r2 = 0;
        this(r2, 1, null);
    }

    public MutableScatterSet(int r2) {
        super(null);
        if (r2 < 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        RuntimeHelpersKt.throwIllegalArgumentException("Capacity must be a positive value.");
    L8:
        initializeStorage(ScatterMapKt.unloadedCapacity(r2));
        return;
    L5:
        r0 = false;
        goto L6
    }

    public /* synthetic */ MutableScatterSet(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 6;
    L5:
        this(r1);
    }

    private final void initializeStorage(int r2) {
        if (r2 <= 0) goto L4;
        int r3 = Math.max(7, ScatterMapKt.normalizeCapacity(r2));
    L5:
        this._capacity = r3;
        initializeMetadata(r3);
        if (r3 != 0) goto L8;
        Object[] r4 = ContainerHelpersKt.EMPTY_OBJECTS;
    L9:
        this.elements = r4;
        return;
    L8:
        r4 = new Object[r3];
        goto L9
    L4:
        r3 = 0;
        goto L5
    }

    private final void initializeMetadata(int r9) {
        if (r9 != 0) goto L4;
        long[] r0 = ScatterMapKt.EmptyGroup;
    L5:
        this.metadata = r0;
        long[] r1 = this.metadata;
        int r2 = r9 >> 3;
        long r4 = 255 << ((r9 & 7) << 3);
        r1[r2] = (r1[r2] & (~r4)) | r4;
        initializeGrowth();
        return;
    L4:
        long[] r3 = new long[((r9 + 15) & (-8)) >> 3];
        ArraysKt.fill$default(r3, -9187201950435737472L, 0, 0, 6, null);
        r0 = r3;
        goto L5
    }

    private final void initializeGrowth() {
        this.growthLimit = ScatterMapKt.loadedCapacity(getCapacity()) - this._size;
    }

    public final boolean add(E r4) {
        int r0 = getSize();
        int r1 = findAbsoluteInsertIndex(r4);
        this.elements[r1] = r4;
        if (getSize() == r0) goto L6;
        return true;
    L6:
        return false;
    }

    public final void plusAssign(E r2) {
        int r0 = findAbsoluteInsertIndex(r2);
        this.elements[r0] = r2;
    }

    public final boolean addAll(E[] r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        plusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean addAll(Iterable<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        plusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean addAll(Sequence<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        plusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean addAll(ScatterSet<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        plusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean addAll(OrderedScatterSet<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        plusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean addAll(ObjectList<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        plusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean remove(E r19) {
        MutableScatterSet<E> r2 = this;
        if (r19 == null) goto L5;
        int r4 = r19.hashCode();
    L6:
        int r5 = r4 * ScatterMapKt.MurmurHashC1;
        int r6 = r5 ^ (r5 << 16);
        int r7 = r6 & 127;
        int r8 = r2._capacity;
        int r9 = (r6 >>> 7) & r8;
        int r10 = 0;
    L7:
        long[] r11 = r2.metadata;
        int r12 = r9 >> 3;
        int r13 = (r9 & 7) << 3;
        long r14 = ((r11[r12 + 1] << (64 - r13)) & ((-r13) >> 63)) | (r11[r12] >>> r13);
        long r15 = (((long) r7) * ScatterMapKt.BitmaskLsb) ^ r14;
        long r16 = ((~r15) & (r15 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L9:
        if (r16 == 0) goto L15;
        int r17 = ((Long.numberOfTrailingZeros(r16) >> 3) + r9) & r8;
        if (Intrinsics.areEqual(r2.elements[r17], r19) == true) goto L17;
        r16 = r16 & (r16 - 1);
    L17:
        if (r17 < 0) goto L19;
        boolean r3 = true;
    L20:
        if (r3 == false) goto L22;
        removeElementAt(r17);
    L22:
        return r3;
    L19:
        r3 = false;
        goto L20
    L15:
        if (((r14 & ((~r14) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r10 = r10 + 8;
        r9 = (r9 + r10) & r8;
        goto L7
    L16:
        r17 = -1;
        goto L17
    L5:
        r4 = 0;
        goto L6
    }

    public final void minusAssign(E r15) {
        MutableScatterSet<E> r0 = this;
        int r1 = 0;
        if (r15 == null) goto L5;
        int r2 = r15.hashCode();
    L6:
        int r3 = r2 * ScatterMapKt.MurmurHashC1;
        int r4 = r3 ^ (r3 << 16);
        int r5 = r4 & 127;
        int r6 = r0._capacity;
        int r7 = r4 >>> 7;
    L7:
        int r8 = r7 & r6;
        long[] r9 = r0.metadata;
        int r10 = r8 >> 3;
        int r11 = (r8 & 7) << 3;
        long r12 = ((r9[r10 + 1] << (64 - r11)) & ((-r11) >> 63)) | (r9[r10] >>> r11);
        long r13 = (((long) r5) * ScatterMapKt.BitmaskLsb) ^ r12;
        long r14 = ((~r13) & (r13 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L9:
        if (r14 == 0) goto L15;
        int r16 = ((Long.numberOfTrailingZeros(r14) >> 3) + r8) & r6;
        if (Intrinsics.areEqual(r0.elements[r16], r15) == true) goto L17;
        r14 = r14 & (r14 - 1);
    L17:
        if (r16 < 0) goto L24;
        removeElementAt(r16);
        return;
    L24:
        return;
    L15:
        if (((r12 & ((~r12) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r1 = r1 + 8;
        r7 = r8 + r1;
        goto L7
    L16:
        r16 = -1;
        goto L17
    L5:
        r2 = 0;
        goto L6
    }

    public final boolean removeAll(E[] r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        minusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean removeAll(Sequence<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        minusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean removeAll(Iterable<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        minusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean removeAll(ScatterSet<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        minusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean removeAll(OrderedScatterSet<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        minusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean removeAll(ObjectList<E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = getSize();
        minusAssign(r2);
        if (r0 == getSize()) goto L6;
        return true;
    L6:
        return false;
    }

    public final void removeIf(Function1<? super E, Boolean> r15) {
        Intrinsics.checkNotNullParameter(r15, "predicate");
        Object[] r0 = this.elements;
        long[] r1 = this.metadata;
        int r2 = r1.length - 2;
        if (r2 < 0) goto L18;
        int r4 = 0;
    L5:
        long r5 = r1[r4];
        if (((((~r5) << 7) & r5) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r7 = 8 - ((~(r4 - r2)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L15;
        if ((255 & r5) >= 128) goto L14;
        int r10 = (r4 << 3) + r9;
        if (((Boolean) r15.invoke(r0[r10])).booleanValue() == false) goto L14;
        removeElementAt(r10);
    L14:
        r5 = r5 >> 8;
        r9 = r9 + 1;
        goto L8
    L15:
        if (r7 == 8) goto L16;
        return;
    L16:
        if (r4 == r2) goto L26;
        r4 = r4 + 1;
        goto L5
    L26:
        return;
    }

    public final boolean retainAll(Collection<? extends E> r18) {
        Intrinsics.checkNotNullParameter(r18, "elements");
        Object[] r2 = this.elements;
        int r3 = this._size;
        long[] r4 = this.metadata;
        int r5 = r4.length - 2;
        if (r5 < 0) goto L19;
        int r7 = 0;
    L5:
        long r8 = r4[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r10 = 8 - ((~(r7 - r5)) >>> 31);
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L15;
        if ((255 & r8) >= 128) goto L14;
        int r13 = (r7 << 3) + r12;
        if (CollectionsKt.contains(r18, r2[r13]) == true) goto L14;
        removeElementAt(r13);
    L14:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L8
    L15:
        if (r10 != 8) goto L19;
    L16:
        if (r7 == r5) goto L19;
        r7 = r7 + 1;
    L19:
        if (r3 == this._size) goto L22;
        return true;
    L22:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean retainAll(ScatterSet<E> r18) {
        Intrinsics.checkNotNullParameter(r18, "elements");
        Object[] r2 = this.elements;
        int r3 = this._size;
        long[] r4 = this.metadata;
        int r5 = r4.length - 2;
        if (r5 < 0) goto L19;
        int r7 = 0;
    L5:
        long r8 = r4[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r10 = 8 - ((~(r7 - r5)) >>> 31);
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L15;
        if ((255 & r8) >= 128) goto L14;
        int r13 = (r7 << 3) + r12;
        if (r18.contains(r2[r13]) == true) goto L14;
        removeElementAt(r13);
    L14:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L8
    L15:
        if (r10 != 8) goto L19;
    L16:
        if (r7 == r5) goto L19;
        r7 = r7 + 1;
    L19:
        if (r3 == this._size) goto L22;
        return true;
    L22:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean retainAll(OrderedScatterSet<E> r18) {
        Intrinsics.checkNotNullParameter(r18, "elements");
        Object[] r2 = this.elements;
        int r3 = this._size;
        long[] r4 = this.metadata;
        int r5 = r4.length - 2;
        if (r5 < 0) goto L19;
        int r7 = 0;
    L5:
        long r8 = r4[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r10 = 8 - ((~(r7 - r5)) >>> 31);
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L15;
        if ((255 & r8) >= 128) goto L14;
        int r13 = (r7 << 3) + r12;
        if (r18.contains(r2[r13]) == true) goto L14;
        removeElementAt(r13);
    L14:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L8
    L15:
        if (r10 != 8) goto L19;
    L16:
        if (r7 == r5) goto L19;
        r7 = r7 + 1;
    L19:
        if (r3 == this._size) goto L22;
        return true;
    L22:
        return false;
    }

    public final boolean retainAll(Function1<? super E, Boolean> r18) {
        Intrinsics.checkNotNullParameter(r18, "predicate");
        Object[] r2 = this.elements;
        int r3 = this._size;
        long[] r4 = this.metadata;
        int r5 = r4.length - 2;
        if (r5 < 0) goto L19;
        int r7 = 0;
    L5:
        long r8 = r4[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r10 = 8 - ((~(r7 - r5)) >>> 31);
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L15;
        if ((255 & r8) >= 128) goto L14;
        int r13 = (r7 << 3) + r12;
        if (((Boolean) r18.invoke(r2[r13])).booleanValue() == true) goto L14;
        removeElementAt(r13);
    L14:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L8
    L15:
        if (r10 != 8) goto L19;
    L16:
        if (r7 == r5) goto L19;
        r7 = r7 + 1;
    L19:
        if (r3 == this._size) goto L22;
        return true;
    L22:
        return false;
    }

    public final void removeElementAt(int r9) {
        this._size--;
        long[] r0 = this.metadata;
        int r1 = this._capacity;
        int r2 = r9 >> 3;
        int r3 = (r9 & 7) << 3;
        long r4 = (r0[r2] & (~(255 << r3))) | (254 << r3);
        r0[r2] = r4;
        r0[(((r9 - 7) & r1) + (r1 & 7)) >> 3] = r4;
        this.elements[r9] = null;
    }

    public final void clear() {
        this._size = 0;
        if (this.metadata == ScatterMapKt.EmptyGroup) goto L5;
        ArraysKt.fill$default(this.metadata, -9187201950435737472L, 0, 0, 6, null);
        long[] r1 = this.metadata;
        int r2 = this._capacity;
        int r3 = r2 >> 3;
        long r6 = 255 << ((r2 & 7) << 3);
        r1[r3] = (r1[r3] & (~r6)) | r6;
    L5:
        ArraysKt.fill(this.elements, null, 0, this._capacity);
        initializeGrowth();
    }

    private final int findFirstAvailableSlot(int r10) {
        int r0 = this._capacity;
        int r11 = r10 & r0;
        int r1 = 0;
    L3:
        long[] r2 = this.metadata;
        int r3 = r11 >> 3;
        int r4 = (r11 & 7) << 3;
        long r5 = ((r2[r3 + 1] << (64 - r4)) & ((-r4) >> 63)) | (r2[r3] >>> r4);
        long r6 = (r5 & ((~r5) << 7)) & (-9187201950435737472L);
        if (r6 != 0) goto L6;
        r1 = r1 + 8;
        r11 = (r11 + r1) & r0;
        goto L3
    L6:
        return (r11 + (Long.numberOfTrailingZeros(r6) >> 3)) & r0;
    }

    public final int trim() {
        int r0 = this._capacity;
        int r1 = ScatterMapKt.normalizeCapacity(ScatterMapKt.unloadedCapacity(this._size));
        if (r1 >= r0) goto L6;
        resizeStorage$collection(r1);
        return r0 - this._capacity;
    L6:
        return 0;
    }

    public final void adjustStorage$collection() {
        if (this._capacity > 8) goto L5;
    L8:
        resizeStorage$collection(ScatterMapKt.nextCapacity(this._capacity));
        return;
    L5:
        if (Long.compareUnsigned(ULong.constructor-impl(ULong.constructor-impl(this._size) * 32), ULong.constructor-impl(ULong.constructor-impl(this._capacity) * 25)) > 0) goto L8;
        dropDeletes$collection();
    }

    public final void dropDeletes$collection() {
        long[] r1 = this.metadata;
        int r2 = this._capacity;
        Object[] r3 = this.elements;
        int r4 = (r2 + 7) >> 3;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        long r7 = r1[r6] & (-9187201950435737472L);
        r1[r6] = (-72340172838076674L) & ((~r7) + (r7 >>> 7));
        r6 = r6 + 1;
        goto L3
    L5:
        int r8 = ArraysKt.getLastIndex(r1);
        int r9 = r8 - 1;
        long r10 = 72057594037927935L;
        r1[r9] = (r1[r9] & 72057594037927935L) | (-72057594037927936L);
        r1[r8] = r1[0];
        int r11 = 0;
    L6:
        if (r11 == r2) goto L25;
        int r12 = r11 >> 3;
        int r13 = (r11 & 7) << 3;
        long r14 = (r1[r12] >> r13) & 255;
        if (r14 == 128) goto L9;
        if (r14 != 254) goto L9;
        Object r15 = r3[r11];
        if (r15 == null) goto L16;
        int r16 = r15.hashCode();
    L17:
        int r17 = r16 * ScatterMapKt.MurmurHashC1;
        int r18 = r17 ^ (r17 << 16);
        int r19 = r18 >>> 7;
        int r110 = findFirstAvailableSlot(r19);
        int r20 = r19 & r2;
        int r111 = r5;
        if ((((r110 - r20) & r2) / 8) == (((r11 - r20) & r2) / 8)) goto L19;
        int r21 = r110 >> 3;
        long r22 = r1[r21];
        int r23 = (r110 & 7) << 3;
        if (((r22 >> r23) & 255) != 128) goto L23;
        r1[r21] = (((long) (r18 & 127)) << r23) | (r22 & (~(255 << r23)));
        r1[r12] = (r1[r12] & (~(255 << r13))) | (128 << r13);
        r3[r110] = r3[r11];
        r3[r11] = null;
    L24:
        r1[ArraysKt.getLastIndex(r1)] = (r1[r111] & r10) | Long.MIN_VALUE;
        r11 = r11 + 1;
        r5 = r111;
        r10 = r10;
        goto L6
    L23:
        r1[r21] = (((long) (r18 & 127)) << r23) | (r22 & (~(255 << r23)));
        Object r24 = r3[r110];
        r3[r110] = r3[r11];
        r3[r11] = r24;
        r11 = r11 - 1;
        goto L24
    L19:
        long r25 = ((long) (r18 & 127)) << r13;
        r1[r12] = r25 | ((~(255 << r13)) & r1[r12]);
        r1[ArraysKt.getLastIndex(r1)] = (r1[r111] & r10) | Long.MIN_VALUE;
        r11 = r11 + 1;
        r5 = r111;
        goto L6
    L16:
        r16 = r5;
    L9:
        r11 = r11 + 1;
        goto L6
    L25:
        initializeGrowth();
    }

    public final void resizeStorage$collection(int r20) {
        long[] r1 = this.metadata;
        Object[] r2 = this.elements;
        int r3 = this._capacity;
        initializeStorage(r20);
        long[] r4 = this.metadata;
        Object[] r5 = this.elements;
        int r6 = this._capacity;
        int r8 = 0;
    L3:
        if (r8 >= r3) goto L12;
        if (((r1[r8 >> 3] >> ((r8 & 7) << 3)) & 255) >= 128) goto L11;
        Object r9 = r2[r8];
        if (r9 == null) goto L9;
        int r10 = r9.hashCode();
    L10:
        int r11 = r10 * ScatterMapKt.MurmurHashC1;
        int r12 = r11 ^ (r11 << 16);
        int r13 = findFirstAvailableSlot(r12 >>> 7);
        long r14 = r12 & 127;
        int r15 = r13 >> 3;
        int r16 = (r13 & 7) << 3;
        long r17 = (r4[r15] & (~(255 << r16))) | (r14 << r16);
        r4[r15] = r17;
        r4[(((r13 - 7) & r6) + (r6 & 7)) >> 3] = r17;
        r5[r13] = r9;
        goto L11
    L9:
        r10 = 0;
    L11:
        r8 = r8 + 1;
        goto L3
    }

    public final Set<E> asMutableSet() {
        return new MutableSetWrapper(this);
    }

    public final void plusAssign(E[] r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        plusAssign(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void plusAssign(Iterable<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        Iterator<? extends E> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        plusAssign(r3.next());
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void plusAssign(Sequence<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        Iterator r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        plusAssign(r3.next());
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void plusAssign(ScatterSet<E> r14) {
        Intrinsics.checkNotNullParameter(r14, "elements");
        Object[] r0 = r14.elements;
        long[] r15 = r14.metadata;
        int r1 = r15.length - 2;
        if (r1 < 0) goto L16;
        int r3 = 0;
    L5:
        long r4 = r15[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L13;
        if ((255 & r4) >= 128) goto L12;
        plusAssign(r0[(r3 << 3) + r8]);
    L12:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L13:
        if (r6 == 8) goto L14;
        return;
    L14:
        if (r3 == r1) goto L23;
        r3 = r3 + 1;
        goto L5
    L23:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void plusAssign(OrderedScatterSet<E> r7) {
        Intrinsics.checkNotNullParameter(r7, "elements");
        Object[] r0 = r7.elements;
        long[] r1 = r7.nodes;
        int r8 = r7.tail;
    L4:
        if (r8 == Integer.MAX_VALUE) goto L6;
        int r2 = (int) ((r1[r8] >> 31) & SieveCacheKt.NodeLinkMask);
        plusAssign(r0[r8]);
        r8 = r2;
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void plusAssign(ObjectList<E> r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        Object[] r0 = r4.content;
        int r5 = r4._size;
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        plusAssign(r0[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void minusAssign(E[] r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        minusAssign(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(Sequence<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        Iterator r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        minusAssign(r3.next());
        goto L4
    }

    public final void minusAssign(Iterable<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        Iterator<? extends E> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        minusAssign(r3.next());
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(ScatterSet<E> r14) {
        Intrinsics.checkNotNullParameter(r14, "elements");
        Object[] r0 = r14.elements;
        long[] r15 = r14.metadata;
        int r1 = r15.length - 2;
        if (r1 < 0) goto L16;
        int r3 = 0;
    L5:
        long r4 = r15[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L13;
        if ((255 & r4) >= 128) goto L12;
        minusAssign(r0[(r3 << 3) + r8]);
    L12:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L13:
        if (r6 == 8) goto L14;
        return;
    L14:
        if (r3 == r1) goto L23;
        r3 = r3 + 1;
        goto L5
    L23:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(OrderedScatterSet<E> r7) {
        Intrinsics.checkNotNullParameter(r7, "elements");
        Object[] r0 = r7.elements;
        long[] r1 = r7.nodes;
        int r8 = r7.tail;
    L4:
        if (r8 == Integer.MAX_VALUE) goto L6;
        int r2 = (int) ((r1[r8] >> 31) & SieveCacheKt.NodeLinkMask);
        minusAssign(r0[r8]);
        r8 = r2;
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(ObjectList<E> r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        Object[] r0 = r4.content;
        int r5 = r4._size;
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        minusAssign(r0[r1]);
        r1 = r1 + 1;
        goto L3
    }

    private final int findAbsoluteInsertIndex(E r21) {
        if (r21 == null) goto L5;
        int r3 = r21.hashCode();
    L6:
        int r4 = r3 * ScatterMapKt.MurmurHashC1;
        int r5 = r4 ^ (r4 << 16);
        int r6 = r5 >>> 7;
        int r7 = r5 & 127;
        int r8 = this._capacity;
        int r9 = r6 & r8;
        int r10 = 0;
    L7:
        long[] r11 = this.metadata;
        int r12 = r9 >> 3;
        int r13 = (r9 & 7) << 3;
        long r14 = ((r11[r12 + 1] << (64 - r13)) & ((-r13) >> 63)) | (r11[r12] >>> r13);
        long r15 = r7;
        int r18 = r7;
        long r2 = r14 ^ (r15 * ScatterMapKt.BitmaskLsb);
        long r16 = ((~r2) & (r2 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L9:
        if (r16 == 0) goto L15;
        int r17 = (r9 + (Long.numberOfTrailingZeros(r16) >> 3)) & r8;
        if (Intrinsics.areEqual(this.elements[r17], r21) == true) goto L12;
        r16 = r16 & (r16 - 1);
        goto L9
    L12:
        return r17;
    L15:
        if (((((~r14) << 6) & r14) & (-9187201950435737472L)) != 0) goto L16;
        r10 = r10 + 8;
        r9 = (r9 + r10) & r8;
        r7 = r18;
        goto L7
    L16:
        int r1 = findFirstAvailableSlot(r6);
        if (this.growthLimit == 0) goto L19;
    L22:
        this._size++;
        int r19 = this.growthLimit;
        int r20 = r1 >> 3;
        int r22 = (r1 & 7) << 3;
        if (((this.metadata[r20] >> r22) & 255) != 128) goto L25;
        int r110 = 1;
    L26:
        this.growthLimit = r19 - r110;
        long[] r23 = this.metadata;
        int r0 = this._capacity;
        long r24 = ((~(255 << r22)) & r23[r20]) | (r15 << r22);
        r23[r20] = r24;
        r23[(((r1 - 7) & r0) + (r0 & 7)) >> 3] = r24;
        return r1;
    L25:
        r110 = 0;
        goto L26
    L19:
        if (((this.metadata[r1 >> 3] >> ((r1 & 7) << 3)) & 255) == 254) goto L22;
        adjustStorage$collection();
        r1 = findFirstAvailableSlot(r6);
        goto L22
    L5:
        r3 = 0;
        goto L6
    }
}
