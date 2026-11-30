package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: ObjectFloatMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\tJ\u0006\u0010\n\u001a\u00020\bJ\r\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0002\b\fJ\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0011J'\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00028\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\bH\u0002J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0016\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00028\u0000H\u0086\n¢\u0006\u0002\u0010\u001cJ\u0017\u0010\u001b\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0086\nJ\u001e\u0010\u001b\u001a\u00020\b2\u000e\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u001fH\u0086\n¢\u0006\u0002\u0010 J\u0017\u0010\u001b\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0086\nJ\u0017\u0010\u001b\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0086\nJ\u0017\u0010#\u001a\u00020\b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\nJ\u001b\u0010%\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010&\u001a\u00020\u0013¢\u0006\u0002\u0010'J#\u0010%\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010&\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020\b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0013\u0010+\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00028\u0000¢\u0006\u0002\u0010\u001cJ\u001b\u0010+\u001a\u00020,2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010&\u001a\u00020\u0013¢\u0006\u0002\u0010-J&\u0010.\u001a\u00020\b2\u0018\u0010/\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020,00H\u0086\bø\u0001\u0000J\u0010\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0004H\u0001J\u0015\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\u0004H\u0000¢\u0006\u0002\b5J\u001e\u00106\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010&\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0002\u0010'J\u0006\u00107\u001a\u00020\u0004R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00068"}, d2 = {"Landroidx/collection/MutableObjectFloatMap;", "K", "Landroidx/collection/ObjectFloatMap;", "initialCapacity", "", "(I)V", "growthLimit", "adjustStorage", "", "adjustStorage$collection", "clear", "dropDeletes", "dropDeletes$collection", "findFirstAvailableSlot", "hash1", "findIndex", "key", "(Ljava/lang/Object;)I", "getOrPut", "", "defaultValue", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)F", "initializeGrowth", "initializeMetadata", "capacity", "initializeStorage", "minusAssign", "(Ljava/lang/Object;)V", "keys", "Landroidx/collection/ScatterSet;", "", "([Ljava/lang/Object;)V", "", "Lkotlin/sequences/Sequence;", "plusAssign", "from", "put", "value", "(Ljava/lang/Object;F)V", "default", "(Ljava/lang/Object;FF)F", "putAll", "remove", "", "(Ljava/lang/Object;F)Z", "removeIf", "predicate", "Lkotlin/Function2;", "removeValueAt", "index", "resizeStorage", "newCapacity", "resizeStorage$collection", "set", "trim", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MutableObjectFloatMap<K> extends ObjectFloatMap<K> {
    private int growthLimit;

    public MutableObjectFloatMap() {
        int r2 = 0;
        this(r2, 1, null);
    }

    public /* synthetic */ MutableObjectFloatMap(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 6;
    L5:
        this(r1);
    }

    public MutableObjectFloatMap(int r2) {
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

    private final void initializeStorage(int r2) {
        if (r2 <= 0) goto L4;
        int r3 = Math.max(7, ScatterMapKt.normalizeCapacity(r2));
    L5:
        this._capacity = r3;
        initializeMetadata(r3);
        this.keys = new Object[r3];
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

    public final float getOrPut(K r2, Function0<Float> r3) {
        Intrinsics.checkNotNullParameter(r3, "defaultValue");
        int r0 = findKeyIndex(r2);
        if (r0 >= 0) goto L5;
        float r4 = ((Number) r3.invoke()).floatValue();
        set(r2, r4);
        return r4;
    L5:
        return this.values[r0];
    }

    public final void set(K r3, float r4) {
        int r0 = findIndex(r3);
        if (r0 >= 0) goto L5;
        r0 = ~r0;
    L5:
        this.keys[r0] = r3;
        this.values[r0] = r4;
    }

    public final void put(K r1, float r2) {
        set(r1, r2);
    }

    public final float put(K r3, float r4, float r5) {
        int r0 = findIndex(r3);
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

    public final void plusAssign(ObjectFloatMap<K> r2) {
        Intrinsics.checkNotNullParameter(r2, "from");
        putAll(r2);
    }

    public final void remove(K r1) {
        int r2 = findKeyIndex(r1);
        if (r2 < 0) goto L6;
        removeValueAt(r2);
        return;
    }

    public final boolean remove(K r2, float r3) {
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

    public final void removeIf(Function2<? super K, ? super Float, Boolean> r14) {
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
        if (((Boolean) r14.invoke(this.keys[r9], Float.valueOf(this.values[r9]))).booleanValue() == false) goto L14;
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

    public final void minusAssign(K r1) {
        remove(r1);
    }

    public final void minusAssign(K[] r4) {
        Intrinsics.checkNotNullParameter(r4, "keys");
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        remove(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void minusAssign(Iterable<? extends K> r2) {
        Intrinsics.checkNotNullParameter(r2, "keys");
        Iterator<? extends K> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        remove(r3.next());
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(Sequence<? extends K> r2) {
        Intrinsics.checkNotNullParameter(r2, "keys");
        Iterator r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        remove(r3.next());
        goto L4
    }

    public final void removeValueAt(int r9) {
        this._size--;
        long[] r0 = this.metadata;
        int r1 = this._capacity;
        int r2 = r9 >> 3;
        int r3 = (r9 & 7) << 3;
        long r4 = (r0[r2] & (~(255 << r3))) | (254 << r3);
        r0[r2] = r4;
        r0[(((r9 - 7) & r1) + (r1 & 7)) >> 3] = r4;
        this.keys[r9] = null;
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
        ArraysKt.fill(this.keys, null, 0, this._capacity);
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
        Object[] r3 = this.keys;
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
        if (r12 == r2) goto L25;
        int r13 = r12 >> 3;
        int r14 = (r12 & 7) << 3;
        long r15 = (r1[r13] >> r14) & 255;
        if (r15 == 128) goto L9;
        if (r15 != 254) goto L9;
        Object r16 = r3[r12];
        if (r16 == null) goto L16;
        int r17 = r16.hashCode();
    L17:
        int r18 = r17 * ScatterMapKt.MurmurHashC1;
        int r19 = r18 ^ (r18 << 16);
        int r20 = r19 >>> 7;
        int r110 = findFirstAvailableSlot(r20);
        int r21 = r20 & r2;
        int r111 = r6;
        if ((((r110 - r21) & r2) / 8) == (((r12 - r21) & r2) / 8)) goto L19;
        int r22 = r110 >> 3;
        long r23 = r1[r22];
        int r24 = (r110 & 7) << 3;
        if (((r23 >> r24) & 255) != 128) goto L23;
        r1[r22] = (((long) (r19 & 127)) << r24) | (r23 & (~(255 << r24)));
        r1[r13] = (r1[r13] & (~(255 << r14))) | (128 << r14);
        r3[r110] = r3[r12];
        r3[r12] = null;
        r4[r110] = r4[r12];
        r4[r12] = 0.0f;
    L24:
        r1[ArraysKt.getLastIndex(r1)] = (r1[r111] & r11) | Long.MIN_VALUE;
        r12 = r12 + 1;
        r6 = r111;
        r11 = r11;
        goto L6
    L23:
        r1[r22] = (((long) (r19 & 127)) << r24) | (r23 & (~(255 << r24)));
        Object r25 = r3[r110];
        r3[r110] = r3[r12];
        r3[r12] = r25;
        float r26 = r4[r110];
        r4[r110] = r4[r12];
        r4[r12] = r26;
        r12 = r12 - 1;
        goto L24
    L19:
        long r27 = ((long) (r19 & 127)) << r14;
        r1[r13] = r27 | ((~(255 << r14)) & r1[r13]);
        r1[ArraysKt.getLastIndex(r1)] = (r1[r111] & r11) | Long.MIN_VALUE;
        r12 = r12 + 1;
        r6 = r111;
        goto L6
    L16:
        r17 = r6;
    L9:
        r12 = r12 + 1;
        goto L6
    L25:
        initializeGrowth();
    }

    public final void resizeStorage$collection(int r21) {
        long[] r1 = this.metadata;
        Object[] r2 = this.keys;
        float[] r3 = this.values;
        int r4 = this._capacity;
        initializeStorage(r21);
        long[] r5 = this.metadata;
        Object[] r6 = this.keys;
        float[] r7 = this.values;
        int r8 = this._capacity;
        int r10 = 0;
    L3:
        if (r10 >= r4) goto L13;
        if (((r1[r10 >> 3] >> ((r10 & 7) << 3)) & 255) >= 128) goto L11;
        Object r11 = r2[r10];
        if (r11 == null) goto L9;
        int r12 = r11.hashCode();
    L10:
        int r13 = r12 * ScatterMapKt.MurmurHashC1;
        int r14 = r13 ^ (r13 << 16);
        int r15 = findFirstAvailableSlot(r14 >>> 7);
        int r16 = r10;
        long r9 = r14 & 127;
        int r17 = r15 >> 3;
        int r18 = (r15 & 7) << 3;
        long r19 = (r9 << r18) | (r5[r17] & (~(255 << r18)));
        r5[r17] = r19;
        r5[(((r15 - 7) & r8) + (r8 & 7)) >> 3] = r19;
        r6[r15] = r11;
        r7[r15] = r3[r16];
    L12:
        r10 = r16 + 1;
        goto L3
    L9:
        r12 = 0;
        goto L10
    L11:
        r16 = r10;
        goto L12
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void putAll(ObjectFloatMap<K> r15) {
        Intrinsics.checkNotNullParameter(r15, "from");
        Object[] r0 = r15.keys;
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void minusAssign(ScatterSet<K> r14) {
        Intrinsics.checkNotNullParameter(r14, "keys");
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

    private final int findIndex(K r21) {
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
        if (Intrinsics.areEqual(this.keys[r17], r21) == true) goto L12;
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
        return ~r1;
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
