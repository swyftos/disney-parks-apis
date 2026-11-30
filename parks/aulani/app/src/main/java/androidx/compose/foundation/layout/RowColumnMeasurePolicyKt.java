package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: RowColumnMeasurePolicy.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\u001a\u0085\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;", "mainAxisMin", "", "crossAxisMin", "mainAxisMax", "crossAxisMax", "arrangementSpacingInt", "measureScope", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "startIndex", "endIndex", "crossAxisOffset", "", "currentLineIndex", "(Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;IIIIILandroidx/compose/ui/layout/MeasureScope;Ljava/util/List;[Landroidx/compose/ui/layout/Placeable;II[II)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RowColumnMeasurePolicyKt {
    public static /* synthetic */ MeasureResult measure$default(RowColumnMeasurePolicy r15, int r16, int r17, int r18, int r19, int r20, MeasureScope r21, List r22, Placeable[] r23, int r24, int r25, int[] r26, int r27, int r28, Object r29) {
        if ((r28 & 1024) == 0) goto L5;
        int[] r13 = null;
    L7:
        if ((r28 & 2048) == 0) goto L9;
        int r14 = 0;
    L11:
        return measure(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r13, r14);
    L9:
        r14 = r27;
        goto L11
    L5:
        r13 = r26;
        goto L7
    }

    public static final MeasureResult measure(RowColumnMeasurePolicy r29, int r30, int r31, int r32, int r33, int r34, MeasureScope r35, List<? extends Measurable> r36, Placeable[] r37, int r38, int r39, int[] r40, int r41) {
        long r13 = r34;
        int r15 = r39 - r38;
        int[] r0 = new int[r15];
        int r2 = r38;
        float r19 = 0.0f;
        int r3 = 0;
        int r4 = 0;
        boolean r6 = false;
        int r17 = 0;
        int r18 = 0;
    L3:
        int r5 = Integer.MAX_VALUE;
        boolean r20 = true;
        if (r2 >= r39) goto L40;
        IntrinsicMeasurable r1 = (Measurable) r36.get(r2);
        RowColumnParentData r21 = RowColumnImplKt.getRowColumnParentData(r1);
        float r23 = RowColumnImplKt.getWeight(r21);
        if (r6 == true) goto L12;
        if (RowColumnImplKt.isRelative(r21) == true) goto L12;
        r20 = false;
    L12:
        if (r23 <= 0.0f) goto L14;
        r19 = r19 + r23;
        r17 = r17 + 1;
        r0 = r0;
        r2 = r2;
        r13 = r13;
    L39:
        r2 = r2 + 1;
        r6 = r20;
        r0 = r0;
        r13 = r13;
        goto L3
    L14:
        if (r33 != Integer.MAX_VALUE) goto L16;
    L15:
        Integer r7 = null;
    L20:
        int r22 = r32 - r18;
        Placeable r8 = r37[r2];
        if (r8 != null) goto L34;
        if (r7 == null) goto L24;
        int r9 = r7.intValue();
    L25:
        if (r32 == Integer.MAX_VALUE) goto L30;
        if (r22 >= 0) goto L29;
        r5 = 0;
        goto L30
    L29:
        r5 = r22;
    L30:
        if (r7 == null) goto L32;
        int r10 = r7.intValue();
    L33:
        int r14 = r4;
        RowColumnMeasurePolicy r11 = r29;
        r8 = r1.measure-BRTryo0(RowColumnMeasurePolicy.m1059createConstraintsxF2OJ5Q$default(r11, 0, r9, r5, r10, false, 16, null));
    L35:
        int r12 = r11.mainAxisSize(r8);
        int r16 = r11.crossAxisSize(r8);
        r0[r2 - r38] = r12;
        int r24 = r22 - r12;
        if (r24 >= 0) goto L38;
        r24 = 0;
    L38:
        int r25 = Math.min(r34, r24);
        r18 = r18 + (r12 + r25);
        int r26 = Math.max(r14, r16);
        r37[r2] = r8;
        r3 = r25;
        r4 = r26;
        goto L39
    L32:
        r10 = r33;
        goto L33
    L24:
        r9 = 0;
        goto L25
    L34:
        r11 = r29;
        r14 = r4;
        goto L35
    L16:
        if (r21 == null) goto L15;
        FlowLayoutData r27 = r21.getFlowLayoutData();
        if (r27 == null) goto L15;
        r7 = Integer.valueOf(Math.round(r27.getFillCrossAxisFraction() * r33));
        goto L20
    L40:
        int[] r28 = r0;
        long r210 = r13;
        RowColumnMeasurePolicy r42 = r29;
        int r110 = r4;
        if (r17 != 0) goto L44;
        r18 = r18 - r3;
        int r43 = 0;
        int r211 = 0;
    L43:
        int r44 = r110;
        if (r6 == false) goto L110;
        int r45 = r38;
        int r46 = r211;
        int r47 = r46;
    L93:
        if (r45 >= r39) goto L109;
        Placeable r48 = r37[r45];
        Intrinsics.checkNotNull(r48);
        CrossAxisAlignment r49 = RowColumnImplKt.getCrossAxisAlignment(RowColumnImplKt.getRowColumnParentData(r48));
        if (r49 == null) goto L97;
        Integer r50 = r49.calculateAlignmentLinePosition$foundation_layout(r48);
    L98:
        if (r50 == null) goto L108;
        int r51 = r50.intValue();
        int r52 = r42.crossAxisSize(r48);
        if (r51 == Integer.MIN_VALUE) goto L102;
        int r53 = r50.intValue();
    L103:
        r46 = Math.max(r46, r53);
        if (r51 != Integer.MIN_VALUE) goto L107;
        r51 = r52;
    L107:
        r47 = Math.max(r47, r52 - r51);
        goto L108
    L102:
        r53 = r211;
    L108:
        r45 = r45 + 1;
        goto L93
    L97:
        r50 = null;
        goto L98
    L109:
        int r212 = r47;
        int r54 = r46;
        int r55 = r212;
    L111:
        int r56 = r18 + r43;
        if (r56 >= 0) goto L114;
        r56 = r211;
    L114:
        int r57 = Math.max(r56, r30);
        int r58 = Math.max(r44, Math.max(r31, r55 + r54));
        int[] r59 = new int[r15];
        r42.populateMainAxisPositions(r57, r28, r59, r35);
        return r42.placeHelper(r37, r35, r54, r59, r57, r58, r40, r41, r38, r39);
    L110:
        r55 = r211;
        r54 = r55;
        goto L111
    L44:
        if (r32 == Integer.MAX_VALUE) goto L46;
        int r60 = r32;
    L47:
        long r213 = r210 * ((long) (r17 - 1));
        long r61 = ((long) (r60 - r18)) - r213;
        if (r61 >= 0) goto L50;
        r61 = 0;
    L50:
        float r111 = r61 / r19;
        int r62 = r38;
    L51:
        if (r62 >= r39) goto L53;
        r61 = r61 - ((long) Math.round(RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData((Measurable) r36.get(r62))) * r111));
        r62 = r62 + 1;
        goto L51
    L53:
        int r63 = r38;
        int r64 = 0;
    L54:
        if (r63 >= r39) goto L86;
        if (r37[r63] != null) goto L84;
        IntrinsicMeasurable r65 = (Measurable) r36.get(r63);
        RowColumnParentData r66 = RowColumnImplKt.getRowColumnParentData(r65);
        float r112 = RowColumnImplKt.getWeight(r66);
        if (r33 != r5) goto L60;
    L59:
        Integer r113 = null;
    L65:
        if (r112 <= 0.0f) goto L67;
        boolean r114 = true;
    L68:
        if (r114 == true) goto L70;
        InlineClassHelperKt.throwIllegalStateException("All weights <= 0 should have placeables");
    L70:
        int r67 = MathKt.getSign(r61);
        long r214 = r61 - ((long) r67);
        int r68 = 0;
        int r69 = Math.max(0, Math.round(r112 * r111) + r67);
        if (RowColumnImplKt.getFill(r66) == false) goto L75;
        int r115 = Integer.MAX_VALUE;
        if (r69 == Integer.MAX_VALUE) goto L77;
        r68 = r69;
    L77:
        if (r113 == null) goto L79;
        int r70 = r113.intValue();
    L80:
        if (r113 == null) goto L82;
        int r71 = r113.intValue();
    L83:
        r42 = r29;
        Placeable r72 = r65.measure-BRTryo0(r42.mo894createConstraintsxF2OJ5Q(r68, r70, r69, r71, true));
        int r73 = r42.mainAxisSize(r72);
        int r74 = r42.crossAxisSize(r72);
        r28[r63 - r38] = r73;
        r64 = r64 + r73;
        int r75 = Math.max(r110, r74);
        r37[r63] = r72;
        r110 = r75;
        r61 = r214;
    L85:
        r63 = r63 + 1;
        r5 = r115;
        goto L54
    L82:
        r71 = r33;
        goto L83
    L79:
        r70 = 0;
        goto L80
    L75:
        r115 = Integer.MAX_VALUE;
        goto L77
    L67:
        r114 = false;
        goto L68
    L60:
        if (r66 == null) goto L59;
        FlowLayoutData r116 = r66.getFlowLayoutData();
        if (r116 == null) goto L59;
        r113 = Integer.valueOf(Math.round(r116.getFillCrossAxisFraction() * r33));
        goto L65
    L84:
        r115 = r5;
        goto L85
    L86:
        r211 = 0;
        r43 = (int) (((long) r64) + r213);
        int r76 = r32 - r18;
        if (r43 >= 0) goto L89;
        r43 = 0;
    L89:
        if (r43 <= r76) goto L43;
        r43 = r76;
        goto L43
    L46:
        r60 = r30;
        goto L47
    }
}
