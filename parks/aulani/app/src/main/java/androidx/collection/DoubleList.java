package androidx.collection;

import androidx.autofill.HintConstants;
import androidx.collection.internal.RuntimeHelpersKt;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DoubleList.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0014\u001a\u00020\u0015H\u0086\bJ:\u0010\u0014\u001a\u00020\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J$\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u0003H\u0007J\u0011\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0018H\u0086\u0002J\u000e\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0000J\t\u0010\"\u001a\u00020\u0003H\u0086\bJ:\u0010\"\u001a\u00020\u00032!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0010\u0010#\u001a\u00020\u00182\b\b\u0001\u0010$\u001a\u00020\u0003J9\u0010%\u001a\u00020\u00182\b\b\u0001\u0010$\u001a\u00020\u00032!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00180\u0017H\u0086\bø\u0001\u0000J\u0013\u0010'\u001a\u00020\u00152\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0006\u0010)\u001a\u00020\u0018J:\u0010)\u001a\u00020\u00182!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001Jb\u0010*\u001a\u0002H+\"\u0004\b\u0000\u0010+2\u0006\u0010,\u001a\u0002H+26\u0010-\u001a2\u0012\u0013\u0012\u0011H+¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H+0.H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u00100Jw\u00101\u001a\u0002H+\"\u0004\b\u0000\u0010+2\u0006\u0010,\u001a\u0002H+2K\u0010-\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b($\u0012\u0013\u0012\u0011H+¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002H+02H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u00103Jb\u00104\u001a\u0002H+\"\u0004\b\u0000\u0010+2\u0006\u0010,\u001a\u0002H+26\u0010-\u001a2\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u0011H+¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(/\u0012\u0004\u0012\u0002H+0.H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u00100Jw\u00105\u001a\u0002H+\"\u0004\b\u0000\u0010+2\u0006\u0010,\u001a\u0002H+2K\u0010-\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u0011H+¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(/\u0012\u0004\u0012\u0002H+02H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u00103J:\u00106\u001a\u0002072!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002070\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001JO\u00109\u001a\u00020726\u00108\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002070.H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J:\u0010:\u001a\u0002072!\u00108\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002070\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001JO\u0010;\u001a\u00020726\u00108\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u0002070.H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0013\u0010<\u001a\u00020\u00182\b\b\u0001\u0010$\u001a\u00020\u0003H\u0086\u0002J\b\u0010=\u001a\u00020\u0003H\u0016J\u000e\u0010>\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0018J:\u0010?\u001a\u00020\u00032!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J:\u0010@\u001a\u00020\u00032!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\t\u0010A\u001a\u00020\u0015H\u0086\bJ\t\u0010B\u001a\u00020\u0015H\u0086\bJ:\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020F2\b\b\u0002\u0010G\u001a\u00020F2\b\b\u0002\u0010H\u001a\u00020F2\b\b\u0002\u0010I\u001a\u00020\u00032\b\b\u0002\u0010J\u001a\u00020FH\u0007JT\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020F2\b\b\u0002\u0010G\u001a\u00020F2\b\b\u0002\u0010H\u001a\u00020F2\b\b\u0002\u0010I\u001a\u00020\u00032\b\b\u0002\u0010J\u001a\u00020F2\u0014\b\u0004\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020F0\u0017H\u0087\bø\u0001\u0000J\u0006\u0010L\u001a\u00020\u0018J:\u0010L\u001a\u00020\u00182!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u000e\u0010M\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0018J\t\u0010N\u001a\u00020\u0015H\u0086\bJ:\u0010O\u001a\u00020\u00152!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0017H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\b\u0010P\u001a\u00020DH\u0016R\u0018\u0010\u0005\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0007R\u0012\u0010\u000b\u001a\u00020\f8Æ\u0002¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u00038Ç\u0002¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u00038Ç\u0002¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011\u0082\u0001\u0001Q\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006R"}, d2 = {"Landroidx/collection/DoubleList;", "", "initialCapacity", "", "(I)V", "_size", "get_size$annotations", "()V", "content", "", "getContent$annotations", "indices", "Lkotlin/ranges/IntRange;", "getIndices", "()Lkotlin/ranges/IntRange;", "lastIndex", "getLastIndex", "()I", "size", "getSize", "any", "", "predicate", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "element", "binarySearch", "fromIndex", "toIndex", "contains", "containsAll", "elements", "count", "elementAt", "index", "elementAtOrElse", "defaultValue", "equals", "other", "first", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "acc", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "foldIndexed", "Lkotlin/Function3;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "foldRight", "foldRightIndexed", "forEach", "", "block", "forEachIndexed", "forEachReversed", "forEachReversedIndexed", "get", "hashCode", "indexOf", "indexOfFirst", "indexOfLast", "isEmpty", "isNotEmpty", "joinToString", "", "separator", "", "prefix", "postfix", "limit", "truncated", "transform", "last", "lastIndexOf", "none", "reversedAny", "toString", "Landroidx/collection/MutableDoubleList;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class DoubleList {
    public int _size;
    public double[] content;

    public /* synthetic */ DoubleList(int r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static /* synthetic */ void getContent$annotations() {
    }

    public static /* synthetic */ void get_size$annotations() {
    }

    public final int binarySearch(int r7) {
        return binarySearch$default(this, r7, 0, 0, 6, null);
    }

    public final int binarySearch(int r7, int r8) {
        return binarySearch$default(this, r7, r8, 0, 4, null);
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

    private DoubleList(int r1) {
        if (r1 != 0) goto L5;
        double[] r2 = DoubleSetKt.getEmptyDoubleArray();
    L6:
        this.content = r2;
        return;
    L5:
        r2 = new double[r1];
        goto L6
    }

    public final int getSize() {
        return this._size;
    }

    public final int getLastIndex() {
        return this._size - 1;
    }

    public final IntRange getIndices() {
        return RangesKt.until(0, this._size);
    }

    public final int count() {
        return this._size;
    }

    public final void forEach(Function1<? super Double, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "block");
        double[] r0 = this.content;
        int r4 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L5;
        r5.invoke(Double.valueOf(r0[r1]));
        r1 = r1 + 1;
        goto L3
    }

    public final void forEachIndexed(Function2<? super Integer, ? super Double, Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "block");
        double[] r0 = this.content;
        int r5 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        r6.invoke(Integer.valueOf(r1), Double.valueOf(r0[r1]));
        r1 = r1 + 1;
        goto L3
    }

    public final void forEachReversed(Function1<? super Double, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "block");
        double[] r0 = this.content;
        int r3 = this._size;
    L3:
        r3 = r3 - 1;
        if ((-1) >= r3) goto L6;
        r4.invoke(Double.valueOf(r0[r3]));
        goto L3
    }

    public final void forEachReversedIndexed(Function2<? super Integer, ? super Double, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "block");
        double[] r0 = this.content;
        int r4 = this._size;
    L3:
        r4 = r4 - 1;
        if ((-1) >= r4) goto L6;
        r5.invoke(Integer.valueOf(r4), Double.valueOf(r0[r4]));
        goto L3
    }

    public final double get(int r2) {
        if (r2 >= 0) goto L4;
    L6:
        RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
    L8:
        return this.content[r2];
    L4:
        if (r2 >= this._size) goto L6;
        goto L6
    }

    public final double elementAt(int r2) {
        if (r2 >= 0) goto L4;
    L6:
        RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
    L8:
        return this.content[r2];
    L4:
        if (r2 >= this._size) goto L6;
        goto L6
    }

    public final double elementAtOrElse(int r2, Function1<? super Integer, Double> r3) {
        Intrinsics.checkNotNullParameter(r3, "defaultValue");
        if (r2 < 0) goto L9;
        if (r2 >= this._size) goto L9;
        return this.content[r2];
    L9:
        return ((Number) r3.invoke(Integer.valueOf(r2))).doubleValue();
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

    public final int binarySearch(int r7, int r8, int r9) {
        if (r8 < 0) goto L6;
        if (r8 >= r9) goto L6;
        if (r9 > this._size) goto L6;
    L7:
        int r10 = r9 - 1;
    L8:
        if (r8 > r10) goto L17;
        int r0 = (r8 + r10) >>> 1;
        double r1 = this.content[r0];
        double r3 = r7;
        if (r1 < r3) goto L11;
        if (r1 <= r3) goto L15;
        r10 = r0 - 1;
        goto L8
    L15:
        return r0;
    L11:
        r8 = r0 + 1;
        goto L8
    L17:
        return -(r8 + 1);
    L6:
        RuntimeHelpersKt.throwIndexOutOfBoundsException("");
        goto L7
    }

    public static /* synthetic */ String joinToString$default(DoubleList r1, CharSequence r2, CharSequence r3, CharSequence r4, int r5, CharSequence r6, int r7, Object r8) {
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

    public final String joinToString(CharSequence r5, CharSequence r6, CharSequence r7, int r8, CharSequence r9) {
        Intrinsics.checkNotNullParameter(r5, "separator");
        Intrinsics.checkNotNullParameter(r6, "prefix");
        Intrinsics.checkNotNullParameter(r7, "postfix");
        Intrinsics.checkNotNullParameter(r9, "truncated");
        StringBuilder r0 = new StringBuilder();
        r0.append(r6);
        double[] r10 = this.content;
        int r4 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L10;
        double r2 = r10[r1];
        if (r1 == r8) goto L6;
        if (r1 == 0) goto L9;
        r0.append(r5);
    L9:
        r0.append(r2);
        r1 = r1 + 1;
        goto L3
    L6:
        r0.append(r9);
    L11:
        String r11 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r11, "toString(...)");
        return r11;
    L10:
        r0.append(r7);
        goto L11
    }

    public static /* synthetic */ String joinToString$default(DoubleList r2, CharSequence r3, CharSequence r4, CharSequence r5, int r6, CharSequence r7, Function1 r8, int r9, Object r10) {
        if (r10 != null) goto L30;
        if ((r9 & 1) == 0) goto L7;
    L7:
        if ((r9 & 2) == 0) goto L10;
    L10:
        if ((r9 & 4) == 0) goto L13;
    L13:
        if ((r9 & 8) == 0) goto L16;
        r6 = -1;
    L16:
        if ((r9 & 16) == 0) goto L18;
    L18:
        Intrinsics.checkNotNullParameter(r3, "separator");
        Intrinsics.checkNotNullParameter(r4, "prefix");
        Intrinsics.checkNotNullParameter(r5, "postfix");
        Intrinsics.checkNotNullParameter(r7, "truncated");
        Intrinsics.checkNotNullParameter(r8, "transform");
        StringBuilder r11 = new StringBuilder();
        r11.append(r4);
        double[] r12 = r2.content;
        int r13 = r2._size;
        int r14 = 0;
    L19:
        if (r14 >= r13) goto L26;
        double r0 = r12[r14];
        if (r14 == r6) goto L22;
        if (r14 == 0) goto L25;
        r11.append(r3);
    L25:
        r11.append((CharSequence) r8.invoke(Double.valueOf(r0)));
        r14 = r14 + 1;
        goto L19
    L22:
        r11.append(r7);
    L27:
        String r15 = r11.toString();
        Intrinsics.checkNotNullExpressionValue(r15, "toString(...)");
        return r15;
    L26:
        r11.append(r5);
        goto L27
    L30:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }

    public final String joinToString(CharSequence r5, CharSequence r6, CharSequence r7, int r8, CharSequence r9, Function1<? super Double, ? extends CharSequence> r10) {
        Intrinsics.checkNotNullParameter(r5, "separator");
        Intrinsics.checkNotNullParameter(r6, "prefix");
        Intrinsics.checkNotNullParameter(r7, "postfix");
        Intrinsics.checkNotNullParameter(r9, "truncated");
        Intrinsics.checkNotNullParameter(r10, "transform");
        StringBuilder r0 = new StringBuilder();
        r0.append(r6);
        double[] r11 = this.content;
        int r4 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L10;
        double r2 = r11[r1];
        if (r1 == r8) goto L6;
        if (r1 == 0) goto L9;
        r0.append(r5);
    L9:
        r0.append((CharSequence) r10.invoke(Double.valueOf(r2)));
        r1 = r1 + 1;
        goto L3
    L6:
        r0.append(r9);
    L11:
        String r12 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "toString(...)");
        return r12;
    L10:
        r0.append(r7);
        goto L11
    }

    public boolean equals(Object r8) {
        if ((r8 instanceof DoubleList) == false) goto L16;
        DoubleList r9 = (DoubleList) r8;
        int r0 = r9._size;
        int r2 = this._size;
        if (r0 != r2) goto L16;
        double[] r7 = this.content;
        double[] r10 = r9.content;
        IntRange r1 = RangesKt.until(0, r2);
        int r3 = r1.getFirst();
        int r4 = r1.getLast();
        if (r3 <= r4) goto L10;
        return true;
    L10:
        if (r7[r3] != r10[r3]) goto L13;
        if (r3 == r4) goto L19;
        r3 = r3 + 1;
        goto L10
    L19:
        return true;
    L13:
        return false;
    L16:
        return false;
    }

    public String toString() {
        return joinToString$default(this, null, "[", "]", 0, null, 25, null);
    }

    public final boolean none() {
        if (this._size != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean any() {
        if (this._size == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean any(Function1<? super Double, Boolean> r6) {
        Intrinsics.checkNotNullParameter(r6, "predicate");
        double[] r0 = this.content;
        int r5 = this._size;
        int r2 = 0;
    L3:
        if (r2 >= r5) goto L9;
        if (((Boolean) r6.invoke(Double.valueOf(r0[r2]))).booleanValue() == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public final boolean reversedAny(Function1<? super Double, Boolean> r5) {
        Intrinsics.checkNotNullParameter(r5, "predicate");
        double[] r0 = this.content;
        int r4 = this._size - 1;
    L4:
        if ((-1) >= r4) goto L9;
        if (((Boolean) r5.invoke(Double.valueOf(r0[r4]))).booleanValue() == true) goto L7;
        r4 = r4 - 1;
        goto L4
    L7:
        return true;
    L9:
        return false;
    }

    public final boolean contains(double r6) {
        double[] r0 = this.content;
        int r5 = this._size;
        int r2 = 0;
    L3:
        if (r2 >= r5) goto L9;
        if (r0[r2] == r6) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public final boolean containsAll(DoubleList r6) {
        Intrinsics.checkNotNullParameter(r6, "elements");
        IntRange r0 = RangesKt.until(0, r6._size);
        int r2 = r0.getFirst();
        int r1 = r0.getLast();
        if (r2 <= r1) goto L5;
        return true;
    L5:
        if (contains(r6.get(r2)) == false) goto L6;
        if (r2 == r1) goto L13;
        r2 = r2 + 1;
        goto L5
    L13:
        return true;
    L6:
        return false;
    }

    public final int count(Function1<? super Double, Boolean> r6) {
        Intrinsics.checkNotNullParameter(r6, "predicate");
        double[] r0 = this.content;
        int r5 = this._size;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r5) goto L8;
        if (((Boolean) r6.invoke(Double.valueOf(r0[r1]))).booleanValue() == false) goto L7;
        r2 = r2 + 1;
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        return r2;
    }

    public final double first() {
        if (this._size != 0) goto L6;
        RuntimeHelpersKt.throwNoSuchElementException("DoubleList is empty.");
    L6:
        return this.content[0];
    }

    public final double first(Function1<? super Double, Boolean> r6) {
        Intrinsics.checkNotNullParameter(r6, "predicate");
        double[] r0 = this.content;
        int r5 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L9;
        double r2 = r0[r1];
        if (((Boolean) r6.invoke(Double.valueOf(r2))).booleanValue() == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L9:
        throw new NoSuchElementException("DoubleList contains no element matching the predicate.");
    }

    public final <R> R fold(R r5, Function2<? super R, ? super Double, ? extends R> r6) {
        Intrinsics.checkNotNullParameter(r6, "operation");
        double[] r0 = this.content;
        int r4 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L5;
        R r7 = r5;
        r5 = (R) r6.invoke(r7, Double.valueOf(r0[r1]));
        r1 = r1 + 1;
        goto L3
    L5:
        return r5;
    }

    public final <R> R foldIndexed(R r6, Function3<? super Integer, ? super R, ? super Double, ? extends R> r7) {
        Intrinsics.checkNotNullParameter(r7, "operation");
        double[] r0 = this.content;
        int r5 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r5) goto L5;
        double r2 = r0[r1];
        R r8 = r6;
        r6 = (R) r7.invoke(Integer.valueOf(r1), r8, Double.valueOf(r2));
        r1 = r1 + 1;
        goto L3
    L5:
        return r6;
    }

    public final <R> R foldRight(R r4, Function2<? super Double, ? super R, ? extends R> r5) {
        Intrinsics.checkNotNullParameter(r5, "operation");
        double[] r0 = this.content;
        int r3 = this._size;
    L3:
        r3 = r3 - 1;
        if ((-1) >= r3) goto L6;
        r4 = (R) r5.invoke(Double.valueOf(r0[r3]), r4);
        goto L3
    L6:
        return r4;
    }

    public final <R> R foldRightIndexed(R r5, Function3<? super Integer, ? super Double, ? super R, ? extends R> r6) {
        Intrinsics.checkNotNullParameter(r6, "operation");
        double[] r0 = this.content;
        int r4 = this._size;
    L3:
        r4 = r4 - 1;
        if ((-1) >= r4) goto L6;
        r5 = (R) r6.invoke(Integer.valueOf(r4), Double.valueOf(r0[r4]), r5);
        goto L3
    L6:
        return r5;
    }

    public final int indexOf(double r5) {
        double[] r0 = this.content;
        int r4 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L8;
        if (r5 == r0[r1]) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    public final int indexOfFirst(Function1<? super Double, Boolean> r5) {
        Intrinsics.checkNotNullParameter(r5, "predicate");
        double[] r0 = this.content;
        int r4 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L8;
        if (((Boolean) r5.invoke(Double.valueOf(r0[r1]))).booleanValue() == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    public final int indexOfLast(Function1<? super Double, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "predicate");
        double[] r0 = this.content;
        int r3 = this._size;
    L3:
        r3 = r3 - 1;
        if ((-1) >= r3) goto L9;
        if (((Boolean) r4.invoke(Double.valueOf(r0[r3]))).booleanValue() == false) goto L3;
        return r3;
    L9:
        return -1;
    }

    public final double last() {
        if (this._size != 0) goto L6;
        RuntimeHelpersKt.throwNoSuchElementException("DoubleList is empty.");
    L6:
        return this.content[this._size - 1];
    }

    public final double last(Function1<? super Double, Boolean> r5) {
        Intrinsics.checkNotNullParameter(r5, "predicate");
        double[] r0 = this.content;
        int r4 = this._size;
    L3:
        r4 = r4 - 1;
        if ((-1) >= r4) goto L10;
        double r1 = r0[r4];
        if (((Boolean) r5.invoke(Double.valueOf(r1))).booleanValue() == false) goto L3;
        return r1;
    L10:
        throw new NoSuchElementException("DoubleList contains no element matching the predicate.");
    }

    public final int lastIndexOf(double r4) {
        double[] r0 = this.content;
        int r3 = this._size;
    L3:
        r3 = r3 - 1;
        if ((-1) >= r3) goto L9;
        if (r0[r3] != r4) goto L3;
        return r3;
    L9:
        return -1;
    }

    public static /* synthetic */ int binarySearch$default(DoubleList r0, int r1, int r2, int r3, int r4, Object r5) {
        if (r5 != null) goto L12;
        if ((r4 & 2) == 0) goto L7;
        r2 = 0;
    L7:
        if ((r4 & 4) == 0) goto L10;
        r3 = r0._size;
    L10:
        return r0.binarySearch(r1, r2, r3);
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: binarySearch");
    }

    public int hashCode() {
        double[] r0 = this.content;
        int r5 = this._size;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r5) goto L5;
        r2 = r2 + (Double.hashCode(r0[r1]) * 31);
        r1 = r1 + 1;
        goto L3
    L5:
        return r2;
    }

    public final String joinToString(CharSequence r6, CharSequence r7, CharSequence r8, int r9, Function1<? super Double, ? extends CharSequence> r10) {
        Intrinsics.checkNotNullParameter(r6, "separator");
        Intrinsics.checkNotNullParameter(r7, "prefix");
        Intrinsics.checkNotNullParameter(r8, "postfix");
        Intrinsics.checkNotNullParameter(r10, "transform");
        StringBuilder r1 = new StringBuilder();
        r1.append(r7);
        double[] r11 = this.content;
        int r5 = this._size;
        int r2 = 0;
    L3:
        if (r2 >= r5) goto L10;
        double r3 = r11[r2];
        if (r2 == r9) goto L6;
        if (r2 == 0) goto L9;
        r1.append(r6);
    L9:
        r1.append((CharSequence) r10.invoke(Double.valueOf(r3)));
        r2 = r2 + 1;
        goto L3
    L6:
        r1.append(r0);
    L11:
        String r12 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "toString(...)");
        return r12;
    L10:
        r1.append(r8);
        goto L11
    }

    public final String joinToString(CharSequence r7, CharSequence r8, CharSequence r9, Function1<? super Double, ? extends CharSequence> r10) {
        Intrinsics.checkNotNullParameter(r7, "separator");
        Intrinsics.checkNotNullParameter(r8, "prefix");
        Intrinsics.checkNotNullParameter(r9, "postfix");
        Intrinsics.checkNotNullParameter(r10, "transform");
        StringBuilder r1 = new StringBuilder();
        r1.append(r8);
        double[] r11 = this.content;
        int r6 = this._size;
        int r2 = 0;
    L3:
        if (r2 >= r6) goto L10;
        double r3 = r11[r2];
        if (r2 == (-1)) goto L6;
        if (r2 == 0) goto L9;
        r1.append(r7);
    L9:
        r1.append((CharSequence) r10.invoke(Double.valueOf(r3)));
        r2 = r2 + 1;
        goto L3
    L6:
        r1.append(r0);
    L11:
        String r12 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "toString(...)");
        return r12;
    L10:
        r1.append(r9);
        goto L11
    }

    public final String joinToString(CharSequence r8, CharSequence r9, Function1<? super Double, ? extends CharSequence> r10) {
        Intrinsics.checkNotNullParameter(r8, "separator");
        Intrinsics.checkNotNullParameter(r9, "prefix");
        Intrinsics.checkNotNullParameter(r10, "transform");
        StringBuilder r2 = new StringBuilder();
        r2.append(r9);
        double[] r11 = this.content;
        int r7 = this._size;
        int r3 = 0;
    L3:
        if (r3 >= r7) goto L10;
        double r4 = r11[r3];
        if (r3 == (-1)) goto L6;
        if (r3 == 0) goto L9;
        r2.append(r8);
    L9:
        r2.append((CharSequence) r10.invoke(Double.valueOf(r4)));
        r3 = r3 + 1;
        goto L3
    L6:
        r2.append(r1);
    L11:
        String r12 = r2.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "toString(...)");
        return r12;
    L10:
        r2.append(r0);
        goto L11
    }

    public final String joinToString(CharSequence r9, Function1<? super Double, ? extends CharSequence> r10) {
        Intrinsics.checkNotNullParameter(r9, "separator");
        Intrinsics.checkNotNullParameter(r10, "transform");
        StringBuilder r3 = new StringBuilder();
        r3.append("");
        double[] r1 = this.content;
        int r8 = this._size;
        int r4 = 0;
    L3:
        if (r4 >= r8) goto L10;
        double r5 = r1[r4];
        if (r4 == (-1)) goto L6;
        if (r4 == 0) goto L9;
        r3.append(r9);
    L9:
        r3.append((CharSequence) r10.invoke(Double.valueOf(r5)));
        r4 = r4 + 1;
        goto L3
    L6:
        r3.append(r2);
    L11:
        String r11 = r3.toString();
        Intrinsics.checkNotNullExpressionValue(r11, "toString(...)");
        return r11;
    L10:
        r3.append(r0);
        goto L11
    }

    public final String joinToString(Function1<? super Double, ? extends CharSequence> r10) {
        Intrinsics.checkNotNullParameter(r10, "transform");
        StringBuilder r4 = new StringBuilder();
        r4.append("");
        double[] r2 = this.content;
        int r9 = this._size;
        int r5 = 0;
    L3:
        if (r5 >= r9) goto L10;
        double r6 = r2[r5];
        if (r5 == (-1)) goto L6;
        if (r5 == 0) goto L9;
        r4.append(r0);
    L9:
        r4.append((CharSequence) r10.invoke(Double.valueOf(r6)));
        r5 = r5 + 1;
        goto L3
    L6:
        r4.append(r3);
    L11:
        String r11 = r4.toString();
        Intrinsics.checkNotNullExpressionValue(r11, "toString(...)");
        return r11;
    L10:
        r4.append(r1);
        goto L11
    }
}
