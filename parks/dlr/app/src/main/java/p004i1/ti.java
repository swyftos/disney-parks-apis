package p004i1;

import androidx.compose.ui.window.q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x3.n;
import x3.p;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0015J%\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0015J-\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Li1/ti;", "Landroidx/compose/ui/window/q;", "Li1/ii;", "type", "", "tooltipAnchorSpacing", "<init>", "(IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx3/p;", "anchorBounds", "Lx3/r;", "windowSize", "Lx3/t;", "layoutDirection", "popupContentSize", "Lx3/n;", "a", "(Lx3/p;JLx3/t;J)J", "f", "(Lx3/p;J)J", "g", "(Lx3/p;JJ)J", "b", "c", "h", "(Lx3/t;Lx3/p;JJ)J", "d", "I", "e", "()I", "getTooltipAnchorSpacing", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipPositionProviderImpl\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1654:1\n54#2:1655\n59#2:1657\n54#2:1661\n54#2:1663\n59#2:1665\n54#2:1669\n54#2:1671\n54#2:1673\n59#2:1675\n54#2:1679\n54#2:1681\n54#2:1683\n59#2:1685\n59#2:1687\n85#3:1656\n90#3:1658\n80#3:1660\n85#3:1662\n85#3:1664\n90#3:1666\n80#3:1668\n85#3:1670\n85#3:1672\n85#3:1674\n90#3:1676\n80#3:1678\n85#3:1680\n85#3:1682\n85#3:1684\n90#3:1686\n90#3:1688\n80#3:1690\n32#4:1659\n32#4:1667\n32#4:1677\n32#4:1689\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipPositionProviderImpl\n*L\n1027#1:1655\n1036#1:1657\n1051#1:1661\n1054#1:1663\n1058#1:1665\n1071#1:1669\n1077#1:1671\n1080#1:1673\n1086#1:1675\n1100#1:1679\n1106#1:1681\n1109#1:1683\n1116#1:1685\n1117#1:1687\n1027#1:1656\n1036#1:1658\n1037#1:1660\n1051#1:1662\n1054#1:1664\n1058#1:1666\n1059#1:1668\n1071#1:1670\n1077#1:1672\n1080#1:1674\n1086#1:1676\n1088#1:1678\n1100#1:1680\n1106#1:1682\n1109#1:1684\n1116#1:1686\n1117#1:1688\n1119#1:1690\n1037#1:1659\n1059#1:1667\n1088#1:1677\n1119#1:1689\n*E\n"})
final class ti implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int tooltipAnchorSpacing;

    public /* synthetic */ ti(int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, i7);
    }

    @Override // androidx.compose.ui.window.q
    public long a(@NotNull p anchorBounds, long windowSize, @NotNull t layoutDirection, long popupContentSize) {
        int i6 = this.type;
        ii.Companion companion = ii.INSTANCE;
        if (ii.h(i6, companion.d())) {
            return f(anchorBounds, popupContentSize);
        }
        if (ii.h(i6, companion.e())) {
            return g(anchorBounds, popupContentSize, windowSize);
        }
        if (ii.h(i6, companion.a())) {
            return b(anchorBounds, popupContentSize, windowSize);
        }
        if (ii.h(i6, companion.b())) {
            return c(anchorBounds, popupContentSize, windowSize);
        }
        if (ii.h(i6, companion.f())) {
            return h(layoutDirection, anchorBounds, popupContentSize, windowSize);
        }
        return ii.h(i6, companion.c()) ? d(layoutDirection, anchorBounds, popupContentSize, windowSize) : b(anchorBounds, popupContentSize, windowSize);
    }

    public final long b(@NotNull p anchorBounds, long popupContentSize, long windowSize) {
        int i6 = (int) (popupContentSize >> 32);
        int left = anchorBounds.getLeft() + ((anchorBounds.k() - i6) / 2);
        if (left < 0) {
            left = anchorBounds.getLeft();
        } else if (left + i6 > ((int) (windowSize >> 32))) {
            left = anchorBounds.getRight() - i6;
        }
        int top = (anchorBounds.getTop() - ((int) (popupContentSize & 4294967295L))) - this.tooltipAnchorSpacing;
        if (top < 0) {
            top = anchorBounds.getBottom() + this.tooltipAnchorSpacing;
        }
        return n.d((((long) left) << 32) | (((long) top) & 4294967295L));
    }

    public final long c(@NotNull p anchorBounds, long popupContentSize, long windowSize) {
        int i6 = (int) (popupContentSize >> 32);
        int left = anchorBounds.getLeft() + ((anchorBounds.k() - i6) / 2);
        if (left < 0) {
            left = anchorBounds.getLeft();
        } else if (left + i6 > ((int) (windowSize >> 32))) {
            left = anchorBounds.getRight() - i6;
        }
        int bottom = anchorBounds.getBottom() + this.tooltipAnchorSpacing;
        int i7 = (int) (popupContentSize & 4294967295L);
        if (bottom + i7 > ((int) (windowSize & 4294967295L))) {
            bottom = (anchorBounds.getTop() - i7) - this.tooltipAnchorSpacing;
        }
        return n.d((((long) left) << 32) | (((long) bottom) & 4294967295L));
    }

    public final long d(@NotNull t layoutDirection, @NotNull p anchorBounds, long popupContentSize, long windowSize) {
        return layoutDirection == t.Ltr ? g(anchorBounds, popupContentSize, windowSize) : f(anchorBounds, popupContentSize);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public final long f(@NotNull p anchorBounds, long popupContentSize) {
        int left = anchorBounds.getLeft() - (((int) (popupContentSize >> 32)) + this.tooltipAnchorSpacing);
        if (left < 0) {
            left = anchorBounds.getRight() + this.tooltipAnchorSpacing;
        }
        return n.d((((long) left) << 32) | (((long) (((anchorBounds.getTop() + anchorBounds.getBottom()) - ((int) (popupContentSize & 4294967295L))) / 2)) & 4294967295L));
    }

    public final long g(@NotNull p anchorBounds, long popupContentSize, long windowSize) {
        int right = anchorBounds.getRight() + this.tooltipAnchorSpacing;
        int i6 = (int) (popupContentSize >> 32);
        if (right + i6 > ((int) (windowSize >> 32))) {
            right = anchorBounds.getLeft() - (i6 + this.tooltipAnchorSpacing);
        }
        return n.d((((long) right) << 32) | (((long) (((anchorBounds.getTop() + anchorBounds.getBottom()) - ((int) (popupContentSize & 4294967295L))) / 2)) & 4294967295L));
    }

    public final long h(@NotNull t layoutDirection, @NotNull p anchorBounds, long popupContentSize, long windowSize) {
        return layoutDirection == t.Ltr ? f(anchorBounds, popupContentSize) : g(anchorBounds, popupContentSize, windowSize);
    }

    private ti(int i6, int i7) {
        this.type = i6;
        this.tooltipAnchorSpacing = i7;
    }
}
