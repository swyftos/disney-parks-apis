package kotlin;

import androidx.compose.ui.window.q;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.d;
import x3.j;
import x3.n;
import x3.p;
import x3.t;

/* JADX INFO: renamed from: c1.h2, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R)\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lc1/h2;", "Landroidx/compose/ui/window/q;", "Lx3/j;", "contentOffset", "Lx3/d;", "density", "Lkotlin/Function2;", "Lx3/p;", "", "onPositionCalculated", "<init>", "(JLx3/d;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "anchorBounds", "Lx3/r;", "windowSize", "Lx3/t;", "layoutDirection", "popupContentSize", "Lx3/n;", "a", "(Lx3/p;JLx3/t;J)J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getContentOffset-RKDOV3M", "()J", "b", "Lx3/d;", "getDensity", "()Lx3/d;", "c", "Lkotlin/jvm/functions/Function2;", "getOnPositionCalculated", "()Lkotlin/jvm/functions/Function2;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material/DropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,386:1\n1#2:387\n54#3:388\n54#3:390\n54#3:392\n54#3:395\n59#3:398\n59#3:400\n59#3:402\n59#3:405\n54#3:408\n59#3:410\n85#4:389\n85#4:391\n85#4:393\n85#4:396\n90#4:399\n90#4:401\n90#4:403\n90#4:406\n85#4:409\n90#4:411\n80#4:413\n183#5:394\n184#5:397\n183#5:404\n184#5:407\n32#6:412\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material/DropdownMenuPositionProvider\n*L\n336#1:388\n337#1:390\n355#1:392\n359#1:395\n364#1:398\n365#1:400\n366#1:402\n376#1:405\n381#1:408\n381#1:410\n336#1:389\n337#1:391\n355#1:393\n359#1:396\n364#1:399\n365#1:401\n366#1:403\n376#1:406\n381#1:409\n381#1:411\n383#1:413\n359#1:394\n359#1:397\n374#1:404\n374#1:407\n383#1:412\n*E\n"})
public final /* data */ class DropdownMenuPositionProvider implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long contentOffset;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final d density;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final Function2<p, p, Unit> onPositionCalculated;

    public /* synthetic */ DropdownMenuPositionProvider(long j6, d dVar, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, dVar, function2);
    }

    @Override // androidx.compose.ui.window.q
    public long a(@NotNull p anchorBounds, long windowSize, @NotNull t layoutDirection, long popupContentSize) {
        Sequence sequenceSequenceOf;
        Object obj;
        Object next;
        int iR1 = this.density.r1(i4.n());
        int iR2 = this.density.r1(j.e(this.contentOffset));
        t tVar = t.Ltr;
        int i6 = iR2 * (layoutDirection == tVar ? 1 : -1);
        int iR3 = this.density.r1(j.f(this.contentOffset));
        int left = anchorBounds.getLeft() + i6;
        int i7 = (int) (popupContentSize >> 32);
        int right = (anchorBounds.getRight() - i7) + i6;
        int i8 = (int) (windowSize >> 32);
        int i9 = i8 - i7;
        if (layoutDirection == tVar) {
            Integer numValueOf = Integer.valueOf(left);
            Integer numValueOf2 = Integer.valueOf(right);
            if (anchorBounds.getLeft() < 0) {
                i9 = 0;
            }
            sequenceSequenceOf = SequencesKt.sequenceOf(new Integer[]{numValueOf, numValueOf2, Integer.valueOf(i9)});
        } else {
            Integer numValueOf3 = Integer.valueOf(right);
            Integer numValueOf4 = Integer.valueOf(left);
            if (anchorBounds.getRight() <= i8) {
                i9 = 0;
            }
            sequenceSequenceOf = SequencesKt.sequenceOf(new Integer[]{numValueOf3, numValueOf4, Integer.valueOf(i9)});
        }
        Iterator it = sequenceSequenceOf.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iIntValue = ((Number) next).intValue();
            if (iIntValue >= 0 && iIntValue + i7 <= i8) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            right = num.intValue();
        }
        int iMax = Math.max(anchorBounds.getBottom() + iR3, iR1);
        int i10 = (int) (popupContentSize & 4294967295L);
        int top = (anchorBounds.getTop() - i10) + iR3;
        int top2 = (anchorBounds.getTop() - (i10 / 2)) + iR3;
        int i11 = (int) (windowSize & 4294967295L);
        for (Object obj2 : SequencesKt.sequenceOf(new Integer[]{Integer.valueOf(iMax), Integer.valueOf(top), Integer.valueOf(top2), Integer.valueOf((i11 - i10) - iR1)})) {
            int iIntValue2 = ((Number) obj2).intValue();
            if (iIntValue2 >= iR1 && iIntValue2 + i10 <= i11 - iR1) {
                obj = obj2;
                break;
            }
        }
        Integer num2 = (Integer) obj;
        if (num2 != null) {
            top = num2.intValue();
        }
        this.onPositionCalculated.invoke(anchorBounds, new p(right, top, i7 + right, i10 + top));
        return n.d((((long) right) << 32) | (((long) top) & 4294967295L));
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) other;
        return j.d(this.contentOffset, dropdownMenuPositionProvider.contentOffset) && Intrinsics.areEqual(this.density, dropdownMenuPositionProvider.density) && Intrinsics.areEqual(this.onPositionCalculated, dropdownMenuPositionProvider.onPositionCalculated);
    }

    public int hashCode() {
        return (((j.g(this.contentOffset) * 31) + this.density.hashCode()) * 31) + this.onPositionCalculated.hashCode();
    }

    @NotNull
    public String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) j.h(this.contentOffset)) + ", density=" + this.density + ", onPositionCalculated=" + this.onPositionCalculated + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    private DropdownMenuPositionProvider(long j6, d dVar, Function2<? super p, ? super p, Unit> function2) {
        this.contentOffset = j6;
        this.density = dVar;
        this.onPositionCalculated = function2;
    }
}
