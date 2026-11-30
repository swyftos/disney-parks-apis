package androidx.collection;

import androidx.autofill.HintConstants;
import androidx.collection.internal.ContainerHelpersKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScatterMap.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0007\b\u0004¢\u0006\u0002\u0010\u0004J&\u0010\u0016\u001a\u00020\u00172\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000J\u0006\u0010\u001a\u001a\u00020\u0017J&\u0010\u001a\u001a\u00020\u00172\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000J\r\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dJ\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001fJ\u0016\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00172\u0006\u0010!\u001a\u00028\u0000¢\u0006\u0002\u0010\"J\u0013\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00028\u0001¢\u0006\u0002\u0010\"J\u0006\u0010&\u001a\u00020\u0006J&\u0010&\u001a\u00020\u00062\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000J\u0013\u0010'\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\u0018\u0010)\u001a\u00020\u00062\u0006\u0010!\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b*\u0010+JD\u0010,\u001a\u00020-26\u0010.\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(!\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020-0\u0019H\u0086\bø\u0001\u0000J/\u00101\u001a\u00020-2!\u0010.\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020-02H\u0081\bø\u0001\u0000J/\u00104\u001a\u00020-2!\u0010.\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020-02H\u0086\bø\u0001\u0000J/\u00105\u001a\u00020-2!\u0010.\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020-02H\u0086\bø\u0001\u0000J\u0018\u00106\u001a\u0004\u0018\u00018\u00012\u0006\u0010!\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u00107J\u001b\u00108\u001a\u00028\u00012\u0006\u0010!\u001a\u00028\u00002\u0006\u00109\u001a\u00028\u0001¢\u0006\u0002\u0010:J'\u0010;\u001a\u00028\u00012\u0006\u0010!\u001a\u00028\u00002\f\u00109\u001a\b\u0012\u0004\u0012\u00028\u00010<H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010=J\b\u0010>\u001a\u00020\u0006H\u0016J\u0006\u0010?\u001a\u00020\u0017J\u0006\u0010@\u001a\u00020\u0017Jv\u0010A\u001a\u00020\u001c2\b\b\u0002\u0010B\u001a\u00020C2\b\b\u0002\u0010D\u001a\u00020C2\b\b\u0002\u0010E\u001a\u00020C2\b\b\u0002\u0010F\u001a\u00020\u00062\b\b\u0002\u0010G\u001a\u00020C2:\b\u0002\u0010H\u001a4\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(!\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b/\u0012\b\b0\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020C\u0018\u00010\u0019H\u0007J\u0006\u0010I\u001a\u00020\u0017J\b\u0010J\u001a\u00020\u001cH\u0016R\u0012\u0010\u0005\u001a\u00020\u00068\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\f8\u0000@\u0000X\u0081\u000e¢\u0006\n\n\u0002\u0010\u000e\u0012\u0004\b\r\u0010\u0004R\u0018\u0010\u000f\u001a\u00020\u00108\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0004R\u0011\u0010\u0012\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\nR\"\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\f8\u0000@\u0000X\u0081\u000e¢\u0006\n\n\u0002\u0010\u000e\u0012\u0004\b\u0015\u0010\u0004\u0082\u0001\u0001K\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006L"}, d2 = {"Landroidx/collection/ScatterMap;", "K", "V", "", "()V", "_capacity", "", "_size", "capacity", "getCapacity", "()I", "keys", "", "getKeys$annotations", "[Ljava/lang/Object;", "metadata", "", "getMetadata$annotations", "size", "getSize", "values", "getValues$annotations", "all", "", "predicate", "Lkotlin/Function2;", "any", "asDebugString", "", "asDebugString$collection", "asMap", "", "contains", "key", "(Ljava/lang/Object;)Z", "containsKey", "containsValue", "value", "count", "equals", "other", "findKeyIndex", "findKeyIndex$collection", "(Ljava/lang/Object;)I", "forEach", "", "block", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "forEachIndexed", "Lkotlin/Function1;", "index", "forEachKey", "forEachValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "getOrDefault", "defaultValue", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "getOrElse", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "hashCode", "isEmpty", "isNotEmpty", "joinToString", "separator", "", "prefix", "postfix", "limit", "truncated", "transform", "none", "toString", "Landroidx/collection/MutableScatterMap;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ScatterMap<K, V> {
    public int _capacity;
    public int _size;
    public Object[] keys;
    public long[] metadata;
    public Object[] values;

    public /* synthetic */ ScatterMap(DefaultConstructorMarker r1) {
        this();
    }

    public static /* synthetic */ void getKeys$annotations() {
    }

    public static /* synthetic */ void getMetadata$annotations() {
    }

    public static /* synthetic */ void getValues$annotations() {
    }

    public final String joinToString() {
        return joinToString$default(this, null, null, null, 0, null, null, 63, null);
    }

    public final String joinToString(CharSequence r11) {
        Intrinsics.checkNotNullParameter(r11, "separator");
        return joinToString$default(this, r11, null, null, 0, null, null, 62, null);
    }

    public final String joinToString(CharSequence r11, CharSequence r12) {
        Intrinsics.checkNotNullParameter(r11, "separator");
        Intrinsics.checkNotNullParameter(r12, "prefix");
        return joinToString$default(this, r11, r12, null, 0, null, null, 60, null);
    }

    public final String joinToString(CharSequence r11, CharSequence r12, CharSequence r13) {
        Intrinsics.checkNotNullParameter(r11, "separator");
        Intrinsics.checkNotNullParameter(r12, "prefix");
        Intrinsics.checkNotNullParameter(r13, "postfix");
        return joinToString$default(this, r11, r12, r13, 0, null, null, 56, null);
    }

    public final String joinToString(CharSequence r11, CharSequence r12, CharSequence r13, int r14) {
        Intrinsics.checkNotNullParameter(r11, "separator");
        Intrinsics.checkNotNullParameter(r12, "prefix");
        Intrinsics.checkNotNullParameter(r13, "postfix");
        return joinToString$default(this, r11, r12, r13, r14, null, null, 48, null);
    }

    public final String joinToString(CharSequence r11, CharSequence r12, CharSequence r13, int r14, CharSequence r15) {
        Intrinsics.checkNotNullParameter(r11, "separator");
        Intrinsics.checkNotNullParameter(r12, "prefix");
        Intrinsics.checkNotNullParameter(r13, "postfix");
        Intrinsics.checkNotNullParameter(r15, "truncated");
        return joinToString$default(this, r11, r12, r13, r14, r15, null, 32, null);
    }

    private ScatterMap() {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.keys = ContainerHelpersKt.EMPTY_OBJECTS;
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

    public final V getOrElse(K r2, Function0<? extends V> r3) {
        Intrinsics.checkNotNullParameter(r3, "defaultValue");
        V r1 = get(r2);
        if (r1 == null) goto L5;
        return r1;
    L5:
        return (V) r3.invoke();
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

    public final void forEach(Function2<? super K, ? super V, Unit> r15) {
        Intrinsics.checkNotNullParameter(r15, "block");
        Object[] r0 = this.keys;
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
        r15.invoke(r0[r10], r1[r10]);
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

    public final void forEachKey(Function1<? super K, Unit> r14) {
        Intrinsics.checkNotNullParameter(r14, "block");
        Object[] r0 = this.keys;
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String joinToString$default(ScatterMap r1, CharSequence r2, CharSequence r3, CharSequence r4, int r5, CharSequence r6, Function2 r7, int r8, Object r9) {
        if (r9 != null) goto L24;
        if ((r8 & 1) == 0) goto L7;
    L7:
        if ((r8 & 2) == 0) goto L10;
    L10:
        if ((r8 & 4) == 0) goto L13;
    L13:
        if ((r8 & 8) == 0) goto L16;
        r5 = -1;
    L16:
        if ((r8 & 16) == 0) goto L19;
    L19:
        if ((r8 & 32) == 0) goto L21;
        r7 = null;
    L21:
        CharSequence r10 = r6;
        Function2 r11 = r7;
        CharSequence r12 = r4;
        int r13 = r5;
        return r1.joinToString(r2, r3, r12, r13, r10, r11);
    L24:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }

    public final String joinToString(CharSequence r21, CharSequence r22, CharSequence r23, int r24, CharSequence r25, Function2<? super K, ? super V, ? extends CharSequence> r26) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "prefix");
        Intrinsics.checkNotNullParameter(r23, "postfix");
        Intrinsics.checkNotNullParameter(r25, "truncated");
        StringBuilder r6 = new StringBuilder();
        r6.append(r22);
        Object[] r2 = this.keys;
        Object[] r7 = this.values;
        long[] r0 = this.metadata;
        int r8 = r0.length - 2;
        if (r8 < 0) goto L28;
        int r10 = 0;
        int r11 = 0;
    L5:
        long r12 = r0[r10];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L25;
        int r15 = 8;
        int r14 = 8 - ((~(r10 - r8)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r14) goto L22;
        if ((r12 & 255) >= 128) goto L21;
        int r16 = (r10 << 3) + r9;
        Object r17 = r2[r16];
        Object r1 = r7[r16];
        if (r11 == r24) goto L13;
        if (r11 == 0) goto L16;
        r6.append(r21);
    L16:
        if (r26 != null) goto L18;
        r6.append(r17);
        r6.append('=');
        r6.append(r1);
    L19:
        r11 = r11 + 1;
        goto L21
    L18:
        r6.append((CharSequence) r26.invoke(r17, r1));
        goto L19
    L13:
        r6.append(r25);
    L29:
        String r3 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "toString(...)");
        return r3;
    L21:
        r12 = r12 >> r15;
        r9 = r9 + 1;
        r15 = r15;
        r2 = r2;
        r0 = r0;
        goto L8
    L22:
        long[] r18 = r0;
        Object[] r19 = r2;
        if (r14 != r15) goto L28;
    L26:
        if (r10 == r8) goto L28;
        r10 = r10 + 1;
        r2 = r19;
        r0 = r18;
        goto L5
    L25:
        r18 = r0;
        r19 = r2;
    L28:
        r6.append(r23);
        goto L29
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object r18) {
        if (r18 != this) goto L6;
        return true;
    L6:
        if ((r18 instanceof ScatterMap) == true) goto L8;
        return false;
    L8:
        ScatterMap r1 = (ScatterMap) r18;
        if (r1.getSize() == getSize()) goto L11;
        return false;
    L11:
        Object[] r3 = this.keys;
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
        Object r14 = r3[r13];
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
        Object[] r2 = this.keys;
        Object[] r3 = this.values;
        long[] r4 = this.metadata;
        int r5 = r4.length - 2;
        if (r5 < 0) goto L28;
        int r7 = 0;
        int r8 = 0;
    L9:
        long r9 = r4[r7];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L26;
        int r11 = 8 - ((~(r7 - r5)) >>> 31);
        int r13 = 0;
    L12:
        if (r13 >= r11) goto L25;
        if ((255 & r9) >= 128) goto L24;
        int r14 = (r7 << 3) + r13;
        Object r15 = r2[r14];
        Object r16 = r3[r14];
        if (r15 != this) goto L18;
        r15 = "(this)";
    L18:
        r1.append(r15);
        r1.append("=");
        if (r16 != this) goto L21;
        r16 = "(this)";
    L21:
        r1.append(r16);
        r8 = r8 + 1;
        if (r8 >= this._size) goto L24;
        r1.append(", ");
    L24:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L12
    L25:
        if (r11 != 8) goto L28;
    L26:
        if (r7 == r5) goto L28;
        r7 = r7 + 1;
    L28:
        String r0 = r1.append('}').toString();
        Intrinsics.checkNotNullExpressionValue(r0, "toString(...)");
        return r0;
    }

    public final String asDebugString$collection() {
        StringBuilder r0 = new StringBuilder("{metadata=[");
        int r1 = getCapacity();
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L13;
        long r5 = (this.metadata[r3 >> 3] >> ((r3 & 7) << 3)) & 255;
        if (r5 != 128) goto L9;
        r0.append("Empty");
    L12:
        r0.append(", ");
        r3 = r3 + 1;
        goto L4
    L9:
        if (r5 != 254) goto L11;
        r0.append("Deleted");
        goto L12
    L11:
        r0.append(r5);
        goto L12
    L13:
        r0.append("], keys=[");
        int r4 = this.keys.length;
        int r6 = 0;
    L14:
        if (r6 >= r4) goto L16;
        r0.append(this.keys[r6]);
        r0.append(", ");
        r6 = r6 + 1;
        goto L14
    L16:
        r0.append("], values=[");
        int r7 = this.values.length;
    L17:
        if (r2 >= r7) goto L19;
        r0.append(this.values[r2]);
        r0.append(", ");
        r2 = r2 + 1;
        goto L17
    L19:
        r0.append("]}");
        String r9 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r9, "toString(...)");
        return r9;
    }

    public final Map<K, V> asMap() {
        return new MapWrapper(this);
    }

    public final V get(K r14) {
        int r0 = 0;
        if (r14 == null) goto L5;
        int r1 = r14.hashCode();
    L6:
        int r2 = r1 * ScatterMapKt.MurmurHashC1;
        int r3 = r2 ^ (r2 << 16);
        int r4 = r3 & 127;
        int r5 = this._capacity;
        int r6 = r3 >>> 7;
    L7:
        int r7 = r6 & r5;
        long[] r8 = this.metadata;
        int r9 = r7 >> 3;
        int r10 = (r7 & 7) << 3;
        long r11 = ((r8[r9 + 1] << (64 - r10)) & ((-r10) >> 63)) | (r8[r9] >>> r10);
        long r12 = (((long) r4) * ScatterMapKt.BitmaskLsb) ^ r11;
        long r13 = ((~r12) & (r12 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L9:
        if (r13 == 0) goto L15;
        int r15 = ((Long.numberOfTrailingZeros(r13) >> 3) + r7) & r5;
        if (Intrinsics.areEqual(this.keys[r15], r14) == true) goto L17;
        r13 = r13 & (r13 - 1);
    L17:
        if (r15 >= 0) goto L19;
        return null;
    L19:
        return (V) this.values[r15];
    L15:
        if (((r11 & ((~r11) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r0 = r0 + 8;
        r6 = r7 + r0;
        goto L7
    L16:
        r15 = -1;
        goto L17
    L5:
        r1 = 0;
        goto L6
    }

    public final V getOrDefault(K r14, V r15) {
        int r0 = 0;
        if (r14 == null) goto L5;
        int r1 = r14.hashCode();
    L6:
        int r2 = r1 * ScatterMapKt.MurmurHashC1;
        int r3 = r2 ^ (r2 << 16);
        int r4 = r3 & 127;
        int r5 = this._capacity;
        int r6 = r3 >>> 7;
    L7:
        int r7 = r6 & r5;
        long[] r8 = this.metadata;
        int r9 = r7 >> 3;
        int r10 = (r7 & 7) << 3;
        long r11 = ((r8[r9 + 1] << (64 - r10)) & ((-r10) >> 63)) | (r8[r9] >>> r10);
        long r12 = (((long) r4) * ScatterMapKt.BitmaskLsb) ^ r11;
        long r13 = ((~r12) & (r12 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L9:
        if (r13 == 0) goto L15;
        int r16 = ((Long.numberOfTrailingZeros(r13) >> 3) + r7) & r5;
        if (Intrinsics.areEqual(this.keys[r16], r14) == true) goto L17;
        r13 = r13 & (r13 - 1);
    L17:
        if (r16 >= 0) goto L19;
        return r15;
    L19:
        return (V) this.values[r16];
    L15:
        if (((r11 & ((~r11) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r0 = r0 + 8;
        r6 = r7 + r0;
        goto L7
    L16:
        r16 = -1;
        goto L17
    L5:
        r1 = 0;
        goto L6
    }

    public final boolean all(Function2<? super K, ? super V, Boolean> r15) {
        Intrinsics.checkNotNullParameter(r15, "predicate");
        Object[] r0 = this.keys;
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
        if (((Boolean) r15.invoke(r0[r10], r1[r10])).booleanValue() == true) goto L14;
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

    public final boolean any(Function2<? super K, ? super V, Boolean> r15) {
        Intrinsics.checkNotNullParameter(r15, "predicate");
        Object[] r0 = this.keys;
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
        if (((Boolean) r15.invoke(r0[r10], r1[r10])).booleanValue() == false) goto L15;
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

    public final int count(Function2<? super K, ? super V, Boolean> r18) {
        Intrinsics.checkNotNullParameter(r18, "predicate");
        Object[] r2 = this.keys;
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
        if (((Boolean) r18.invoke(r2[r13], r3[r13])).booleanValue() == false) goto L14;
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

    public final boolean contains(K r18) {
        if (r18 == null) goto L5;
        int r3 = r18.hashCode();
    L6:
        int r4 = r3 * ScatterMapKt.MurmurHashC1;
        int r5 = r4 ^ (r4 << 16);
        int r6 = r5 & 127;
        int r7 = this._capacity;
        int r8 = (r5 >>> 7) & r7;
        int r9 = 0;
    L7:
        long[] r10 = this.metadata;
        int r11 = r8 >> 3;
        int r12 = (r8 & 7) << 3;
        long r13 = ((r10[r11 + 1] << (64 - r12)) & ((-r12) >> 63)) | (r10[r11] >>> r12);
        long r14 = (((long) r6) * ScatterMapKt.BitmaskLsb) ^ r13;
        long r15 = ((~r14) & (r14 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L9:
        if (r15 == 0) goto L15;
        int r16 = ((Long.numberOfTrailingZeros(r15) >> 3) + r8) & r7;
        if (Intrinsics.areEqual(this.keys[r16], r18) == true) goto L17;
        r15 = r15 & (r15 - 1);
    L17:
        if (r16 < 0) goto L19;
        return true;
    L19:
        return false;
    L15:
        if (((r13 & ((~r13) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r9 = r9 + 8;
        r8 = (r8 + r9) & r7;
        goto L7
    L16:
        r16 = -1;
        goto L17
    L5:
        r3 = 0;
        goto L6
    }

    public final boolean containsKey(K r18) {
        if (r18 == null) goto L5;
        int r3 = r18.hashCode();
    L6:
        int r4 = r3 * ScatterMapKt.MurmurHashC1;
        int r5 = r4 ^ (r4 << 16);
        int r6 = r5 & 127;
        int r7 = this._capacity;
        int r8 = (r5 >>> 7) & r7;
        int r9 = 0;
    L7:
        long[] r10 = this.metadata;
        int r11 = r8 >> 3;
        int r12 = (r8 & 7) << 3;
        long r13 = ((r10[r11 + 1] << (64 - r12)) & ((-r12) >> 63)) | (r10[r11] >>> r12);
        long r14 = (((long) r6) * ScatterMapKt.BitmaskLsb) ^ r13;
        long r15 = ((~r14) & (r14 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L9:
        if (r15 == 0) goto L15;
        int r16 = ((Long.numberOfTrailingZeros(r15) >> 3) + r8) & r7;
        if (Intrinsics.areEqual(this.keys[r16], r18) == true) goto L17;
        r15 = r15 & (r15 - 1);
    L17:
        if (r16 < 0) goto L19;
        return true;
    L19:
        return false;
    L15:
        if (((r13 & ((~r13) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r9 = r9 + 8;
        r8 = (r8 + r9) & r7;
        goto L7
    L16:
        r16 = -1;
        goto L17
    L5:
        r3 = 0;
        goto L6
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
        Object[] r0 = this.keys;
        Object[] r1 = this.values;
        long[] r15 = this.metadata;
        int r2 = r15.length - 2;
        if (r2 < 0) goto L26;
        int r4 = 0;
        int r5 = 0;
    L5:
        long r6 = r15[r4];
        if (((((~r6) << 7) & r6) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
        int r8 = 8 - ((~(r4 - r2)) >>> 31);
        int r10 = 0;
    L8:
        if (r10 >= r8) goto L20;
        if ((255 & r6) >= 128) goto L19;
        int r11 = (r4 << 3) + r10;
        Object r12 = r0[r11];
        Object r13 = r1[r11];
        if (r12 == null) goto L14;
        int r14 = r12.hashCode();
    L15:
        if (r13 == null) goto L17;
        int r16 = r13.hashCode();
    L18:
        r5 = r5 + (r16 ^ r14);
        goto L19
    L17:
        r16 = 0;
        goto L18
    L14:
        r14 = 0;
    L19:
        r6 = r6 >> 8;
        r10 = r10 + 1;
        goto L8
    L20:
        if (r8 == 8) goto L23;
        return r5;
    L23:
        if (r4 == r2) goto L25;
        r4 = r4 + 1;
        goto L5
    L25:
        return r5;
    L26:
        return 0;
    }

    public final int findKeyIndex$collection(K r14) {
        int r0 = 0;
        if (r14 == null) goto L5;
        int r1 = r14.hashCode();
    L6:
        int r2 = r1 * ScatterMapKt.MurmurHashC1;
        int r3 = r2 ^ (r2 << 16);
        int r4 = r3 & 127;
        int r5 = this._capacity;
        int r6 = r3 >>> 7;
    L7:
        int r7 = r6 & r5;
        long[] r8 = this.metadata;
        int r9 = r7 >> 3;
        int r10 = (r7 & 7) << 3;
        long r11 = ((r8[r9 + 1] << (64 - r10)) & ((-r10) >> 63)) | (r8[r9] >>> r10);
        long r12 = (((long) r4) * ScatterMapKt.BitmaskLsb) ^ r11;
        long r13 = ((~r12) & (r12 - ScatterMapKt.BitmaskLsb)) & (-9187201950435737472L);
    L9:
        if (r13 == 0) goto L15;
        int r15 = ((Long.numberOfTrailingZeros(r13) >> 3) + r7) & r5;
        if (Intrinsics.areEqual(this.keys[r15], r14) == true) goto L12;
        r13 = r13 & (r13 - 1);
        goto L9
    L12:
        return r15;
    L15:
        if (((r11 & ((~r11) << 6)) & (-9187201950435737472L)) != 0) goto L16;
        r0 = r0 + 8;
        r6 = r7 + r0;
        goto L7
    L16:
        return -1;
    L5:
        r1 = 0;
        goto L6
    }
}
