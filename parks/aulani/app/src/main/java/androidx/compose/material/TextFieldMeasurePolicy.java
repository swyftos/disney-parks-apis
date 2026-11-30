package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.internal.LayoutUtilKt;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.util.ListUtilsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ)\u0010\n\u001a\u00020\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\"\u0010\u0019\u001a\u00020\u0015*\u00020\u00162\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\"\u0010\u001a\u001a\u00020\u0015*\u00020\u00162\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\"\u0010\u001c\u001a\u00020\u0015*\u00020\u00162\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J8\u0010\u001d\u001a\u00020\u00152\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u001b\u001a\u00020\u00152\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u001fH\u0002J<\u0010 \u001a\u00020\u0015*\u00020\u00162\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u0018\u001a\u00020\u00152\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u001fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/compose/material/TextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "singleLine", "", "animationProgress", "", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "<init>", "(ZFLandroidx/compose/foundation/layout/PaddingValues;)V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "minIntrinsicHeight", "maxIntrinsicWidth", "height", "minIntrinsicWidth", "intrinsicWidth", "intrinsicMeasurer", "Lkotlin/Function2;", "intrinsicHeight", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class TextFieldMeasurePolicy implements MeasurePolicy {
    private final float animationProgress;
    private final PaddingValues paddingValues;
    private final boolean singleLine;

    /* JADX INFO: renamed from: $r8$lambda$-NK5n3sDYoM38-PMUtTdpDi81AU, reason: not valid java name */
    public static /* synthetic */ int m2584$r8$lambda$NK5n3sDYoM38PMUtTdpDi81AU(IntrinsicMeasurable r0, int r1) {
        return minIntrinsicHeight$lambda$8(r0, r1);
    }

    public static /* synthetic */ int $r8$lambda$FprGwUjQqbY3Pfz6aXWM5FbL2dY(IntrinsicMeasurable r0, int r1) {
        return maxIntrinsicHeight$lambda$7(r0, r1);
    }

    public static /* synthetic */ int $r8$lambda$ZOMnXH4xWQHm9mHKwDtcWo3r9_M(IntrinsicMeasurable r0, int r1) {
        return maxIntrinsicWidth$lambda$9(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$e4Jrw-M9ISoI2CV_U6Udnm31uHo, reason: not valid java name */
    public static /* synthetic */ Unit m2585$r8$lambda$e4JrwM9ISoI2CV_U6Udnm31uHo(Placeable r0, int r1, int r2, int r3, int r4, Placeable r5, Placeable r6, Placeable r7, Placeable r8, TextFieldMeasurePolicy r9, int r10, int r11, MeasureScope r12, Placeable.PlacementScope r13) {
        return measure_3p2s80s$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    /* JADX INFO: renamed from: $r8$lambda$y-v0OwDTjK_3RZO0_MIgd2hIltQ, reason: not valid java name */
    public static /* synthetic */ int m2586$r8$lambda$yv0OwDTjK_3RZO0_MIgd2hIltQ(IntrinsicMeasurable r0, int r1) {
        return minIntrinsicWidth$lambda$10(r0, r1);
    }

    public TextFieldMeasurePolicy(boolean r1, float r2, PaddingValues r3) {
        this.singleLine = r1;
        this.animationProgress = r2;
        this.paddingValues = r3;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m2587measure3p2s80s(MeasureScope r26, List<? extends Measurable> r27, long r28) {
        final TextFieldMeasurePolicy r10 = this;
        final MeasureScope r13 = r26;
        List<? extends Measurable> r0 = r27;
        final int r2 = r13.roundToPx-0680j_4(r10.paddingValues.mo959calculateTopPaddingD9Ej5fM());
        int r1 = r13.roundToPx-0680j_4(r10.paddingValues.mo956calculateBottomPaddingD9Ej5fM());
        final int r12 = r13.roundToPx-0680j_4(TextFieldKt.getTextFieldTopPadding());
        long r3 = Constraints.copy-Zbe2FdA$default(r28, 0, 0, 0, 0, 10, null);
        List<? extends Measurable> r9 = r0;
        int r5 = r9.size();
        int r6 = 0;
    L3:
        Placeable r22 = null;
        if (r6 >= r5) goto L9;
        Measurable r7 = r0.get(r6);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r7), TextFieldImplKt.LeadingId) == true) goto L10;
        r6 = r6 + 1;
    L10:
        Measurable r8 = r7;
        if (r8 == null) goto L13;
        Placeable r24 = r8.measure-BRTryo0(r3);
    L14:
        int r14 = TextFieldImplKt.widthOrZero(r24);
        int r11 = r9.size();
        int r15 = 0;
    L15:
        if (r15 >= r11) goto L20;
        Measurable r16 = r0.get(r15);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r16), TextFieldImplKt.TrailingId) == true) goto L21;
        r15 = r15 + 1;
    L21:
        Measurable r17 = r16;
        if (r17 == null) goto L24;
        Placeable r18 = r17.measure-BRTryo0(ConstraintsKt.offset-NN6Ew-U$default(r3, -r14, 0, 2, null));
    L25:
        int r19 = -r1;
        int r20 = -(r14 + TextFieldImplKt.widthOrZero(r18));
        long r4 = ConstraintsKt.offset-NN6Ew-U(r3, r20, r19);
        int r21 = r9.size();
        int r110 = 0;
    L26:
        if (r110 >= r21) goto L31;
        Measurable r111 = r0.get(r110);
        int r112 = r1;
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r111), TextFieldImplKt.LabelId) == true) goto L32;
        r110 = r110 + 1;
        r1 = r112;
    L32:
        Measurable r113 = r111;
        if (r113 == null) goto L35;
        Placeable r23 = r113.measure-BRTryo0(r4);
    L36:
        if (r23 == null) goto L41;
        final int r25 = r23.get(AlignmentLineKt.getLastBaseline());
        if (r25 != Integer.MIN_VALUE) goto L42;
        r25 = r23.getHeight();
    L42:
        final int r114 = Math.max(r25, r2);
        if (r23 == null) goto L45;
        int r29 = (r19 - r12) - r114;
    L46:
        Placeable r30 = r23;
        long r115 = ConstraintsKt.offset-NN6Ew-U(Constraints.copy-Zbe2FdA$default(r28, 0, 0, 0, 0, 11, null), r20, r29);
        int r31 = r9.size();
        int r32 = 0;
    L47:
        if (r32 >= r31) goto L67;
        Measurable r33 = r0.get(r32);
        int r116 = r31;
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r33), TextFieldImplKt.TextFieldId) == true) goto L50;
        r32 = r32 + 1;
        r10 = this;
        r13 = r26;
        r0 = r27;
        r30 = r30;
        r31 = r116;
        goto L47
    L50:
        final Placeable r34 = r33.measure-BRTryo0(r115);
        long r35 = Constraints.copy-Zbe2FdA$default(r115, 0, 0, 0, 0, 14, null);
        int r36 = r9.size();
        int r37 = 0;
    L51:
        if (r37 >= r36) goto L56;
        Measurable r117 = r0.get(r37);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r117), TextFieldImplKt.PlaceholderId) == true) goto L57;
        r37 = r37 + 1;
        r0 = r27;
    L57:
        Measurable r118 = r117;
        if (r118 == null) goto L60;
        r22 = r118.measure-BRTryo0(r35);
    L60:
        final Placeable r38 = r22;
        final int r39 = TextFieldKt.m2580access$calculateWidthVsPV1Ek(TextFieldImplKt.widthOrZero(r24), TextFieldImplKt.widthOrZero(r18), r34.getWidth(), TextFieldImplKt.widthOrZero(r30), TextFieldImplKt.widthOrZero(r38), r28);
        int r119 = r34.getHeight();
        if (r30 == null) goto L63;
        boolean r120 = true;
    L64:
        final int r40 = TextFieldKt.m2579access$calculateHeightO3s9Psw(r119, r120, r114, TextFieldImplKt.heightOrZero(r24), TextFieldImplKt.heightOrZero(r18), TextFieldImplKt.heightOrZero(r38), r28, r13.getDensity(), r10.paddingValues);
        final Placeable r41 = r18;
        final Placeable r42 = r30;
        final Placeable r43 = r24;
        return MeasureScope.layout$default(r26, r39, r40, null, new TextFieldMeasurePolicy$$ExternalSyntheticLambda1(r42, r2, r25, r39, r40, r34, r38, r43, r41, r10, r114, r12, r13), 4, null);
    L63:
        r120 = false;
        goto L64
    L56:
        r117 = null;
        goto L57
    L67:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    L45:
        r29 = (-r2) - r112;
        goto L46
    L41:
        r25 = 0;
        goto L42
    L35:
        r23 = null;
        goto L36
    L31:
        r112 = r1;
        r111 = null;
        goto L32
    L24:
        r18 = null;
        goto L25
    L20:
        r16 = null;
        goto L21
    L13:
        r24 = null;
        goto L14
    L9:
        r7 = null;
        goto L10
    }

    private static final Unit measure_3p2s80s$lambda$6(Placeable r16, int r17, int r18, int r19, int r20, Placeable r21, Placeable r22, Placeable r23, Placeable r24, TextFieldMeasurePolicy r25, int r26, int r27, MeasureScope r28, Placeable.PlacementScope r29) {
        if (r16 == null) goto L5;
        int r12 = RangesKt.coerceAtLeast(r17 - r18, 0);
        TextFieldKt.access$placeWithLabel(r29, r19, r20, r21, r16, r22, r23, r24, r25.singleLine, r12, r26 + r27, r25.animationProgress, r28.getDensity());
    L7:
        return Unit.INSTANCE;
    L5:
        TextFieldKt.access$placeWithoutLabel(r29, r19, r20, r21, r22, r23, r24, r25.singleLine, r28.getDensity(), r25.paddingValues);
        goto L7
    }

    public int maxIntrinsicHeight(IntrinsicMeasureScope r2, List<? extends IntrinsicMeasurable> r3, int r4) {
        return intrinsicHeight(r2, r3, r4, new TextFieldMeasurePolicy$$ExternalSyntheticLambda3());
    }

    private static final int maxIntrinsicHeight$lambda$7(IntrinsicMeasurable r0, int r1) {
        return r0.maxIntrinsicHeight(r1);
    }

    public int minIntrinsicHeight(IntrinsicMeasureScope r2, List<? extends IntrinsicMeasurable> r3, int r4) {
        return intrinsicHeight(r2, r3, r4, new TextFieldMeasurePolicy$$ExternalSyntheticLambda2());
    }

    private static final int minIntrinsicHeight$lambda$8(IntrinsicMeasurable r0, int r1) {
        return r0.minIntrinsicHeight(r1);
    }

    public int maxIntrinsicWidth(IntrinsicMeasureScope r1, List<? extends IntrinsicMeasurable> r2, int r3) {
        return intrinsicWidth(r2, r3, new TextFieldMeasurePolicy$$ExternalSyntheticLambda0());
    }

    private static final int maxIntrinsicWidth$lambda$9(IntrinsicMeasurable r0, int r1) {
        return r0.maxIntrinsicWidth(r1);
    }

    public int minIntrinsicWidth(IntrinsicMeasureScope r1, List<? extends IntrinsicMeasurable> r2, int r3) {
        return intrinsicWidth(r2, r3, new TextFieldMeasurePolicy$$ExternalSyntheticLambda4());
    }

    private static final int minIntrinsicWidth$lambda$10(IntrinsicMeasurable r0, int r1) {
        return r0.minIntrinsicWidth(r1);
    }

    private final int intrinsicWidth(List<? extends IntrinsicMeasurable> r17, int r18, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> r19) {
        List<? extends IntrinsicMeasurable> r2 = r17;
        int r3 = r2.size();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L52;
        IntrinsicMeasurable r6 = r17.get(r5);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r6), TextFieldImplKt.TextFieldId) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        int r7 = ((Number) r19.invoke(r6, Integer.valueOf(r18))).intValue();
        int r8 = r2.size();
        int r9 = 0;
    L7:
        IntrinsicMeasurable r10 = null;
        if (r9 >= r8) goto L13;
        IntrinsicMeasurable r11 = r17.get(r9);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r11), TextFieldImplKt.LabelId) == true) goto L14;
        r9 = r9 + 1;
    L14:
        IntrinsicMeasurable r12 = r11;
        if (r12 == null) goto L17;
        int r13 = ((Number) r19.invoke(r12, Integer.valueOf(r18))).intValue();
    L18:
        int r14 = r2.size();
        int r15 = 0;
    L19:
        if (r15 >= r14) goto L24;
        IntrinsicMeasurable r16 = r17.get(r15);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r16), TextFieldImplKt.TrailingId) == true) goto L25;
        r15 = r15 + 1;
    L25:
        IntrinsicMeasurable r20 = r16;
        if (r20 == null) goto L28;
        int r21 = ((Number) r19.invoke(r20, Integer.valueOf(r18))).intValue();
    L29:
        int r22 = r2.size();
        int r23 = 0;
    L30:
        if (r23 >= r22) goto L35;
        IntrinsicMeasurable r110 = r17.get(r23);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r110), TextFieldImplKt.LeadingId) == true) goto L36;
        r23 = r23 + 1;
    L36:
        IntrinsicMeasurable r111 = r110;
        if (r111 == null) goto L39;
        int r24 = ((Number) r19.invoke(r111, Integer.valueOf(r18))).intValue();
    L40:
        int r25 = r2.size();
        int r26 = 0;
    L41:
        if (r26 >= r25) goto L46;
        IntrinsicMeasurable r112 = r17.get(r26);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r112), TextFieldImplKt.PlaceholderId) == true) goto L44;
        r26 = r26 + 1;
        goto L41
    L44:
        r10 = r112;
    L46:
        IntrinsicMeasurable r27 = r10;
        if (r27 == null) goto L50;
        r4 = ((Number) r19.invoke(r27, Integer.valueOf(r18))).intValue();
    L50:
        return TextFieldKt.m2580access$calculateWidthVsPV1Ek(r24, r21, r7, r13, r4, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null));
    L39:
        r24 = 0;
        goto L40
    L35:
        r110 = null;
        goto L36
    L28:
        r21 = 0;
        goto L29
    L24:
        r16 = null;
        goto L25
    L17:
        r13 = 0;
        goto L18
    L13:
        r11 = null;
        goto L14
    L52:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    private final int intrinsicHeight(IntrinsicMeasureScope r18, List<? extends IntrinsicMeasurable> r19, int r20, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> r21) {
        List<? extends IntrinsicMeasurable> r2 = r19;
        int r3 = r2.size();
        boolean r4 = false;
        int r5 = 0;
    L3:
        IntrinsicMeasurable r6 = null;
        if (r5 >= r3) goto L9;
        IntrinsicMeasurable r7 = r19.get(r5);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r7), TextFieldImplKt.LeadingId) == true) goto L10;
        r5 = r5 + 1;
    L10:
        IntrinsicMeasurable r8 = r7;
        if (r8 == null) goto L13;
        int r9 = r20;
        int r10 = LayoutUtilKt.subtractConstraintSafely(r9, r8.maxIntrinsicWidth(Integer.MAX_VALUE));
        int r11 = ((Number) r21.invoke(r8, Integer.valueOf(r9))).intValue();
    L14:
        int r12 = r2.size();
        int r13 = 0;
    L15:
        if (r13 >= r12) goto L20;
        IntrinsicMeasurable r14 = r19.get(r13);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r14), TextFieldImplKt.TrailingId) == true) goto L21;
        r13 = r13 + 1;
    L21:
        IntrinsicMeasurable r15 = r14;
        if (r15 == null) goto L24;
        r10 = LayoutUtilKt.subtractConstraintSafely(r10, r15.maxIntrinsicWidth(Integer.MAX_VALUE));
        int r16 = ((Number) r21.invoke(r15, Integer.valueOf(r9))).intValue();
    L25:
        int r17 = r2.size();
        int r22 = 0;
    L26:
        if (r22 >= r17) goto L31;
        IntrinsicMeasurable r23 = r19.get(r22);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r23), TextFieldImplKt.LabelId) == true) goto L32;
        r22 = r22 + 1;
    L32:
        IntrinsicMeasurable r24 = r23;
        if (r24 == null) goto L35;
        int r25 = ((Number) r21.invoke(r24, Integer.valueOf(r10))).intValue();
    L36:
        int r26 = r2.size();
        int r27 = 0;
    L37:
        if (r27 >= r26) goto L55;
        IntrinsicMeasurable r28 = r19.get(r27);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r28), TextFieldImplKt.TextFieldId) == true) goto L40;
        r27 = r27 + 1;
        goto L37
    L40:
        int r29 = ((Number) r21.invoke(r28, Integer.valueOf(r10))).intValue();
        int r30 = r2.size();
        int r31 = 0;
    L41:
        if (r31 >= r30) goto L46;
        IntrinsicMeasurable r32 = r19.get(r31);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r32), TextFieldImplKt.PlaceholderId) == true) goto L44;
        r31 = r31 + 1;
        goto L41
    L44:
        r6 = r32;
    L46:
        IntrinsicMeasurable r33 = r6;
        if (r33 == null) goto L49;
        int r110 = ((Number) r21.invoke(r33, Integer.valueOf(r10))).intValue();
    L50:
        if (r25 <= 0) goto L53;
        r4 = true;
    L53:
        return TextFieldKt.m2579access$calculateHeightO3s9Psw(r29, r4, r25, r11, r16, r110, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null), r18.getDensity(), this.paddingValues);
    L49:
        r110 = 0;
        goto L50
    L55:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    L35:
        r25 = 0;
        goto L36
    L31:
        r23 = null;
        goto L32
    L24:
        r16 = 0;
        goto L25
    L20:
        r14 = null;
        goto L21
    L13:
        r9 = r20;
        r11 = 0;
        r10 = r9;
        goto L14
    L9:
        r7 = null;
        goto L10
    }
}
