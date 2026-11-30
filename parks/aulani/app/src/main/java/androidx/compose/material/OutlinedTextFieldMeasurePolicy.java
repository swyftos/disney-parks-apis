package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.internal.LayoutUtilKt;
import androidx.compose.ui.geometry.Size;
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
import androidx.compose.ui.util.MathHelpersKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutlinedTextField.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u0018\u001a\u00020\u0019*\u00020\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010\u001c\u001a\u00020\u0019H\u0016J\"\u0010\u001d\u001a\u00020\u0019*\u00020\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010\u001c\u001a\u00020\u0019H\u0016J\"\u0010\u001e\u001a\u00020\u0019*\u00020\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010\u001f\u001a\u00020\u0019H\u0016J\"\u0010 \u001a\u00020\u0019*\u00020\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010\u001f\u001a\u00020\u0019H\u0016J<\u0010!\u001a\u00020\u0019*\u00020\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010\u001f\u001a\u00020\u00192\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190#H\u0002J<\u0010$\u001a\u00020\u0019*\u00020\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00122\u0006\u0010\u001c\u001a\u00020\u00192\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190#H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Landroidx/compose/material/OutlinedTextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "onLabelMeasured", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Size;", "", "singleLine", "", "animationProgress", "", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "<init>", "(Lkotlin/jvm/functions/Function1;ZFLandroidx/compose/foundation/layout/PaddingValues;)V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "minIntrinsicHeight", "maxIntrinsicWidth", "height", "minIntrinsicWidth", "intrinsicWidth", "intrinsicMeasurer", "Lkotlin/Function2;", "intrinsicHeight", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class OutlinedTextFieldMeasurePolicy implements MeasurePolicy {
    private final float animationProgress;
    private final Function1<Size, Unit> onLabelMeasured;
    private final PaddingValues paddingValues;
    private final boolean singleLine;

    /* JADX INFO: renamed from: $r8$lambda$6Kgba8idRUaTkT016uXOT8ZkJ-Q, reason: not valid java name */
    public static /* synthetic */ int m2433$r8$lambda$6Kgba8idRUaTkT016uXOT8ZkJQ(IntrinsicMeasurable r0, int r1) {
        return maxIntrinsicHeight$lambda$8(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$G2iOogqcQ91FR-1Mj15PjCnMOL0, reason: not valid java name */
    public static /* synthetic */ int m2434$r8$lambda$G2iOogqcQ91FR1Mj15PjCnMOL0(IntrinsicMeasurable r0, int r1) {
        return minIntrinsicHeight$lambda$9(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$UULeEW1gWgQeYcSQ4OClgy-Zf5k, reason: not valid java name */
    public static /* synthetic */ Unit m2435$r8$lambda$UULeEW1gWgQeYcSQ4OClgyZf5k(int r0, int r1, Placeable r2, Placeable r3, Placeable r4, Placeable r5, Placeable r6, Placeable r7, OutlinedTextFieldMeasurePolicy r8, MeasureScope r9, Placeable.PlacementScope r10) {
        return measure_3p2s80s$lambda$7(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public static /* synthetic */ int $r8$lambda$ePkZYPbAuuEar_X02oCgoK7Sn1w(IntrinsicMeasurable r0, int r1) {
        return maxIntrinsicWidth$lambda$10(r0, r1);
    }

    public static /* synthetic */ int $r8$lambda$sMF0mp0WTioNfp3Mu4Nj4C_PgKs(IntrinsicMeasurable r0, int r1) {
        return minIntrinsicWidth$lambda$11(r0, r1);
    }

    public OutlinedTextFieldMeasurePolicy(Function1<? super Size, Unit> r1, boolean r2, float r3, PaddingValues r4) {
        this.onLabelMeasured = r1;
        this.singleLine = r2;
        this.animationProgress = r3;
        this.paddingValues = r4;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult m2436measure3p2s80s(final MeasureScope r34, List<? extends Measurable> r35, long r36) {
        final OutlinedTextFieldMeasurePolicy r9 = this;
        MeasureScope r0 = r34;
        int r2 = r0.roundToPx-0680j_4(r9.paddingValues.mo956calculateBottomPaddingD9Ej5fM());
        long r3 = Constraints.copy-Zbe2FdA$default(r36, 0, 0, 0, 0, 10, null);
        List<? extends Measurable> r20 = r35;
        int r5 = r20.size();
        int r6 = 0;
    L3:
        Placeable r10 = null;
        if (r6 >= r5) goto L9;
        Measurable r7 = r35.get(r6);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r7), TextFieldImplKt.LeadingId) == true) goto L10;
        r6 = r6 + 1;
    L10:
        Measurable r8 = r7;
        if (r8 == null) goto L13;
        Placeable r22 = r8.measure-BRTryo0(r3);
    L14:
        int r11 = TextFieldImplKt.widthOrZero(r22);
        int r12 = r20.size();
        int r13 = 0;
    L15:
        if (r13 >= r12) goto L20;
        Measurable r14 = r35.get(r13);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r14), TextFieldImplKt.TrailingId) == true) goto L21;
        r13 = r13 + 1;
    L21:
        Measurable r15 = r14;
        if (r15 == null) goto L24;
        Placeable r16 = r15.measure-BRTryo0(ConstraintsKt.offset-NN6Ew-U$default(r3, -r11, 0, 2, null));
    L25:
        int r17 = r11 + TextFieldImplKt.widthOrZero(r16);
        int r18 = r0.roundToPx-0680j_4(r9.paddingValues.mo957calculateLeftPaddingu2uoSUM(r0.getLayoutDirection())) + r0.roundToPx-0680j_4(r9.paddingValues.mo958calculateRightPaddingu2uoSUM(r0.getLayoutDirection()));
        int r19 = -r17;
        int r4 = -r2;
        long r21 = ConstraintsKt.offset-NN6Ew-U(r3, MathHelpersKt.lerp(r19 - r18, -r18, r9.animationProgress), r4);
        int r23 = r20.size();
        int r24 = 0;
    L26:
        if (r24 >= r23) goto L31;
        Measurable r110 = r35.get(r24);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r110), TextFieldImplKt.LabelId) == true) goto L32;
        r24 = r24 + 1;
    L32:
        Measurable r111 = r110;
        if (r111 == null) goto L35;
        final Placeable r25 = r111.measure-BRTryo0(r21);
    L36:
        if (r25 == null) goto L38;
        float r26 = r25.getWidth();
        float r27 = r25.getHeight();
        long r112 = Float.floatToRawIntBits(r26);
        long r28 = Size.constructor-impl((((long) Float.floatToRawIntBits(r27)) & 4294967295L) | (r112 << 32));
    L39:
        r9.onLabelMeasured.invoke(Size.box-impl(r28));
        long r29 = r36;
        long r30 = Constraints.copy-Zbe2FdA$default(ConstraintsKt.offset-NN6Ew-U(r29, r19, r4 - Math.max(TextFieldImplKt.heightOrZero(r25) / 2, r0.roundToPx-0680j_4(r9.paddingValues.mo959calculateTopPaddingD9Ej5fM()))), 0, 0, 0, 0, 11, null);
        int r31 = r20.size();
        int r113 = 0;
    L41:
        if (r113 >= r31) goto L71;
        Measurable r114 = r35.get(r113);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r114), TextFieldImplKt.TextFieldId) == true) goto L44;
        r113 = r113 + 1;
        r9 = this;
        r0 = r34;
        r29 = r36;
        goto L41
    L44:
        Placeable r32 = r114.measure-BRTryo0(r30);
        long r33 = Constraints.copy-Zbe2FdA$default(r30, 0, 0, 0, 0, 14, null);
        int r115 = r20.size();
        int r116 = 0;
    L45:
        if (r116 >= r115) goto L50;
        Measurable r117 = r35.get(r116);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r117), TextFieldImplKt.PlaceholderId) == true) goto L51;
        r116 = r116 + 1;
    L51:
        Measurable r118 = r117;
        if (r118 == null) goto L54;
        r10 = r118.measure-BRTryo0(r33);
    L54:
        final Placeable r37 = r10;
        int r38 = OutlinedTextFieldKt.m2429access$calculateWidthO3s9Psw(TextFieldImplKt.widthOrZero(r22), TextFieldImplKt.widthOrZero(r16), r32.getWidth(), TextFieldImplKt.widthOrZero(r25), TextFieldImplKt.widthOrZero(r37), r9.animationProgress, r29, r0.getDensity(), r9.paddingValues);
        int r39 = OutlinedTextFieldKt.m2428access$calculateHeightO3s9Psw(TextFieldImplKt.heightOrZero(r22), TextFieldImplKt.heightOrZero(r16), r32.getHeight(), TextFieldImplKt.heightOrZero(r25), TextFieldImplKt.heightOrZero(r37), r9.animationProgress, r36, r0.getDensity(), r9.paddingValues);
        int r40 = r20.size();
        int r119 = 0;
    L55:
        if (r119 >= r40) goto L68;
        Measurable r120 = r35.get(r119);
        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(r120), OutlinedTextFieldKt.BorderId) == true) goto L59;
        int r1 = r39;
        Placeable r41 = r16;
        r119 = r119 + 1;
        r9 = this;
        r38 = r38;
        r32 = r32;
        r16 = r41;
        r39 = r1;
        goto L55
    L59:
        if (r38 == Integer.MAX_VALUE) goto L61;
        int r42 = r38;
    L62:
        if (r39 == Integer.MAX_VALUE) goto L64;
        int r43 = r39;
    L65:
        final Placeable r44 = r120.measure-BRTryo0(ConstraintsKt.Constraints(r42, r38, r43, r39));
        final int r45 = r39;
        final Placeable r46 = r16;
        final Placeable r47 = r32;
        final int r48 = r38;
        final Placeable r49 = r22;
        return MeasureScope.layout$default(r34, r48, r45, null, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2(r45, r48, r49, r46, r47, r25, r37, r44, r9, r34), 4, null);
    L64:
        r43 = 0;
        goto L65
    L61:
        r42 = 0;
        goto L62
    L68:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    L50:
        r117 = null;
        goto L51
    L71:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    L38:
        r28 = Size.Companion.getZero-NH-jbRc();
        goto L39
    L35:
        r25 = null;
        goto L36
    L31:
        r110 = null;
        goto L32
    L24:
        r16 = null;
        goto L25
    L20:
        r14 = null;
        goto L21
    L13:
        r22 = null;
        goto L14
    L9:
        r7 = null;
        goto L10
    }

    private static final Unit measure_3p2s80s$lambda$7(int r14, int r15, Placeable r16, Placeable r17, Placeable r18, Placeable r19, Placeable r20, Placeable r21, OutlinedTextFieldMeasurePolicy r22, MeasureScope r23, Placeable.PlacementScope r24) {
        OutlinedTextFieldKt.access$place(r24, r14, r15, r16, r17, r18, r19, r20, r21, r22.animationProgress, r22.singleLine, r23.getDensity(), r23.getLayoutDirection(), r22.paddingValues);
        return Unit.INSTANCE;
    }

    public int maxIntrinsicHeight(IntrinsicMeasureScope r2, List<? extends IntrinsicMeasurable> r3, int r4) {
        return intrinsicHeight(r2, r3, r4, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda4());
    }

    private static final int maxIntrinsicHeight$lambda$8(IntrinsicMeasurable r0, int r1) {
        return r0.maxIntrinsicHeight(r1);
    }

    public int minIntrinsicHeight(IntrinsicMeasureScope r2, List<? extends IntrinsicMeasurable> r3, int r4) {
        return intrinsicHeight(r2, r3, r4, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda0());
    }

    private static final int minIntrinsicHeight$lambda$9(IntrinsicMeasurable r0, int r1) {
        return r0.minIntrinsicHeight(r1);
    }

    public int maxIntrinsicWidth(IntrinsicMeasureScope r2, List<? extends IntrinsicMeasurable> r3, int r4) {
        return intrinsicWidth(r2, r3, r4, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda1());
    }

    private static final int maxIntrinsicWidth$lambda$10(IntrinsicMeasurable r0, int r1) {
        return r0.maxIntrinsicWidth(r1);
    }

    public int minIntrinsicWidth(IntrinsicMeasureScope r2, List<? extends IntrinsicMeasurable> r3, int r4) {
        return intrinsicWidth(r2, r3, r4, new OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda3());
    }

    private static final int minIntrinsicWidth$lambda$11(IntrinsicMeasurable r0, int r1) {
        return r0.minIntrinsicWidth(r1);
    }

    private final int intrinsicWidth(IntrinsicMeasureScope r19, List<? extends IntrinsicMeasurable> r20, int r21, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> r22) {
        List<? extends IntrinsicMeasurable> r3 = r20;
        int r4 = r3.size();
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L52;
        IntrinsicMeasurable r7 = r20.get(r6);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r7), TextFieldImplKt.TextFieldId) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        int r8 = ((Number) r22.invoke(r7, Integer.valueOf(r21))).intValue();
        int r9 = r3.size();
        int r10 = 0;
    L7:
        IntrinsicMeasurable r11 = null;
        if (r10 >= r9) goto L13;
        IntrinsicMeasurable r12 = r20.get(r10);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r12), TextFieldImplKt.LabelId) == true) goto L14;
        r10 = r10 + 1;
    L14:
        IntrinsicMeasurable r13 = r12;
        if (r13 == null) goto L17;
        int r14 = ((Number) r22.invoke(r13, Integer.valueOf(r21))).intValue();
    L18:
        int r15 = r3.size();
        int r16 = 0;
    L19:
        if (r16 >= r15) goto L24;
        IntrinsicMeasurable r17 = r20.get(r16);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r17), TextFieldImplKt.TrailingId) == true) goto L25;
        r16 = r16 + 1;
    L25:
        IntrinsicMeasurable r18 = r17;
        if (r18 == null) goto L28;
        int r23 = ((Number) r22.invoke(r18, Integer.valueOf(r21))).intValue();
    L29:
        int r24 = r3.size();
        int r110 = 0;
    L30:
        if (r110 >= r24) goto L35;
        IntrinsicMeasurable r111 = r20.get(r110);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r111), TextFieldImplKt.LeadingId) == true) goto L36;
        r110 = r110 + 1;
    L36:
        IntrinsicMeasurable r112 = r111;
        if (r112 == null) goto L39;
        int r25 = ((Number) r22.invoke(r112, Integer.valueOf(r21))).intValue();
    L40:
        int r26 = r3.size();
        int r113 = 0;
    L41:
        if (r113 >= r26) goto L46;
        IntrinsicMeasurable r114 = r20.get(r113);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r114), TextFieldImplKt.PlaceholderId) == true) goto L44;
        r113 = r113 + 1;
        goto L41
    L44:
        r11 = r114;
    L46:
        IntrinsicMeasurable r27 = r11;
        if (r27 == null) goto L50;
        r5 = ((Number) r22.invoke(r27, Integer.valueOf(r21))).intValue();
    L50:
        return OutlinedTextFieldKt.m2429access$calculateWidthO3s9Psw(r25, r23, r8, r14, r5, this.animationProgress, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null), r19.getDensity(), this.paddingValues);
    L39:
        r25 = 0;
        goto L40
    L35:
        r111 = null;
        goto L36
    L28:
        r23 = 0;
        goto L29
    L24:
        r17 = null;
        goto L25
    L17:
        r14 = 0;
        goto L18
    L13:
        r12 = null;
        goto L14
    L52:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    private final int intrinsicHeight(IntrinsicMeasureScope r20, List<? extends IntrinsicMeasurable> r21, int r22, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> r23) {
        List<? extends IntrinsicMeasurable> r4 = r21;
        int r5 = r4.size();
        int r6 = 0;
        int r7 = 0;
    L3:
        IntrinsicMeasurable r8 = null;
        if (r7 >= r5) goto L9;
        IntrinsicMeasurable r9 = r21.get(r7);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r9), TextFieldImplKt.LeadingId) == true) goto L10;
        r7 = r7 + 1;
    L10:
        IntrinsicMeasurable r10 = r9;
        if (r10 == null) goto L13;
        int r11 = LayoutUtilKt.subtractConstraintSafely(r22, r10.maxIntrinsicWidth(Integer.MAX_VALUE));
        int r12 = ((Number) r23.invoke(r10, Integer.valueOf(r22))).intValue();
    L14:
        int r13 = r4.size();
        int r14 = 0;
    L15:
        if (r14 >= r13) goto L20;
        IntrinsicMeasurable r15 = r21.get(r14);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r15), TextFieldImplKt.TrailingId) == true) goto L21;
        r14 = r14 + 1;
    L21:
        IntrinsicMeasurable r16 = r15;
        if (r16 == null) goto L24;
        r11 = LayoutUtilKt.subtractConstraintSafely(r11, r16.maxIntrinsicWidth(Integer.MAX_VALUE));
        int r17 = ((Number) r23.invoke(r16, Integer.valueOf(r22))).intValue();
    L25:
        int r18 = r4.size();
        int r19 = 0;
    L26:
        if (r19 >= r18) goto L31;
        IntrinsicMeasurable r110 = r21.get(r19);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r110), TextFieldImplKt.LabelId) == true) goto L32;
        r19 = r19 + 1;
    L32:
        IntrinsicMeasurable r111 = r110;
        if (r111 == null) goto L35;
        int r112 = ((Number) r23.invoke(r111, Integer.valueOf(MathHelpersKt.lerp(r11, r22, this.animationProgress)))).intValue();
    L36:
        int r2 = r4.size();
        int r24 = 0;
    L37:
        if (r24 >= r2) goto L52;
        IntrinsicMeasurable r113 = r21.get(r24);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r113), TextFieldImplKt.TextFieldId) == true) goto L40;
        r24 = r24 + 1;
        goto L37
    L40:
        int r114 = ((Number) r23.invoke(r113, Integer.valueOf(r11))).intValue();
        int r3 = r4.size();
        int r25 = 0;
    L41:
        if (r25 >= r3) goto L46;
        IntrinsicMeasurable r26 = r21.get(r25);
        if (Intrinsics.areEqual(TextFieldImplKt.getLayoutId(r26), TextFieldImplKt.PlaceholderId) == true) goto L44;
        r25 = r25 + 1;
        goto L41
    L44:
        r8 = r26;
    L46:
        IntrinsicMeasurable r27 = r8;
        if (r27 == null) goto L50;
        r6 = ((Number) r23.invoke(r27, Integer.valueOf(r11))).intValue();
    L50:
        return OutlinedTextFieldKt.m2428access$calculateHeightO3s9Psw(r12, r17, r114, r112, r6, this.animationProgress, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null), r20.getDensity(), this.paddingValues);
    L52:
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    L35:
        r112 = 0;
        goto L36
    L31:
        r110 = null;
        goto L32
    L24:
        r17 = 0;
        goto L25
    L20:
        r15 = null;
        goto L21
    L13:
        r11 = r22;
        r12 = 0;
        goto L14
    L9:
        r9 = null;
        goto L10
    }
}
