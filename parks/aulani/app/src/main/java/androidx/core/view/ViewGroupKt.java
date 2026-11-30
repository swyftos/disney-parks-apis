package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import androidx.autofill.HintConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: ViewGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\u0002\u001a\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\b\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0001H\u0086\n\u001a\u0015\u0010\n\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0001H\u0086\n\u001a\r\u0010\u000e\u001a\u00020\u0006*\u00020\u0002H\u0086\b\u001a\r\u0010\u000f\u001a\u00020\u0006*\u00020\u0002H\u0086\b\u001a0\u0010\u0010\u001a\u00020\t*\u00020\u00022!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\t0\u0012H\u0086\b\u001aE\u0010\u0015\u001a\u00020\t*\u00020\u000226\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\t0\u0016H\u0086\b\u001a\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001c*\u00020\u0002H\u0086\u0002\u001a\u0017\u0010#\u001a\u00020\t*\u00020$2\b\b\u0001\u0010\u000b\u001a\u00020\u0004H\u0086\b\u001a5\u0010%\u001a\u00020\t*\u00020$2\b\b\u0003\u0010&\u001a\u00020\u00042\b\b\u0003\u0010'\u001a\u00020\u00042\b\b\u0003\u0010(\u001a\u00020\u00042\b\b\u0003\u0010)\u001a\u00020\u0004H\u0086\b\u001a5\u0010*\u001a\u00020\t*\u00020$2\b\b\u0003\u0010+\u001a\u00020\u00042\b\b\u0003\u0010'\u001a\u00020\u00042\b\b\u0003\u0010,\u001a\u00020\u00042\b\b\u0003\u0010)\u001a\u00020\u0004H\u0086\b\"\u0016\u0010\u000b\u001a\u00020\u0004*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0016\u0010\u0017\u001a\u00020\u0018*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\"\u001b\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u001e*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u001e*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006-"}, d2 = {"get", "Landroid/view/View;", "Landroid/view/ViewGroup;", "index", "", "contains", "", "view", "plusAssign", "", "minusAssign", "size", "getSize", "(Landroid/view/ViewGroup;)I", "isEmpty", "isNotEmpty", "forEach", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "forEachIndexed", "Lkotlin/Function2;", "indices", "Lkotlin/ranges/IntRange;", "getIndices", "(Landroid/view/ViewGroup;)Lkotlin/ranges/IntRange;", "iterator", "", "children", "Lkotlin/sequences/Sequence;", "getChildren", "(Landroid/view/ViewGroup;)Lkotlin/sequences/Sequence;", "descendants", "getDescendants", "setMargins", "Landroid/view/ViewGroup$MarginLayoutParams;", "updateMargins", "left", "top", "right", "bottom", "updateMarginsRelative", "start", "end", "core-ktx_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewGroupKt {

    /* JADX INFO: renamed from: androidx.core.view.ViewGroupKt$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: ViewGroup.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0005\u001a\u00020\u0006H\u0096\u0002J\t\u0010\u0007\u001a\u00020\u0002H\u0096\u0002J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"androidx/core/view/ViewGroupKt$iterator$1", "", "Landroid/view/View;", "index", "", "hasNext", "", "next", "remove", "", "core-ktx_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<View>, KMutableIterator {
        final /* synthetic */ ViewGroup $this_iterator;
        private int index;

        AnonymousClass1(ViewGroup r1) {
            this.$this_iterator = r1;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ View next() {
            return next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.index >= this.$this_iterator.getChildCount()) goto L6;
            return true;
        L6:
            return false;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public View next() {
            ViewGroup r0 = this.$this_iterator;
            int r1 = this.index;
            this.index = r1 + 1;
            View r3 = r0.getChildAt(r1);
            if (r3 == null) goto L6;
            return r3;
        L6:
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup r0 = this.$this_iterator;
            int r1 = this.index - 1;
            this.index = r1;
            r0.removeViewAt(r1);
        }
    }

    public static final View get(ViewGroup r3, int r4) {
        View r0 = r3.getChildAt(r4);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IndexOutOfBoundsException("Index: " + r4 + ", Size: " + r3.getChildCount());
    }

    public static final boolean contains(ViewGroup r0, View r1) {
        if (r0.indexOfChild(r1) == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public static final void plusAssign(ViewGroup r0, View r1) {
        r0.addView(r1);
    }

    public static final void minusAssign(ViewGroup r0, View r1) {
        r0.removeView(r1);
    }

    public static final int getSize(ViewGroup r0) {
        return r0.getChildCount();
    }

    public static final boolean isEmpty(ViewGroup r0) {
        if (r0.getChildCount() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final boolean isNotEmpty(ViewGroup r0) {
        if (r0.getChildCount() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static final void forEach(ViewGroup r3, Function1<? super View, Unit> r4) {
        int r0 = r3.getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r4.invoke(r3.getChildAt(r1));
        r1 = r1 + 1;
        goto L3
    }

    public static final void forEachIndexed(ViewGroup r4, Function2<? super Integer, ? super View, Unit> r5) {
        int r0 = r4.getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r5.invoke(Integer.valueOf(r1), r4.getChildAt(r1));
        r1 = r1 + 1;
        goto L3
    }

    public static final IntRange getIndices(ViewGroup r1) {
        return RangesKt.until(0, r1.getChildCount());
    }

    public static final Iterator<View> iterator(ViewGroup r1) {
        return new AnonymousClass1(r1);
    }

    public static final Sequence<View> getChildren(final ViewGroup r1) {
        return new ViewGroupKt$children$1(r1);
    }

    public static final Sequence<View> getDescendants(final ViewGroup r1) {
        return new ViewGroupKt$special$$inlined$Sequence$1(r1);
    }

    public static final void setMargins(ViewGroup.MarginLayoutParams r0, int r1) {
        r0.setMargins(r1, r1, r1, r1);
    }

    public static /* synthetic */ void updateMargins$default(ViewGroup.MarginLayoutParams r0, int r1, int r2, int r3, int r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.leftMargin;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.topMargin;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.rightMargin;
    L12:
        if ((r5 & 8) == 0) goto L14;
        r4 = r0.bottomMargin;
    L14:
        r0.setMargins(r1, r2, r3, r4);
    }

    public static final void updateMargins(ViewGroup.MarginLayoutParams r0, int r1, int r2, int r3, int r4) {
        r0.setMargins(r1, r2, r3, r4);
    }

    public static /* synthetic */ void updateMarginsRelative$default(ViewGroup.MarginLayoutParams r0, int r1, int r2, int r3, int r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.getMarginStart();
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.topMargin;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.getMarginEnd();
    L12:
        if ((r5 & 8) == 0) goto L14;
        r4 = r0.bottomMargin;
    L14:
        r0.setMarginStart(r1);
        r0.topMargin = r2;
        r0.setMarginEnd(r3);
        r0.bottomMargin = r4;
    }

    public static final void updateMarginsRelative(ViewGroup.MarginLayoutParams r0, int r1, int r2, int r3, int r4) {
        r0.setMarginStart(r1);
        r0.topMargin = r2;
        r0.setMarginEnd(r3);
        r0.bottomMargin = r4;
    }
}
