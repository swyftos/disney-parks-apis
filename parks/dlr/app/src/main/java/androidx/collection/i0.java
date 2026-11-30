package androidx.collection;

import androidx.core.app.NotificationCompat;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u0015\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\tJ\u0017\u0010\u0017\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u000b2\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\rJ\"\u0010\u001c\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u0013¨\u0006\u001f"}, d2 = {"Landroidx/collection/i0;", "Landroidx/collection/p;", "", "initialCapacity", "<init>", "(I)V", "element", "", "k", "(I)Z", "index", "", "j", "(II)V", "", "elements", "l", "(I[I)Z", "m", "()V", "capacity", "n", "o", "p", "(I)I", "start", "end", "q", "r", "(II)I", "s", "collection"}, k = 1, mv = {1, NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntList.kt\nandroidx/collection/MutableIntList\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,968:1\n556#1:970\n363#2:969\n70#2:971\n237#2,6:974\n70#2:980\n70#2:981\n70#2:988\n13330#3,2:972\n1663#3,6:982\n*S KotlinDebug\n*F\n+ 1 IntList.kt\nandroidx/collection/MutableIntList\n*L\n692#1:970\n628#1:969\n749#1:971\n762#1:974,6\n776#1:980\n822#1:981\n839#1:988\n757#1:972,2\n824#1:982,6\n*E\n"})
public final class i0 extends p {
    public i0(int i6) {
        super(i6, null);
    }

    public final void j(int index, int element) {
        if (index < 0 || index > this._size) {
            y.d.c("Index must be between 0 and size");
        }
        n(this._size + 1);
        int[] iArr = this.content;
        int i6 = this._size;
        if (index != i6) {
            ArraysKt.copyInto(iArr, iArr, index + 1, index, i6);
        }
        iArr[index] = element;
        this._size++;
    }

    public final boolean k(int element) {
        n(this._size + 1);
        int[] iArr = this.content;
        int i6 = this._size;
        iArr[i6] = element;
        this._size = i6 + 1;
        return true;
    }

    public final boolean l(int index, @NotNull int[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (index < 0 || index > this._size) {
            y.d.c("");
        }
        if (elements.length == 0) {
            return false;
        }
        n(this._size + elements.length);
        int[] iArr = this.content;
        int i6 = this._size;
        if (index != i6) {
            ArraysKt.copyInto(iArr, iArr, elements.length + index, index, i6);
        }
        ArraysKt.copyInto$default(elements, iArr, index, 0, 0, 12, (Object) null);
        this._size += elements.length;
        return true;
    }

    public final void m() {
        this._size = 0;
    }

    public final void n(int capacity) {
        int[] iArr = this.content;
        if (iArr.length < capacity) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(capacity, (iArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.content = iArrCopyOf;
        }
    }

    public final boolean o(int element) {
        int iF = f(element);
        if (iF < 0) {
            return false;
        }
        p(iF);
        return true;
    }

    public final int p(int index) {
        if (index < 0 || index >= this._size) {
            y.d.c("Index must be between 0 and size");
        }
        int[] iArr = this.content;
        int i6 = iArr[index];
        int i7 = this._size;
        if (index != i7 - 1) {
            ArraysKt.copyInto(iArr, iArr, index, index + 1, i7);
        }
        this._size--;
        return i6;
    }

    public final void q(int start, int end) {
        int i6;
        if (start < 0 || start > (i6 = this._size) || end < 0 || end > i6) {
            y.d.c("Index must be between 0 and size");
        }
        if (end < start) {
            y.d.a("The end index must be < start index");
        }
        if (end != start) {
            int i7 = this._size;
            if (end < i7) {
                int[] iArr = this.content;
                ArraysKt.copyInto(iArr, iArr, start, end, i7);
            }
            this._size -= end - start;
        }
    }

    public final int r(int index, int element) {
        if (index < 0 || index >= this._size) {
            y.d.c("Index must be between 0 and size");
        }
        int[] iArr = this.content;
        int i6 = iArr[index];
        iArr[index] = element;
        return i6;
    }

    public final void s() {
        int i6 = this._size;
        if (i6 == 0) {
            return;
        }
        ArraysKt.sort(this.content, 0, i6);
    }

    public /* synthetic */ i0(int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 16 : i6);
    }
}
