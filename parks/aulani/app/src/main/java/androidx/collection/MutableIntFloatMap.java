package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntFloatMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\u0006\u0010\t\u001a\u00020\u0007J\r\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000bJ\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0002J\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0086\bø\u0001\u0000J\b\u0010\u0014\u001a\u00020\u0007H\u0002J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0003H\u0002J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0011\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0086\nJ\u0011\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001bH\u0086\nJ\u0011\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001cH\u0086\nJ\u0011\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0001H\u0086\nJ\u0016\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0011J\u001e\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011J\u000e\u0010\"\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0001J\u000e\u0010#\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0003J\u0016\u0010#\u001a\u00020$2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0011J&\u0010%\u001a\u00020\u00072\u0018\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020$0'H\u0086\bø\u0001\u0000J\u0010\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0003H\u0001J\u0015\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0003H\u0000¢\u0006\u0002\b,J\u0019\u0010-\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0011H\u0086\u0002J\u0006\u0010.\u001a\u00020\u0003R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006/"}, d2 = {"Landroidx/collection/MutableIntFloatMap;", "Landroidx/collection/IntFloatMap;", "initialCapacity", "", "(I)V", "growthLimit", "adjustStorage", "", "adjustStorage$collection", "clear", "dropDeletes", "dropDeletes$collection", "findFirstAvailableSlot", "hash1", "findInsertIndex", "key", "getOrPut", "", "defaultValue", "Lkotlin/Function0;", "initializeGrowth", "initializeMetadata", "capacity", "initializeStorage", "minusAssign", "keys", "Landroidx/collection/IntList;", "Landroidx/collection/IntSet;", "", "plusAssign", "from", "put", "value", "default", "putAll", "remove", "", "removeIf", "predicate", "Lkotlin/Function2;", "removeValueAt", "index", "resizeStorage", "newCapacity", "resizeStorage$collection", "set", "trim", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MutableIntFloatMap extends IntFloatMap {
    private int growthLimit;

    public MutableIntFloatMap() {
        int r2 = 0;
        this(r2, 1, null);
    }

    public MutableIntFloatMap(int r2) {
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

    public /* synthetic */ MutableIntFloatMap(int r1, int r2, DefaultConstructorMarker r3) {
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
        this.keys = new int[r3];
        this.values = new float[r3];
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

    public final float getOrPut(int r2, Function0<Float> r3) {
        Intrinsics.checkNotNullParameter(r3, "defaultValue");
        int r0 = findKeyIndex(r2);
        if (r0 >= 0) goto L7;
        float r4 = ((Number) r3.invoke()).floatValue();
        put(r2, r4);
        return r4;
    L7:
        return this.values[r0];
    }

    public final void set(int r3, float r4) {
        int r0 = findInsertIndex(r3);
        if (r0 >= 0) goto L5;
        r0 = ~r0;
    L5:
        this.keys[r0] = r3;
        this.values[r0] = r4;
    }

    public final void put(int r1, float r2) {
        set(r1, r2);
    }

    public final float put(int r3, float r4, float r5) {
        int r0 = findInsertIndex(r3);
        if (r0 >= 0) goto L5;
        r0 = ~r0;
    L6:
        this.keys[r0] = r3;
        this.values[r0] = r4;
        return r5;
    L5:
        r5 = this.values[r0];
        goto L6
    }

    public final void plusAssign(IntFloatMap r2) {
        Intrinsics.checkNotNullParameter(r2, "from");
        putAll(r2);
    }

    public final void remove(int r1) {
        int r2 = findKeyIndex(r1);
        if (r2 < 0) goto L6;
        removeValueAt(r2);
        return;
    }

    public final boolean remove(int r2, float r3) {
        int r4 = findKeyIndex(r2);
        if (r4 >= 0) goto L5;
        return false;
    L5:
        if (this.values[r4] != r3) goto L10;
        removeValueAt(r4);
        return true;
    L10:
        return false;
    }

    public final void removeIf(Function2<? super Integer, ? super Float, Boolean> r14) {
        Intrinsics.checkNotNullParameter(r14, "predicate");
        long[] r0 = this.metadata;
        int r1 = r0.length - 2;
        if (r1 < 0) goto L18;
        int r3 = 0;
    L5:
        long r4 = r0[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L15;
        if ((255 & r4) >= 128) goto L14;
        int r9 = (r3 << 3) + r8;
        if (((Boolean) r14.invoke(Integer.valueOf(this.keys[r9]), Float.valueOf(this.values[r9]))).booleanValue() == false) goto L14;
        removeValueAt(r9);
    L14:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L15:
        if (r6 == 8) goto L16;
        return;
    L16:
        if (r3 == r1) goto L26;
        r3 = r3 + 1;
        goto L5
    L26:
        return;
    }

    public final void minusAssign(int r1) {
        remove(r1);
    }

    public final void minusAssign(int[] r4) {
        Intrinsics.checkNotNullParameter(r4, "keys");
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        remove(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void removeValueAt(int r8) {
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
        int[] r3 = this.keys;
        float[] r4 = this.values;
        int r5 = (r2 + 7) >> 3;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r7 >= r5) goto L5;
        long r8 = r1[r7] & (-9187201950435737472L);
        r1[r7] = (-72340172838076674L) & ((~r8) + (r8 >>> 7));
        r7 = r7 + 1;
        goto L3
    L5:
        int r9 = ArraysKt.getLastIndex(r1);
        int r10 = r9 - 1;
        long r11 = 72057594037927935L;
        r1[r10] = (r1[r10] & 72057594037927935L) | (-72057594037927936L);
        r1[r9] = r1[0];
        int r12 = 0;
    L6:
        if (r12 == r2) goto L21;
        int r13 = r12 >> 3;
        int r14 = (r12 & 7) << 3;
        long r15 = (r1[r13] >> r14) & 255;
        if (r15 == 128) goto L9;
        if (r15 != 254) goto L9;
        int r16 = Integer.hashCode(r3[r12]) * ScatterMapKt.MurmurHashC1;
        int r17 = r16 ^ (r16 << 16);
        int r18 = r17 >>> 7;
        int r19 = findFirstAvailableSlot(r18);
        int r20 = r18 & r2;
        int r110 = r6;
        if ((((r19 - r20) & r2) / 8) == (((r12 - r20) & r2) / 8)) goto L15;
        int r21 = r19 >> 3;
        long r22 = r1[r21];
        int r23 = (r19 & 7) << 3;
        if (((r22 >> r23) & 255) != 128) goto L19;
        r1[r21] = (((long) (r17 & 127)) << r23) | (r22 & (~(255 << r23)));
        r1[r13] = (r1[r13] & (~(255 << r14))) | (128 << r14);
        r3[r19] = r3[r12];
        r3[r12] = r110;
        r4[r19] = r4[r12];
        r4[r12] = 0.0f;
    L20:
        r1[ArraysKt.getLastIndex(r1)] = (r1[r110] & r11) | Long.MIN_VALUE;
        r12 = r12 + 1;
        r6 = r110;
        r11 = r11;
        goto L6
    L19:
        r1[r21] = (((long) (r17 & 127)) << r23) | (r22 & (~(255 << r23)));
        int r24 = r3[r19];
        r3[r19] = r3[r12];
        r3[r12] = r24;
        float r25 = r4[r19];
        r4[r19] = r4[r12];
        r4[r12] = r25;
        r12 = r12 - 1;
        goto L20
    L15:
        long r26 = ((long) (r17 & 127)) << r14;
        r1[r13] = r26 | ((~(255 << r14)) & r1[r13]);
        r1[ArraysKt.getLastIndex(r1)] = (r1[r110] & r11) | Long.MIN_VALUE;
        r12 = r12 + 1;
        r6 = r110;
    L9:
        r12 = r12 + 1;
        goto L6
    L21:
        initializeGrowth();
    }

    public final void resizeStorage$collection(int r22) {
        MutableIntFloatMap r0 = this;
        long[] r1 = r0.metadata;
        int[] r2 = r0.keys;
        float[] r3 = r0.values;
        int r4 = r0._capacity;
        initializeStorage(r22);
        long[] r5 = r0.metadata;
        int[] r6 = r0.keys;
        float[] r7 = r0.values;
        int r8 = r0._capacity;
        int r9 = 0;
    L3:
        if (r9 >= r4) goto L9;
        if (((r1[r9 >> 3] >> ((r9 & 7) << 3)) & 255) >= 128) goto L8;
        int r10 = r2[r9];
        int r11 = Integer.hashCode(r10) * ScatterMapKt.MurmurHashC1;
        int r12 = r11 ^ (r11 << 16);
        int r14 = r0.findFirstAvailableSlot(r12 >>> 7);
        long r13 = r12 & 127;
        int r15 = r14 >> 3;
        int r17 = (r14 & 7) << 3;
        long r16 = (r5[r15] & (~(255 << r17))) | (r13 << r17);
        r5[r15] = r16;
        r5[(((r14 - 7) & r8) + (r8 & 7)) >> 3] = r16;
        r6[r14] = r10;
        r7[r14] = r3[r9];
    L8:
        r9 = r9 + 1;
        r0 = this;
        r1 = r1;
        goto L3
    }

    public final void putAll(IntFloatMap r15) {
        Intrinsics.checkNotNullParameter(r15, "from");
        int[] r0 = r15.keys;
        float[] r1 = r15.values;
        long[] r16 = r15.metadata;
        int r2 = r16.length - 2;
        if (r2 < 0) goto L16;
        int r4 = 0;
    L5:
        long r5 = r16[r4];
        if (((((~r5) << 7) & r5) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r7 = 8 - ((~(r4 - r2)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L13;
        if ((255 & r5) >= 128) goto L12;
        int r10 = (r4 << 3) + r9;
        set(r0[r10], r1[r10]);
    L12:
        r5 = r5 >> 8;
        r9 = r9 + 1;
        goto L8
    L13:
        if (r7 == 8) goto L14;
        return;
    L14:
        if (r4 == r2) goto L23;
        r4 = r4 + 1;
        goto L5
    L23:
        return;
    }

    public final void minusAssign(IntSet r14) {
        Intrinsics.checkNotNullParameter(r14, "keys");
        int[] r0 = r14.elements;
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
        remove(r0[(r3 << 3) + r8]);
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

    public final void minusAssign(IntList r4) {
        Intrinsics.checkNotNullParameter(r4, "keys");
        int[] r0 = r4.content;
        int r5 = r4._size;
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        remove(r0[r1]);
        r1 = r1 + 1;
        goto L3
    }

    private final int findInsertIndex(int r21) {
        int r1 = Integer.hashCode(r21) * ScatterMapKt.MurmurHashC1;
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
        int r12 = 1;
        long r11 = ((r8[r9 + 1] << (64 - r10)) & ((-r10) >> 63)) | (r8[r9] >>> r10);
        long r13 = r4;
        int r17 = r7;
        long r14 = r11 ^ (r13 * ScatterMapKt.BitmaskLsb);
        long r15 = ((~r14) & (r14 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L5:
        if (r15 == 0) goto L10;
        int r16 = ((Long.numberOfTrailingZeros(r15) >> 3) + r6) & r5;
        int r19 = r12;
        if (this.keys[r16] == r21) goto L8;
        r15 = r15 & (r15 - 1);
        r12 = r19;
        goto L5
    L8:
        return r16;
    L10:
        int r110 = r12;
        if (((((~r11) << 6) & r11) & (-9187201950435737472L)) != 0) goto L12;
        r7 = r17 + 8;
        r6 = (r6 + r7) & r5;
        goto L3
    L12:
        int r18 = findFirstAvailableSlot(r3);
        if (this.growthLimit == 0) goto L15;
    L18:
        this._size++;
        int r20 = this.growthLimit;
        int r22 = r18 >> 3;
        int r23 = (r18 & 7) << 3;
        if (((this.metadata[r22] >> r23) & 255) != 128) goto L21;
        int r111 = r110;
    L22:
        this.growthLimit = r20 - r111;
        long[] r24 = this.metadata;
        int r0 = this._capacity;
        long r25 = ((~(255 << r23)) & r24[r22]) | (r13 << r23);
        r24[r22] = r25;
        r24[(((r18 - 7) & r0) + (r0 & 7)) >> 3] = r25;
        return ~r18;
    L21:
        r111 = 0;
        goto L22
    L15:
        if (((this.metadata[r18 >> 3] >> ((r18 & 7) << 3)) & 255) == 254) goto L18;
        adjustStorage$collection();
        r18 = findFirstAvailableSlot(r3);
        goto L18
    }
}
