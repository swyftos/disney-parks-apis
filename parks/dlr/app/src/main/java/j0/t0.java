package j0;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0095\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!J/\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(J=\u0010+\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020&2\u0006\u0010-\u001a\u00020\u0003¢\u0006\u0004\b.\u0010/J\u001d\u00102\u001a\u00020&2\u0006\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0007¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\u00020&2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0007¢\u0006\u0004\b7\u00108R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bE\u0010:\u001a\u0004\bF\u0010<R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010BR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010HR\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010:R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010:R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010>\u001a\u0004\bO\u0010@R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010M\u001a\u0004\bE\u0010RR\u001a\u0010\u001a\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010:\u001a\u0004\bS\u0010<R\u001a\u0010\u001b\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010:\u001a\u0004\bL\u0010<R\u0017\u0010U\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b2\u0010:\u001a\u0004\bT\u0010<R\u001a\u0010W\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010:\u001a\u0004\bP\u0010<R\u0016\u0010-\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010:R\u0016\u0010Y\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010:R\u0016\u0010Z\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010:R\u001a\u0010\\\u001a\u00020[8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010M\u001a\u0004\b9\u0010RR$\u0010^\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u00138\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b.\u0010M\u001a\u0004\bJ\u0010RR$\u0010)\u001a\u00020\u00032\u0006\u0010]\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b_\u0010:\u001a\u0004\bN\u0010<R$\u0010*\u001a\u00020\u00032\u0006\u0010]\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b`\u0010:\u001a\u0004\bI\u0010<R\"\u0010c\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\ba\u0010B\u001a\u0004\bG\u0010D\"\u0004\bA\u0010bR\u0018\u0010e\u001a\u00020\u0003*\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010dR\u0018\u0010U\u001a\u00020\u0003*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bX\u0010fR\u0014\u0010g\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010<¨\u0006h"}, d2 = {"Lj0/t0;", "Lj0/v;", "Lk0/j0;", "", "index", "", "key", "", "isVertical", "crossAxisSize", "mainAxisSpacing", "reverseLayout", "Lx3/t;", "layoutDirection", "beforeContentPadding", "afterContentPadding", "", "Landroidx/compose/ui/layout/v;", "placeables", "Lx3/n;", "visualOffset", "contentType", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "Lx3/b;", "constraints", "lane", "span", "<init>", "(ILjava/lang/Object;ZIIZLx3/t;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "m", "(I)Ljava/lang/Object;", "n", "(I)J", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "", "h", "(IIII)V", "row", "column", "u", "(IIIIII)V", "mainAxisLayoutSize", "v", "(I)V", "delta", "updateAnimations", "p", "(IZ)V", "Landroidx/compose/ui/layout/v$a;", "scope", "isLookingAhead", "t", "(Landroidx/compose/ui/layout/v$a;Z)V", "a", "I", "getIndex", "()I", "b", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "c", "Z", "f", "()Z", "d", "getCrossAxisSize", "e", "Lx3/t;", "g", "i", "Ljava/util/List;", "j", "J", "k", "getContentType", "l", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "()J", "o", "r", "mainAxisSize", "q", "mainAxisSizeWithSpacings", "s", "minMainAxisOffset", "maxMainAxisOffset", "Lx3/r;", "size", "value", "offset", "w", "x", "y", "(Z)V", "nonScrollableItem", "(J)I", "mainAxis", "(Landroidx/compose/ui/layout/v;)I", "placeablesCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridMeasuredItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredItem.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,259:1\n255#1:273\n255#1:276\n255#1:283\n35#2,5:260\n30#3:265\n30#3:267\n80#4:266\n80#4:268\n80#4:270\n80#4:272\n80#4:275\n80#4:278\n80#4:285\n80#4:287\n32#5:269\n32#5:271\n32#5:274\n32#5:277\n32#5:284\n32#5:286\n97#6,4:279\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasuredItem.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem\n*L\n173#1:273\n178#1:276\n224#1:283\n78#1:260,5\n87#1:265\n89#1:267\n87#1:266\n89#1:268\n150#1:270\n152#1:272\n173#1:275\n178#1:278\n224#1:285\n255#1:287\n150#1:269\n152#1:271\n173#1:274\n178#1:277\n224#1:284\n255#1:286\n186#1:279,4\n*E\n"})
public final class t0 implements v, p005k0.j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object key;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int crossAxisSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x3.t layoutDirection;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int beforeContentPadding;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<androidx.compose.ui.layout.v> placeables;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long visualOffset;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Object contentType;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final LazyLayoutItemAnimator<t0> animator;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final int lane;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int span;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSize;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSizeWithSpacings;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mainAxisLayoutSize;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int minMainAxisOffset;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private int maxMainAxisOffset;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final long size;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private long offset;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int row;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int column;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean nonScrollableItem;

    public /* synthetic */ t0(int i6, Object obj, boolean z5, int i7, int i8, boolean z6, x3.t tVar, int i9, int i10, List list, long j6, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j7, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, obj, z5, i7, i8, z6, tVar, i9, i10, list, j6, obj2, lazyLayoutItemAnimator, j7, i11, i12);
    }

    private final int q(long j6) {
        return getIsVertical() ? x3.n.j(j6) : x3.n.i(j6);
    }

    private final int s(androidx.compose.ui.layout.v vVar) {
        return getIsVertical() ? vVar.getHeight() : vVar.getWidth();
    }

    @Override // j0.v
    /* JADX INFO: renamed from: a, reason: from getter */
    public long getSize() {
        return this.size;
    }

    @Override // p005k0.j0
    public int b() {
        return this.placeables.size();
    }

    @Override // p005k0.j0
    public void c(boolean z5) {
        this.nonScrollableItem = z5;
    }

    @Override // p005k0.j0
    /* JADX INFO: renamed from: d, reason: from getter */
    public long getConstraints() {
        return this.constraints;
    }

    @Override // p005k0.j0
    /* JADX INFO: renamed from: e, reason: from getter */
    public boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    @Override // p005k0.j0
    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getIsVertical() {
        return this.isVertical;
    }

    @Override // j0.v
    /* JADX INFO: renamed from: g, reason: from getter */
    public int getColumn() {
        return this.column;
    }

    @Override // j0.v, p005k0.j0
    public int getIndex() {
        return this.index;
    }

    @Override // p005k0.j0
    @NotNull
    public Object getKey() {
        return this.key;
    }

    @Override // p005k0.j0
    public void h(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight) {
        u(mainAxisOffset, crossAxisOffset, layoutWidth, layoutHeight, -1, -1);
    }

    @Override // j0.v
    /* JADX INFO: renamed from: i, reason: from getter */
    public long getOffset() {
        return this.offset;
    }

    @Override // p005k0.j0
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getSpan() {
        return this.span;
    }

    @Override // j0.v
    /* JADX INFO: renamed from: k, reason: from getter */
    public int getRow() {
        return this.row;
    }

    @Override // p005k0.j0
    /* JADX INFO: renamed from: l, reason: from getter */
    public int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    @Override // p005k0.j0
    @Nullable
    public Object m(int index) {
        return this.placeables.get(index).g();
    }

    @Override // p005k0.j0
    public long n(int index) {
        return getOffset();
    }

    @Override // p005k0.j0
    /* JADX INFO: renamed from: o, reason: from getter */
    public int getLane() {
        return this.lane;
    }

    public final void p(int delta, boolean updateAnimations) {
        if (getNonScrollableItem()) {
            return;
        }
        long offset = getOffset();
        int i6 = getIsVertical() ? x3.n.i(offset) : x3.n.i(offset) + delta;
        boolean isVertical = getIsVertical();
        int iJ = x3.n.j(offset);
        if (isVertical) {
            iJ += delta;
        }
        this.offset = x3.n.d((((long) i6) << 32) | (((long) iJ) & 4294967295L));
        if (updateAnimations) {
            int iB = b();
            for (int i7 = 0; i7 < iB; i7++) {
                androidx.compose.foundation.lazy.layout.e eVarE = this.animator.e(getKey(), i7);
                if (eVarE != null) {
                    long rawOffset = eVarE.getRawOffset();
                    int i8 = getIsVertical() ? x3.n.i(rawOffset) : Integer.valueOf(x3.n.i(rawOffset) + delta).intValue();
                    boolean isVertical2 = getIsVertical();
                    int iJ2 = x3.n.j(rawOffset);
                    if (isVertical2) {
                        iJ2 = Integer.valueOf(iJ2 + delta).intValue();
                    }
                    eVarE.J(x3.n.d((((long) iJ2) & 4294967295L) | (((long) i8) << 32)));
                }
            }
        }
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getMainAxisSize() {
        return this.mainAxisSize;
    }

    public final void t(@NotNull androidx.compose.ui.layout.v.a scope, boolean isLookingAhead) {
        k2.c layer;
        androidx.compose.ui.layout.v.a aVar;
        int i6;
        int iJ;
        int i7 = 0;
        if (!(this.mainAxisLayoutSize != Integer.MIN_VALUE)) {
            g0.e.a("position() should be called first");
        }
        int iB = b();
        while (i7 < iB) {
            androidx.compose.ui.layout.v vVar = this.placeables.get(i7);
            int iS = this.minMainAxisOffset - s(vVar);
            int i8 = this.maxMainAxisOffset;
            long offset = getOffset();
            androidx.compose.foundation.lazy.layout.e eVarE = this.animator.e(getKey(), i7);
            if (eVarE != null) {
                if (isLookingAhead) {
                    eVarE.F(offset);
                } else {
                    long jM = x3.n.m(!x3.n.h(eVarE.getLookaheadOffset(), androidx.compose.foundation.lazy.layout.e.INSTANCE.a()) ? eVarE.getLookaheadOffset() : offset, eVarE.r());
                    if ((q(offset) <= iS && q(jM) <= iS) || (q(offset) >= i8 && q(jM) >= i8)) {
                        eVarE.n();
                    }
                    offset = jM;
                }
                layer = eVarE.getLayer();
            } else {
                layer = null;
            }
            if (this.reverseLayout) {
                if (getIsVertical()) {
                    i6 = x3.n.i(offset);
                } else {
                    i6 = (this.mainAxisLayoutSize - x3.n.i(offset)) - s(vVar);
                }
                if (getIsVertical()) {
                    iJ = (this.mainAxisLayoutSize - x3.n.j(offset)) - s(vVar);
                } else {
                    iJ = x3.n.j(offset);
                }
                offset = x3.n.d((((long) iJ) & 4294967295L) | (((long) i6) << 32));
            }
            long jM2 = x3.n.m(offset, this.visualOffset);
            if (!isLookingAhead && eVarE != null) {
                eVarE.E(jM2);
            }
            if (!getIsVertical()) {
                aVar = scope;
                k2.c cVar = layer;
                if (cVar != null) {
                    androidx.compose.ui.layout.v.a.d0(aVar, vVar, jM2, cVar, 0.0f, 4, null);
                } else {
                    androidx.compose.ui.layout.v.a.b0(aVar, vVar, jM2, 0.0f, null, 6, null);
                }
            } else if (layer != null) {
                aVar = scope;
                androidx.compose.ui.layout.v.a.p0(aVar, vVar, jM2, layer, 0.0f, 4, null);
            } else {
                aVar = scope;
                androidx.compose.ui.layout.v.a.o0(aVar, vVar, jM2, 0.0f, null, 6, null);
            }
            i7++;
            scope = aVar;
        }
    }

    public final void u(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight, int row, int column) {
        long jD;
        this.mainAxisLayoutSize = getIsVertical() ? layoutHeight : layoutWidth;
        if (!getIsVertical()) {
            layoutWidth = layoutHeight;
        }
        if (getIsVertical() && this.layoutDirection == x3.t.Rtl) {
            crossAxisOffset = (layoutWidth - crossAxisOffset) - this.crossAxisSize;
        }
        if (getIsVertical()) {
            jD = x3.n.d((((long) crossAxisOffset) << 32) | (4294967295L & ((long) mainAxisOffset)));
        } else {
            jD = x3.n.d((((long) crossAxisOffset) & 4294967295L) | (((long) mainAxisOffset) << 32));
        }
        this.offset = jD;
        this.row = row;
        this.column = column;
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }

    public final void v(int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private t0(int i6, Object obj, boolean z5, int i7, int i8, boolean z6, x3.t tVar, int i9, int i10, List<? extends androidx.compose.ui.layout.v> list, long j6, Object obj2, LazyLayoutItemAnimator<t0> lazyLayoutItemAnimator, long j7, int i11, int i12) {
        this.index = i6;
        this.key = obj;
        this.isVertical = z5;
        this.crossAxisSize = i7;
        this.reverseLayout = z6;
        this.layoutDirection = tVar;
        this.beforeContentPadding = i9;
        this.afterContentPadding = i10;
        this.placeables = list;
        this.visualOffset = j6;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j7;
        this.lane = i11;
        this.span = i12;
        this.mainAxisLayoutSize = androidx.customview.widget.a.INVALID_ID;
        int size = list.size();
        int iMax = 0;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.compose.ui.layout.v vVar = (androidx.compose.ui.layout.v) list.get(i13);
            iMax = Math.max(iMax, getIsVertical() ? vVar.getHeight() : vVar.getWidth());
        }
        this.mainAxisSize = iMax;
        this.mainAxisSizeWithSpacings = RangesKt.coerceAtLeast(i8 + iMax, 0);
        this.size = getIsVertical() ? x3.r.c((((long) iMax) & 4294967295L) | (((long) this.crossAxisSize) << 32)) : x3.r.c((((long) this.crossAxisSize) & 4294967295L) | (((long) iMax) << 32));
        this.offset = x3.n.INSTANCE.b();
        this.row = -1;
        this.column = -1;
    }
}
