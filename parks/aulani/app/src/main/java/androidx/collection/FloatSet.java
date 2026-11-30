package androidx.collection;

import androidx.autofill.HintConstants;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FloatSet.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J:\u0010\u0011\u001a\u00020\u00122!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00120\u0014H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0006\u0010\u0019\u001a\u00020\u0012J:\u0010\u0019\u001a\u00020\u00122!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00120\u0014H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0011\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0015H\u0086\u0002J\b\u0010\u001b\u001a\u00020\u0004H\u0007J:\u0010\u001b\u001a\u00020\u00042!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00120\u0014H\u0087\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0013\u0010\u001c\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0016\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0015H\u0080\b¢\u0006\u0002\b\u001fJ\t\u0010 \u001a\u00020\u0015H\u0086\bJ:\u0010 \u001a\u00020\u00152!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00120\u0014H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J:\u0010!\u001a\u00020\"2!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\"0\u0014H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J:\u0010$\u001a\u00020\"2!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\"0\u0014H\u0081\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\b\u0010&\u001a\u00020\u0004H\u0016J\u0006\u0010'\u001a\u00020\u0012J\u0006\u0010(\u001a\u00020\u0012J:\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010.\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020\u00042\b\b\u0002\u00100\u001a\u00020,H\u0007JT\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020,2\b\b\u0002\u0010.\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020\u00042\b\b\u0002\u00100\u001a\u00020,2\u0014\b\u0004\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020,0\u0014H\u0087\bø\u0001\u0000J\u0006\u00102\u001a\u00020\u0012J\b\u00103\u001a\u00020*H\u0016R\u0012\u0010\u0003\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u00020\n8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0002R\u0018\u0010\f\u001a\u00020\r8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0002R\u0011\u0010\u000f\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\b\u0082\u0001\u00014\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00065"}, d2 = {"Landroidx/collection/FloatSet;", "", "()V", "_capacity", "", "_size", "capacity", "getCapacity", "()I", "elements", "", "getElements$annotations", "metadata", "", "getMetadata$annotations", "size", "getSize", "all", "", "predicate", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "element", "any", "contains", "count", "equals", "other", "findElementIndex", "findElementIndex$collection", "first", "forEach", "", "block", "forEachIndex", "index", "hashCode", "isEmpty", "isNotEmpty", "joinToString", "", "separator", "", "prefix", "postfix", "limit", "truncated", "transform", "none", "toString", "Landroidx/collection/MutableFloatSet;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class FloatSet {
    public int _capacity;
    public int _size;
    public float[] elements;
    public long[] metadata;

    public /* synthetic */ FloatSet(DefaultConstructorMarker r1) {
        this();
    }

    public static /* synthetic */ void getElements$annotations() {
    }

    public static /* synthetic */ void getMetadata$annotations() {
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

    private FloatSet() {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.elements = FloatSetKt.getEmptyFloatArray();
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

    public final void forEachIndex(Function1<? super Integer, Unit> r13) {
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

    public final void forEach(Function1<? super Float, Unit> r14) {
        Intrinsics.checkNotNullParameter(r14, "block");
        float[] r0 = this.elements;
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
        r14.invoke(Float.valueOf(r0[(r3 << 3) + r8]));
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
        return this._size;
    }

    public static /* synthetic */ String joinToString$default(FloatSet r1, CharSequence r2, CharSequence r3, CharSequence r4, int r5, CharSequence r6, int r7, Object r8) {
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

    public final String joinToString(CharSequence r20, CharSequence r21, CharSequence r22, int r23, CharSequence r24) {
        Intrinsics.checkNotNullParameter(r20, "separator");
        Intrinsics.checkNotNullParameter(r21, "prefix");
        Intrinsics.checkNotNullParameter(r22, "postfix");
        Intrinsics.checkNotNullParameter(r24, "truncated");
        StringBuilder r5 = new StringBuilder();
        r5.append(r21);
        float[] r2 = this.elements;
        long[] r0 = this.metadata;
        int r6 = r0.length - 2;
        if (r6 < 0) goto L25;
        int r8 = 0;
        int r9 = 0;
    L5:
        long r10 = r0[r8];
        if (((((~r10) << 7) & r10) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
        int r12 = 8 - ((~(r8 - r6)) >>> 31);
        int r14 = 0;
    L8:
        if (r14 >= r12) goto L20;
        if ((255 & r10) >= 128) goto L18;
        float r15 = r2[(r8 << 3) + r14];
        if (r9 == r23) goto L13;
        if (r9 == 0) goto L16;
        r5.append(r20);
    L16:
        r5.append(r15);
        r9 = r9 + 1;
        goto L18
    L13:
        r5.append(r24);
    L26:
        String r1 = r5.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L18:
        r10 = r10 >> 8;
        r14 = r14 + 1;
        goto L8
    L20:
        if (r12 != 8) goto L25;
    L23:
        if (r8 == r6) goto L25;
        r8 = r8 + 1;
    L25:
        r5.append(r22);
        goto L26
    }

    public static /* synthetic */ String joinToString$default(FloatSet r20, CharSequence r21, CharSequence r22, CharSequence r23, int r24, CharSequence r25, Function1 r26, int r27, Object r28) {
        if (r28 != null) goto L49;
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
        float[] r3 = r20.elements;
        long[] r0 = r20.metadata;
        int r8 = r0.length - 2;
        if (r8 < 0) goto L45;
        int r10 = 0;
        int r11 = 0;
    L27:
        long r12 = r0[r10];
        if (((((~r12) << 7) & r12) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L43;
        int r15 = 8;
        int r14 = 8 - ((~(r10 - r8)) >>> 31);
        int r9 = 0;
    L30:
        if (r9 >= r14) goto L42;
        if ((r12 & 255) >= 128) goto L40;
        float r16 = r3[(r10 << 3) + r9];
        if (r11 == r5) goto L35;
        if (r11 == 0) goto L38;
        r7.append(r2);
    L38:
        r7.append((CharSequence) r26.invoke(Float.valueOf(r16)));
        r11 = r11 + 1;
        goto L40
    L35:
        r7.append(r6);
    L46:
        String r1 = r7.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L40:
        r12 = r12 >> r15;
        r9 = r9 + 1;
        r15 = r15;
        goto L30
    L42:
        if (r14 != r15) goto L45;
    L43:
        if (r10 == r8) goto L45;
        r10 = r10 + 1;
    L45:
        r7.append(r4);
        goto L46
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
        CharSequence r13 = r22;
        goto L13
    L7:
        CharSequence r2 = r21;
        goto L9
    L49:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }

    public final String joinToString(CharSequence r21, CharSequence r22, CharSequence r23, int r24, CharSequence r25, Function1<? super Float, ? extends CharSequence> r26) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "prefix");
        Intrinsics.checkNotNullParameter(r23, "postfix");
        Intrinsics.checkNotNullParameter(r25, "truncated");
        Intrinsics.checkNotNullParameter(r26, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append(r22);
        float[] r2 = this.elements;
        long[] r0 = this.metadata;
        int r7 = r0.length - 2;
        if (r7 < 0) goto L25;
        int r9 = 0;
        int r10 = 0;
    L5:
        long r11 = r0[r9];
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
        int r14 = 8;
        int r13 = 8 - ((~(r9 - r7)) >>> 31);
        int r15 = 0;
    L8:
        if (r15 >= r13) goto L20;
        if ((r11 & 255) >= 128) goto L18;
        float r16 = r2[(r9 << 3) + r15];
        if (r10 == r24) goto L13;
        if (r10 == 0) goto L16;
        r6.append(r21);
    L16:
        r6.append((CharSequence) r26.invoke(Float.valueOf(r16)));
        r10 = r10 + 1;
        goto L18
    L13:
        r6.append(r25);
    L26:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L18:
        r11 = r11 >> r14;
        r15 = r15 + 1;
        r14 = r14;
        goto L8
    L20:
        if (r13 != r14) goto L25;
    L23:
        if (r9 == r7) goto L25;
        r9 = r9 + 1;
    L25:
        r6.append(r23);
        goto L26
    }

    public boolean equals(Object r15) {
        if (r15 != this) goto L6;
        return true;
    L6:
        if ((r15 instanceof FloatSet) == true) goto L8;
        return false;
    L8:
        FloatSet r16 = (FloatSet) r15;
        if (r16._size == this._size) goto L11;
        return false;
    L11:
        float[] r1 = this.elements;
        long[] r14 = this.metadata;
        int r3 = r14.length - 2;
        if (r3 < 0) goto L27;
        int r4 = 0;
    L14:
        long r5 = r14[r4];
        if (((((~r5) << 7) & r5) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L25;
        int r7 = 8 - ((~(r4 - r3)) >>> 31);
        int r9 = 0;
    L17:
        if (r9 >= r7) goto L24;
        if ((255 & r5) >= 128) goto L23;
        if (r16.contains(r1[(r4 << 3) + r9]) == true) goto L23;
        return false;
    L23:
        r5 = r5 >> 8;
        r9 = r9 + 1;
        goto L17
    L24:
        if (r7 != 8) goto L27;
    L25:
        if (r4 == r3) goto L27;
        r4 = r4 + 1;
    L27:
        return true;
    }

    public String toString() {
        return joinToString$default(this, null, "[", "]", 0, null, 25, null);
    }

    public final float first() {
        float[] r0 = this.elements;
        long[] r13 = this.metadata;
        int r1 = r13.length - 2;
        if (r1 < 0) goto L18;
        int r3 = 0;
    L5:
        long r4 = r13[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L15;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L14;
        if ((255 & r4) < 128) goto L12;
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L12:
        return r0[(r3 << 3) + r8];
    L14:
        if (r6 != 8) goto L18;
    L15:
        if (r3 == r1) goto L18;
        r3 = r3 + 1;
    L18:
        throw new NoSuchElementException("The FloatSet is empty");
    }

    public final float first(Function1<? super Float, Boolean> r14) {
        Intrinsics.checkNotNullParameter(r14, "predicate");
        float[] r0 = this.elements;
        long[] r13 = this.metadata;
        int r1 = r13.length - 2;
        if (r1 < 0) goto L19;
        int r3 = 0;
    L5:
        long r4 = r13[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L15;
        if ((255 & r4) >= 128) goto L14;
        float r9 = r0[(r3 << 3) + r8];
        if (((Boolean) r14.invoke(Float.valueOf(r9))).booleanValue() == false) goto L14;
        return r9;
    L14:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L15:
        if (r6 != 8) goto L19;
    L16:
        if (r3 == r1) goto L19;
        r3 = r3 + 1;
    L19:
        throw new NoSuchElementException("Could not find a match");
    }

    public final boolean all(Function1<? super Float, Boolean> r14) {
        Intrinsics.checkNotNullParameter(r14, "predicate");
        float[] r0 = this.elements;
        long[] r13 = this.metadata;
        int r1 = r13.length - 2;
        if (r1 < 0) goto L18;
        int r3 = 0;
    L5:
        long r4 = r13[r3];
        if (((((~r4) << 7) & r4) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r6 = 8 - ((~(r3 - r1)) >>> 31);
        int r8 = 0;
    L8:
        if (r8 >= r6) goto L15;
        if ((255 & r4) >= 128) goto L14;
        if (((Boolean) r14.invoke(Float.valueOf(r0[(r3 << 3) + r8]))).booleanValue() == true) goto L14;
        return false;
    L14:
        r4 = r4 >> 8;
        r8 = r8 + 1;
        goto L8
    L15:
        if (r6 == 8) goto L16;
        return true;
    L16:
        if (r3 == r1) goto L26;
        r3 = r3 + 1;
        goto L5
    L26:
        return true;
    L18:
        return true;
    }

    public final boolean any(Function1<? super Float, Boolean> r14) {
        Intrinsics.checkNotNullParameter(r14, "predicate");
        float[] r0 = this.elements;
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
        if (((Boolean) r14.invoke(Float.valueOf(r0[(r3 << 3) + r8]))).booleanValue() == false) goto L15;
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

    public final int count(Function1<? super Float, Boolean> r15) {
        Intrinsics.checkNotNullParameter(r15, "predicate");
        float[] r0 = this.elements;
        long[] r14 = this.metadata;
        int r1 = r14.length - 2;
        if (r1 < 0) goto L21;
        int r3 = 0;
        int r4 = 0;
    L5:
        long r5 = r14[r3];
        if (((((~r5) << 7) & r5) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L18;
        int r7 = 8 - ((~(r3 - r1)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L15;
        if ((255 & r5) >= 128) goto L14;
        if (((Boolean) r15.invoke(Float.valueOf(r0[(r3 << 3) + r9]))).booleanValue() == false) goto L14;
        r4 = r4 + 1;
    L14:
        r5 = r5 >> 8;
        r9 = r9 + 1;
        goto L8
    L15:
        if (r7 == 8) goto L18;
        return r4;
    L18:
        if (r3 == r1) goto L20;
        r3 = r3 + 1;
        goto L5
    L20:
        return r4;
    L21:
        return 0;
    }

    public final boolean contains(float r17) {
        int r1 = Float.hashCode(r17) * ScatterMapKt.MurmurHashC1;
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
        if (this.elements[r13] == r17) goto L13;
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

    public int hashCode() {
        float[] r0 = this.elements;
        long[] r14 = this.metadata;
        int r1 = r14.length - 2;
        if (r1 < 0) goto L19;
        int r3 = 0;
        int r4 = 0;
    L5:
        long r5 = r14[r3];
        if (((((~r5) << 7) & r5) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L16;
        int r7 = 8 - ((~(r3 - r1)) >>> 31);
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L13;
        if ((255 & r5) >= 128) goto L12;
        r4 = r4 + Float.hashCode(r0[(r3 << 3) + r9]);
    L12:
        r5 = r5 >> 8;
        r9 = r9 + 1;
        goto L8
    L13:
        if (r7 == 8) goto L16;
        return r4;
    L16:
        if (r3 == r1) goto L18;
        r3 = r3 + 1;
        goto L5
    L18:
        return r4;
    L19:
        return 0;
    }

    public final int findElementIndex$collection(float r14) {
        int r0 = Float.hashCode(r14) * ScatterMapKt.MurmurHashC1;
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
        if (this.elements[r12] == r14) goto L8;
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

    public final String joinToString(CharSequence r21, CharSequence r22, CharSequence r23, int r24, Function1<? super Float, ? extends CharSequence> r25) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "prefix");
        Intrinsics.checkNotNullParameter(r23, "postfix");
        Intrinsics.checkNotNullParameter(r25, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append(r22);
        float[] r2 = this.elements;
        long[] r0 = this.metadata;
        int r7 = r0.length - 2;
        if (r7 < 0) goto L25;
        int r9 = 0;
        int r10 = 0;
    L5:
        long r11 = r0[r9];
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L23;
        int r14 = 8;
        int r13 = 8 - ((~(r9 - r7)) >>> 31);
        int r15 = 0;
    L8:
        if (r15 >= r13) goto L20;
        if ((r11 & 255) >= 128) goto L18;
        float r16 = r2[(r9 << 3) + r15];
        if (r10 == r24) goto L13;
        if (r10 == 0) goto L16;
        r6.append(r21);
    L16:
        r6.append((CharSequence) r25.invoke(Float.valueOf(r16)));
        r10 = r10 + 1;
        goto L18
    L13:
        r6.append(r5);
    L26:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L18:
        r11 = r11 >> r14;
        r15 = r15 + 1;
        r14 = r14;
        goto L8
    L20:
        if (r13 != r14) goto L25;
    L23:
        if (r9 == r7) goto L25;
        r9 = r9 + 1;
    L25:
        r6.append(r23);
        goto L26
    }

    public final String joinToString(CharSequence r21, CharSequence r22, CharSequence r23, Function1<? super Float, ? extends CharSequence> r24) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "prefix");
        Intrinsics.checkNotNullParameter(r23, "postfix");
        Intrinsics.checkNotNullParameter(r24, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append(r22);
        float[] r2 = this.elements;
        long[] r0 = this.metadata;
        int r7 = r0.length - 2;
        if (r7 < 0) goto L21;
        int r9 = 0;
        int r10 = 0;
    L5:
        long r11 = r0[r9];
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L19;
        int r13 = 8 - ((~(r9 - r7)) >>> 31);
        int r15 = 0;
    L8:
        if (r15 >= r13) goto L18;
        if ((r11 & 255) >= 128) goto L17;
        float r16 = r2[(r9 << 3) + r15];
        if (r10 == (-1)) goto L13;
        if (r10 == 0) goto L16;
        r6.append(r21);
    L16:
        r6.append((CharSequence) r24.invoke(Float.valueOf(r16)));
        r10 = r10 + 1;
        goto L17
    L13:
        r6.append(r5);
    L22:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L17:
        r11 = r11 >> 8;
        r15 = r15 + 1;
        goto L8
    L18:
        if (r13 != 8) goto L21;
    L19:
        if (r9 == r7) goto L21;
        r9 = r9 + 1;
    L21:
        r6.append(r23);
        goto L22
    }

    public final String joinToString(CharSequence r21, CharSequence r22, Function1<? super Float, ? extends CharSequence> r23) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "prefix");
        Intrinsics.checkNotNullParameter(r23, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append(r22);
        float[] r2 = this.elements;
        long[] r0 = this.metadata;
        int r7 = r0.length - 2;
        if (r7 < 0) goto L21;
        int r9 = 0;
        int r10 = 0;
    L5:
        long r11 = r0[r9];
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L19;
        int r13 = 8 - ((~(r9 - r7)) >>> 31);
        int r15 = 0;
    L8:
        if (r15 >= r13) goto L18;
        if ((r11 & 255) >= 128) goto L17;
        float r16 = r2[(r9 << 3) + r15];
        if (r10 == (-1)) goto L13;
        if (r10 == 0) goto L16;
        r6.append(r21);
    L16:
        r6.append((CharSequence) r23.invoke(Float.valueOf(r16)));
        r10 = r10 + 1;
        goto L17
    L13:
        r6.append(r5);
    L22:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L17:
        r11 = r11 >> 8;
        r15 = r15 + 1;
        goto L8
    L18:
        if (r13 != 8) goto L21;
    L19:
        if (r9 == r7) goto L21;
        r9 = r9 + 1;
    L21:
        r6.append(r4);
        goto L22
    }

    public final String joinToString(CharSequence r21, Function1<? super Float, ? extends CharSequence> r22) {
        Intrinsics.checkNotNullParameter(r21, "separator");
        Intrinsics.checkNotNullParameter(r22, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append("");
        float[] r4 = this.elements;
        long[] r0 = this.metadata;
        int r7 = r0.length - 2;
        if (r7 < 0) goto L21;
        int r9 = 0;
        int r10 = 0;
    L5:
        long r11 = r0[r9];
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L19;
        int r13 = 8 - ((~(r9 - r7)) >>> 31);
        int r15 = 0;
    L8:
        if (r15 >= r13) goto L18;
        if ((r11 & 255) >= 128) goto L17;
        float r16 = r4[(r9 << 3) + r15];
        if (r10 == (-1)) goto L13;
        if (r10 == 0) goto L16;
        r6.append(r21);
    L16:
        r6.append((CharSequence) r22.invoke(Float.valueOf(r16)));
        r10 = r10 + 1;
        goto L17
    L13:
        r6.append(r5);
    L22:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L17:
        r11 = r11 >> 8;
        r15 = r15 + 1;
        goto L8
    L18:
        if (r13 != 8) goto L21;
    L19:
        if (r9 == r7) goto L21;
        r9 = r9 + 1;
    L21:
        r6.append(r3);
        goto L22
    }

    public final String joinToString(Function1<? super Float, ? extends CharSequence> r21) {
        Intrinsics.checkNotNullParameter(r21, "transform");
        StringBuilder r6 = new StringBuilder();
        r6.append("");
        float[] r4 = this.elements;
        long[] r0 = this.metadata;
        int r7 = r0.length - 2;
        if (r7 < 0) goto L21;
        int r9 = 0;
        int r10 = 0;
    L5:
        long r11 = r0[r9];
        if (((((~r11) << 7) & r11) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L19;
        int r13 = 8 - ((~(r9 - r7)) >>> 31);
        int r15 = 0;
    L8:
        if (r15 >= r13) goto L18;
        if ((r11 & 255) >= 128) goto L17;
        float r16 = r4[(r9 << 3) + r15];
        if (r10 == (-1)) goto L13;
        if (r10 == 0) goto L16;
        r6.append(r2);
    L16:
        r6.append((CharSequence) r21.invoke(Float.valueOf(r16)));
        r10 = r10 + 1;
        goto L17
    L13:
        r6.append(r5);
    L22:
        String r1 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "toString(...)");
        return r1;
    L17:
        r11 = r11 >> 8;
        r15 = r15 + 1;
        goto L8
    L18:
        if (r13 != 8) goto L21;
    L19:
        if (r9 == r7) goto L21;
        r9 = r9 + 1;
    L21:
        r6.append(r3);
        goto L22
    }
}
