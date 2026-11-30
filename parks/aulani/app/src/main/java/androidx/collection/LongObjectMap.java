package androidx.collection;

import androidx.autofill.HintConstants;
import androidx.collection.internal.ContainerHelpersKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LongObjectMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007\b\u0004¢\u0006\u0002\u0010\u0003J&\u0010\u0017\u001a\u00020\u00182\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00180\u001aH\u0086\bø\u0001\u0000J\u0006\u0010\u001c\u001a\u00020\u0018J&\u0010\u001c\u001a\u00020\u00182\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00180\u001aH\u0086\bø\u0001\u0000J\u0011\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001bH\u0086\nJ\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001bJ\u0013\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00028\u0000¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020\u0005J&\u0010#\u001a\u00020\u00052\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00180\u001aH\u0086\bø\u0001\u0000J\u0013\u0010$\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\u0016\u0010&\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001bH\u0080\b¢\u0006\u0002\b'JD\u0010(\u001a\u00020)26\u0010*\u001a2\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020)0\u001aH\u0086\bø\u0001\u0000J/\u0010-\u001a\u00020)2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020)0.H\u0081\bø\u0001\u0000J/\u00100\u001a\u00020)2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020)0.H\u0086\bø\u0001\u0000J/\u00101\u001a\u00020)2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020)0.H\u0086\bø\u0001\u0000J\u0018\u00102\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001e\u001a\u00020\u001bH\u0086\u0002¢\u0006\u0002\u00103J\u001b\u00104\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u00105\u001a\u00028\u0000¢\u0006\u0002\u00106J'\u00107\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00020\u001b2\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u000008H\u0086\bø\u0001\u0000¢\u0006\u0002\u00109J\b\u0010:\u001a\u00020\u0005H\u0016J\u0006\u0010;\u001a\u00020\u0018J\u0006\u0010<\u001a\u00020\u0018J:\u0010=\u001a\u00020>2\b\b\u0002\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020@2\b\b\u0002\u0010B\u001a\u00020@2\b\b\u0002\u0010C\u001a\u00020\u00052\b\b\u0002\u0010D\u001a\u00020@H\u0007Jx\u0010=\u001a\u00020>2\b\b\u0002\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020@2\b\b\u0002\u0010B\u001a\u00020@2\b\b\u0002\u0010C\u001a\u00020\u00052\b\b\u0002\u0010D\u001a\u00020@28\b\u0004\u0010E\u001a2\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020@0\u001aH\u0087\bø\u0001\u0000J\u0006\u0010F\u001a\u00020\u0018J\b\u0010G\u001a\u00020>H\u0016R\u0018\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0018\u0010\u0007\u001a\u00020\u00058\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u0011\u0010\t\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0003R\u0018\u0010\u000f\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0003R\u0011\u0010\u0011\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000bR\"\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00148\u0000@\u0000X\u0081\u000e¢\u0006\n\n\u0002\u0010\u0016\u0012\u0004\b\u0015\u0010\u0003\u0082\u0001\u0001H\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006I"}, d2 = {"Landroidx/collection/LongObjectMap;", "V", "", "()V", "_capacity", "", "get_capacity$collection$annotations", "_size", "get_size$collection$annotations", "capacity", "getCapacity", "()I", "keys", "", "getKeys$annotations", "metadata", "getMetadata$annotations", "size", "getSize", "values", "", "getValues$annotations", "[Ljava/lang/Object;", "all", "", "predicate", "Lkotlin/Function2;", "", "any", "contains", "key", "containsKey", "containsValue", "value", "(Ljava/lang/Object;)Z", "count", "equals", "other", "findKeyIndex", "findKeyIndex$collection", "forEach", "", "block", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "forEachIndexed", "Lkotlin/Function1;", "index", "forEachKey", "forEachValue", "get", "(J)Ljava/lang/Object;", "getOrDefault", "defaultValue", "(JLjava/lang/Object;)Ljava/lang/Object;", "getOrElse", "Lkotlin/Function0;", "(JLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "hashCode", "isEmpty", "isNotEmpty", "joinToString", "", "separator", "", "prefix", "postfix", "limit", "truncated", "transform", "none", "toString", "Landroidx/collection/MutableLongObjectMap;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class LongObjectMap<V> {
    public int _capacity;
    public int _size;
    public long[] keys;
    public long[] metadata;
    public Object[] values;

    public /* synthetic */ LongObjectMap(DefaultConstructorMarker r1) {
        this();
    }

    public static /* synthetic */ void getKeys$annotations() {
    }

    public static /* synthetic */ void getMetadata$annotations() {
    }

    public static /* synthetic */ void getValues$annotations() {
    }

    public static /* synthetic */ void get_capacity$collection$annotations() {
    }

    public static /* synthetic */ void get_size$collection$annotations() {
    }

    public final String joinToString() {
        return joinToString$default(this, null, null, null, 0, null, 31, null);
    }

    public final String joinToString(CharSequence r10) {
        Intrinsics.checkNotNullParameter(r10, "separator");
        return joinToString$default(this, r10, null, null, 0, null, 30, null);
    }

    public final String joinToString(CharSequence r10, CharSequence r11) {
        Intrinsics.checkNotNullParameter(r10, "separator");
        Intrinsics.checkNotNullParameter(r11, "prefix");
        return joinToString$default(this, r10, r11, null, 0, null, 28, null);
    }

    public final String joinToString(CharSequence r10, CharSequence r11, CharSequence r12) {
        Intrinsics.checkNotNullParameter(r10, "separator");
        Intrinsics.checkNotNullParameter(r11, "prefix");
        Intrinsics.checkNotNullParameter(r12, "postfix");
        return joinToString$default(this, r10, r11, r12, 0, null, 24, null);
    }

    public final String joinToString(CharSequence r10, CharSequence r11, CharSequence r12, int r13) {
        Intrinsics.checkNotNullParameter(r10, "separator");
        Intrinsics.checkNotNullParameter(r11, "prefix");
        Intrinsics.checkNotNullParameter(r12, "postfix");
        return joinToString$default(this, r10, r11, r12, r13, null, 16, null);
    }

    private LongObjectMap() {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.keys = LongSetKt.getEmptyLongArray();
        this.values = ContainerHelpersKt.EMPTY_OBJECTS;
    }

    public final int getCapacity() {
        return this._capacity;
    }

    public final int getSize() {
        return this._size;
    }

    public final boolean any() {
        if (this._size == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean none() {
        if (this._size != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean isEmpty() {
        if (this._size != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean isNotEmpty() {
        if (this._size == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final V getOrElse(long r2, Function0<? extends V> r4) {
        Intrinsics.checkNotNullParameter(r4, "defaultValue");
        V r1 = get(r2);
        if (r1 == null) goto L5;
        return r1;
    L5:
        return (V) r4.invoke();
    }

    public final void forEachIndexed(Function1<? super Integer, Unit> r13) {
        Intrinsics.checkNotNullParameter(r13, "block");
        long[] r12 = this.metadata;
        int r0 = r12.length - 2;
        if (r0 < 0) goto L17;
        int r2 = 0;
    L5:
        long r3 = r12[r2];
        if (((((~r3) << 7) & r3) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L15;
        int r5 = 8 - ((~(r2 - r0)) >>> 31);
        int r7 = 0;
    L8:
        if (r7 >= r5) goto L13;
        if ((255 & r3) >= 128) goto L12;
        r13.invoke(Integer.valueOf((r2 << 3) + r7));
    L12:
        r3 = r3 >> 8;
        r7 = r7 + 1;
        goto L8
    L13:
        if (r5 == 8) goto L15;
        return;
    L15:
        if (r2 == r0) goto L24;
        r2 = r2 + 1;
        goto L5
    L24:
        return;
    }

    public final void forEach(Function2<? super Long, ? super V, Unit> r15) {
        Intrinsics.checkNotNullParameter(r15, "block");
        long[] r0 = this.keys;
        Object[] r1 = this.values;
        long[] r14 = this.metadata;
        int r2 = r14.length - 2;
        if (r2 < 0) goto L16;
        int r4 = 0;
    L5:
        long r5 = r14[r4];
        if (((((~r5) << 7) & r5) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r7 = 8 - ((~(r4 - r2)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L13;
        if ((255 & r5) >= 128) goto L12;
        int r10 = (r4 << 3) + r9;
        r15.invoke(Long.valueOf(r0[r10]), r1[r10]);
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

    public final void forEachKey(Function1<? super Long, Unit> r14) {
        Intrinsics.checkNotNullParameter(r14, "block");
        long[] r0 = this.keys;
        long[] r13 = this.metadata;
        int r1 = r13.length - 2;
        if (r1 < 0) goto L16;
        int r3 = 0;
    L5:
        long r4 = r13[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L13;
        if ((255 & r4) >= 128) goto L12;
        r14.invoke(Long.valueOf(r0[(r3 << 3) + r8]));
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

    public final void forEachValue(Function1<? super V, Unit> r14) {
        Intrinsics.checkNotNullParameter(r14, "block");
        Object[] r0 = this.values;
        long[] r13 = this.metadata;
        int r1 = r13.length - 2;
        if (r1 < 0) goto L16;
        int r3 = 0;
    L5:
        long r4 = r13[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L14;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L13;
        if ((255 & r4) >= 128) goto L12;
        r14.invoke(r0[(r3 << 3) + r8]);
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

    public final int count() {
        return getSize();
    }

    public final boolean contains(long r1) {
        return containsKey(r1);
    }

    public static /* synthetic */ String joinToString$default(LongObjectMap r1, CharSequence r2, CharSequence r3, CharSequence r4, int r5, CharSequence r6, int r7, Object r8) {
        if (r8 != null) goto L21;
        if ((r7 & 1) == 0) goto L7;
    L7:
        if ((r7 & 2) == 0) goto L10;
    L10:
        if ((r7 & 4) == 0) goto L13;
    L13:
        if ((r7 & 8) == 0) goto L16;
        r5 = -1;
    L16:
        if ((r7 & 16) == 0) goto L18;
    L18:
        int r9 = r5;
        CharSequence r10 = r6;
        CharSequence r11 = r4;
        CharSequence r12 = r2;
        return r1.joinToString(r12, r3, r11, r9, r10);
    L21:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }

    public final String joinToString(CharSequence r21, CharSequence r22, CharSequence r23, int r24, CharSequence r25) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "prefix");
        Intrinsics.checkNotNullParameter(r23, "postfix");
        Intrinsics.checkNotNullParameter(r25, "truncated");
        StringBuilder r5 = new StringBuilder();
        r5.append(r22);
        long[] r2 = this.keys;
        Object[] r6 = this.values;
        long[] r0 = this.metadata;
        int r7 = r0.length - 2;
        if (r7 < 0) goto L25;
        int r9 = 0;
        int r10 = 0;
    L5:
        long r11 = r0[r9];
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L22;
        int r14 = 8;
        int r13 = 8 - ((~(r9 - r7)) >>> 31);
        int r15 = 0;
    L8:
        if (r15 >= r13) goto L19;
        if ((r11 & 255) >= 128) goto L18;
        int r16 = (r9 << 3) + r15;
        long r8 = r2[r16];
        Object r17 = r6[r16];
        if (r10 == r24) goto L13;
        if (r10 == 0) goto L16;
        r5.append(r21);
    L16:
        r5.append(r8);
        r5.append('=');
        r5.append(r17);
        r10 = r10 + 1;
        goto L18
    L13:
        r5.append(r25);
    L26:
        String r1 = r5.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L18:
        r11 = r11 >> r14;
        r15 = r15 + 1;
        r9 = r9;
        r0 = r0;
        r14 = r14;
        goto L8
    L19:
        long[] r18 = r0;
        int r26 = r9;
        if (r13 != r14) goto L25;
        int r12 = r26;
    L23:
        if (r12 == r7) goto L25;
        r9 = r12 + 1;
        r0 = r18;
        goto L5
    L22:
        r18 = r0;
        r12 = r9;
    L25:
        r5.append(r23);
        goto L26
    }

    public static /* synthetic */ String joinToString$default(LongObjectMap r20, CharSequence r21, CharSequence r22, CharSequence r23, int r24, CharSequence r25, Function2 r26, int r27, Object r28) {
        if (r28 != null) goto L52;
        if ((r27 & 1) == 0) goto L7;
    L9:
        if ((r27 & 2) == 0) goto L11;
    L13:
        if ((r27 & 4) == 0) goto L15;
    L17:
        if ((r27 & 8) == 0) goto L19;
        int r5 = -1;
    L21:
        if ((r27 & 16) == 0) goto L23;
    L24:
        Intrinsics.checkNotNullParameter(r2, "separator");
        Intrinsics.checkNotNullParameter(r3, "prefix");
        Intrinsics.checkNotNullParameter(r4, "postfix");
        Intrinsics.checkNotNullParameter(r6, "truncated");
        Intrinsics.checkNotNullParameter(r26, "transform");
        StringBuilder r7 = new StringBuilder();
        r7.append(r3);
        long[] r3 = r20.keys;
        Object[] r8 = r20.values;
        long[] r0 = r20.metadata;
        int r9 = r0.length - 2;
        if (r9 < 0) goto L48;
        int r11 = 0;
        int r12 = 0;
    L27:
        long r13 = r0[r11];
        int r29 = r11;
        if (((((~r13) << 7) & r13) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L44;
        int r14 = 8;
        int r10 = 8 - ((~(r29 - r9)) >>> 31);
        int r15 = 0;
    L30:
        if (r15 >= r10) goto L41;
        if ((r13 & 255) >= 128) goto L40;
        int r16 = (r29 << 3) + r15;
        long r17 = r3[r16];
        Object r18 = r8[r16];
        if (r12 == r5) goto L35;
        if (r12 == 0) goto L38;
        r7.append(r2);
    L38:
        r7.append((CharSequence) r26.invoke(Long.valueOf(r17), r18));
        r12 = r12 + 1;
        goto L40
    L35:
        r7.append(r6);
    L49:
        String r1 = r7.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L40:
        r13 = r13 >> r14;
        r15 = r15 + 1;
        r14 = r14;
        r0 = r0;
        goto L30
    L41:
        long[] r19 = r0;
        if (r10 != r14) goto L48;
    L46:
        if (r29 == r9) goto L48;
        r11 = r29 + 1;
        r0 = r19;
        goto L27
    L44:
        r19 = r0;
    L48:
        r7.append(r4);
        goto L49
    L23:
        CharSequence r6 = r25;
        goto L24
    L19:
        r5 = r24;
        goto L21
    L15:
        CharSequence r4 = r23;
        goto L17
    L11:
        CharSequence r30 = r22;
        goto L13
    L7:
        CharSequence r2 = r21;
        goto L9
    L52:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }

    public final String joinToString(CharSequence r21, CharSequence r22, CharSequence r23, int r24, CharSequence r25, Function2<? super Long, ? super V, ? extends CharSequence> r26) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "prefix");
        Intrinsics.checkNotNullParameter(r23, "postfix");
        Intrinsics.checkNotNullParameter(r25, "truncated");
        Intrinsics.checkNotNullParameter(r26, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append(r22);
        long[] r2 = this.keys;
        Object[] r7 = this.values;
        long[] r0 = this.metadata;
        int r8 = r0.length - 2;
        if (r8 < 0) goto L25;
        int r10 = 0;
        int r11 = 0;
    L5:
        long r12 = r0[r10];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L22;
        int r15 = 8;
        int r14 = 8 - ((~(r10 - r8)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r14) goto L19;
        if ((r12 & 255) >= 128) goto L18;
        int r16 = (r10 << 3) + r9;
        long r17 = r2[r16];
        Object r18 = r7[r16];
        if (r11 == r24) goto L13;
        if (r11 == 0) goto L16;
        r6.append(r21);
    L16:
        r6.append((CharSequence) r26.invoke(Long.valueOf(r17), r18));
        r11 = r11 + 1;
        goto L18
    L13:
        r6.append(r25);
    L26:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L18:
        r12 = r12 >> r15;
        r9 = r9 + 1;
        r15 = r15;
        r0 = r0;
        goto L8
    L19:
        long[] r19 = r0;
        if (r14 != r15) goto L25;
    L23:
        if (r10 == r8) goto L25;
        r10 = r10 + 1;
        r0 = r19;
        goto L5
    L22:
        r19 = r0;
    L25:
        r6.append(r23);
        goto L26
    }

    public boolean equals(Object r18) {
        if (r18 != this) goto L6;
        return true;
    L6:
        if ((r18 instanceof LongObjectMap) == true) goto L8;
        return false;
    L8:
        LongObjectMap r1 = (LongObjectMap) r18;
        if (r1.getSize() == getSize()) goto L11;
        return false;
    L11:
        long[] r3 = this.keys;
        Object[] r5 = this.values;
        long[] r0 = this.metadata;
        int r6 = r0.length - 2;
        if (r6 < 0) goto L34;
        int r7 = 0;
    L14:
        long r8 = r0[r7];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L32;
        int r10 = 8 - ((~(r7 - r6)) >>> 31);
        int r12 = 0;
    L17:
        if (r12 >= r10) goto L31;
        if ((255 & r8) >= 128) goto L30;
        int r13 = (r7 << 3) + r12;
        long r14 = r3[r13];
        Object r15 = r5[r13];
        if (r15 != null) goto L28;
        if (r1.get(r14) != null) goto L26;
        if (r1.containsKey(r14) == true) goto L30;
    L26:
        return false;
    L28:
        if (Intrinsics.areEqual(r15, r1.get(r14)) == true) goto L30;
        return false;
    L30:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L17
    L31:
        if (r10 != 8) goto L34;
    L32:
        if (r7 == r6) goto L34;
        r7 = r7 + 1;
    L34:
        return true;
    }

    public String toString() {
        if (isEmpty() == false) goto L6;
        return "{}";
    L6:
        StringBuilder r1 = new StringBuilder("{");
        long[] r2 = this.keys;
        Object[] r3 = this.values;
        long[] r4 = this.metadata;
        int r5 = r4.length - 2;
        if (r5 < 0) goto L29;
        int r7 = 0;
        int r8 = 0;
    L9:
        long r9 = r4[r7];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L26;
        int r11 = 8 - ((~(r7 - r5)) >>> 31);
        int r13 = 0;
    L12:
        if (r13 >= r11) goto L23;
        if ((255 & r9) >= 128) goto L21;
        int r14 = (r7 << 3) + r13;
        int r16 = r7;
        long r6 = r2[r14];
        Object r15 = r3[r14];
        r1.append(r6);
        r1.append("=");
        if (r15 != this) goto L18;
        r15 = "(this)";
    L18:
        r1.append(r15);
        r8 = r8 + 1;
        if (r8 >= this._size) goto L22;
        r1.append(", ");
    L22:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        r7 = r16;
        goto L12
    L21:
        r16 = r7;
        goto L22
    L23:
        int r17 = r7;
        if (r11 != 8) goto L29;
        int r10 = r17;
    L27:
        if (r10 == r5) goto L29;
        r7 = r10 + 1;
        goto L9
    L26:
        r10 = r7;
    L29:
        String r0 = r1.append('}').toString();
        Intrinsics.checkNotNullExpressionValue(r0, "toString(...)");
        return r0;
    }

    public final V get(long r14) {
        int r0 = Long.hashCode(r14) * ScatterMapKt.MurmurHashC1;
        int r1 = r0 ^ (r0 << 16);
        int r2 = r1 & 127;
        int r3 = this._capacity;
        int r4 = (r1 >>> 7) & r3;
        int r5 = 0;
    L3:
        long[] r6 = this.metadata;
        int r7 = r4 >> 3;
        int r8 = (r4 & 7) << 3;
        long r9 = ((r6[r7 + 1] << (64 - r8)) & ((-r8) >> 63)) | (r6[r7] >>> r8);
        long r10 = (((long) r2) * ScatterMapKt.BitmaskLsb) ^ r9;
        long r11 = ((~r10) & (r10 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L5:
        if (r11 == 0) goto L11;
        int r12 = ((Long.numberOfTrailingZeros(r11) >> 3) + r4) & r3;
        if (this.keys[r12] == r14) goto L13;
        r11 = r11 & (r11 - 1);
    L13:
        if (r12 >= 0) goto L15;
        return null;
    L15:
        return (V) this.values[r12];
    L11:
        if (((r9 & ((~r9) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r5 = r5 + 8;
        r4 = (r4 + r5) & r3;
        goto L3
    L12:
        r12 = -1;
        goto L13
    }

    public final V getOrDefault(long r14, V r16) {
        int r0 = Long.hashCode(r14) * ScatterMapKt.MurmurHashC1;
        int r1 = r0 ^ (r0 << 16);
        int r2 = r1 & 127;
        int r3 = this._capacity;
        int r4 = (r1 >>> 7) & r3;
        int r5 = 0;
    L3:
        long[] r6 = this.metadata;
        int r7 = r4 >> 3;
        int r8 = (r4 & 7) << 3;
        long r9 = ((r6[r7 + 1] << (64 - r8)) & ((-r8) >> 63)) | (r6[r7] >>> r8);
        long r10 = (((long) r2) * ScatterMapKt.BitmaskLsb) ^ r9;
        long r11 = ((~r10) & (r10 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L5:
        if (r11 == 0) goto L11;
        int r12 = ((Long.numberOfTrailingZeros(r11) >> 3) + r4) & r3;
        if (this.keys[r12] == r14) goto L13;
        r11 = r11 & (r11 - 1);
    L13:
        if (r12 >= 0) goto L15;
        return r16;
    L15:
        return (V) this.values[r12];
    L11:
        if (((r9 & ((~r9) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r5 = r5 + 8;
        r4 = (r4 + r5) & r3;
        goto L3
    L12:
        r12 = -1;
        goto L13
    }

    public final boolean all(Function2<? super Long, ? super V, Boolean> r15) {
        Intrinsics.checkNotNullParameter(r15, "predicate");
        long[] r0 = this.keys;
        Object[] r1 = this.values;
        long[] r14 = this.metadata;
        int r2 = r14.length - 2;
        if (r2 < 0) goto L18;
        int r4 = 0;
    L5:
        long r5 = r14[r4];
        if (((((~r5) << 7) & r5) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r7 = 8 - ((~(r4 - r2)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L15;
        if ((255 & r5) >= 128) goto L14;
        int r10 = (r4 << 3) + r9;
        long r11 = r0[r10];
        if (((Boolean) r15.invoke(Long.valueOf(r11), r1[r10])).booleanValue() == true) goto L14;
        return false;
    L14:
        r5 = r5 >> 8;
        r9 = r9 + 1;
        goto L8
    L15:
        if (r7 == 8) goto L16;
        return true;
    L16:
        if (r4 == r2) goto L26;
        r4 = r4 + 1;
        goto L5
    L26:
        return true;
    L18:
        return true;
    }

    public final boolean any(Function2<? super Long, ? super V, Boolean> r15) {
        Intrinsics.checkNotNullParameter(r15, "predicate");
        long[] r0 = this.keys;
        Object[] r1 = this.values;
        long[] r14 = this.metadata;
        int r2 = r14.length - 2;
        if (r2 < 0) goto L19;
        int r4 = 0;
    L5:
        long r5 = r14[r4];
        if (((((~r5) << 7) & r5) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L17;
        int r7 = 8 - ((~(r4 - r2)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L16;
        if ((255 & r5) >= 128) goto L15;
        int r10 = (r4 << 3) + r9;
        long r11 = r0[r10];
        if (((Boolean) r15.invoke(Long.valueOf(r11), r1[r10])).booleanValue() == false) goto L15;
        return true;
    L15:
        r5 = r5 >> 8;
        r9 = r9 + 1;
        goto L8
    L16:
        if (r7 != 8) goto L19;
    L17:
        if (r4 == r2) goto L19;
        r4 = r4 + 1;
    L19:
        return false;
    }

    public final int count(Function2<? super Long, ? super V, Boolean> r18) {
        Intrinsics.checkNotNullParameter(r18, "predicate");
        long[] r2 = this.keys;
        Object[] r3 = this.values;
        long[] r0 = this.metadata;
        int r4 = r0.length - 2;
        if (r4 < 0) goto L21;
        int r6 = 0;
        int r7 = 0;
    L5:
        long r8 = r0[r6];
        if (((((~r8) << 7) & r8) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L18;
        int r10 = 8 - ((~(r6 - r4)) >>> 31);
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L15;
        if ((255 & r8) >= 128) goto L14;
        int r13 = (r6 << 3) + r12;
        long r14 = r2[r13];
        if (((Boolean) r18.invoke(Long.valueOf(r14), r3[r13])).booleanValue() == false) goto L14;
        r7 = r7 + 1;
    L14:
        r8 = r8 >> 8;
        r12 = r12 + 1;
        goto L8
    L15:
        if (r10 == 8) goto L18;
        return r7;
    L18:
        if (r6 == r4) goto L20;
        r6 = r6 + 1;
        goto L5
    L20:
        return r7;
    L21:
        return 0;
    }

    public final boolean containsKey(long r17) {
        int r1 = Long.hashCode(r17) * ScatterMapKt.MurmurHashC1;
        int r2 = r1 ^ (r1 << 16);
        int r3 = r2 & 127;
        int r4 = this._capacity;
        int r5 = (r2 >>> 7) & r4;
        int r6 = 0;
    L3:
        long[] r7 = this.metadata;
        int r8 = r5 >> 3;
        int r9 = (r5 & 7) << 3;
        long r10 = ((r7[r8 + 1] << (64 - r9)) & ((-r9) >> 63)) | (r7[r8] >>> r9);
        long r11 = (((long) r3) * ScatterMapKt.BitmaskLsb) ^ r10;
        long r12 = ((~r11) & (r11 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L5:
        if (r12 == 0) goto L11;
        int r13 = ((Long.numberOfTrailingZeros(r12) >> 3) + r5) & r4;
        if (this.keys[r13] == r17) goto L13;
        r12 = r12 & (r12 - 1);
    L13:
        if (r13 < 0) goto L15;
        return true;
    L15:
        return false;
    L11:
        if (((r10 & ((~r10) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r6 = r6 + 8;
        r5 = (r5 + r6) & r4;
        goto L3
    L12:
        r13 = -1;
        goto L13
    }

    public final boolean containsValue(V r14) {
        Object[] r0 = this.values;
        long[] r13 = this.metadata;
        int r1 = r13.length - 2;
        if (r1 < 0) goto L19;
        int r3 = 0;
    L5:
        long r4 = r13[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L17;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L16;
        if ((255 & r4) >= 128) goto L15;
        if (Intrinsics.areEqual(r14, r0[(r3 << 3) + r8]) == false) goto L15;
        return true;
    L15:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L16:
        if (r6 != 8) goto L19;
    L17:
        if (r3 == r1) goto L19;
        r3 = r3 + 1;
    L19:
        return false;
    }

    public int hashCode() {
        long[] r0 = this.keys;
        Object[] r1 = this.values;
        long[] r15 = this.metadata;
        int r2 = r15.length - 2;
        if (r2 < 0) goto L23;
        int r4 = 0;
        int r5 = 0;
    L5:
        long r6 = r15[r4];
        if (((((~r6) << 7) & r6) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L20;
        int r8 = 8 - ((~(r4 - r2)) >>> 31);
        int r10 = 0;
    L8:
        if (r10 >= r8) goto L17;
        if ((255 & r6) >= 128) goto L16;
        int r11 = (r4 << 3) + r10;
        long r12 = r0[r11];
        Object r13 = r1[r11];
        int r14 = Long.hashCode(r12);
        if (r13 == null) goto L14;
        int r16 = r13.hashCode();
    L15:
        r5 = r5 + (r16 ^ r14);
        goto L16
    L14:
        r16 = 0;
    L16:
        r6 = r6 >> 8;
        r10 = r10 + 1;
        goto L8
    L17:
        if (r8 == 8) goto L20;
        return r5;
    L20:
        if (r4 == r2) goto L22;
        r4 = r4 + 1;
        goto L5
    L22:
        return r5;
    L23:
        return 0;
    }

    public final int findKeyIndex$collection(long r14) {
        int r0 = Long.hashCode(r14) * ScatterMapKt.MurmurHashC1;
        int r1 = r0 ^ (r0 << 16);
        int r2 = r1 & 127;
        int r3 = this._capacity;
        int r4 = (r1 >>> 7) & r3;
        int r5 = 0;
    L3:
        long[] r6 = this.metadata;
        int r7 = r4 >> 3;
        int r8 = (r4 & 7) << 3;
        long r9 = ((r6[r7 + 1] << (64 - r8)) & ((-r8) >> 63)) | (r6[r7] >>> r8);
        long r10 = (((long) r2) * ScatterMapKt.BitmaskLsb) ^ r9;
        long r11 = ((~r10) & (r10 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L5:
        if (r11 == 0) goto L11;
        int r12 = ((Long.numberOfTrailingZeros(r11) >> 3) + r4) & r3;
        if (this.keys[r12] == r14) goto L8;
        r11 = r11 & (r11 - 1);
        goto L5
    L8:
        return r12;
    L11:
        if (((r9 & ((~r9) << 6)) & (-9187201950435737472L)) != 0) goto L12;
        r5 = r5 + 8;
        r4 = (r4 + r5) & r3;
        goto L3
    L12:
        return -1;
    }

    public final String joinToString(CharSequence r21, CharSequence r22, CharSequence r23, int r24, Function2<? super Long, ? super V, ? extends CharSequence> r25) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "prefix");
        Intrinsics.checkNotNullParameter(r23, "postfix");
        Intrinsics.checkNotNullParameter(r25, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append(r22);
        long[] r2 = this.keys;
        Object[] r7 = this.values;
        long[] r0 = this.metadata;
        int r8 = r0.length - 2;
        if (r8 < 0) goto L25;
        int r10 = 0;
        int r11 = 0;
    L5:
        long r12 = r0[r10];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L22;
        int r15 = 8;
        int r14 = 8 - ((~(r10 - r8)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r14) goto L19;
        if ((r12 & 255) >= 128) goto L18;
        int r16 = (r10 << 3) + r9;
        long r17 = r2[r16];
        Object r18 = r7[r16];
        if (r11 == r24) goto L13;
        if (r11 == 0) goto L16;
        r6.append(r21);
    L16:
        r6.append((CharSequence) r25.invoke(Long.valueOf(r17), r18));
        r11 = r11 + 1;
        goto L18
    L13:
        r6.append(r5);
    L26:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L18:
        r12 = r12 >> r15;
        r9 = r9 + 1;
        r15 = r15;
        r0 = r0;
        goto L8
    L19:
        long[] r19 = r0;
        if (r14 != r15) goto L25;
    L23:
        if (r10 == r8) goto L25;
        r10 = r10 + 1;
        r0 = r19;
        goto L5
    L22:
        r19 = r0;
    L25:
        r6.append(r23);
        goto L26
    }

    public final String joinToString(CharSequence r21, CharSequence r22, CharSequence r23, Function2<? super Long, ? super V, ? extends CharSequence> r24) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "prefix");
        Intrinsics.checkNotNullParameter(r23, "postfix");
        Intrinsics.checkNotNullParameter(r24, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append(r22);
        long[] r2 = this.keys;
        Object[] r7 = this.values;
        long[] r0 = this.metadata;
        int r8 = r0.length - 2;
        if (r8 < 0) goto L25;
        int r10 = 0;
        int r11 = 0;
    L5:
        long r12 = r0[r10];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L22;
        int r15 = 8;
        int r14 = 8 - ((~(r10 - r8)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r14) goto L19;
        if ((r12 & 255) >= 128) goto L18;
        int r16 = (r10 << 3) + r9;
        long r17 = r2[r16];
        Object r18 = r7[r16];
        if (r11 == (-1)) goto L13;
        if (r11 == 0) goto L16;
        r6.append(r21);
    L16:
        r6.append((CharSequence) r24.invoke(Long.valueOf(r17), r18));
        r11 = r11 + 1;
        goto L18
    L13:
        r6.append(r5);
    L26:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L18:
        r12 = r12 >> r15;
        r9 = r9 + 1;
        r15 = r15;
        r0 = r0;
        goto L8
    L19:
        long[] r19 = r0;
        if (r14 != r15) goto L25;
    L23:
        if (r10 == r8) goto L25;
        r10 = r10 + 1;
        r0 = r19;
        goto L5
    L22:
        r19 = r0;
    L25:
        r6.append(r23);
        goto L26
    }

    public final String joinToString(CharSequence r21, CharSequence r22, Function2<? super Long, ? super V, ? extends CharSequence> r23) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "prefix");
        Intrinsics.checkNotNullParameter(r23, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append(r22);
        long[] r2 = this.keys;
        Object[] r7 = this.values;
        long[] r0 = this.metadata;
        int r8 = r0.length - 2;
        if (r8 < 0) goto L25;
        int r10 = 0;
        int r11 = 0;
    L5:
        long r12 = r0[r10];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L22;
        int r15 = 8;
        int r14 = 8 - ((~(r10 - r8)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r14) goto L19;
        if ((r12 & 255) >= 128) goto L18;
        int r16 = (r10 << 3) + r9;
        long r17 = r2[r16];
        Object r18 = r7[r16];
        if (r11 == (-1)) goto L13;
        if (r11 == 0) goto L16;
        r6.append(r21);
    L16:
        r6.append((CharSequence) r23.invoke(Long.valueOf(r17), r18));
        r11 = r11 + 1;
        goto L18
    L13:
        r6.append(r5);
    L26:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L18:
        r12 = r12 >> r15;
        r9 = r9 + 1;
        r15 = r15;
        r0 = r0;
        goto L8
    L19:
        long[] r19 = r0;
        if (r14 != r15) goto L25;
    L23:
        if (r10 == r8) goto L25;
        r10 = r10 + 1;
        r0 = r19;
        goto L5
    L22:
        r19 = r0;
    L25:
        r6.append(r4);
        goto L26
    }

    public final String joinToString(CharSequence r21, Function2<? super Long, ? super V, ? extends CharSequence> r22) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append("");
        long[] r4 = this.keys;
        Object[] r7 = this.values;
        long[] r0 = this.metadata;
        int r8 = r0.length - 2;
        if (r8 < 0) goto L25;
        int r10 = 0;
        int r11 = 0;
    L5:
        long r12 = r0[r10];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L22;
        int r15 = 8;
        int r14 = 8 - ((~(r10 - r8)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r14) goto L19;
        if ((r12 & 255) >= 128) goto L18;
        int r16 = (r10 << 3) + r9;
        long r17 = r4[r16];
        Object r18 = r7[r16];
        if (r11 == (-1)) goto L13;
        if (r11 == 0) goto L16;
        r6.append(r21);
    L16:
        r6.append((CharSequence) r22.invoke(Long.valueOf(r17), r18));
        r11 = r11 + 1;
        goto L18
    L13:
        r6.append(r5);
    L26:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L18:
        r12 = r12 >> r15;
        r9 = r9 + 1;
        r0 = r0;
        r15 = r15;
        goto L8
    L19:
        long[] r19 = r0;
        if (r14 != r15) goto L25;
    L23:
        if (r10 == r8) goto L25;
        r10 = r10 + 1;
        r0 = r19;
        goto L5
    L22:
        r19 = r0;
    L25:
        r6.append(r3);
        goto L26
    }

    public final String joinToString(Function2<? super Long, ? super V, ? extends CharSequence> r21) {
        Intrinsics.checkNotNullParameter(r21, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append("");
        long[] r4 = this.keys;
        Object[] r7 = this.values;
        long[] r0 = this.metadata;
        int r8 = r0.length - 2;
        if (r8 < 0) goto L25;
        int r10 = 0;
        int r11 = 0;
    L5:
        long r12 = r0[r10];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L22;
        int r15 = 8;
        int r14 = 8 - ((~(r10 - r8)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r14) goto L19;
        if ((r12 & 255) >= 128) goto L18;
        int r16 = (r10 << 3) + r9;
        long r17 = r4[r16];
        Object r18 = r7[r16];
        if (r11 == (-1)) goto L13;
        if (r11 == 0) goto L16;
        r6.append(r2);
    L16:
        r6.append((CharSequence) r21.invoke(Long.valueOf(r17), r18));
        r11 = r11 + 1;
        goto L18
    L13:
        r6.append(r5);
    L26:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L18:
        r12 = r12 >> r15;
        r9 = r9 + 1;
        r0 = r0;
        r15 = r15;
        goto L8
    L19:
        long[] r19 = r0;
        if (r14 != r15) goto L25;
    L23:
        if (r10 == r8) goto L25;
        r10 = r10 + 1;
        r0 = r19;
        goto L5
    L22:
        r19 = r0;
    L25:
        r6.append(r3);
        goto L26
    }
}
