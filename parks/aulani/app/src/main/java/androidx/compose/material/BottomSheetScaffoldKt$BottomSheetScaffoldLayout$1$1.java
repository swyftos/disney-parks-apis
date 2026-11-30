package androidx.compose.material;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1 implements MultiContentMeasurePolicy {
    final /* synthetic */ int $floatingActionButtonPosition;
    final /* synthetic */ Function0<Float> $sheetOffset;
    final /* synthetic */ float $sheetPeekHeight;
    final /* synthetic */ BottomSheetState $sheetState;

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[BottomSheetValue.values().length];
            r0[BottomSheetValue.Collapsed.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[BottomSheetValue.Expanded.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            $EnumSwitchMapping$0 = r0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$kjXdyXhCTaeSl9mkETlDBORUjo0(Function0 r0, int r1, MeasureScope r2, int r3, int r4, float r5, int r6, int r7, BottomSheetState r8, int r9, int r10, List r11, List r12, List r13, List r14, List r15, int r16, Placeable.PlacementScope r17) {
        return measure_3p2s80s$lambda$15(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    }

    BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1(Function0<Float> r1, int r2, float r3, BottomSheetState r4) {
        this.$sheetOffset = r1;
        this.$floatingActionButtonPosition = r2;
        this.$sheetPeekHeight = r3;
        this.$sheetState = r4;
    }

    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult m2234measure3p2s80s(final MeasureScope r37, List<? extends List<? extends Measurable>> r38, long r39) {
        int r2 = 0;
        List<? extends Measurable> r3 = r38.get(0);
        List<? extends Measurable> r5 = r38.get(1);
        List<? extends Measurable> r6 = r38.get(2);
        List<? extends Measurable> r7 = r38.get(3);
        List<? extends Measurable> r1 = r38.get(4);
        final int r12 = Constraints.getMaxWidth-impl(r39);
        final int r19 = Constraints.getMaxHeight-impl(r39);
        long r8 = Constraints.copy-Zbe2FdA$default(r39, 0, 0, 0, 0, 10, null);
        ArrayList r10 = new ArrayList(r6.size());
        int r11 = r6.size();
        int r13 = 0;
    L3:
        if (r13 >= r11) goto L5;
        r10.add(r6.get(r13).measure-BRTryo0(r8));
        r13 = r13 + 1;
        goto L3
    L5:
        final ArrayList r22 = r10;
        ArrayList r9 = new ArrayList(r3.size());
        int r14 = r3.size();
        int r15 = 0;
    L6:
        if (r15 >= r14) goto L8;
        r9.add(r3.get(r15).measure-BRTryo0(r8));
        r15 = r15 + 1;
        goto L6
    L8:
        final ArrayList r16 = r9;
        if (r16.isEmpty() == false) goto L11;
        Object r4 = null;
    L19:
        Placeable r17 = (Placeable) r4;
        if (r17 == null) goto L22;
        final int r25 = r17.getHeight();
    L23:
        long r18 = Constraints.copy-Zbe2FdA$default(r8, 0, 0, 0, r19 - r25, 7, null);
        ArrayList r20 = new ArrayList(r5.size());
        int r110 = r5.size();
        int r111 = 0;
    L24:
        if (r111 >= r110) goto L26;
        r20.add(r5.get(r111).measure-BRTryo0(r18));
        r111 = r111 + 1;
        goto L24
    L26:
        final ArrayList r21 = r20;
        ArrayList r23 = new ArrayList(r7.size());
        int r24 = r7.size();
        int r26 = 0;
    L27:
        if (r26 >= r24) goto L29;
        r23.add(r7.get(r26).measure-BRTryo0(r8));
        r26 = r26 + 1;
        goto L27
    L29:
        final ArrayList r27 = r23;
        if (r27.isEmpty() == false) goto L32;
        Object r28 = null;
    L40:
        Placeable r29 = (Placeable) r28;
        if (r29 == null) goto L43;
        final int r112 = r29.getWidth();
    L45:
        if (r27.isEmpty() == false) goto L47;
        Object r30 = null;
    L55:
        Placeable r31 = (Placeable) r30;
        if (r31 == null) goto L58;
        final int r113 = r31.getHeight();
    L59:
        ArrayList r32 = new ArrayList(r1.size());
        int r33 = r1.size();
        int r34 = 0;
    L60:
        if (r34 >= r33) goto L62;
        r32.add(r1.get(r34).measure-BRTryo0(r8));
        r34 = r34 + 1;
        goto L60
    L62:
        final ArrayList r35 = r32;
        if (r35.isEmpty() == false) goto L65;
        Object r36 = null;
    L73:
        Placeable r40 = (Placeable) r36;
        if (r40 == null) goto L76;
        int r41 = r40.getWidth();
    L78:
        if (r35.isEmpty() == false) goto L80;
        Object r114 = null;
    L88:
        Placeable r115 = (Placeable) r114;
        if (r115 == null) goto L91;
        r2 = r115.getHeight();
    L91:
        final int r116 = r2;
        final Function0<Float> r42 = this.$sheetOffset;
        final int r117 = this.$floatingActionButtonPosition;
        final float r118 = this.$sheetPeekHeight;
        final BottomSheetState r0 = this.$sheetState;
        final int r119 = r41;
        return MeasureScope.layout$default(r37, r12, r19, null, new BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1$$ExternalSyntheticLambda0(r42, r117, r37, r12, r112, r118, r113, r119, r0, r116, r19, r21, r16, r22, r27, r35, r25), 4, null);
    L80:
        Object r43 = r35.get(0);
        int r44 = ((Placeable) r43).getHeight();
        int r45 = CollectionsKt.getLastIndex(r35);
        int r46 = 1;
        if (1 > r45) goto L87;
    L82:
        Object r120 = r35.get(r46);
        int r121 = ((Placeable) r120).getHeight();
        if (r44 >= r121) goto L85;
        r43 = r120;
        r44 = r121;
    L85:
        if (r46 == r45) goto L87;
        r46 = r46 + 1;
    L87:
        r114 = r43;
        goto L88
    L76:
        r41 = 0;
        goto L78
    L65:
        r36 = r35.get(0);
        int r47 = ((Placeable) r36).getWidth();
        int r48 = CollectionsKt.getLastIndex(r35);
        if (1 > r48) goto L73;
        int r49 = 1;
    L68:
        Object r50 = r35.get(r49);
        int r122 = ((Placeable) r50).getWidth();
        if (r47 >= r122) goto L71;
        r36 = r50;
        r47 = r122;
    L71:
        if (r49 == r48) goto L73;
        r49 = r49 + 1;
        goto L68
    L58:
        r113 = 0;
        goto L59
    L47:
        r30 = r27.get(0);
        int r51 = ((Placeable) r30).getHeight();
        int r52 = CollectionsKt.getLastIndex(r27);
        if (1 > r52) goto L55;
        int r53 = 1;
    L50:
        Object r54 = r27.get(r53);
        int r123 = ((Placeable) r54).getHeight();
        if (r51 >= r123) goto L53;
        r30 = r54;
        r51 = r123;
    L53:
        if (r53 == r52) goto L55;
        r53 = r53 + 1;
        goto L50
    L43:
        r112 = 0;
        goto L45
    L32:
        r28 = r27.get(0);
        int r55 = ((Placeable) r28).getWidth();
        int r56 = CollectionsKt.getLastIndex(r27);
        if (1 > r56) goto L40;
        int r57 = 1;
    L35:
        Object r58 = r27.get(r57);
        int r124 = ((Placeable) r58).getWidth();
        if (r55 >= r124) goto L38;
        r28 = r58;
        r55 = r124;
    L38:
        if (r57 == r56) goto L40;
        r57 = r57 + 1;
        goto L35
    L22:
        r25 = 0;
        goto L23
    L11:
        r4 = r16.get(0);
        int r125 = ((Placeable) r4).getHeight();
        int r126 = CollectionsKt.getLastIndex(r16);
        if (1 > r126) goto L19;
        int r127 = 1;
    L14:
        Object r128 = r16.get(r127);
        int r129 = ((Placeable) r128).getHeight();
        if (r125 >= r129) goto L17;
        r125 = r129;
        r4 = r128;
    L17:
        if (r127 == r126) goto L19;
        r127 = r127 + 1;
        goto L14
    }

    private static final Unit measure_3p2s80s$lambda$15(Function0 r17, int r18, MeasureScope r19, int r20, int r21, float r22, int r23, int r24, BottomSheetState r25, int r26, int r27, List r28, List r29, List r30, List r31, List r32, int r33, Placeable.PlacementScope r34) {
        int r7 = MathKt.roundToInt(((Number) r17.invoke()).floatValue());
        if (FabPosition.m2359equalsimpl0(r18, FabPosition.Companion.m2365getStart5ygKITE()) == false) goto L7;
        int r0 = r19.roundToPx-0680j_4(BottomSheetScaffoldKt.access$getFabSpacing$p());
    L10:
        int r10 = r23 / 2;
        if (r19.toPx-0680j_4(r22) >= r10) goto L13;
        int r8 = (r7 - r23) - r19.roundToPx-0680j_4(BottomSheetScaffoldKt.access$getFabSpacing$p());
    L14:
        int r1 = (r20 - r24) / 2;
        int r9 = WhenMappings.$EnumSwitchMapping$0[r25.getCurrentValue().ordinal()];
        if (r9 == 1) goto L20;
        if (r9 != 2) goto L19;
        int r11 = r27 - r26;
    L21:
        int r12 = r28.size();
        int r13 = 0;
        int r14 = 0;
    L22:
        if (r14 >= r12) goto L24;
        Placeable.PlacementScope.placeRelative$default(r34, (Placeable) r28.get(r14), 0, r33, 0.0f, 4, null);
        r14 = r14 + 1;
        goto L22
    L24:
        int r2 = r29.size();
        int r15 = 0;
    L25:
        if (r15 >= r2) goto L27;
        Placeable.PlacementScope.placeRelative$default(r34, (Placeable) r29.get(r15), 0, 0, 0.0f, 4, null);
        r15 = r15 + 1;
        goto L25
    L27:
        int r3 = r30.size();
        int r4 = 0;
    L28:
        if (r4 >= r3) goto L30;
        Placeable.PlacementScope.placeRelative$default(r34, (Placeable) r30.get(r4), 0, 0, 0.0f, 4, null);
        r4 = r4 + 1;
        goto L28
    L30:
        int r5 = r31.size();
        int r6 = 0;
    L31:
        if (r6 >= r5) goto L33;
        Placeable.PlacementScope.placeRelative$default(r34, (Placeable) r31.get(r6), r0, r8, 0.0f, 4, null);
        r6 = r6 + 1;
        goto L31
    L33:
        int r16 = r32.size();
    L34:
        if (r13 >= r16) goto L37;
        Placeable.PlacementScope.placeRelative$default(r34, (Placeable) r32.get(r13), r1, r11, 0.0f, 4, null);
        r13 = r13 + 1;
        goto L34
    L37:
        return Unit.INSTANCE;
    L19:
        throw new NoWhenBranchMatchedException();
    L20:
        r11 = r8 - r26;
        goto L21
    L13:
        r8 = r7 - r10;
        goto L14
    L7:
        if (FabPosition.m2359equalsimpl0(r18, FabPosition.Companion.m2363getCenter5ygKITE()) == false) goto L9;
        r0 = (r20 - r21) / 2;
        goto L10
    L9:
        r0 = (r20 - r21) - r19.roundToPx-0680j_4(BottomSheetScaffoldKt.access$getFabSpacing$p());
        goto L10
    }
}
