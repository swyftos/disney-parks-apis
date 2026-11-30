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
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0014\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0019\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ#\u0010\u001d\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ#\u0010\u001e\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001aR(\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R(\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R(\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u00102\u001a\u00020\u000f*\u00020/8BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b0\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00063"}, d2 = {"Landroidx/compose/foundation/layout/SizeNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/unit/Dp;", "minWidth", "minHeight", "maxWidth", "maxHeight", "", "enforceIncoming", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "measure", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "height", "minIntrinsicWidth", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "width", "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", CoreConstants.Wrapper.Type.FLUTTER, "getMinWidth-D9Ej5fM", "()F", "setMinWidth-0680j_4", "(F)V", "getMinHeight-D9Ej5fM", "setMinHeight-0680j_4", "getMaxWidth-D9Ej5fM", "setMaxWidth-0680j_4", "getMaxHeight-D9Ej5fM", "setMaxHeight-0680j_4", "Z", "getEnforceIncoming", "()Z", "setEnforceIncoming", "(Z)V", "Landroidx/compose/ui/unit/Density;", "getTargetConstraints-OenEA2s", "(Landroidx/compose/ui/unit/Density;)J", "targetConstraints", "foundation-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1134:1\n97#2:1135\n97#2:1137\n97#2:1139\n97#2:1150\n97#2:1161\n97#2:1163\n97#2:1165\n97#2:1167\n105#3:1136\n105#3:1138\n101#3,10:1140\n101#3,10:1151\n110#3:1162\n105#3:1164\n110#3:1166\n105#3:1168\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeNode\n*L\n789#1:1135\n795#1:1137\n801#1:1139\n809#1:1150\n834#1:1161\n840#1:1163\n846#1:1165\n852#1:1167\n790#1:1136\n796#1:1138\n802#1:1140,10\n810#1:1151,10\n837#1:1162\n843#1:1164\n849#1:1166\n855#1:1168\n*E\n"})
final class SizeNode extends Modifier.Node implements LayoutModifierNode {
    private boolean enforceIncoming;
    private float maxHeight;
    private float maxWidth;
    private float minHeight;
    private float minWidth;

    public /* synthetic */ SizeNode(float f, float f2, float f3, float f4, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, z);
    }

    /* JADX INFO: renamed from: setMinWidth-0680j_4, reason: not valid java name */
    public final void m319setMinWidth0680j_4(float f) {
        this.minWidth = f;
    }

    /* JADX INFO: renamed from: setMinHeight-0680j_4, reason: not valid java name */
    public final void m318setMinHeight0680j_4(float f) {
        this.minHeight = f;
    }

    /* JADX INFO: renamed from: setMaxWidth-0680j_4, reason: not valid java name */
    public final void m317setMaxWidth0680j_4(float f) {
        this.maxWidth = f;
    }

    /* JADX INFO: renamed from: setMaxHeight-0680j_4, reason: not valid java name */
    public final void m316setMaxHeight0680j_4(float f) {
        this.maxHeight = f;
    }

    public final void setEnforceIncoming(boolean z) {
        this.enforceIncoming = z;
    }

    private SizeNode(float f, float f2, float f3, float f4, boolean z) {
        this.minWidth = f;
        this.minHeight = f2;
        this.maxWidth = f3;
        this.maxHeight = f4;
        this.enforceIncoming = z;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX INFO: renamed from: getTargetConstraints-OenEA2s, reason: not valid java name */
    private final long m315getTargetConstraintsOenEA2s(Density density) {
        int iMo200roundToPx0680j_4;
        int iMo200roundToPx0680j_5;
        int iMo200roundToPx0680j_6;
        int i = 0;
        if (Float.isNaN(this.maxWidth)) {
            iMo200roundToPx0680j_4 = Integer.MAX_VALUE;
        } else {
            iMo200roundToPx0680j_4 = density.mo200roundToPx0680j_4(this.maxWidth);
            if (iMo200roundToPx0680j_4 < 0) {
                iMo200roundToPx0680j_4 = 0;
            }
        }
        if (Float.isNaN(this.maxHeight)) {
            iMo200roundToPx0680j_5 = Integer.MAX_VALUE;
        } else {
            iMo200roundToPx0680j_5 = density.mo200roundToPx0680j_4(this.maxHeight);
            if (iMo200roundToPx0680j_5 < 0) {
                iMo200roundToPx0680j_5 = 0;
            }
        }
        if (Float.isNaN(this.minWidth)) {
            iMo200roundToPx0680j_6 = 0;
        } else {
            iMo200roundToPx0680j_6 = density.mo200roundToPx0680j_4(this.minWidth);
            if (iMo200roundToPx0680j_6 < 0) {
                iMo200roundToPx0680j_6 = 0;
            }
            if (iMo200roundToPx0680j_6 > iMo200roundToPx0680j_4) {
                iMo200roundToPx0680j_6 = iMo200roundToPx0680j_4;
            }
            if (iMo200roundToPx0680j_6 == Integer.MAX_VALUE) {
                iMo200roundToPx0680j_6 = 0;
            }
        }
        if (!Float.isNaN(this.minHeight)) {
            int iMo200roundToPx0680j_7 = density.mo200roundToPx0680j_4(this.minHeight);
            if (iMo200roundToPx0680j_7 < 0) {
                iMo200roundToPx0680j_7 = 0;
            }
            if (iMo200roundToPx0680j_7 > iMo200roundToPx0680j_5) {
                iMo200roundToPx0680j_7 = iMo200roundToPx0680j_5;
            }
            if (iMo200roundToPx0680j_7 != Integer.MAX_VALUE) {
                i = iMo200roundToPx0680j_7;
            }
        }
        return ConstraintsKt.Constraints(iMo200roundToPx0680j_6, iMo200roundToPx0680j_4, i, iMo200roundToPx0680j_5);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo13measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM2429getMinWidthimpl;
        int iM2427getMaxWidthimpl;
        int iM2428getMinHeightimpl;
        int iM2426getMaxHeightimpl;
        long jConstraints;
        long jM315getTargetConstraintsOenEA2s = m315getTargetConstraintsOenEA2s(measureScope);
        if (this.enforceIncoming) {
            jConstraints = ConstraintsKt.m2439constrainN9IONVI(j, jM315getTargetConstraintsOenEA2s);
        } else {
            if (Float.isNaN(this.minWidth)) {
                iM2429getMinWidthimpl = Constraints.m2429getMinWidthimpl(j);
                int iM2427getMaxWidthimpl2 = Constraints.m2427getMaxWidthimpl(jM315getTargetConstraintsOenEA2s);
                if (iM2429getMinWidthimpl > iM2427getMaxWidthimpl2) {
                    iM2429getMinWidthimpl = iM2427getMaxWidthimpl2;
                }
            } else {
                iM2429getMinWidthimpl = Constraints.m2429getMinWidthimpl(jM315getTargetConstraintsOenEA2s);
            }
            if (Float.isNaN(this.maxWidth)) {
                iM2427getMaxWidthimpl = Constraints.m2427getMaxWidthimpl(j);
                int iM2429getMinWidthimpl2 = Constraints.m2429getMinWidthimpl(jM315getTargetConstraintsOenEA2s);
                if (iM2427getMaxWidthimpl < iM2429getMinWidthimpl2) {
                    iM2427getMaxWidthimpl = iM2429getMinWidthimpl2;
                }
            } else {
                iM2427getMaxWidthimpl = Constraints.m2427getMaxWidthimpl(jM315getTargetConstraintsOenEA2s);
            }
            if (Float.isNaN(this.minHeight)) {
                iM2428getMinHeightimpl = Constraints.m2428getMinHeightimpl(j);
                int iM2426getMaxHeightimpl2 = Constraints.m2426getMaxHeightimpl(jM315getTargetConstraintsOenEA2s);
                if (iM2428getMinHeightimpl > iM2426getMaxHeightimpl2) {
                    iM2428getMinHeightimpl = iM2426getMaxHeightimpl2;
                }
            } else {
                iM2428getMinHeightimpl = Constraints.m2428getMinHeightimpl(jM315getTargetConstraintsOenEA2s);
            }
            if (Float.isNaN(this.maxHeight)) {
                iM2426getMaxHeightimpl = Constraints.m2426getMaxHeightimpl(j);
                int iM2428getMinHeightimpl2 = Constraints.m2428getMinHeightimpl(jM315getTargetConstraintsOenEA2s);
                if (iM2426getMaxHeightimpl < iM2428getMinHeightimpl2) {
                    iM2426getMaxHeightimpl = iM2428getMinHeightimpl2;
                }
            } else {
                iM2426getMaxHeightimpl = Constraints.m2426getMaxHeightimpl(jM315getTargetConstraintsOenEA2s);
            }
            jConstraints = ConstraintsKt.Constraints(iM2429getMinWidthimpl, iM2427getMaxWidthimpl, iM2428getMinHeightimpl, iM2426getMaxHeightimpl);
        }
        final Placeable placeableMo1728measureBRTryo0 = measurable.mo1728measureBRTryo0(jConstraints);
        return MeasureScope.layout$default(measureScope, placeableMo1728measureBRTryo0.getWidth(), placeableMo1728measureBRTryo0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.SizeNode$measure$1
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
        long jM315getTargetConstraintsOenEA2s = m315getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        if (Constraints.m2425getHasFixedWidthimpl(jM315getTargetConstraintsOenEA2s)) {
            return Constraints.m2427getMaxWidthimpl(jM315getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m2440constrainHeightK40F9xA(jM315getTargetConstraintsOenEA2s, i);
        }
        return ConstraintsKt.m2441constrainWidthK40F9xA(jM315getTargetConstraintsOenEA2s, intrinsicMeasurable.minIntrinsicWidth(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM315getTargetConstraintsOenEA2s = m315getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        if (Constraints.m2424getHasFixedHeightimpl(jM315getTargetConstraintsOenEA2s)) {
            return Constraints.m2426getMaxHeightimpl(jM315getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m2441constrainWidthK40F9xA(jM315getTargetConstraintsOenEA2s, i);
        }
        return ConstraintsKt.m2440constrainHeightK40F9xA(jM315getTargetConstraintsOenEA2s, intrinsicMeasurable.minIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM315getTargetConstraintsOenEA2s = m315getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        if (Constraints.m2425getHasFixedWidthimpl(jM315getTargetConstraintsOenEA2s)) {
            return Constraints.m2427getMaxWidthimpl(jM315getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m2440constrainHeightK40F9xA(jM315getTargetConstraintsOenEA2s, i);
        }
        return ConstraintsKt.m2441constrainWidthK40F9xA(jM315getTargetConstraintsOenEA2s, intrinsicMeasurable.maxIntrinsicWidth(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM315getTargetConstraintsOenEA2s = m315getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        if (Constraints.m2424getHasFixedHeightimpl(jM315getTargetConstraintsOenEA2s)) {
            return Constraints.m2426getMaxHeightimpl(jM315getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m2441constrainWidthK40F9xA(jM315getTargetConstraintsOenEA2s, i);
        }
        return ConstraintsKt.m2440constrainHeightK40F9xA(jM315getTargetConstraintsOenEA2s, intrinsicMeasurable.maxIntrinsicHeight(i));
    }
}
