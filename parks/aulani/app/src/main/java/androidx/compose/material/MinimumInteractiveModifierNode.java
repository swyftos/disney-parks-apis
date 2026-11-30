package androidx.compose.material;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.DpSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: InteractiveComponentSize.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/material/MinimumInteractiveModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "<init>", "()V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MinimumInteractiveModifierNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, LayoutModifierNode {
    public static final int $stable = 0;

    public static /* synthetic */ Unit $r8$lambda$UO1guEcCe4JNpA0PrjArbMOt5CM(int r0, Placeable r1, int r2, Placeable.PlacementScope r3) {
        return measure_3p2s80s$lambda$0(r0, r1, r2, r3);
    }

    static {
        $stable = Modifier.Node.$stable;
    }

    public MinimumInteractiveModifierNode() {
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m2395measure3p2s80s(MeasureScope r10, Measurable r11, long r12) {
        if (isAttached() == true) goto L5;
    L7:
        boolean r9 = false;
    L8:
        long r0 = InteractiveComponentSizeKt.access$getMinimumInteractiveComponentSize$p();
        final Placeable r13 = r11.measure-BRTryo0(r12);
        if (r9 == false) goto L11;
        int r14 = Math.max(r13.getWidth(), r10.roundToPx-0680j_4(DpSize.getWidth-D9Ej5fM(r0)));
    L12:
        final int r3 = r14;
        if (r9 == false) goto L15;
        int r15 = Math.max(r13.getHeight(), r10.roundToPx-0680j_4(DpSize.getHeight-D9Ej5fM(r0)));
    L16:
        final int r4 = r15;
        return MeasureScope.layout$default(r10, r3, r4, null, new MinimumInteractiveModifierNode$$ExternalSyntheticLambda0(r3, r13, r4), 4, null);
    L15:
        r15 = r13.getHeight();
        goto L16
    L11:
        r14 = r13.getWidth();
        goto L12
    L5:
        if (((Boolean) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentEnforcement())).booleanValue() == false) goto L7;
        r9 = true;
        goto L8
    }

    private static final Unit measure_3p2s80s$lambda$0(int r8, Placeable r9, int r10, Placeable.PlacementScope r11) {
        Placeable.PlacementScope.place$default(r11, r9, MathKt.roundToInt((r8 - r9.getWidth()) / 2.0f), MathKt.roundToInt((r10 - r9.getHeight()) / 2.0f), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
