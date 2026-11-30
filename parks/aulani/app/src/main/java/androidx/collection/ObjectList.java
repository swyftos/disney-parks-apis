package androidx.collection;

import androidx.autofill.HintConstants;
import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Iterator;
import java.util.List;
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

/* JADX INFO: compiled from: ObjectList.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0016\u001a\u00020\u0017J:\u0010\u0016\u001a\u00020\u00172!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH&J\u0016\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000J\u0019\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\u0010#J\u0014\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000$J\u0014\u0010!\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eJ\u0006\u0010%\u001a\u00020\u0004J:\u0010%\u001a\u00020\u00042!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0015\u0010&\u001a\u00028\u00002\b\b\u0001\u0010'\u001a\u00020\u0004¢\u0006\u0002\u0010(J>\u0010)\u001a\u00028\u00002\b\b\u0001\u0010'\u001a\u00020\u00042!\u0010*\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('\u0012\u0004\u0012\u00028\u00000\u0019H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\u000b\u0010.\u001a\u00028\u0000¢\u0006\u0002\u0010/J?\u0010.\u001a\u00028\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00100J\u0010\u00101\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0002\u0010/JA\u00101\u001a\u0004\u0018\u00018\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00100Jb\u00102\u001a\u0002H3\"\u0004\b\u0001\u001032\u0006\u00104\u001a\u0002H326\u00105\u001a2\u0012\u0013\u0012\u0011H3¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(7\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u0002H306H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u00108Jw\u00109\u001a\u0002H3\"\u0004\b\u0001\u001032\u0006\u00104\u001a\u0002H32K\u00105\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('\u0012\u0013\u0012\u0011H3¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(7\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u0002H30:H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010;Jb\u0010<\u001a\u0002H3\"\u0004\b\u0001\u001032\u0006\u00104\u001a\u0002H326\u00105\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u0011H3¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(7\u0012\u0004\u0012\u0002H306H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u00108Jw\u0010=\u001a\u0002H3\"\u0004\b\u0001\u001032\u0006\u00104\u001a\u0002H32K\u00105\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u0011H3¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(7\u0012\u0004\u0012\u0002H30:H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002¢\u0006\u0002\u0010;J:\u0010>\u001a\u00020?2!\u0010@\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020?0\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001JO\u0010A\u001a\u00020?26\u0010@\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020?06H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J:\u0010B\u001a\u00020?2!\u0010@\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020?0\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001JO\u0010C\u001a\u00020?26\u0010@\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b('\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020?06H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0018\u0010D\u001a\u00028\u00002\b\b\u0001\u0010'\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0002\u0010(J\b\u0010E\u001a\u00020\u0004H\u0016J\u0013\u0010F\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00028\u0000¢\u0006\u0002\u0010GJ:\u0010H\u001a\u00020\u00042!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J:\u0010I\u001a\u00020\u00042!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0006\u0010J\u001a\u00020\u0017J\u0006\u0010K\u001a\u00020\u0017JR\u0010L\u001a\u00020M2\b\b\u0002\u0010N\u001a\u00020O2\b\b\u0002\u0010P\u001a\u00020O2\b\b\u0002\u0010Q\u001a\u00020O2\b\b\u0002\u0010R\u001a\u00020\u00042\b\b\u0002\u0010S\u001a\u00020O2\u0016\b\u0002\u0010T\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020O\u0018\u00010\u0019H\u0007J\u000b\u0010U\u001a\u00028\u0000¢\u0006\u0002\u0010/J?\u0010U\u001a\u00028\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00100J\u0013\u0010V\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00028\u0000¢\u0006\u0002\u0010GJ\u0010\u0010W\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0002\u0010/JA\u0010W\u001a\u0004\u0018\u00018\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u00100J\u0006\u0010X\u001a\u00020\u0017J:\u0010Y\u001a\u00020\u00172!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bø\u0001\u0000\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001J\u0015\u0010Z\u001a\u00020?2\u0006\u0010'\u001a\u00020\u0004H\u0000¢\u0006\u0002\b[J\b\u0010\\\u001a\u00020MH\u0016R\u0018\u0010\u0006\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\n8\u0000@\u0000X\u0081\u000e¢\u0006\n\n\u0002\u0010\f\u0012\u0004\b\u000b\u0010\bR\u0012\u0010\r\u001a\u00020\u000e8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u00048Ç\u0002¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013\u0082\u0001\u0001]\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006^"}, d2 = {"Landroidx/collection/ObjectList;", "E", "", "initialCapacity", "", "(I)V", "_size", "get_size$annotations", "()V", "content", "", "getContent$annotations", "[Ljava/lang/Object;", "indices", "Lkotlin/ranges/IntRange;", "getIndices", "()Lkotlin/ranges/IntRange;", "lastIndex", "getLastIndex", "()I", "size", "getSize", "any", "", "predicate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "element", "asList", "", "contains", "(Ljava/lang/Object;)Z", "containsAll", "elements", "([Ljava/lang/Object;)Z", "", "count", "elementAt", "index", "(I)Ljava/lang/Object;", "elementAtOrElse", "defaultValue", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "equals", "other", "first", "()Ljava/lang/Object;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "firstOrNull", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "acc", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "foldIndexed", "Lkotlin/Function3;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "foldRight", "foldRightIndexed", "forEach", "", "block", "forEachIndexed", "forEachReversed", "forEachReversedIndexed", "get", "hashCode", "indexOf", "(Ljava/lang/Object;)I", "indexOfFirst", "indexOfLast", "isEmpty", "isNotEmpty", "joinToString", "", "separator", "", "prefix", "postfix", "limit", "truncated", "transform", "last", "lastIndexOf", "lastOrNull", "none", "reversedAny", "throwIndexOutOfBoundsExclusiveException", "throwIndexOutOfBoundsExclusiveException$collection", "toString", "Landroidx/collection/MutableObjectList;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ObjectList<E> {
    public int _size;
    public Object[] content;

    public /* synthetic */ ObjectList(int r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static /* synthetic */ void getContent$annotations() {
    }

    public static /* synthetic */ void get_size$annotations() {
    }

    public abstract List<E> asList();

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

    private ObjectList(int r1) {
        if (r1 != 0) goto L5;
        Object[] r2 = ObjectListKt.access$getEmptyArray$p();
    L6:
        this.content = r2;
        return;
    L5:
        r2 = new Object[r1];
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

    public final boolean none() {
        return isEmpty();
    }

    public final boolean any() {
        return isNotEmpty();
    }

    public final boolean contains(E r1) {
        if (indexOf(r1) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean containsAll(E[] r5) {
        Intrinsics.checkNotNullParameter(r5, "elements");
        int r0 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        if (contains(r5[r2]) == false) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    public final boolean containsAll(List<? extends E> r5) {
        Intrinsics.checkNotNullParameter(r5, "elements");
        int r0 = r5.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        if (contains(r5.get(r2)) == false) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    public final int count() {
        return this._size;
    }

    public final E first() {
        if (isEmpty() == false) goto L6;
        RuntimeHelpersKt.throwNoSuchElementException("ObjectList is empty.");
    L6:
        return (E) this.content[0];
    }

    public final E firstOrNull() {
        if (isEmpty() == false) goto L7;
        return null;
    L7:
        return get(0);
    }

    public final void forEach(Function1<? super E, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "block");
        Object[] r0 = this.content;
        int r3 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L5;
        r4.invoke(r0[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void forEachIndexed(Function2<? super Integer, ? super E, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "block");
        Object[] r0 = this.content;
        int r4 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L5;
        r5.invoke(Integer.valueOf(r1), r0[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void forEachReversed(Function1<? super E, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "block");
        Object[] r0 = this.content;
        int r2 = this._size;
    L3:
        r2 = r2 - 1;
        if ((-1) >= r2) goto L6;
        r3.invoke(r0[r2]);
        goto L3
    }

    public final void forEachReversedIndexed(Function2<? super Integer, ? super E, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "block");
        Object[] r0 = this.content;
        int r3 = this._size;
    L3:
        r3 = r3 - 1;
        if ((-1) >= r3) goto L6;
        r4.invoke(Integer.valueOf(r3), r0[r3]);
        goto L3
    }

    public final E get(int r2) {
        if (r2 >= 0) goto L4;
    L6:
        throwIndexOutOfBoundsExclusiveException$collection(r2);
    L8:
        return (E) this.content[r2];
    L4:
        if (r2 >= this._size) goto L6;
        goto L6
    }

    public final E elementAt(int r2) {
        if (r2 >= 0) goto L4;
    L6:
        throwIndexOutOfBoundsExclusiveException$collection(r2);
    L8:
        return (E) this.content[r2];
    L4:
        if (r2 >= this._size) goto L6;
        goto L6
    }

    public final void throwIndexOutOfBoundsExclusiveException$collection(int r3) {
        RuntimeHelpersKt.throwIndexOutOfBoundsException("Index " + r3 + " must be in 0.." + (this._size - 1));
    }

    public final E elementAtOrElse(int r2, Function1<? super Integer, ? extends E> r3) {
        Intrinsics.checkNotNullParameter(r3, "defaultValue");
        if (r2 < 0) goto L9;
        if (r2 >= this._size) goto L9;
        return (E) this.content[r2];
    L9:
        return (E) r3.invoke(Integer.valueOf(r2));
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

    public final E last() {
        if (isEmpty() == false) goto L6;
        RuntimeHelpersKt.throwNoSuchElementException("ObjectList is empty.");
    L6:
        return (E) this.content[this._size - 1];
    }

    public final E lastOrNull() {
        if (isEmpty() == false) goto L7;
        return null;
    L7:
        return (E) this.content[this._size - 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String joinToString$default(ObjectList r1, CharSequence r2, CharSequence r3, CharSequence r4, int r5, CharSequence r6, Function1 r7, int r8, Object r9) {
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

    public final String joinToString(CharSequence r4, CharSequence r5, CharSequence r6, int r7, CharSequence r8, Function1<? super E, ? extends CharSequence> r9) {
        Intrinsics.checkNotNullParameter(r4, "separator");
        Intrinsics.checkNotNullParameter(r5, "prefix");
        Intrinsics.checkNotNullParameter(r6, "postfix");
        Intrinsics.checkNotNullParameter(r8, "truncated");
        StringBuilder r0 = new StringBuilder();
        r0.append(r5);
        Object[] r10 = this.content;
        int r3 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L13;
        Object r2 = r10[r1];
        if (r1 == r7) goto L6;
        if (r1 == 0) goto L9;
        r0.append(r4);
    L9:
        if (r9 != null) goto L11;
        r0.append(r2);
    L12:
        r1 = r1 + 1;
        goto L3
    L11:
        r0.append((CharSequence) r9.invoke(r2));
        goto L12
    L6:
        r0.append(r8);
    L14:
        String r11 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r11, "toString(...)");
        return r11;
    L13:
        r0.append(r6);
        goto L14
    }

    public boolean equals(Object r6) {
        if ((r6 instanceof ObjectList) == false) goto L16;
        ObjectList r7 = (ObjectList) r6;
        int r0 = r7._size;
        int r2 = this._size;
        if (r0 != r2) goto L16;
        Object[] r5 = this.content;
        Object[] r8 = r7.content;
        IntRange r1 = RangesKt.until(0, r2);
        int r3 = r1.getFirst();
        int r4 = r1.getLast();
        if (r3 <= r4) goto L10;
        return true;
    L10:
        if (Intrinsics.areEqual(r5[r3], r8[r3]) == false) goto L11;
        if (r3 == r4) goto L19;
        r3 = r3 + 1;
        goto L10
    L19:
        return true;
    L11:
        return false;
    L16:
        return false;
    }

    public String toString() {
        return joinToString$default(this, null, "[", "]", 0, null, new AnonymousClass1(this), 25, null);
    }

    public final boolean any(Function1<? super E, Boolean> r5) {
        Intrinsics.checkNotNullParameter(r5, "predicate");
        Object[] r0 = this.content;
        int r4 = this._size;
        int r2 = 0;
    L3:
        if (r2 >= r4) goto L9;
        if (((Boolean) r5.invoke(r0[r2])).booleanValue() == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public final boolean reversedAny(Function1<? super E, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "predicate");
        Object[] r0 = this.content;
        int r3 = this._size - 1;
    L4:
        if ((-1) >= r3) goto L9;
        if (((Boolean) r4.invoke(r0[r3])).booleanValue() == true) goto L7;
        r3 = r3 - 1;
        goto L4
    L7:
        return true;
    L9:
        return false;
    }

    public final boolean containsAll(Iterable<? extends E> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        Iterator<? extends E> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (contains(r3.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean containsAll(ObjectList<E> r5) {
        Intrinsics.checkNotNullParameter(r5, "elements");
        Object[] r0 = r5.content;
        int r6 = r5._size;
        int r2 = 0;
    L3:
        if (r2 >= r6) goto L8;
        if (contains(r0[r2]) == false) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    public final int count(Function1<? super E, Boolean> r5) {
        Intrinsics.checkNotNullParameter(r5, "predicate");
        Object[] r0 = this.content;
        int r4 = this._size;
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r4) goto L8;
        if (((Boolean) r5.invoke(r0[r1])).booleanValue() == false) goto L7;
        r2 = r2 + 1;
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        return r2;
    }

    public final E first(Function1<? super E, Boolean> r5) {
        Intrinsics.checkNotNullParameter(r5, "predicate");
        Object[] r0 = this.content;
        int r4 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L9;
        E r2 = (E) r0[r1];
        if (((Boolean) r5.invoke(r2)).booleanValue() == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L9:
        throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
    }

    public final E firstOrNull(Function1<? super E, Boolean> r5) {
        Intrinsics.checkNotNullParameter(r5, "predicate");
        Object[] r0 = this.content;
        int r4 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L8;
        E r2 = (E) r0[r1];
        if (((Boolean) r5.invoke(r2)).booleanValue() == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L8:
        return null;
    }

    public final <R> R fold(R r4, Function2<? super R, ? super E, ? extends R> r5) {
        Intrinsics.checkNotNullParameter(r5, "operation");
        Object[] r0 = this.content;
        int r3 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L5;
        R r6 = r4;
        r4 = (R) r5.invoke(r6, r0[r1]);
        r1 = r1 + 1;
        goto L3
    L5:
        return r4;
    }

    public final <R> R foldIndexed(R r5, Function3<? super Integer, ? super R, ? super E, ? extends R> r6) {
        Intrinsics.checkNotNullParameter(r6, "operation");
        Object[] r0 = this.content;
        int r4 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L5;
        Object r2 = r0[r1];
        r5 = (R) r6.invoke(Integer.valueOf(r1), r5, r2);
        r1 = r1 + 1;
        goto L3
    L5:
        return r5;
    }

    public final <R> R foldRight(R r3, Function2<? super E, ? super R, ? extends R> r4) {
        Intrinsics.checkNotNullParameter(r4, "operation");
        Object[] r0 = this.content;
        int r2 = this._size;
    L3:
        r2 = r2 - 1;
        if ((-1) >= r2) goto L6;
        r3 = (R) r4.invoke(r0[r2], r3);
        goto L3
    L6:
        return r3;
    }

    public final <R> R foldRightIndexed(R r4, Function3<? super Integer, ? super E, ? super R, ? extends R> r5) {
        Intrinsics.checkNotNullParameter(r5, "operation");
        Object[] r0 = this.content;
        int r3 = this._size;
    L3:
        r3 = r3 - 1;
        if ((-1) >= r3) goto L6;
        r4 = (R) r5.invoke(Integer.valueOf(r3), r0[r3], r4);
        goto L3
    L6:
        return r4;
    }

    public final int indexOf(E r4) {
        int r0 = 0;
        if (r4 != null) goto L10;
        Object[] r5 = this.content;
        int r3 = this._size;
    L5:
        if (r0 >= r3) goto L16;
        if (r5[r0] == null) goto L8;
        r0 = r0 + 1;
        goto L5
    L8:
        return r0;
    L16:
        return -1;
    L10:
        Object[] r1 = this.content;
        int r6 = this._size;
    L11:
        if (r0 >= r6) goto L22;
        if (r4.equals(r1[r0]) == true) goto L14;
        r0 = r0 + 1;
        goto L11
    L14:
        return r0;
    L22:
        return -1;
    }

    public final int indexOfFirst(Function1<? super E, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "predicate");
        Object[] r0 = this.content;
        int r3 = this._size;
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L8;
        if (((Boolean) r4.invoke(r0[r1])).booleanValue() == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    public final int indexOfLast(Function1<? super E, Boolean> r3) {
        Intrinsics.checkNotNullParameter(r3, "predicate");
        Object[] r0 = this.content;
        int r2 = this._size;
    L3:
        r2 = r2 - 1;
        if ((-1) >= r2) goto L9;
        if (((Boolean) r3.invoke(r0[r2])).booleanValue() == false) goto L3;
        return r2;
    L9:
        return -1;
    }

    public final E last(Function1<? super E, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "predicate");
        Object[] r0 = this.content;
        int r3 = this._size;
    L3:
        r3 = r3 - 1;
        if ((-1) >= r3) goto L10;
        E r1 = (E) r0[r3];
        if (((Boolean) r4.invoke(r1)).booleanValue() == false) goto L3;
        return r1;
    L10:
        throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
    }

    public final E lastOrNull(Function1<? super E, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "predicate");
        Object[] r0 = this.content;
        int r3 = this._size;
    L3:
        r3 = r3 - 1;
        if ((-1) >= r3) goto L9;
        E r1 = (E) r0[r3];
        if (((Boolean) r4.invoke(r1)).booleanValue() == false) goto L3;
        return r1;
    L9:
        return null;
    }

    public final int lastIndexOf(E r4) {
        if (r4 != null) goto L10;
        Object[] r5 = this.content;
        int r3 = this._size - 1;
    L5:
        if ((-1) >= r3) goto L16;
        if (r5[r3] == null) goto L8;
        r3 = r3 - 1;
        goto L5
    L8:
        return r3;
    L16:
        return -1;
    L10:
        Object[] r1 = this.content;
        int r6 = this._size - 1;
    L11:
        if ((-1) >= r6) goto L16;
        if (r4.equals(r1[r6]) == true) goto L14;
        r6 = r6 - 1;
        goto L11
    L14:
        return r6;
    }

    public int hashCode() {
        Object[] r0 = this.content;
        int r5 = this._size;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r5) goto L9;
        Object r4 = r0[r2];
        if (r4 == null) goto L7;
        int r6 = r4.hashCode();
    L8:
        r3 = r3 + (r6 * 31);
        r2 = r2 + 1;
        goto L3
    L7:
        r6 = 0;
        goto L8
    L9:
        return r3;
    }
}
