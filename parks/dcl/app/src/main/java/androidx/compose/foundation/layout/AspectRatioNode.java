package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AspectRatio.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\r\u001a\u00020\n*\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u0011\u001a\u00020\n*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0013\u001a\u00020\n*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u001e\u0010\u0015\u001a\u00020\n*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0010J\u001e\u0010\u0017\u001a\u00020\n*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0010J&\u0010\u001f\u001a\u00020\u001c*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010$\u001a\u00020\"*\u00020 2\u0006\u0010\u001a\u001a\u00020!2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\u00020\"*\u00020 2\u0006\u0010\u001a\u001a\u00020!2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010%J#\u0010(\u001a\u00020\"*\u00020 2\u0006\u0010\u001a\u001a\u00020!2\u0006\u0010'\u001a\u00020\"H\u0016¢\u0006\u0004\b(\u0010%J#\u0010)\u001a\u00020\"*\u00020 2\u0006\u0010\u001a\u001a\u00020!2\u0006\u0010'\u001a\u00020\"H\u0016¢\u0006\u0004\b)\u0010%R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "", "aspectRatio", "", "matchHeightConstraintsFirst", "<init>", "(FZ)V", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/unit/IntSize;", "findSize-ToXhtMw", "(J)J", "findSize", "enforceConstraints", "tryMaxWidth-JN-0ABg", "(JZ)J", "tryMaxWidth", "tryMaxHeight-JN-0ABg", "tryMaxHeight", "tryMinWidth-JN-0ABg", "tryMinWidth", "tryMinHeight-JN-0ABg", "tryMinHeight", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "measure", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "height", "minIntrinsicWidth", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "maxIntrinsicWidth", "width", "minIntrinsicHeight", "maxIntrinsicHeight", CoreConstants.Wrapper.Type.FLUTTER, "getAspectRatio", "()F", "setAspectRatio", "(F)V", "Z", "getMatchHeightConstraintsFirst", "()Z", "setMatchHeightConstraintsFirst", "(Z)V", "foundation-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,242:1\n54#2:243\n59#2:245\n85#3:244\n90#3:246\n80#3:254\n80#3:257\n80#3:260\n80#3:263\n26#4:247\n26#4:248\n26#4:249\n26#4:250\n26#4:252\n26#4:255\n26#4:258\n26#4:261\n1#5:251\n30#6:253\n30#6:256\n30#6:259\n30#6:262\n*S KotlinDebug\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n*L\n117#1:243\n117#1:245\n117#1:244\n117#1:246\n194#1:254\n207#1:257\n219#1:260\n230#1:263\n130#1:247\n140#1:248\n150#1:249\n160#1:250\n191#1:252\n204#1:255\n216#1:258\n227#1:261\n194#1:253\n207#1:256\n219#1:259\n230#1:262\n*E\n"})
final class AspectRatioNode extends Modifier.Node implements LayoutModifierNode {
    private float aspectRatio;
    private boolean matchHeightConstraintsFirst;

    public final void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public final void setMatchHeightConstraintsFirst(boolean z) {
        this.matchHeightConstraintsFirst = z;
    }

    public AspectRatioNode(float f, boolean z) {
        this.aspectRatio = f;
        this.matchHeightConstraintsFirst = z;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo13measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        long jM270findSizeToXhtMw = m270findSizeToXhtMw(j);
        if (!IntSize.m2497equalsimpl0(jM270findSizeToXhtMw, IntSize.INSTANCE.m2501getZeroYbymL2g())) {
            j = Constraints.INSTANCE.m2436fixedJhjzzOo((int) (jM270findSizeToXhtMw >> 32), (int) (jM270findSizeToXhtMw & 4294967295L));
        }
        final Placeable placeableMo1728measureBRTryo0 = measurable.mo1728measureBRTryo0(j);
        return MeasureScope.layout$default(measureScope, placeableMo1728measureBRTryo0.getWidth(), placeableMo1728measureBRTryo0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.AspectRatioNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo1728measureBRTryo0, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i != Integer.MAX_VALUE) {
            return Math.round(i * this.aspectRatio);
        }
        return intrinsicMeasurable.minIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i != Integer.MAX_VALUE) {
            return Math.round(i * this.aspectRatio);
        }
        return intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i != Integer.MAX_VALUE) {
            return Math.round(i / this.aspectRatio);
        }
        return intrinsicMeasurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i != Integer.MAX_VALUE) {
            return Math.round(i / this.aspectRatio);
        }
        return intrinsicMeasurable.maxIntrinsicHeight(i);
    }

    /* JADX INFO: renamed from: findSize-ToXhtMw, reason: not valid java name */
    private final long m270findSizeToXhtMw(long j) {
        if (!this.matchHeightConstraintsFirst) {
            long jM272tryMaxWidthJN0ABg = m272tryMaxWidthJN0ABg(j, true);
            IntSize.Companion companion = IntSize.INSTANCE;
            if (!IntSize.m2497equalsimpl0(jM272tryMaxWidthJN0ABg, companion.m2501getZeroYbymL2g())) {
                return jM272tryMaxWidthJN0ABg;
            }
            long jM271tryMaxHeightJN0ABg = m271tryMaxHeightJN0ABg(j, true);
            if (!IntSize.m2497equalsimpl0(jM271tryMaxHeightJN0ABg, companion.m2501getZeroYbymL2g())) {
                return jM271tryMaxHeightJN0ABg;
            }
            long jM274tryMinWidthJN0ABg = m274tryMinWidthJN0ABg(j, true);
            if (!IntSize.m2497equalsimpl0(jM274tryMinWidthJN0ABg, companion.m2501getZeroYbymL2g())) {
                return jM274tryMinWidthJN0ABg;
            }
            long jM273tryMinHeightJN0ABg = m273tryMinHeightJN0ABg(j, true);
            if (!IntSize.m2497equalsimpl0(jM273tryMinHeightJN0ABg, companion.m2501getZeroYbymL2g())) {
                return jM273tryMinHeightJN0ABg;
            }
            long jM272tryMaxWidthJN0ABg2 = m272tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m2497equalsimpl0(jM272tryMaxWidthJN0ABg2, companion.m2501getZeroYbymL2g())) {
                return jM272tryMaxWidthJN0ABg2;
            }
            long jM271tryMaxHeightJN0ABg2 = m271tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m2497equalsimpl0(jM271tryMaxHeightJN0ABg2, companion.m2501getZeroYbymL2g())) {
                return jM271tryMaxHeightJN0ABg2;
            }
            long jM274tryMinWidthJN0ABg2 = m274tryMinWidthJN0ABg(j, false);
            if (!IntSize.m2497equalsimpl0(jM274tryMinWidthJN0ABg2, companion.m2501getZeroYbymL2g())) {
                return jM274tryMinWidthJN0ABg2;
            }
            long jM273tryMinHeightJN0ABg2 = m273tryMinHeightJN0ABg(j, false);
            if (!IntSize.m2497equalsimpl0(jM273tryMinHeightJN0ABg2, companion.m2501getZeroYbymL2g())) {
                return jM273tryMinHeightJN0ABg2;
            }
        } else {
            long jM271tryMaxHeightJN0ABg3 = m271tryMaxHeightJN0ABg(j, true);
            IntSize.Companion companion2 = IntSize.INSTANCE;
            if (!IntSize.m2497equalsimpl0(jM271tryMaxHeightJN0ABg3, companion2.m2501getZeroYbymL2g())) {
                return jM271tryMaxHeightJN0ABg3;
            }
            long jM272tryMaxWidthJN0ABg3 = m272tryMaxWidthJN0ABg(j, true);
            if (!IntSize.m2497equalsimpl0(jM272tryMaxWidthJN0ABg3, companion2.m2501getZeroYbymL2g())) {
                return jM272tryMaxWidthJN0ABg3;
            }
            long jM273tryMinHeightJN0ABg3 = m273tryMinHeightJN0ABg(j, true);
            if (!IntSize.m2497equalsimpl0(jM273tryMinHeightJN0ABg3, companion2.m2501getZeroYbymL2g())) {
                return jM273tryMinHeightJN0ABg3;
            }
            long jM274tryMinWidthJN0ABg3 = m274tryMinWidthJN0ABg(j, true);
            if (!IntSize.m2497equalsimpl0(jM274tryMinWidthJN0ABg3, companion2.m2501getZeroYbymL2g())) {
                return jM274tryMinWidthJN0ABg3;
            }
            long jM271tryMaxHeightJN0ABg4 = m271tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m2497equalsimpl0(jM271tryMaxHeightJN0ABg4, companion2.m2501getZeroYbymL2g())) {
                return jM271tryMaxHeightJN0ABg4;
            }
            long jM272tryMaxWidthJN0ABg4 = m272tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m2497equalsimpl0(jM272tryMaxWidthJN0ABg4, companion2.m2501getZeroYbymL2g())) {
                return jM272tryMaxWidthJN0ABg4;
            }
            long jM273tryMinHeightJN0ABg4 = m273tryMinHeightJN0ABg(j, false);
            if (!IntSize.m2497equalsimpl0(jM273tryMinHeightJN0ABg4, companion2.m2501getZeroYbymL2g())) {
                return jM273tryMinHeightJN0ABg4;
            }
            long jM274tryMinWidthJN0ABg4 = m274tryMinWidthJN0ABg(j, false);
            if (!IntSize.m2497equalsimpl0(jM274tryMinWidthJN0ABg4, companion2.m2501getZeroYbymL2g())) {
                return jM274tryMinWidthJN0ABg4;
            }
        }
        return IntSize.INSTANCE.m2501getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    private final long m272tryMaxWidthJN0ABg(long j, boolean z) {
        int iRound;
        int iM2427getMaxWidthimpl = Constraints.m2427getMaxWidthimpl(j);
        if (iM2427getMaxWidthimpl != Integer.MAX_VALUE && (iRound = Math.round(iM2427getMaxWidthimpl / this.aspectRatio)) > 0 && (!z || AspectRatioKt.m269isSatisfiedByNN6EwU(j, iM2427getMaxWidthimpl, iRound))) {
            return IntSize.m2495constructorimpl((((long) iM2427getMaxWidthimpl) << 32) | (((long) iRound) & 4294967295L));
        }
        return IntSize.INSTANCE.m2501getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    private final long m271tryMaxHeightJN0ABg(long j, boolean z) {
        int iRound;
        int iM2426getMaxHeightimpl = Constraints.m2426getMaxHeightimpl(j);
        if (iM2426getMaxHeightimpl != Integer.MAX_VALUE && (iRound = Math.round(iM2426getMaxHeightimpl * this.aspectRatio)) > 0 && (!z || AspectRatioKt.m269isSatisfiedByNN6EwU(j, iRound, iM2426getMaxHeightimpl))) {
            return IntSize.m2495constructorimpl((((long) iRound) << 32) | (((long) iM2426getMaxHeightimpl) & 4294967295L));
        }
        return IntSize.INSTANCE.m2501getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    private final long m274tryMinWidthJN0ABg(long j, boolean z) {
        int iM2429getMinWidthimpl = Constraints.m2429getMinWidthimpl(j);
        int iRound = Math.round(iM2429getMinWidthimpl / this.aspectRatio);
        if (iRound > 0 && (!z || AspectRatioKt.m269isSatisfiedByNN6EwU(j, iM2429getMinWidthimpl, iRound))) {
            return IntSize.m2495constructorimpl((((long) iM2429getMinWidthimpl) << 32) | (((long) iRound) & 4294967295L));
        }
        return IntSize.INSTANCE.m2501getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    private final long m273tryMinHeightJN0ABg(long j, boolean z) {
        int iM2428getMinHeightimpl = Constraints.m2428getMinHeightimpl(j);
        int iRound = Math.round(iM2428getMinHeightimpl * this.aspectRatio);
        if (iRound > 0 && (!z || AspectRatioKt.m269isSatisfiedByNN6EwU(j, iRound, iM2428getMinHeightimpl))) {
            return IntSize.m2495constructorimpl((((long) iRound) << 32) | (((long) iM2428getMinHeightimpl) & 4294967295L));
        }
        return IntSize.INSTANCE.m2501getZeroYbymL2g();
    }
}
