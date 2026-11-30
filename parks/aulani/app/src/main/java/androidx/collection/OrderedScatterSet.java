package androidx.collection;

import androidx.autofill.HintConstants;
import androidx.collection.internal.ContainerHelpersKt;
import androidx.collection.internal.RuntimeHelpersKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrderedScatterSet.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007\b\u0004¢\u0006\u0002\u0010\u0003J:\u0010\u0019\u001a\u00020\u001a2!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001a0\u001cH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0006\u0010 \u001a\u00020\u001aJ:\u0010 \u001a\u00020\u001a2!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001a0\u001cH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\"J\u0016\u0010#\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010$J\b\u0010%\u001a\u00020\u0005H\u0007J:\u0010%\u001a\u00020\u00052!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001a0\u001cH\u0087\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0013\u0010&\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\u0018\u0010(\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00028\u0000H\u0080\b¢\u0006\u0004\b)\u0010*J\u000b\u0010+\u001a\u00028\u0000¢\u0006\u0002\u0010,J?\u0010+\u001a\u00028\u00002!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001a0\u001cH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010-JA\u0010.\u001a\u0004\u0018\u00018\u00002!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001a0\u001cH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010-J:\u0010/\u001a\u0002002!\u00101\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u0002000\u001cH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J?\u00102\u001a\u0002002!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(3\u0012\u0004\u0012\u0002000\u001cH\u0080\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\b4J:\u00105\u001a\u0002002!\u00101\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u0002000\u001cH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\b\u00106\u001a\u00020\u0005H\u0016J\u0006\u00107\u001a\u00020\u001aJ\u0006\u00108\u001a\u00020\u001aJR\u00109\u001a\u00020:2\b\b\u0002\u0010;\u001a\u00020<2\b\b\u0002\u0010=\u001a\u00020<2\b\b\u0002\u0010>\u001a\u00020<2\b\b\u0002\u0010?\u001a\u00020\u00052\b\b\u0002\u0010@\u001a\u00020<2\u0016\b\u0002\u0010A\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020<\u0018\u00010\u001cH\u0007J\u000b\u0010B\u001a\u00028\u0000¢\u0006\u0002\u0010,J?\u0010B\u001a\u00028\u00002!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001a0\u001cH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010-JA\u0010C\u001a\u0004\u0018\u00018\u00002!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001a0\u001cH\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010-J\u0006\u0010D\u001a\u00020\u001aJ\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000FH\u0086\bJ\b\u0010G\u001a\u00020:H\u0016J:\u0010H\u001a\u0002002!\u00101\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u0002000\u001cH\u0081\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J:\u0010I\u001a\u0002002!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(3\u0012\u0004\u0012\u0002000\u001cH\u0081\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001R\u0012\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\"\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\n\n\u0002\u0010\r\u0012\u0004\b\f\u0010\u0003R\u0018\u0010\u000e\u001a\u00020\u00058\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u000f\u0010\u0003R\u0018\u0010\u0010\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0003R\u0018\u0010\u0013\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0014\u0010\u0003R\u0011\u0010\u0015\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\tR\u0018\u0010\u0017\u001a\u00020\u00058\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0018\u0010\u0003\u0082\u0001\u0001J\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006K"}, d2 = {"Landroidx/collection/OrderedScatterSet;", "E", "", "()V", "_capacity", "", "_size", "capacity", "getCapacity", "()I", "elements", "", "getElements$annotations", "[Ljava/lang/Object;", "head", "getHead$annotations", "metadata", "", "getMetadata$annotations", "nodes", "getNodes$annotations", "size", "getSize", "tail", "getTail$annotations", "all", "", "predicate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "element", "any", "asSet", "", "contains", "(Ljava/lang/Object;)Z", "count", "equals", "other", "findElementIndex", "findElementIndex$collection", "(Ljava/lang/Object;)I", "first", "()Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "firstOrNull", "forEach", "", "block", "forEachIndex", "index", "forEachIndex$collection", "forEachReverse", "hashCode", "isEmpty", "isNotEmpty", "joinToString", "", "separator", "", "prefix", "postfix", "limit", "truncated", "transform", "last", "lastOrNull", "none", "toList", "", "toString", "unorderedForEach", "unorderedForEachIndex", "Landroidx/collection/MutableOrderedScatterSet;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class OrderedScatterSet<E> {
    public int _capacity;
    public int _size;
    public Object[] elements;
    public int head;
    public long[] metadata;
    public long[] nodes;
    public int tail;

    public /* synthetic */ OrderedScatterSet(DefaultConstructorMarker r1) {
        this();
    }

    public static /* synthetic */ void getElements$annotations() {
    }

    public static /* synthetic */ void getHead$annotations() {
    }

    public static /* synthetic */ void getMetadata$annotations() {
    }

    public static /* synthetic */ void getNodes$annotations() {
    }

    public static /* synthetic */ void getTail$annotations() {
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

    private OrderedScatterSet() {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.elements = ContainerHelpersKt.EMPTY_OBJECTS;
        this.nodes = SieveCacheKt.getEmptyNodes();
        this.head = Integer.MAX_VALUE;
        this.tail = Integer.MAX_VALUE;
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

    public final void forEachIndex$collection(Function1<? super Integer, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "block");
        long[] r0 = this.nodes;
        int r5 = this.tail;
    L4:
        if (r5 == Integer.MAX_VALUE) goto L6;
        int r1 = (int) ((r0[r5] >> 31) & SieveCacheKt.NodeLinkMask);
        r6.invoke(Integer.valueOf(r5));
        r5 = r1;
        goto L4
    }

    public final void unorderedForEachIndex(Function1<? super Integer, Unit> r13) {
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

    public final void forEach(Function1<? super E, Unit> r7) {
        Intrinsics.checkNotNullParameter(r7, "block");
        Object[] r0 = this.elements;
        long[] r1 = this.nodes;
        int r6 = this.tail;
    L4:
        if (r6 == Integer.MAX_VALUE) goto L6;
        int r2 = (int) ((r1[r6] >> 31) & SieveCacheKt.NodeLinkMask);
        r7.invoke(r0[r6]);
        r6 = r2;
        goto L4
    }

    public final void forEachReverse(Function1<? super E, Unit> r7) {
        Intrinsics.checkNotNullParameter(r7, "block");
        Object[] r0 = this.elements;
        long[] r1 = this.nodes;
        int r6 = this.head;
    L4:
        if (r6 == Integer.MAX_VALUE) goto L6;
        int r2 = (int) (r1[r6] & SieveCacheKt.NodeLinkMask);
        r7.invoke(r0[r6]);
        r6 = r2;
        goto L4
    }

    public final void unorderedForEach(Function1<? super E, Unit> r14) {
        Intrinsics.checkNotNullParameter(r14, "block");
        Object[] r0 = this.elements;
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

    /* JADX WARN: Multi-variable type inference failed */
    public final List<E> toList() {
        ArrayList r0 = new ArrayList(getSize());
        Object[] r1 = this.elements;
        long[] r2 = this.nodes;
        int r7 = this.tail;
    L4:
        if (r7 == Integer.MAX_VALUE) goto L7;
        int r3 = (int) ((r2[r7] >> 31) & SieveCacheKt.NodeLinkMask);
        r0.add(r1[r7]);
        r7 = r3;
        goto L4
    L7:
        return r0;
    }

    public final int count() {
        return getSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String joinToString$default(OrderedScatterSet r1, CharSequence r2, CharSequence r3, CharSequence r4, int r5, CharSequence r6, Function1 r7, int r8, Object r9) {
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
        Function1 r11 = r7;
        CharSequence r12 = r4;
        int r13 = r5;
        return r1.joinToString(r2, r3, r12, r13, r10, r11);
    L24:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }

    public final String joinToString(CharSequence r8, CharSequence r9, CharSequence r10, int r11, CharSequence r12, Function1<? super E, ? extends CharSequence> r13) {
        Intrinsics.checkNotNullParameter(r8, "separator");
        Intrinsics.checkNotNullParameter(r9, "prefix");
        Intrinsics.checkNotNullParameter(r10, "postfix");
        Intrinsics.checkNotNullParameter(r12, "truncated");
        StringBuilder r0 = new StringBuilder();
        r0.append(r9);
        Object[] r14 = this.elements;
        long[] r1 = this.nodes;
        int r7 = this.tail;
        int r2 = 0;
    L4:
        if (r7 == Integer.MAX_VALUE) goto L14;
        int r3 = (int) ((r1[r7] >> 31) & SieveCacheKt.NodeLinkMask);
        Object r15 = r14[r7];
        if (r2 == r11) goto L7;
        if (r2 == 0) goto L10;
        r0.append(r8);
    L10:
        if (r13 != null) goto L12;
        r0.append(r15);
    L13:
        r2 = r2 + 1;
        r7 = r3;
        goto L4
    L12:
        r0.append((CharSequence) r13.invoke(r15));
        goto L13
    L7:
        r0.append(r12);
    L15:
        String r16 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r16, "toString(...)");
        return r16;
    L14:
        r0.append(r10);
        goto L15
    }

    public int hashCode() {
        int r0 = (this._capacity * 31) + this._size;
        Object[] r1 = this.elements;
        long[] r2 = this.metadata;
        int r3 = r2.length - 2;
        if (r3 < 0) goto L23;
        int r5 = 0;
    L5:
        long r6 = r2[r5];
        if (((((~r6) << 7) & r6) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L21;
        int r8 = 8 - ((~(r5 - r3)) >>> 31);
        int r10 = 0;
    L8:
        if (r10 >= r8) goto L18;
        if ((255 & r6) >= 128) goto L17;
        Object r11 = r1[(r5 << 3) + r10];
        if (Intrinsics.areEqual(r11, this) == true) goto L17;
        if (r11 == null) goto L15;
        int r12 = r11.hashCode();
    L16:
        r0 = r0 + r12;
        goto L17
    L15:
        r12 = 0;
    L17:
        r6 = r6 >> 8;
        r10 = r10 + 1;
        goto L8
    L18:
        if (r8 == 8) goto L21;
        return r0;
    L21:
        if (r5 == r3) goto L23;
        r5 = r5 + 1;
    L23:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object r15) {
        if (r15 != this) goto L6;
        return true;
    L6:
        if ((r15 instanceof OrderedScatterSet) == true) goto L8;
        return false;
    L8:
        OrderedScatterSet r16 = (OrderedScatterSet) r15;
        if (r16.getSize() == getSize()) goto L11;
        return false;
    L11:
        Object[] r1 = this.elements;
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
        return joinToString$default(this, null, "[", "]", 0, null, new AnonymousClass1(this), 25, null);
    }

    public final Set<E> asSet() {
        return new OrderedSetWrapper(this);
    }

    public final E first() {
        Object[] r0 = this.elements;
        long[] r1 = this.nodes;
        int r3 = this.tail;
        if (r3 == Integer.MAX_VALUE) goto L6;
        long r2 = r1[r3];
        return (E) r0[r3];
    L6:
        RuntimeHelpersKt.throwNoSuchElementExceptionForInline("The OrderedScatterSet is empty");
        throw new KotlinNothingValueException();
    }

    public final E first(Function1<? super E, Boolean> r7) {
        Intrinsics.checkNotNullParameter(r7, "predicate");
        Object[] r0 = this.elements;
        long[] r1 = this.nodes;
        int r6 = this.tail;
    L4:
        if (r6 == Integer.MAX_VALUE) goto L9;
        int r2 = (int) ((r1[r6] >> 31) & SieveCacheKt.NodeLinkMask);
        E r8 = (E) r0[r6];
        if (((Boolean) r7.invoke(r8)).booleanValue() == true) goto L7;
        r6 = r2;
        goto L4
    L7:
        return r8;
    L9:
        RuntimeHelpersKt.throwNoSuchElementExceptionForInline("Could not find a match");
        throw new KotlinNothingValueException();
    }

    public final E firstOrNull(Function1<? super E, Boolean> r7) {
        Intrinsics.checkNotNullParameter(r7, "predicate");
        Object[] r0 = this.elements;
        long[] r1 = this.nodes;
        int r6 = this.tail;
    L4:
        if (r6 == Integer.MAX_VALUE) goto L9;
        int r2 = (int) ((r1[r6] >> 31) & SieveCacheKt.NodeLinkMask);
        E r8 = (E) r0[r6];
        if (((Boolean) r7.invoke(r8)).booleanValue() == true) goto L7;
        r6 = r2;
        goto L4
    L7:
        return r8;
    L9:
        return null;
    }

    public final E last() {
        Object[] r0 = this.elements;
        long[] r1 = this.nodes;
        int r3 = this.head;
        if (r3 == Integer.MAX_VALUE) goto L6;
        long r2 = r1[r3];
        return (E) r0[r3];
    L6:
        RuntimeHelpersKt.throwNoSuchElementExceptionForInline("The OrderedScatterSet is empty");
        throw new KotlinNothingValueException();
    }

    public final E last(Function1<? super E, Boolean> r7) {
        Intrinsics.checkNotNullParameter(r7, "predicate");
        Object[] r0 = this.elements;
        long[] r1 = this.nodes;
        int r6 = this.head;
    L4:
        if (r6 == Integer.MAX_VALUE) goto L9;
        int r2 = (int) (r1[r6] & SieveCacheKt.NodeLinkMask);
        E r8 = (E) r0[r6];
        if (((Boolean) r7.invoke(r8)).booleanValue() == true) goto L7;
        r6 = r2;
        goto L4
    L7:
        return r8;
    L9:
        RuntimeHelpersKt.throwNoSuchElementExceptionForInline("Could not find a match");
        throw new KotlinNothingValueException();
    }

    public final E lastOrNull(Function1<? super E, Boolean> r7) {
        Intrinsics.checkNotNullParameter(r7, "predicate");
        Object[] r0 = this.elements;
        long[] r1 = this.nodes;
        int r6 = this.head;
    L4:
        if (r6 == Integer.MAX_VALUE) goto L9;
        int r2 = (int) (r1[r6] & SieveCacheKt.NodeLinkMask);
        E r8 = (E) r0[r6];
        if (((Boolean) r7.invoke(r8)).booleanValue() == true) goto L7;
        r6 = r2;
        goto L4
    L7:
        return r8;
    L9:
        return null;
    }

    public final boolean all(Function1<? super E, Boolean> r14) {
        Intrinsics.checkNotNullParameter(r14, "predicate");
        Object[] r0 = this.elements;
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
        if (((Boolean) r14.invoke(r0[(r3 << 3) + r8])).booleanValue() == true) goto L14;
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

    public final boolean any(Function1<? super E, Boolean> r14) {
        Intrinsics.checkNotNullParameter(r14, "predicate");
        Object[] r0 = this.elements;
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
        if (((Boolean) r14.invoke(r0[(r3 << 3) + r8])).booleanValue() == false) goto L15;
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

    public final int count(Function1<? super E, Boolean> r15) {
        Intrinsics.checkNotNullParameter(r15, "predicate");
        Object[] r0 = this.elements;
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
        if (((Boolean) r15.invoke(r0[(r3 << 3) + r9])).booleanValue() == false) goto L14;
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

    public final boolean contains(E r18) {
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
        if (Intrinsics.areEqual(this.elements[r16], r18) == true) goto L17;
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

    public final int findElementIndex$collection(E r14) {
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
        if (Intrinsics.areEqual(this.elements[r15], r14) == true) goto L12;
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
