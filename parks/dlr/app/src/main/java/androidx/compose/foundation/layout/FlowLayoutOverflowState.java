package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.c1, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u001a\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ3\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010'\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010%R\u001a\u0010\u0006\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\b0\u0010%R\u001a\u00103\u001a\u00020!8\u0000X\u0080D¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u0010#R\"\u00107\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010.\u001a\u0004\b4\u0010%\"\u0004\b5\u00106R\"\u0010;\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u0010.\u001a\u0004\b9\u0010%\"\u0004\b:\u00106R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010>R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010ARJ\u0010L\u001a6\u0012\u0013\u0012\u00110\t¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(I\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b8\u0010%¨\u0006N"}, d2 = {"Landroidx/compose/foundation/layout/c1;", "", "Landroidx/compose/foundation/layout/z0$a;", "type", "", "minLinesToShowCollapse", "minCrossAxisSizeToShowCollapse", "<init>", "(Landroidx/compose/foundation/layout/z0$a;II)V", "", "hasNext", "lineIndex", "totalCrossAxisSize", "Landroidx/collection/o;", "d", "(ZII)Landroidx/collection/o;", "Landroidx/compose/foundation/layout/r0$a;", "c", "(ZII)Landroidx/compose/foundation/layout/r0$a;", "Lx2/n;", "seeMoreMeasurable", "collapseMeasurable", "isHorizontal", "Lx3/b;", "constraints", "", "k", "(Lx2/n;Lx2/n;ZJ)V", "Landroidx/compose/foundation/layout/f1;", "measurePolicy", "Lx2/c0;", "j", "(Landroidx/compose/foundation/layout/f1;Lx2/c0;Lx2/c0;J)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/foundation/layout/z0$a;", "g", "()Landroidx/compose/foundation/layout/z0$a;", "b", "I", "e", "getMinCrossAxisSizeToShowCollapse$foundation_layout", "Ljava/lang/String;", "getShownItemLazyErrorMessage$foundation_layout", "shownItemLazyErrorMessage", "getItemShown$foundation_layout", "i", "(I)V", "itemShown", "f", "getItemCount$foundation_layout", "h", "itemCount", "Lx2/c0;", "Landroidx/compose/ui/layout/v;", "Landroidx/compose/ui/layout/v;", "seeMorePlaceable", "collapsePlaceable", "Landroidx/collection/o;", "seeMoreSize", "l", "collapseSize", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isExpandable", "noOfItemsShown", "m", "Lkotlin/jvm/functions/Function2;", "getOverflowMeasurable", "shownItemCount", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowLayoutOverflow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/FlowLayoutOverflowState\n+ 2 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,851:1\n219#2:852\n219#2:853\n*S KotlinDebug\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/FlowLayoutOverflowState\n*L\n776#1:852\n784#1:853\n*E\n"})
public final /* data */ class FlowLayoutOverflowState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final z0.a type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int minLinesToShowCollapse;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final int minCrossAxisSizeToShowCollapse;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String shownItemLazyErrorMessage = "Accessing shownItemCount before it is set. Are you calling this in the Composition phase, rather than in the draw phase? Consider our samples on how to use it during the draw phase or consider using ContextualFlowRow/ContextualFlowColumn which initializes this method in the composition phase.";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int itemShown = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int itemCount;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x2.c0 seeMoreMeasurable;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.compose.ui.layout.v seeMorePlaceable;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x2.c0 collapseMeasurable;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.compose.ui.layout.v collapsePlaceable;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.collection.o seeMoreSize;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.collection.o collapseSize;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function2<? super Boolean, ? super Integer, ? extends x2.c0> getOverflowMeasurable;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.c1$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3523a;

        static {
            int[] iArr = new int[z0.a.values().length];
            try {
                iArr[z0.a.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[z0.a.Clip.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[z0.a.ExpandIndicator.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[z0.a.ExpandOrCollapseIndicator.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f3523a = iArr;
        }
    }

    public FlowLayoutOverflowState(@NotNull z0.a aVar, int i6, int i7) {
        this.type = aVar;
        this.minLinesToShowCollapse = i6;
        this.minCrossAxisSizeToShowCollapse = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(FlowLayoutOverflowState flowLayoutOverflowState, f1 f1Var, androidx.compose.ui.layout.v vVar) {
        int iH;
        int iE;
        if (vVar != null) {
            iH = f1Var.h(vVar);
            iE = f1Var.e(vVar);
        } else {
            iH = 0;
            iE = 0;
        }
        flowLayoutOverflowState.seeMoreSize = androidx.collection.o.a(androidx.collection.o.b(iH, iE));
        flowLayoutOverflowState.seeMorePlaceable = vVar;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(FlowLayoutOverflowState flowLayoutOverflowState, f1 f1Var, androidx.compose.ui.layout.v vVar) {
        int iH;
        int iE;
        if (vVar != null) {
            iH = f1Var.h(vVar);
            iE = f1Var.e(vVar);
        } else {
            iH = 0;
            iE = 0;
        }
        flowLayoutOverflowState.collapseSize = androidx.collection.o.a(androidx.collection.o.b(iH, iE));
        flowLayoutOverflowState.collapsePlaceable = vVar;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:23:0x0043 A[PHI: r11 r12
  0x0043: PHI (r11v10 x2.c0) = (r11v4 x2.c0), (r11v14 x2.c0) binds: [B:35:0x006d, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]
  0x0043: PHI (r12v3 androidx.collection.o) = (r12v1 androidx.collection.o), (r12v6 androidx.collection.o) binds: [B:35:0x006d, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    @Nullable
    public final r0.a c(boolean hasNext, int lineIndex, int totalCrossAxisSize) throws NoWhenBranchMatchedException {
        x2.c0 c0Var;
        androidx.collection.o oVar;
        androidx.compose.ui.layout.v vVar;
        x2.c0 c0Var2;
        androidx.compose.ui.layout.v vVar2;
        int i6 = a.f3523a[this.type.ordinal()];
        if (i6 == 1 || i6 == 2) {
            return null;
        }
        if (i6 != 3 && i6 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (hasNext) {
            Function2<? super Boolean, ? super Integer, ? extends x2.c0> function2 = this.getOverflowMeasurable;
            if (function2 == null || (c0Var = (x2.c0) function2.invoke(Boolean.TRUE, Integer.valueOf(f()))) == null) {
                c0Var = this.seeMoreMeasurable;
            }
            oVar = this.seeMoreSize;
            if (this.getOverflowMeasurable == null) {
                vVar = this.seeMorePlaceable;
                vVar2 = vVar;
                c0Var2 = c0Var;
            } else {
                c0Var2 = c0Var;
                vVar2 = null;
            }
        } else {
            if (lineIndex < this.minLinesToShowCollapse - 1 || totalCrossAxisSize < this.minCrossAxisSizeToShowCollapse) {
                c0Var = null;
            } else {
                Function2<? super Boolean, ? super Integer, ? extends x2.c0> function3 = this.getOverflowMeasurable;
                if (function3 == null || (c0Var = (x2.c0) function3.invoke(Boolean.FALSE, Integer.valueOf(f()))) == null) {
                    c0Var = this.collapseMeasurable;
                }
            }
            oVar = this.collapseSize;
            if (this.getOverflowMeasurable == null) {
                vVar = this.collapsePlaceable;
                vVar2 = vVar;
                c0Var2 = c0Var;
            } else {
                c0Var2 = c0Var;
                vVar2 = null;
            }
        }
        if (c0Var2 == null) {
            return null;
        }
        Intrinsics.checkNotNull(oVar);
        return new r0.a(c0Var2, vVar2, oVar.getPackedValue(), false, 8, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final androidx.collection.o d(boolean hasNext, int lineIndex, int totalCrossAxisSize) throws NoWhenBranchMatchedException {
        int i6 = a.f3523a[this.type.ordinal()];
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3) {
                if (i6 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (hasNext) {
                    return this.seeMoreSize;
                }
                if (lineIndex + 1 < this.minLinesToShowCollapse || totalCrossAxisSize < this.minCrossAxisSizeToShowCollapse) {
                    return null;
                }
                return this.collapseSize;
            }
            if (hasNext) {
                return this.seeMoreSize;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMinLinesToShowCollapse() {
        return this.minLinesToShowCollapse;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowLayoutOverflowState)) {
            return false;
        }
        FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) other;
        return this.type == flowLayoutOverflowState.type && this.minLinesToShowCollapse == flowLayoutOverflowState.minLinesToShowCollapse && this.minCrossAxisSizeToShowCollapse == flowLayoutOverflowState.minCrossAxisSizeToShowCollapse;
    }

    public final int f() {
        int i6 = this.itemShown;
        if (i6 != -1) {
            return i6;
        }
        throw new IllegalStateException(this.shownItemLazyErrorMessage);
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final z0.a getType() {
        return this.type;
    }

    public final void h(int i6) {
        this.itemCount = i6;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + Integer.hashCode(this.minLinesToShowCollapse)) * 31) + Integer.hashCode(this.minCrossAxisSizeToShowCollapse);
    }

    public final void i(int i6) {
        this.itemShown = i6;
    }

    public final void j(@NotNull final f1 measurePolicy, @Nullable x2.c0 seeMoreMeasurable, @Nullable x2.c0 collapseMeasurable, long constraints) {
        a2 a2Var = measurePolicy.f() ? a2.Horizontal : a2.Vertical;
        long jF = k2.f(k2.e(k2.c(constraints, a2Var), 0, 0, 0, 0, 10, null), a2Var);
        if (seeMoreMeasurable != null) {
            y0.q(seeMoreMeasurable, measurePolicy, jF, new Function1() { // from class: androidx.compose.foundation.layout.a1
                public final Object invoke(Object obj) {
                    return FlowLayoutOverflowState.l(this.f3474a, measurePolicy, (androidx.compose.ui.layout.v) obj);
                }
            });
            this.seeMoreMeasurable = seeMoreMeasurable;
        }
        if (collapseMeasurable != null) {
            y0.q(collapseMeasurable, measurePolicy, jF, new Function1() { // from class: androidx.compose.foundation.layout.b1
                public final Object invoke(Object obj) {
                    return FlowLayoutOverflowState.m(this.f3486a, measurePolicy, (androidx.compose.ui.layout.v) obj);
                }
            });
            this.collapseMeasurable = collapseMeasurable;
        }
    }

    public final void k(@Nullable x2.n seeMoreMeasurable, @Nullable x2.n collapseMeasurable, boolean isHorizontal, long constraints) {
        long jC = k2.c(constraints, isHorizontal ? a2.Horizontal : a2.Vertical);
        if (seeMoreMeasurable != null) {
            int iP = y0.p(seeMoreMeasurable, isHorizontal, x3.b.k(jC));
            this.seeMoreSize = androidx.collection.o.a(androidx.collection.o.b(iP, y0.n(seeMoreMeasurable, isHorizontal, iP)));
            this.seeMoreMeasurable = seeMoreMeasurable instanceof x2.c0 ? (x2.c0) seeMoreMeasurable : null;
            this.seeMorePlaceable = null;
        }
        if (collapseMeasurable != null) {
            int iP2 = y0.p(collapseMeasurable, isHorizontal, x3.b.k(jC));
            this.collapseSize = androidx.collection.o.a(androidx.collection.o.b(iP2, y0.n(collapseMeasurable, isHorizontal, iP2)));
            this.collapseMeasurable = collapseMeasurable instanceof x2.c0 ? (x2.c0) collapseMeasurable : null;
            this.collapsePlaceable = null;
        }
    }

    @NotNull
    public String toString() {
        return "FlowLayoutOverflowState(type=" + this.type + ", minLinesToShowCollapse=" + this.minLinesToShowCollapse + ", minCrossAxisSizeToShowCollapse=" + this.minCrossAxisSizeToShowCollapse + ')';
    }
}
