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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AspectRatio.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\r\u001a\u00020\n*\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u0011\u001a\u00020\n*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0013\u001a\u00020\n*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u001e\u0010\u0015\u001a\u00020\n*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0010J\u001e\u0010\u0017\u001a\u00020\n*\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0010J&\u0010\u001f\u001a\u00020\u001c*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010$\u001a\u00020\"*\u00020 2\u0006\u0010\u001a\u001a\u00020!2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\u00020\"*\u00020 2\u0006\u0010\u001a\u001a\u00020!2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010%J#\u0010(\u001a\u00020\"*\u00020 2\u0006\u0010\u001a\u001a\u00020!2\u0006\u0010'\u001a\u00020\"H\u0016¢\u0006\u0004\b(\u0010%J#\u0010)\u001a\u00020\"*\u00020 2\u0006\u0010\u001a\u001a\u00020!2\u0006\u0010'\u001a\u00020\"H\u0016¢\u0006\u0004\b)\u0010%R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "", "aspectRatio", "", "matchHeightConstraintsFirst", "<init>", "(FZ)V", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/unit/IntSize;", "findSize-ToXhtMw", "(J)J", "findSize", "enforceConstraints", "tryMaxWidth-JN-0ABg", "(JZ)J", "tryMaxWidth", "tryMaxHeight-JN-0ABg", "tryMaxHeight", "tryMinWidth-JN-0ABg", "tryMinWidth", "tryMinHeight-JN-0ABg", "tryMinHeight", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "measure", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "height", "minIntrinsicWidth", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "maxIntrinsicWidth", "width", "minIntrinsicHeight", "maxIntrinsicHeight", "F", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "Z", "getMatchHeightConstraintsFirst", "()Z", "setMatchHeightConstraintsFirst", "(Z)V", "foundation-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
    public MeasureResult mo33measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        long jM323findSizeToXhtMw = m323findSizeToXhtMw(j);
        if (!IntSize.m2804equalsimpl0(jM323findSizeToXhtMw, IntSize.INSTANCE.m2808getZeroYbymL2g())) {
            j = Constraints.INSTANCE.m2743fixedJhjzzOo((int) (jM323findSizeToXhtMw >> 32), (int) (jM323findSizeToXhtMw & 4294967295L));
        }
        final Placeable placeableMo1926measureBRTryo0 = measurable.mo1926measureBRTryo0(j);
        return MeasureScope.layout$default(measureScope, placeableMo1926measureBRTryo0.getWidth(), placeableMo1926measureBRTryo0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.AspectRatioNode$measure$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Placeable.PlacementScope) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo1926measureBRTryo0, 0, 0, 0.0f, 4, null);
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
    private final long m323findSizeToXhtMw(long j) {
        if (!this.matchHeightConstraintsFirst) {
            long jM325tryMaxWidthJN0ABg = m325tryMaxWidthJN0ABg(j, true);
            IntSize.Companion companion = IntSize.INSTANCE;
            if (!IntSize.m2804equalsimpl0(jM325tryMaxWidthJN0ABg, companion.m2808getZeroYbymL2g())) {
                return jM325tryMaxWidthJN0ABg;
            }
            long jM324tryMaxHeightJN0ABg = m324tryMaxHeightJN0ABg(j, true);
            if (!IntSize.m2804equalsimpl0(jM324tryMaxHeightJN0ABg, companion.m2808getZeroYbymL2g())) {
                return jM324tryMaxHeightJN0ABg;
            }
            long jM327tryMinWidthJN0ABg = m327tryMinWidthJN0ABg(j, true);
            if (!IntSize.m2804equalsimpl0(jM327tryMinWidthJN0ABg, companion.m2808getZeroYbymL2g())) {
                return jM327tryMinWidthJN0ABg;
            }
            long jM326tryMinHeightJN0ABg = m326tryMinHeightJN0ABg(j, true);
            if (!IntSize.m2804equalsimpl0(jM326tryMinHeightJN0ABg, companion.m2808getZeroYbymL2g())) {
                return jM326tryMinHeightJN0ABg;
            }
            long jM325tryMaxWidthJN0ABg2 = m325tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m2804equalsimpl0(jM325tryMaxWidthJN0ABg2, companion.m2808getZeroYbymL2g())) {
                return jM325tryMaxWidthJN0ABg2;
            }
            long jM324tryMaxHeightJN0ABg2 = m324tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m2804equalsimpl0(jM324tryMaxHeightJN0ABg2, companion.m2808getZeroYbymL2g())) {
                return jM324tryMaxHeightJN0ABg2;
            }
            long jM327tryMinWidthJN0ABg2 = m327tryMinWidthJN0ABg(j, false);
            if (!IntSize.m2804equalsimpl0(jM327tryMinWidthJN0ABg2, companion.m2808getZeroYbymL2g())) {
                return jM327tryMinWidthJN0ABg2;
            }
            long jM326tryMinHeightJN0ABg2 = m326tryMinHeightJN0ABg(j, false);
            if (!IntSize.m2804equalsimpl0(jM326tryMinHeightJN0ABg2, companion.m2808getZeroYbymL2g())) {
                return jM326tryMinHeightJN0ABg2;
            }
        } else {
            long jM324tryMaxHeightJN0ABg3 = m324tryMaxHeightJN0ABg(j, true);
            IntSize.Companion companion2 = IntSize.INSTANCE;
            if (!IntSize.m2804equalsimpl0(jM324tryMaxHeightJN0ABg3, companion2.m2808getZeroYbymL2g())) {
                return jM324tryMaxHeightJN0ABg3;
            }
            long jM325tryMaxWidthJN0ABg3 = m325tryMaxWidthJN0ABg(j, true);
            if (!IntSize.m2804equalsimpl0(jM325tryMaxWidthJN0ABg3, companion2.m2808getZeroYbymL2g())) {
                return jM325tryMaxWidthJN0ABg3;
            }
            long jM326tryMinHeightJN0ABg3 = m326tryMinHeightJN0ABg(j, true);
            if (!IntSize.m2804equalsimpl0(jM326tryMinHeightJN0ABg3, companion2.m2808getZeroYbymL2g())) {
                return jM326tryMinHeightJN0ABg3;
            }
            long jM327tryMinWidthJN0ABg3 = m327tryMinWidthJN0ABg(j, true);
            if (!IntSize.m2804equalsimpl0(jM327tryMinWidthJN0ABg3, companion2.m2808getZeroYbymL2g())) {
                return jM327tryMinWidthJN0ABg3;
            }
            long jM324tryMaxHeightJN0ABg4 = m324tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m2804equalsimpl0(jM324tryMaxHeightJN0ABg4, companion2.m2808getZeroYbymL2g())) {
                return jM324tryMaxHeightJN0ABg4;
            }
            long jM325tryMaxWidthJN0ABg4 = m325tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m2804equalsimpl0(jM325tryMaxWidthJN0ABg4, companion2.m2808getZeroYbymL2g())) {
                return jM325tryMaxWidthJN0ABg4;
            }
            long jM326tryMinHeightJN0ABg4 = m326tryMinHeightJN0ABg(j, false);
            if (!IntSize.m2804equalsimpl0(jM326tryMinHeightJN0ABg4, companion2.m2808getZeroYbymL2g())) {
                return jM326tryMinHeightJN0ABg4;
            }
            long jM327tryMinWidthJN0ABg4 = m327tryMinWidthJN0ABg(j, false);
            if (!IntSize.m2804equalsimpl0(jM327tryMinWidthJN0ABg4, companion2.m2808getZeroYbymL2g())) {
                return jM327tryMinWidthJN0ABg4;
            }
        }
        return IntSize.INSTANCE.m2808getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    private final long m325tryMaxWidthJN0ABg(long j, boolean z) {
        int iRound;
        int iM2734getMaxWidthimpl = Constraints.m2734getMaxWidthimpl(j);
        if (iM2734getMaxWidthimpl != Integer.MAX_VALUE && (iRound = Math.round(iM2734getMaxWidthimpl / this.aspectRatio)) > 0 && (!z || AspectRatioKt.m322isSatisfiedByNN6EwU(j, iM2734getMaxWidthimpl, iRound))) {
            return IntSize.m2802constructorimpl((((long) iM2734getMaxWidthimpl) << 32) | (((long) iRound) & 4294967295L));
        }
        return IntSize.INSTANCE.m2808getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    private final long m324tryMaxHeightJN0ABg(long j, boolean z) {
        int iRound;
        int iM2733getMaxHeightimpl = Constraints.m2733getMaxHeightimpl(j);
        if (iM2733getMaxHeightimpl != Integer.MAX_VALUE && (iRound = Math.round(iM2733getMaxHeightimpl * this.aspectRatio)) > 0 && (!z || AspectRatioKt.m322isSatisfiedByNN6EwU(j, iRound, iM2733getMaxHeightimpl))) {
            return IntSize.m2802constructorimpl((((long) iRound) << 32) | (((long) iM2733getMaxHeightimpl) & 4294967295L));
        }
        return IntSize.INSTANCE.m2808getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    private final long m327tryMinWidthJN0ABg(long j, boolean z) {
        int iM2736getMinWidthimpl = Constraints.m2736getMinWidthimpl(j);
        int iRound = Math.round(iM2736getMinWidthimpl / this.aspectRatio);
        if (iRound > 0 && (!z || AspectRatioKt.m322isSatisfiedByNN6EwU(j, iM2736getMinWidthimpl, iRound))) {
            return IntSize.m2802constructorimpl((((long) iM2736getMinWidthimpl) << 32) | (((long) iRound) & 4294967295L));
        }
        return IntSize.INSTANCE.m2808getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    private final long m326tryMinHeightJN0ABg(long j, boolean z) {
        int iM2735getMinHeightimpl = Constraints.m2735getMinHeightimpl(j);
        int iRound = Math.round(iM2735getMinHeightimpl * this.aspectRatio);
        if (iRound > 0 && (!z || AspectRatioKt.m322isSatisfiedByNN6EwU(j, iRound, iM2735getMinHeightimpl))) {
            return IntSize.m2802constructorimpl((((long) iRound) << 32) | (((long) iM2735getMinHeightimpl) & 4294967295L));
        }
        return IntSize.INSTANCE.m2808getZeroYbymL2g();
    }
}
