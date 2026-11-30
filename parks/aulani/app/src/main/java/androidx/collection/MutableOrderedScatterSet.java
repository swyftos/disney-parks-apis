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

/* JADX INFO: compiled from: OrderedScatterSet.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\u0010\u0016\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rJ\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u001b\u0010\u000b\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0002\u0010\u0010J\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011J\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012J\r\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017J\u0006\u0010\u0018\u001a\u00020\u0014J\r\u0010\u0019\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u001aJ\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\u0014H\u0002J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0004H\u0002J\u0010\u0010&\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0016\u0010'\u001a\u00020\u00142\u0006\u0010\t\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010(J\u0017\u0010'\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086\u0002J\u0017\u0010'\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002J\u0017\u0010'\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0086\u0002J\u001e\u0010'\u001a\u00020\u00142\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000fH\u0086\u0002¢\u0006\u0002\u0010)J\u0017\u0010'\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0086\u0002J\u0017\u0010'\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0086\u0002J\u0011\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0004H\u0082\bJ\u0016\u0010,\u001a\u00020\u00142\u0006\u0010\t\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010(J\u0017\u0010,\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086\u0002J\u0017\u0010,\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002J\u0017\u0010,\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0086\u0002J\u001e\u0010,\u001a\u00020\u00142\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000fH\u0086\u0002¢\u0006\u0002\u0010)J\u0017\u0010,\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0086\u0002J\u0017\u0010,\u001a\u00020\u00142\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0086\u0002J\u0013\u0010-\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0002\u0010\nJ\u0014\u0010.\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rJ\u0014\u0010.\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0014\u0010.\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u001b\u0010.\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0002\u0010\u0010J\u0014\u0010.\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011J\u0014\u0010.\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012J\u0010\u0010/\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0004H\u0001J \u00100\u001a\u00020\u00142\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b02H\u0086\bø\u0001\u0000J\u0011\u00103\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0004H\u0082\bJ\u0015\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0004H\u0000¢\u0006\u0002\b6J \u00107\u001a\u00020\b2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b02H\u0086\bø\u0001\u0000J\u0014\u00107\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0014\u00107\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u0014\u00107\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u000008J\b\u00109\u001a\u00020\u0004H\u0007J\u000e\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0004R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006<"}, d2 = {"Landroidx/collection/MutableOrderedScatterSet;", "E", "Landroidx/collection/OrderedScatterSet;", "initialCapacity", "", "(I)V", "growthLimit", "add", "", "element", "(Ljava/lang/Object;)Z", "addAll", "elements", "Landroidx/collection/ObjectList;", "Landroidx/collection/ScatterSet;", "", "([Ljava/lang/Object;)Z", "", "Lkotlin/sequences/Sequence;", "adjustStorage", "", "adjustStorage$collection", "asMutableSet", "", "clear", "dropDeletes", "dropDeletes$collection", "findAbsoluteInsertIndex", "(Ljava/lang/Object;)I", "findFirstAvailableSlot", "hash1", "fixupNodes", "mapping", "", "", "initializeGrowth", "initializeMetadata", "capacity", "initializeStorage", "minusAssign", "(Ljava/lang/Object;)V", "([Ljava/lang/Object;)V", "moveNodeToHead", "index", "plusAssign", "remove", "removeAll", "removeElementAt", "removeIf", "predicate", "Lkotlin/Function1;", "removeNode", "resizeStorage", "newCapacity", "resizeStorage$collection", "retainAll", "", "trim", "trimToSize", "maxSize", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MutableOrderedScatterSet<E> extends OrderedScatterSet<E> {
    private int growthLimit;

    public MutableOrderedScatterSet() {
        int r2 = 0;
        this(r2, 1, null);
    }

    public /* synthetic */ MutableOrderedScatterSet(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 6;
    L5:
        this(r1);
    }

    public MutableOrderedScatterSet(int r2) {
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

    private final void initializeStorage(int r8) {
        if (r8 <= 0) goto L4;
        int r9 = Math.max(7, ScatterMapKt.normalizeCapacity(r8));
    L5:
        this._capacity = r9;
        initializeMetadata(r9);
        if (r9 != 0) goto L8;
        Object[] r0 = ContainerHelpersKt.EMPTY_OBJECTS;
    L9:
        this.elements = r0;
        if (r9 != 0) goto L12;
        long[] r10 = SieveCacheKt.getEmptyNodes();
    L13:
        this.nodes = r10;
        return;
    L12:
        long[] r1 = new long[r9];
        ArraysKt.fill$default(r1, 4611686018427387903L, 0, 0, 6, null);
        r10 = r1;
        goto L13
    L8:
        r0 = new Object[r9];
        goto L9
    L4:
        r9 = 0;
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

    public final boolean add(E r11) {
        int r0 = getSize();
        int r1 = findAbsoluteInsertIndex(r11);
        this.elements[r1] = r11;
        this.nodes[r1] = (((long) this.head) & SieveCacheKt.NodeLinkMask) | 4611686016279904256L;
        if (this.head == Integer.MAX_VALUE) goto L5;
        long[] r12 = this.nodes;
        int r3 = this.head;
        long r6 = this.nodes[this.head] & SieveCacheKt.NodeMetaAndNextMask;
        r12[r3] = ((SieveCacheKt.NodeLinkMask & ((long) r1)) << 31) | r6;
    L5:
        this.head = r1;
        if (this.tail != Integer.MAX_VALUE) goto L9;
        this.tail = r1;
    L9:
        if (getSize() == r0) goto L12;
        return true;
    L12:
        return false;
    }

    public final void plusAssign(E r10) {
        int r0 = findAbsoluteInsertIndex(r10);
        this.elements[r0] = r10;
        this.nodes[r0] = (((long) this.head) & SieveCacheKt.NodeLinkMask) | 4611686016279904256L;
        if (this.head == Integer.MAX_VALUE) goto L5;
        long[] r11 = this.nodes;
        int r2 = this.head;
        long r5 = this.nodes[this.head] & SieveCacheKt.NodeMetaAndNextMask;
        r11[r2] = ((SieveCacheKt.NodeLinkMask & ((long) r0)) << 31) | r5;
    L5:
        this.head = r0;
        if (this.tail != Integer.MAX_VALUE) goto L9;
        this.tail = r0;
        return;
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

    public final boolean addAll(OrderedScatterSet<E> r2) {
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
        MutableOrderedScatterSet<E> r2 = this;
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
        MutableOrderedScatterSet<E> r0 = this;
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

    public final boolean removeAll(OrderedScatterSet<E> r2) {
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

    public final boolean retainAll(Function1<? super E, Boolean> r18) {
        Intrinsics.checkNotNullParameter(r18, "predicate");
        Object[] r2 = this.elements;
        int r3 = getSize();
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
        if (r3 == getSize()) goto L22;
        return true;
    L22:
        return false;
    }

    public final void removeElementAt(int r13) {
        this._size--;
        long[] r0 = this.metadata;
        int r1 = this._capacity;
        int r2 = r13 >> 3;
        int r3 = (r13 & 7) << 3;
        long r4 = (r0[r2] & (~(255 << r3))) | (254 << r3);
        r0[r2] = r4;
        r0[(((r13 - 7) & r1) + (r1 & 7)) >> 3] = r4;
        this.elements[r13] = null;
        long[] r5 = this.nodes;
        long r6 = r5[r13];
        int r7 = (int) ((r6 >> 31) & SieveCacheKt.NodeLinkMask);
        int r8 = (int) (r6 & SieveCacheKt.NodeLinkMask);
        if (r7 == Integer.MAX_VALUE) goto L5;
        r5[r7] = (r5[r7] & SieveCacheKt.NodeMetaAndPreviousMask) | (((long) r8) & SieveCacheKt.NodeLinkMask);
    L6:
        if (r8 == Integer.MAX_VALUE) goto L8;
        r5[r8] = ((((long) r7) & SieveCacheKt.NodeLinkMask) << 31) | (r5[r8] & SieveCacheKt.NodeMetaAndNextMask);
    L9:
        r5[r13] = 4611686018427387903L;
        return;
    L8:
        this.tail = r7;
        goto L9
    L5:
        this.head = r8;
        goto L6
    }

    private final void moveNodeToHead(int r10) {
        this.nodes[r10] = (((long) this.head) & SieveCacheKt.NodeLinkMask) | 4611686016279904256L;
        if (this.head == Integer.MAX_VALUE) goto L5;
        long[] r0 = this.nodes;
        int r2 = this.head;
        long r5 = this.nodes[this.head] & SieveCacheKt.NodeMetaAndNextMask;
        r0[r2] = ((SieveCacheKt.NodeLinkMask & ((long) r10)) << 31) | r5;
    L5:
        this.head = r10;
        if (this.tail != Integer.MAX_VALUE) goto L9;
        this.tail = r10;
        return;
    }

    private final void removeNode(int r13) {
        long[] r0 = this.nodes;
        long r1 = r0[r13];
        int r4 = (int) ((r1 >> 31) & SieveCacheKt.NodeLinkMask);
        int r2 = (int) (r1 & SieveCacheKt.NodeLinkMask);
        if (r4 == Integer.MAX_VALUE) goto L5;
        r0[r4] = (r0[r4] & SieveCacheKt.NodeMetaAndPreviousMask) | (((long) r2) & SieveCacheKt.NodeLinkMask);
    L6:
        if (r2 == Integer.MAX_VALUE) goto L8;
        long r8 = r0[r2] & SieveCacheKt.NodeMetaAndNextMask;
        r0[r2] = ((((long) r4) & SieveCacheKt.NodeLinkMask) << 31) | r8;
    L9:
        r0[r13] = 4611686018427387903L;
        return;
    L8:
        this.tail = r4;
        goto L9
    L5:
        this.head = r2;
        goto L6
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
        ArraysKt.fill$default(this.nodes, 4611686018427387903L, 0, 0, 6, null);
        this.head = Integer.MAX_VALUE;
        this.tail = Integer.MAX_VALUE;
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

    public final void trimToSize(int r7) {
        long[] r0 = this.nodes;
        int r1 = this.head;
    L4:
        if (r1 == Integer.MAX_VALUE) goto L10;
        if (this._size <= r7) goto L14;
        if (this._size == 0) goto L15;
        int r2 = (int) (r0[r1] & SieveCacheKt.NodeLinkMask);
        removeElementAt(r1);
        r1 = r2;
        goto L4
    L15:
        return;
    L14:
        return;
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
        if (r1 != null) goto L5;
        return;
    L5:
        int r2 = this._capacity;
        Object[] r3 = this.elements;
        long[] r4 = this.nodes;
        long[] r5 = new long[r2];
        long r6 = SieveCacheKt.InvalidMapping;
        int r8 = 0;
        ArraysKt.fill(r5, SieveCacheKt.InvalidMapping, 0, r2);
        int r9 = (r2 + 7) >> 3;
        int r10 = 0;
    L6:
        if (r10 >= r9) goto L8;
        long r11 = r1[r10] & (-9187201950435737472L);
        r1[r10] = (-72340172838076674L) & ((~r11) + (r11 >>> 7));
        r10 = r10 + 1;
        goto L6
    L8:
        int r12 = ArraysKt.getLastIndex(r1);
        int r13 = r12 - 1;
        r1[r13] = (r1[r13] & 72057594037927935L) | (-72057594037927936L);
        r1[r12] = r1[0];
        int r14 = 0;
    L9:
        if (r14 == r2) goto L39;
        int r15 = r14 >> 3;
        int r16 = (r14 & 7) << 3;
        long r17 = (r1[r15] >> r16) & 255;
        if (r17 == 128) goto L12;
        if (r17 != 254) goto L12;
        Object r18 = r3[r14];
        if (r18 == null) goto L19;
        int r19 = r18.hashCode();
    L20:
        int r110 = r19 * ScatterMapKt.MurmurHashC1;
        int r111 = r110 ^ (r110 << 16);
        int r112 = r111 >>> 7;
        long r113 = r6;
        int r7 = findFirstAvailableSlot(r112);
        int r20 = r112 & r2;
        if ((((r7 - r20) & r2) / 8) == (((r14 - r20) & r2) / 8)) goto L22;
        int r21 = r7 >> 3;
        long r22 = r1[r21];
        int r114 = (r7 & 7) << 3;
        int r26 = r8;
        if (((r22 >> r114) & 255) != 128) goto L33;
        int r23 = r14;
        r1[r21] = (r22 & (~(255 << r114))) | (((long) (r111 & 127)) << r114);
        r1[r15] = (r1[r15] & (~(255 << r16))) | (128 << r16);
        r3[r7] = r3[r23];
        r3[r23] = null;
        r4[r7] = r4[r23];
        r4[r23] = 4611686018427387903L;
        int r24 = (int) ((r5[r23] >> 32) & 4294967295L);
        if (r24 == Integer.MAX_VALUE) goto L31;
        r5[r24] = (r5[r24] & (-4294967296L)) | ((long) r7);
        r5[r23] = (r5[r23] & 4294967295L) | (-4294967296L);
    L32:
        int r25 = r23;
        r5[r7] = Integer.MAX_VALUE | (((long) r25) << 32);
    L38:
        r1[r1.length - 1] = r1[r26];
        r14 = r25 + 1;
        r6 = r113;
        r8 = r26;
        goto L9
    L31:
        r5[r23] = (((long) Integer.MAX_VALUE) << 32) | ((long) r7);
        goto L32
    L33:
        r1[r21] = (((long) (r111 & 127)) << r114) | (r22 & (~(255 << r114)));
        Object r27 = r3[r7];
        r3[r7] = r3[r14];
        r3[r14] = r27;
        long r28 = r4[r7];
        r4[r7] = r4[r14];
        r4[r14] = r28;
        int r29 = (int) ((r5[r14] >> 32) & 4294967295L);
        if (r29 == Integer.MAX_VALUE) goto L36;
        long r115 = r7;
        r5[r29] = (r5[r29] & (-4294967296L)) | r115;
        r5[r14] = (r5[r14] & 4294967295L) | (r115 << 32);
    L37:
        r5[r7] = (((long) r29) << 32) | ((long) r14);
        r25 = r14 - 1;
        goto L38
    L36:
        long r30 = r7;
        r5[r14] = r30 | (r30 << 32);
        r29 = r14;
        goto L37
    L22:
        r1[r15] = ((r111 & 127) << r16) | (r1[r15] & (~(255 << r16)));
        if (r5[r14] != r113) goto L25;
        long r31 = r14;
        r5[r14] = r31 | (r31 << 32);
    L25:
        r1[r1.length - 1] = r1[r8];
        r14 = r14 + 1;
        r6 = r113;
        goto L9
    L19:
        r19 = r8;
    L12:
        r14 = r14 + 1;
        goto L9
    L39:
        initializeGrowth();
        fixupNodes(r5);
    }

    public final void resizeStorage$collection(int r24) {
        long[] r1 = this.metadata;
        Object[] r2 = this.elements;
        long[] r3 = this.nodes;
        int r4 = this._capacity;
        int[] r5 = new int[r4];
        initializeStorage(r24);
        long[] r6 = this.metadata;
        Object[] r7 = this.elements;
        long[] r8 = this.nodes;
        int r9 = this._capacity;
        int r11 = 0;
    L3:
        if (r11 >= r4) goto L13;
        if (((r1[r11 >> 3] >> ((r11 & 7) << 3)) & 255) >= 128) goto L12;
        Object r12 = r2[r11];
        if (r12 == null) goto L9;
        int r13 = r12.hashCode();
    L10:
        int r14 = r13 * ScatterMapKt.MurmurHashC1;
        int r15 = r14 ^ (r14 << 16);
        int r10 = findFirstAvailableSlot(r15 >>> 7);
        long r16 = r15 & 127;
        int r17 = r10 >> 3;
        int r18 = (r10 & 7) << 3;
        long r19 = (r6[r17] & (~(255 << r18))) | (r16 << r18);
        r6[r17] = r19;
        r6[(((r10 - 7) & r9) + (r9 & 7)) >> 3] = r19;
        r7[r10] = r12;
        r8[r10] = r3[r11];
        r5[r11] = r10;
        goto L12
    L9:
        r13 = 0;
    L12:
        r11 = r11 + 1;
        r1 = r1;
        r2 = r2;
        goto L3
    L13:
        fixupNodes(r5);
    }

    private final void fixupNodes(long[] r14) {
        long[] r0 = this.nodes;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        int r5 = Integer.MAX_VALUE;
        if (r2 >= r1) goto L15;
        long r6 = r0[r2];
        int r9 = (int) ((r6 >> 31) & SieveCacheKt.NodeLinkMask);
        int r10 = (int) (r6 & SieveCacheKt.NodeLinkMask);
        long r7 = r6 & SieveCacheKt.NodeMetaMask;
        if (r9 != Integer.MAX_VALUE) goto L8;
        int r11 = Integer.MAX_VALUE;
    L9:
        long r8 = (r7 | ((long) r11)) << 31;
        if (r10 == Integer.MAX_VALUE) goto L13;
        r5 = (int) (4294967295L & r14[r10]);
    L13:
        r0[r2] = ((long) r5) | r8;
        r2 = r2 + 1;
        goto L3
    L8:
        r11 = (int) (r14[r9] & 4294967295L);
        goto L9
    L15:
        if (this.head == Integer.MAX_VALUE) goto L18;
        this.head = (int) (r14[this.head] & 4294967295L);
    L18:
        if (this.tail == Integer.MAX_VALUE) goto L24;
        this.tail = (int) (r14[this.tail] & 4294967295L);
        return;
    }

    private final void fixupNodes(int[] r12) {
        long[] r0 = this.nodes;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        int r3 = Integer.MAX_VALUE;
        if (r2 >= r1) goto L15;
        long r4 = r0[r2];
        int r7 = (int) ((r4 >> 31) & SieveCacheKt.NodeLinkMask);
        int r8 = (int) (r4 & SieveCacheKt.NodeLinkMask);
        long r5 = r4 & SieveCacheKt.NodeMetaMask;
        if (r7 != Integer.MAX_VALUE) goto L8;
        int r9 = Integer.MAX_VALUE;
    L9:
        long r6 = (r5 | ((long) r9)) << 31;
        if (r8 == Integer.MAX_VALUE) goto L13;
        r3 = r12[r8];
    L13:
        r0[r2] = r6 | ((long) r3);
        r2 = r2 + 1;
        goto L3
    L8:
        r9 = r12[r7];
        goto L9
    L15:
        if (this.head == Integer.MAX_VALUE) goto L18;
        this.head = r12[this.head];
    L18:
        if (this.tail == Integer.MAX_VALUE) goto L24;
        this.tail = r12[this.tail];
        return;
    }

    public final Set<E> asMutableSet() {
        return new MutableOrderedSetWrapper(this);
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
