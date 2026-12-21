package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u0011\u001a\u00020\u000e*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/FillNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/foundation/layout/Direction;", "direction", "", "fraction", "<init>", "(Landroidx/compose/foundation/layout/Direction;F)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "measure", "Landroidx/compose/foundation/layout/Direction;", "getDirection", "()Landroidx/compose/foundation/layout/Direction;", "setDirection", "(Landroidx/compose/foundation/layout/Direction;)V", "F", "getFraction", "()F", "setFraction", "(F)V", "foundation-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/FillNode\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1134:1\n26#2:1135\n26#2:1146\n101#3,10:1136\n101#3,10:1147\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/FillNode\n*L\n700#1:1135\n713#1:1146\n701#1:1136,10\n714#1:1147,10\n*E\n"})
final class FillNode extends Modifier.Node implements LayoutModifierNode {
    private Direction direction;
    private float fraction;

    public final void setDirection(Direction direction) {
        this.direction = direction;
    }

    public final void setFraction(float f) {
        this.fraction = f;
    }

    public FillNode(Direction direction, float f) {
        this.direction = direction;
        this.fraction = f;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo33measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM2736getMinWidthimpl;
        int iM2734getMaxWidthimpl;
        int iM2733getMaxHeightimpl;
        int i;
        if (Constraints.m2730getHasBoundedWidthimpl(j) && this.direction != Direction.Vertical) {
            int iRound = Math.round(Constraints.m2734getMaxWidthimpl(j) * this.fraction);
            int iM2736getMinWidthimpl2 = Constraints.m2736getMinWidthimpl(j);
            iM2736getMinWidthimpl = Constraints.m2734getMaxWidthimpl(j);
            if (iRound < iM2736getMinWidthimpl2) {
                iRound = iM2736getMinWidthimpl2;
            }
            if (iRound <= iM2736getMinWidthimpl) {
                iM2736getMinWidthimpl = iRound;
            }
            iM2734getMaxWidthimpl = iM2736getMinWidthimpl;
        } else {
            iM2736getMinWidthimpl = Constraints.m2736getMinWidthimpl(j);
            iM2734getMaxWidthimpl = Constraints.m2734getMaxWidthimpl(j);
        }
        if (Constraints.m2729getHasBoundedHeightimpl(j) && this.direction != Direction.Horizontal) {
            int iRound2 = Math.round(Constraints.m2733getMaxHeightimpl(j) * this.fraction);
            int iM2735getMinHeightimpl = Constraints.m2735getMinHeightimpl(j);
            iM2733getMaxHeightimpl = Constraints.m2733getMaxHeightimpl(j);
            if (iRound2 < iM2735getMinHeightimpl) {
                iRound2 = iM2735getMinHeightimpl;
            }
            if (iRound2 <= iM2733getMaxHeightimpl) {
                iM2733getMaxHeightimpl = iRound2;
            }
            i = iM2733getMaxHeightimpl;
        } else {
            int iM2735getMinHeightimpl2 = Constraints.m2735getMinHeightimpl(j);
            int iM2733getMaxHeightimpl2 = Constraints.m2733getMaxHeightimpl(j);
            iM2733getMaxHeightimpl = iM2735getMinHeightimpl2;
            i = iM2733getMaxHeightimpl2;
        }
        final Placeable placeableMo1926measureBRTryo0 = measurable.mo1926measureBRTryo0(ConstraintsKt.Constraints(iM2736getMinWidthimpl, iM2734getMaxWidthimpl, iM2733getMaxHeightimpl, i));
        return MeasureScope.layout$default(measureScope, placeableMo1926measureBRTryo0.getWidth(), placeableMo1926measureBRTryo0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.FillNode$measure$1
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
}
