package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FloatSet.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0001J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\r\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\u0006\u0010\u0010\u001a\u00020\u000eJ\r\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0003H\u0002J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0011\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0001H\u0086\u0002J\u0011\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0086\u0002J\u0011\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0086\u0002J\u0011\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0001H\u0086\u0002J\u0011\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0086\u0002J\u0011\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0086\u0002J\u000e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0001J\u000e\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0003H\u0002J\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\"J\b\u0010#\u001a\u00020\u0003H\u0007R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Landroidx/collection/MutableFloatSet;", "Landroidx/collection/FloatSet;", "initialCapacity", "", "(I)V", "growthLimit", "add", "", "element", "", "addAll", "elements", "", "adjustStorage", "", "adjustStorage$collection", "clear", "dropDeletes", "dropDeletes$collection", "findAbsoluteInsertIndex", "findFirstAvailableSlot", "hash1", "initializeGrowth", "initializeMetadata", "capacity", "initializeStorage", "minusAssign", "plusAssign", "remove", "removeAll", "removeElementAt", "index", "resizeStorage", "newCapacity", "resizeStorage$collection", "trim", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MutableFloatSet extends FloatSet {
    private int growthLimit;

    public MutableFloatSet() {
        int r2 = 0;
        this(r2, 1, null);
    }

    public MutableFloatSet(int r2) {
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

    public /* synthetic */ MutableFloatSet(int r1, int r2, DefaultConstructorMarker r3) {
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
        this.elements = new float[r3];
        return;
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

    public final boolean add(float r4) {
        int r0 = this._size;
        int r1 = findAbsoluteInsertIndex(r4);
        this.elements[r1] = r4;
        if (this._size == r0) goto L6;
        return true;
    L6:
        return false;
    }

    public final void plusAssign(float r2) {
        int r0 = findAbsoluteInsertIndex(r2);
        this.elements[r0] = r2;
    }

    public final boolean addAll(float[] r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        plusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean addAll(FloatSet r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        plusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean remove(float r18) {
        MutableFloatSet r1 = this;
        int r2 = Float.hashCode(r18) * ScatterMapKt.MurmurHashC1;
        int r3 = r2 ^ (r2 << 16);
        int r4 = r3 & 127;
        int r5 = r1._capacity;
        int r6 = (r3 >>> 7) & r5;
        boolean r7 = false;
        int r8 = 0;
    L3:
        long[] r9 = r1.metadata;
        int r10 = r6 >> 3;
        int r11 = (r6 & 7) << 3;
        long r12 = ((r9[r10 + 1] << (64 - r11)) & ((-r11) >> 63)) | (r9[r10] >>> r11);
        long r13 = (((long) r4) * ScatterMapKt.BitmaskLsb) ^ r12;
        long r14 = ((~r13) & (r13 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L5:
        if (r14 == 0) goto L11;
        int r15 = ((Long.numberOfTrailingZeros(r14) >> 3) + r6) & r5;
        if (r1.elements[r15] == r18) goto L13;
        r14 = r14 & (r14 - 1);
    L13:
        if (r15 < 0) goto L15;
        r7 = true;
    L15:
        if (r7 == false) goto L17;
        removeElementAt(r15);
    L17:
        return r7;
    L11:
        if (((r12 & ((~r12) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r8 = r8 + 8;
        r6 = (r6 + r8) & r5;
        goto L3
    L12:
        r15 = -1;
        goto L13
    }

    public final void minusAssign(float r15) {
        MutableFloatSet r0 = this;
        int r1 = Float.hashCode(r15) * ScatterMapKt.MurmurHashC1;
        int r2 = r1 ^ (r1 << 16);
        int r3 = r2 & 127;
        int r4 = r0._capacity;
        int r5 = (r2 >>> 7) & r4;
        int r6 = 0;
    L3:
        long[] r7 = r0.metadata;
        int r8 = r5 >> 3;
        int r9 = (r5 & 7) << 3;
        long r10 = ((r7[r8 + 1] << (64 - r9)) & ((-r9) >> 63)) | (r7[r8] >>> r9);
        long r11 = (((long) r3) * ScatterMapKt.BitmaskLsb) ^ r10;
        long r12 = ((~r11) & (r11 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L5:
        if (r12 == 0) goto L11;
        int r13 = ((Long.numberOfTrailingZeros(r12) >> 3) + r5) & r4;
        if (r0.elements[r13] == r15) goto L13;
        r12 = r12 & (r12 - 1);
    L13:
        if (r13 < 0) goto L20;
        removeElementAt(r13);
        return;
    L20:
        return;
    L11:
        if (((r10 & ((~r10) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r6 = r6 + 8;
        r5 = (r5 + r6) & r4;
        goto L3
    L12:
        r13 = -1;
        goto L13
    }

    public final boolean removeAll(float[] r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        minusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean removeAll(FloatSet r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        int r0 = this._size;
        minusAssign(r2);
        if (r0 == this._size) goto L6;
        return true;
    L6:
        return false;
    }

    private final void removeElementAt(int r8) {
        this._size--;
        long[] r0 = this.metadata;
        int r7 = this._capacity;
        int r1 = r8 >> 3;
        int r2 = (r8 & 7) << 3;
        long r3 = (r0[r1] & (~(255 << r2))) | (254 << r2);
        r0[r1] = r3;
        r0[(((r8 - 7) & r7) + (r7 & 7)) >> 3] = r3;
    }

    public final void clear() {
        this._size = 0;
        if (this.metadata == ScatterMapKt.EmptyGroup) goto L5;
        ArraysKt.fill$default(this.metadata, -9187201950435737472L, 0, 0, 6, null);
        long[] r0 = this.metadata;
        int r1 = this._capacity;
        int r2 = r1 >> 3;
        long r5 = 255 << ((r1 & 7) << 3);
        r0[r2] = (r0[r2] & (~r5)) | r5;
    L5:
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
        float[] r3 = this.elements;
        int r4 = (r2 + 7) >> 3;
        char r5 = 0;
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
        if (r11 == r2) goto L21;
        int r12 = r11 >> 3;
        int r13 = (r11 & 7) << 3;
        long r14 = (r1[r12] >> r13) & 255;
        if (r14 == 128) goto L9;
        if (r14 != 254) goto L9;
        int r15 = Float.hashCode(r3[r11]) * ScatterMapKt.MurmurHashC1;
        int r16 = r15 ^ (r15 << 16);
        int r17 = r16 >>> 7;
        int r18 = findFirstAvailableSlot(r17);
        int r19 = r17 & r2;
        char r110 = r5;
        if ((((r18 - r19) & r2) / 8) == (((r11 - r19) & r2) / 8)) goto L15;
        int r20 = r18 >> 3;
        long r21 = r1[r20];
        int r22 = (r18 & 7) << 3;
        if (((r21 >> r22) & 255) != 128) goto L19;
        r1[r20] = (((long) (r16 & 127)) << r22) | (r21 & (~(255 << r22)));
        r1[r12] = (r1[r12] & (~(255 << r13))) | (128 << r13);
        r3[r18] = r3[r11];
        r3[r11] = 0.0f;
    L20:
        r1[ArraysKt.getLastIndex(r1)] = (r1[r110] & r10) | Long.MIN_VALUE;
        r11 = r11 + 1;
        r5 = r110;
        r10 = r10;
        goto L6
    L19:
        r1[r20] = (((long) (r16 & 127)) << r22) | (r21 & (~(255 << r22)));
        float r23 = r3[r18];
        r3[r18] = r3[r11];
        r3[r11] = r23;
        r11 = r11 - 1;
        goto L20
    L15:
        long r24 = ((long) (r16 & 127)) << r13;
        r1[r12] = r24 | ((~(255 << r13)) & r1[r12]);
        r1[ArraysKt.getLastIndex(r1)] = (r1[r110] & r10) | Long.MIN_VALUE;
        r11 = r11 + 1;
        r5 = r110;
    L9:
        r11 = r11 + 1;
        goto L6
    L21:
        initializeGrowth();
    }

    public final void resizeStorage$collection(int r19) {
        long[] r1 = this.metadata;
        float[] r2 = this.elements;
        int r3 = this._capacity;
        initializeStorage(r19);
        long[] r4 = this.metadata;
        float[] r5 = this.elements;
        int r6 = this._capacity;
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L8;
        if (((r1[r7 >> 3] >> ((r7 & 7) << 3)) & 255) >= 128) goto L7;
        float r8 = r2[r7];
        int r9 = Float.hashCode(r8) * ScatterMapKt.MurmurHashC1;
        int r10 = r9 ^ (r9 << 16);
        int r12 = findFirstAvailableSlot(r10 >>> 7);
        long r13 = r10 & 127;
        int r11 = r12 >> 3;
        int r15 = (r12 & 7) << 3;
        long r14 = (r4[r11] & (~(255 << r15))) | (r13 << r15);
        r4[r11] = r14;
        r4[(((r12 - 7) & r6) + (r6 & 7)) >> 3] = r14;
        r5[r12] = r8;
    L7:
        r7 = r7 + 1;
        goto L3
    }

    public final void plusAssign(float[] r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        plusAssign(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void plusAssign(FloatSet r14) {
        Intrinsics.checkNotNullParameter(r14, "elements");
        float[] r0 = r14.elements;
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

    public final void minusAssign(float[] r4) {
        Intrinsics.checkNotNullParameter(r4, "elements");
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        minusAssign(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void minusAssign(FloatSet r14) {
        Intrinsics.checkNotNullParameter(r14, "elements");
        float[] r0 = r14.elements;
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

    private final int findAbsoluteInsertIndex(float r20) {
        int r1 = Float.hashCode(r20) * ScatterMapKt.MurmurHashC1;
        int r2 = r1 ^ (r1 << 16);
        int r3 = r2 >>> 7;
        int r4 = r2 & 127;
        int r5 = this._capacity;
        int r6 = r3 & r5;
        int r7 = 0;
    L3:
        long[] r8 = this.metadata;
        int r9 = r6 >> 3;
        int r10 = (r6 & 7) << 3;
        long r11 = ((r8[r9 + 1] << (64 - r10)) & ((-r10) >> 63)) | (r8[r9] >>> r10);
        long r12 = r4;
        int r17 = r7;
        long r13 = r11 ^ (r12 * ScatterMapKt.BitmaskLsb);
        long r14 = ((~r13) & (r13 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L5:
        if (r14 == 0) goto L11;
        int r15 = ((Long.numberOfTrailingZeros(r14) >> 3) + r6) & r5;
        if (this.elements[r15] == r20) goto L8;
        r14 = r14 & (r14 - 1);
        goto L5
    L8:
        return r15;
    L11:
        if (((((~r11) << 6) & r11) & (-9187201950435737472L)) != 0) goto L12;
        r7 = r17 + 8;
        r6 = (r6 + r7) & r5;
        goto L3
    L12:
        int r16 = findFirstAvailableSlot(r3);
        if (this.growthLimit == 0) goto L15;
    L18:
        this._size++;
        int r18 = this.growthLimit;
        int r19 = r16 >> 3;
        int r21 = (r16 & 7) << 3;
        if (((this.metadata[r19] >> r21) & 255) != 128) goto L21;
        int r110 = 1;
    L22:
        this.growthLimit = r18 - r110;
        long[] r22 = this.metadata;
        int r0 = this._capacity;
        long r23 = ((~(255 << r21)) & r22[r19]) | (r12 << r21);
        r22[r19] = r23;
        r22[(((r16 - 7) & r0) + (r0 & 7)) >> 3] = r23;
        return r16;
    L21:
        r110 = 0;
        goto L22
    L15:
        if (((this.metadata[r16 >> 3] >> ((r16 & 7) << 3)) & 255) == 254) goto L18;
        adjustStorage$collection();
        r16 = findFirstAvailableSlot(r3);
        goto L18
    }
}
