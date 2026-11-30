package i0;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u0015\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0091\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010&\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0016¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020%2\u0006\u0010*\u001a\u00020\u0003¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\u00020%2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\b¢\u0006\u0004\b1\u00102J\u001d\u00106\u001a\u00020%2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b6\u00107R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010ER\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010>R\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00108R\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00108R\u0014\u0010\u0013\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u00108R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010L\u001a\u0004\bO\u0010NR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010PR\u001a\u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010J\u001a\u0004\bA\u0010RR$\u0010U\u001a\u00020\u00032\u0006\u0010S\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b6\u00108\u001a\u0004\bT\u0010:R\u001a\u0010W\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u00108\u001a\u0004\bV\u0010:R\u001a\u0010X\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\b+\u00108\u001a\u0004\bQ\u0010:R\u001a\u0010Z\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\bY\u00108\u001a\u0004\bH\u0010:R\u001a\u0010\\\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u00108\u001a\u0004\bK\u0010:R\u0017\u0010^\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b]\u00108\u001a\u0004\bF\u0010:R\"\u0010a\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b_\u0010>\u001a\u0004\bC\u0010@\"\u0004\b=\u0010`R\u0016\u0010*\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u00108R\u0016\u0010d\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u00108R\u0016\u0010f\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u00108R\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010l\u001a\u00020\u0003*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010kR\u0018\u0010n\u001a\u00020\u0003*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010mR\u0014\u0010o\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010:¨\u0006p"}, d2 = {"Li0/k0;", "Li0/s;", "Lk0/j0;", "", "index", "", "Landroidx/compose/ui/layout/v;", "placeables", "", "isVertical", "Lb2/e$b;", "horizontalAlignment", "Lb2/e$c;", "verticalAlignment", "Lx3/t;", "layoutDirection", "reverseLayout", "beforeContentPadding", "afterContentPadding", "spacing", "Lx3/n;", "visualOffset", "", "key", "contentType", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "Lx3/b;", "constraints", "<init>", "(ILjava/util/List;ZLb2/e$b;Lb2/e$c;Lx3/t;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "m", "(I)Ljava/lang/Object;", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "", "h", "(IIII)V", "q", "(III)V", "mainAxisLayoutSize", "r", "(I)V", "n", "(I)J", "delta", "updateAnimations", "a", "(IZ)V", "Landroidx/compose/ui/layout/v$a;", "scope", "isLookingAhead", "p", "(Landroidx/compose/ui/layout/v$a;Z)V", "I", "getIndex", "()I", "b", "Ljava/util/List;", "c", "Z", "f", "()Z", "d", "Lb2/e$b;", "e", "Lb2/e$c;", "Lx3/t;", "g", "i", "j", "k", "J", "l", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "getContentType", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "o", "()J", "value", "getOffset", "offset", "getSize", "size", "lane", "s", "span", "t", "mainAxisSizeWithSpacings", "u", "crossAxisSize", "v", "(Z)V", "nonScrollableItem", "w", "x", "minMainAxisOffset", "y", "maxMainAxisOffset", "", "z", "[I", "placeableOffsets", "(J)I", "mainAxis", "(Landroidx/compose/ui/layout/v;)I", "mainAxisSize", "placeablesCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListMeasuredItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasuredItem.kt\nandroidx/compose/foundation/lazy/LazyListMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,268:1\n264#1:292\n264#1:299\n35#2,5:269\n71#2,3:274\n75#2:287\n109#3,5:277\n109#3,5:282\n97#3,4:295\n32#4:288\n32#4:290\n32#4:293\n32#4:300\n32#4:302\n80#5:289\n80#5:291\n80#5:294\n80#5:301\n80#5:303\n*S KotlinDebug\n*F\n+ 1 LazyListMeasuredItem.kt\nandroidx/compose/foundation/lazy/LazyListMeasuredItem\n*L\n187#1:292\n233#1:299\n97#1:269,5\n129#1:274,3\n129#1:287\n133#1:277,5\n142#1:282,5\n195#1:295,4\n164#1:288\n166#1:290\n187#1:293\n233#1:300\n264#1:302\n164#1:289\n166#1:291\n187#1:294\n233#1:301\n264#1:303\n*E\n"})
public final class k0 implements s, p005k0.j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<androidx.compose.ui.layout.v> placeables;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isVertical;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final b2.e.b horizontalAlignment;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final b2.e.c verticalAlignment;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x3.t layoutDirection;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean reverseLayout;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int beforeContentPadding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int afterContentPadding;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final int spacing;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final long visualOffset;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object key;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Object contentType;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final LazyLayoutItemAnimator<k0> animator;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int offset;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int lane;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int span;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final int mainAxisSizeWithSpacings;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final int crossAxisSize;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean nonScrollableItem;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int mainAxisLayoutSize;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int minMainAxisOffset;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int maxMainAxisOffset;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final int[] placeableOffsets;

    public /* synthetic */ k0(int i6, List list, boolean z5, b2.e.b bVar, b2.e.c cVar, x3.t tVar, boolean z6, int i7, int i8, int i9, long j6, Object obj, Object obj2, LazyLayoutItemAnimator lazyLayoutItemAnimator, long j7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, list, z5, bVar, cVar, tVar, z6, i7, i8, i9, j6, obj, obj2, lazyLayoutItemAnimator, j7);
    }

    private final int i(long j6) {
        return getIsVertical() ? x3.n.j(j6) : x3.n.i(j6);
    }

    private final int k(androidx.compose.ui.layout.v vVar) {
        return getIsVertical() ? vVar.getHeight() : vVar.getWidth();
    }

    public final void a(int delta, boolean updateAnimations) {
        int iIntValue;
        int iJ;
        if (getNonScrollableItem()) {
            return;
        }
        this.offset = getOffset() + delta;
        int length = this.placeableOffsets.length;
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = i6 & 1;
            if ((getIsVertical() && i7 != 0) || (!getIsVertical() && i7 == 0)) {
                int[] iArr = this.placeableOffsets;
                iArr[i6] = iArr[i6] + delta;
            }
        }
        if (updateAnimations) {
            int iB = b();
            for (int i8 = 0; i8 < iB; i8++) {
                androidx.compose.foundation.lazy.layout.e eVarE = this.animator.e(getKey(), i8);
                if (eVarE != null) {
                    long rawOffset = eVarE.getRawOffset();
                    if (getIsVertical()) {
                        iIntValue = x3.n.i(rawOffset);
                        iJ = Integer.valueOf(x3.n.j(rawOffset) + delta).intValue();
                    } else {
                        iIntValue = Integer.valueOf(x3.n.i(rawOffset) + delta).intValue();
                        iJ = x3.n.j(rawOffset);
                    }
                    eVarE.J(x3.n.d((((long) iIntValue) << 32) | (4294967295L & ((long) iJ))));
                }
            }
        }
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

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @Override // i0.s, p005k0.j0
    public int getIndex() {
        return this.index;
    }

    @Override // p005k0.j0
    @NotNull
    public Object getKey() {
        return this.key;
    }

    @Override // i0.s
    public int getOffset() {
        return this.offset;
    }

    @Override // i0.s
    public int getSize() {
        return this.size;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // p005k0.j0
    public void h(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight) throws KotlinNothingValueException {
        q(mainAxisOffset, layoutWidth, layoutHeight);
    }

    @Override // p005k0.j0
    /* JADX INFO: renamed from: j, reason: from getter */
    public int getSpan() {
        return this.span;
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
        if (index != 0 || b() != 0) {
            int[] iArr = this.placeableOffsets;
            int i6 = index * 2;
            int i7 = iArr[i6];
            return x3.n.d((((long) iArr[i6 + 1]) & 4294967295L) | (((long) i7) << 32));
        }
        boolean isVertical = getIsVertical();
        int offset = getOffset();
        if (!isVertical) {
            return x3.n.d((((long) offset) << 32) | (4294967295L & ((long) 0)));
        }
        return x3.n.d((((long) offset) & 4294967295L) | (((long) 0) << 32));
    }

    @Override // p005k0.j0
    /* JADX INFO: renamed from: o, reason: from getter */
    public int getLane() {
        return this.lane;
    }

    public final void p(@NotNull androidx.compose.ui.layout.v.a scope, boolean isLookingAhead) {
        k2.c layer;
        androidx.compose.ui.layout.v.a aVar;
        long jI;
        int i6 = 0;
        if (!(this.mainAxisLayoutSize != Integer.MIN_VALUE)) {
            g0.e.a("position() should be called first");
        }
        int iB = b();
        while (i6 < iB) {
            androidx.compose.ui.layout.v vVar = this.placeables.get(i6);
            int iK = this.minMainAxisOffset - k(vVar);
            int i7 = this.maxMainAxisOffset;
            long jN = n(i6);
            androidx.compose.foundation.lazy.layout.e eVarE = this.animator.e(getKey(), i6);
            if (eVarE != null) {
                if (isLookingAhead) {
                    eVarE.F(jN);
                } else {
                    if (!x3.n.h(eVarE.getLookaheadOffset(), androidx.compose.foundation.lazy.layout.e.INSTANCE.a())) {
                        jN = eVarE.getLookaheadOffset();
                    }
                    long jM = x3.n.m(jN, eVarE.r());
                    if ((i(jN) <= iK && i(jM) <= iK) || (i(jN) >= i7 && i(jM) >= i7)) {
                        eVarE.n();
                    }
                    jN = jM;
                }
                layer = eVarE.getLayer();
            } else {
                layer = null;
            }
            if (this.reverseLayout) {
                if (getIsVertical()) {
                    jI = (((long) ((this.mainAxisLayoutSize - x3.n.j(jN)) - k(vVar))) & 4294967295L) | (((long) x3.n.i(jN)) << 32);
                } else {
                    jI = (((long) ((this.mainAxisLayoutSize - x3.n.i(jN)) - k(vVar))) << 32) | (4294967295L & ((long) x3.n.j(jN)));
                }
                jN = x3.n.d(jI);
            }
            long jM2 = x3.n.m(jN, this.visualOffset);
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
            i6++;
            scope = aVar;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void q(int mainAxisOffset, int layoutWidth, int layoutHeight) throws KotlinNothingValueException {
        int width;
        this.offset = mainAxisOffset;
        this.mainAxisLayoutSize = getIsVertical() ? layoutHeight : layoutWidth;
        List<androidx.compose.ui.layout.v> list = this.placeables;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            androidx.compose.ui.layout.v vVar = list.get(i6);
            int i7 = i6 * 2;
            if (getIsVertical()) {
                int[] iArr = this.placeableOffsets;
                b2.e.b bVar = this.horizontalAlignment;
                if (bVar == null) {
                    g0.e.b("null horizontalAlignment when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                iArr[i7] = bVar.a(vVar.getWidth(), layoutWidth, this.layoutDirection);
                this.placeableOffsets[i7 + 1] = mainAxisOffset;
                width = vVar.getHeight();
            } else {
                int[] iArr2 = this.placeableOffsets;
                iArr2[i7] = mainAxisOffset;
                int i8 = i7 + 1;
                b2.e.c cVar = this.verticalAlignment;
                if (cVar == null) {
                    g0.e.b("null verticalAlignment when isVertical == false");
                    throw new KotlinNothingValueException();
                }
                iArr2[i8] = cVar.a(vVar.getHeight(), layoutHeight);
                width = vVar.getWidth();
            }
            mainAxisOffset += width;
        }
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }

    public final void r(int mainAxisLayoutSize) {
        this.mainAxisLayoutSize = mainAxisLayoutSize;
        this.maxMainAxisOffset = mainAxisLayoutSize + this.afterContentPadding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private k0(int i6, List<? extends androidx.compose.ui.layout.v> list, boolean z5, b2.e.b bVar, b2.e.c cVar, x3.t tVar, boolean z6, int i7, int i8, int i9, long j6, Object obj, Object obj2, LazyLayoutItemAnimator<k0> lazyLayoutItemAnimator, long j7) {
        this.index = i6;
        this.placeables = list;
        this.isVertical = z5;
        this.horizontalAlignment = bVar;
        this.verticalAlignment = cVar;
        this.layoutDirection = tVar;
        this.reverseLayout = z6;
        this.beforeContentPadding = i7;
        this.afterContentPadding = i8;
        this.spacing = i9;
        this.visualOffset = j6;
        this.key = obj;
        this.contentType = obj2;
        this.animator = lazyLayoutItemAnimator;
        this.constraints = j7;
        this.span = 1;
        this.mainAxisLayoutSize = androidx.customview.widget.a.INVALID_ID;
        int size = list.size();
        int height = 0;
        int iMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.layout.v vVar = (androidx.compose.ui.layout.v) list.get(i10);
            height += getIsVertical() ? vVar.getHeight() : vVar.getWidth();
            iMax = Math.max(iMax, !getIsVertical() ? vVar.getHeight() : vVar.getWidth());
        }
        this.size = height;
        this.mainAxisSizeWithSpacings = RangesKt.coerceAtLeast(getSize() + this.spacing, 0);
        this.crossAxisSize = iMax;
        this.placeableOffsets = new int[this.placeables.size() * 2];
    }
}
