package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AlignmentLine.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a/\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\t2\b\b\u0002\u0010\u0006\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\f\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a;\u0010\u0013\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\"\u0018\u0010\u001c\u001a\u00020\u001d*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"paddingFrom", "Landroidx/compose/ui/Modifier;", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "before", "Landroidx/compose/ui/unit/Dp;", "after", "paddingFrom-4j6BHR0", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/AlignmentLine;FF)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/TextUnit;", "paddingFrom-Y_r0B1c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/AlignmentLine;JJ)Landroidx/compose/ui/Modifier;", "paddingFromBaseline", "top", "bottom", "paddingFromBaseline-VpY3zN4", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "paddingFromBaseline-wCyjxdI", "(Landroidx/compose/ui/Modifier;JJ)Landroidx/compose/ui/Modifier;", "alignmentLineOffsetMeasure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "alignmentLineOffsetMeasure-tjqqzMA", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/AlignmentLine;FFLandroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "horizontal", "", "getHorizontal", "(Landroidx/compose/ui/layout/AlignmentLine;)Z", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AlignmentLineKt {
    public static /* synthetic */ Unit $r8$lambda$Tn40kTxX2qZmKo2A0c4NyE0LEoc(AlignmentLine r0, float r1, int r2, int r3, int r4, Placeable r5, int r6, Placeable.PlacementScope r7) {
        return alignmentLineOffsetMeasure_tjqqzMA$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    /* JADX INFO: renamed from: access$alignmentLineOffsetMeasure-tjqqzMA, reason: not valid java name */
    public static final /* synthetic */ MeasureResult m813access$alignmentLineOffsetMeasuretjqqzMA(MeasureScope r0, AlignmentLine r1, float r2, float r3, Measurable r4, long r5) {
        return m814alignmentLineOffsetMeasuretjqqzMA(r0, r1, r2, r3, r4, r5);
    }

    /* JADX INFO: renamed from: paddingFrom-4j6BHR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m816paddingFrom4j6BHR0$default(Modifier r0, AlignmentLine r1, float r2, float r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = Dp.Companion.getUnspecified-D9Ej5fM();
    L6:
        if ((r4 & 4) == 0) goto L9;
        r3 = Dp.Companion.getUnspecified-D9Ej5fM();
    L9:
        return m815paddingFrom4j6BHR0(r0, r1, r2, r3);
    }

    /* JADX INFO: renamed from: paddingFrom-4j6BHR0, reason: not valid java name */
    public static final Modifier m815paddingFrom4j6BHR0(Modifier r6, final AlignmentLine r7, final float r8, final float r9) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new AlignmentLineKt$paddingFrom4j6BHR0$$inlined$debugInspectorInfo$1(r7, r8, r9);
    L7:
        return r6.then(new AlignmentLineOffsetDpElement(r7, r8, r9, r1, null));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: paddingFrom-Y_r0B1c$default, reason: not valid java name */
    public static /* synthetic */ Modifier m818paddingFromY_r0B1c$default(Modifier r6, AlignmentLine r7, long r8, long r10, int r12, Object r13) {
        if ((r12 & 2) == 0) goto L5;
        r8 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L5:
        long r2 = r8;
        if ((r12 & 4) == 0) goto L9;
        r10 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L9:
        return m817paddingFromY_r0B1c(r6, r7, r2, r10);
    }

    /* JADX INFO: renamed from: paddingFrom-Y_r0B1c, reason: not valid java name */
    public static final Modifier m817paddingFromY_r0B1c(Modifier r8, final AlignmentLine r9, final long r10, final long r12) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        AlignmentLine r1 = r9;
        long r2 = r10;
        long r4 = r12;
        Function1<InspectorInfo, Unit> r11 = new AlignmentLineKt$paddingFromY_r0B1c$$inlined$debugInspectorInfo$1(r9, r10, r12);
    L7:
        return r8.then(new AlignmentLineOffsetTextUnitElement(r1, r2, r4, r11, null));
    L5:
        r1 = r9;
        r2 = r10;
        r4 = r12;
        r11 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    /* JADX INFO: renamed from: paddingFromBaseline-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m820paddingFromBaselineVpY3zN4$default(Modifier r0, float r1, float r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = Dp.Companion.getUnspecified-D9Ej5fM();
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = Dp.Companion.getUnspecified-D9Ej5fM();
    L9:
        return m819paddingFromBaselineVpY3zN4(r0, r1, r2);
    }

    /* JADX INFO: renamed from: paddingFromBaseline-wCyjxdI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m822paddingFromBaselinewCyjxdI$default(Modifier r0, long r1, long r3, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = TextUnit.Companion.getUnspecified-XSAIIZE();
    L9:
        return m821paddingFromBaselinewCyjxdI(r0, r1, r3);
    }

    /* JADX INFO: renamed from: alignmentLineOffsetMeasure-tjqqzMA, reason: not valid java name */
    private static final MeasureResult m814alignmentLineOffsetMeasuretjqqzMA(MeasureScope r13, final AlignmentLine r14, final float r15, float r16, Measurable r17, long r18) {
        if (getHorizontal(r14) == false) goto L5;
        long r3 = Constraints.copy-Zbe2FdA$default(r18, 0, 0, 0, 0, 11, null);
    L6:
        final Placeable r11 = r17.measure-BRTryo0(r3);
        int r0 = r11.get(r14);
        if (r0 != Integer.MIN_VALUE) goto L11;
        r0 = 0;
    L11:
        if (getHorizontal(r14) == false) goto L13;
        int r1 = r11.getHeight();
    L15:
        if (getHorizontal(r14) == false) goto L17;
        int r4 = Constraints.getMaxHeight-impl(r18);
    L19:
        if (Float.isNaN(r15) == true) goto L21;
        int r5 = r13.roundToPx-0680j_4(r15);
    L22:
        int r6 = r4 - r1;
        final int r8 = RangesKt.coerceIn(r5 - r0, 0, r6);
        if (Float.isNaN(r16) == true) goto L25;
        int r7 = r13.roundToPx-0680j_4(r16);
    L26:
        final int r10 = RangesKt.coerceIn((r7 - r1) + r0, 0, r6 - r8);
        if (getHorizontal(r14) == false) goto L29;
        int r2 = r11.getWidth();
    L30:
        final int r9 = r2;
        if (getHorizontal(r14) == false) goto L33;
        int r12 = Math.max((r11.getHeight() + r8) + r10, Constraints.getMinHeight-impl(r18));
    L34:
        final int r19 = r12;
        return MeasureScope.layout$default(r13, r9, r19, null, new AlignmentLineKt$$ExternalSyntheticLambda0(r14, r15, r8, r9, r10, r11, r19), 4, null);
    L33:
        r12 = r11.getHeight();
        goto L34
    L29:
        r2 = Math.max((r11.getWidth() + r8) + r10, Constraints.getMinWidth-impl(r18));
        goto L30
    L25:
        r7 = 0;
        goto L26
    L21:
        r5 = 0;
        goto L22
    L17:
        r4 = Constraints.getMaxWidth-impl(r18);
        goto L19
    L13:
        r1 = r11.getWidth();
        goto L15
    L5:
        r3 = Constraints.copy-Zbe2FdA$default(r18, 0, 0, 0, 0, 14, null);
        goto L6
    }

    private static final Unit alignmentLineOffsetMeasure_tjqqzMA$lambda$3(AlignmentLine r9, float r10, int r11, int r12, int r13, Placeable r14, int r15, Placeable.PlacementScope r16) {
        if (getHorizontal(r9) == false) goto L6;
        int r4 = 0;
    L10:
        if (getHorizontal(r9) == true) goto L13;
        int r5 = 0;
    L17:
        Placeable.PlacementScope.placeRelative$default(r16, r14, r4, r5, 0.0f, 4, null);
        return Unit.INSTANCE;
    L13:
        if (Dp.equals-impl0(r10, Dp.Companion.getUnspecified-D9Ej5fM()) == false) goto L16;
        r11 = (r15 - r13) - r14.getHeight();
    L16:
        r5 = r11;
        goto L17
    L6:
        if (Dp.equals-impl0(r10, Dp.Companion.getUnspecified-D9Ej5fM()) == true) goto L8;
        r4 = r11;
        goto L10
    L8:
        r4 = (r12 - r13) - r14.getWidth();
        goto L10
    }

    private static final boolean getHorizontal(AlignmentLine r0) {
        return r0 instanceof HorizontalAlignmentLine;
    }

    /* JADX INFO: renamed from: paddingFromBaseline-VpY3zN4, reason: not valid java name */
    public static final Modifier m819paddingFromBaselineVpY3zN4(Modifier r7, float r8, float r9) {
        if (Float.isNaN(r8) == true) goto L5;
        Modifier r10 = m816paddingFrom4j6BHR0$default(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline(), r8, 0.0f, 4, null);
    L6:
        Modifier r11 = r7.then(r10);
        if (Float.isNaN(r9) == true) goto L9;
        Modifier r12 = m816paddingFrom4j6BHR0$default(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline(), 0.0f, r9, 2, null);
    L11:
        return r11.then(r12);
    L9:
        r12 = Modifier.Companion;
        goto L11
    L5:
        r10 = Modifier.Companion;
        goto L6
    }

    /* JADX INFO: renamed from: paddingFromBaseline-wCyjxdI, reason: not valid java name */
    public static final Modifier m821paddingFromBaselinewCyjxdI(Modifier r12, long r13, long r15) {
        if (TextUnit.getRawType-impl(r13) != 0) goto L5;
        Modifier r14 = (Modifier) Modifier.Companion;
    L6:
        Modifier r16 = r12.then(r14);
        if (TextUnit.getRawType-impl(r15) != 0) goto L9;
        Modifier r17 = (Modifier) Modifier.Companion;
    L11:
        return r16.then(r17);
    L9:
        r17 = m818paddingFromY_r0B1c$default(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline(), 0, r15, 2, null);
        goto L11
    L5:
        r14 = m818paddingFromY_r0B1c$default(Modifier.Companion, androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline(), r13, 0, 4, null);
        goto L6
    }
}
