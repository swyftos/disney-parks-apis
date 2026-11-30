package androidx.compose.material;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class TabRowKt$TabRow$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Function2<Composer, Integer, Unit> $divider;
    final /* synthetic */ Function3<List<TabPosition>, Composer, Integer, Unit> $indicator;
    final /* synthetic */ Function2<Composer, Integer, Unit> $tabs;

    public static /* synthetic */ MeasureResult $r8$lambda$1h0mLHA5CKEhhUVsoC3BoRLutCo(Function2 r0, Function2 r1, Function3 r2, SubcomposeMeasureScope r3, Constraints r4) {
        return invoke$lambda$8$lambda$7(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit $r8$lambda$SwD5hI72b1MhVQo3J4mVIT4DEME(List r0, SubcomposeMeasureScope r1, Function2 r2, int r3, Constraints r4, int r5, Function3 r6, List r7, int r8, Placeable.PlacementScope r9) {
        return invoke$lambda$8$lambda$7$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    TabRowKt$TabRow$2(Function2<? super Composer, ? super Integer, Unit> r1, Function2<? super Composer, ? super Integer, Unit> r2, Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r3) {
        this.$tabs = r1;
        this.$divider = r2;
        this.$indicator = r3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        invoke((Composer) r1, ((Number) r2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer r6, int r7) {
        ComposerKt.sourceInformation(r6, "C150@7343L1334,150@7301L1376:TabRow.kt#jmzs0o");
        if ((r7 & 3) == 2) goto L5;
        boolean r0 = true;
    L7:
        if (r6.shouldExecute(r0, r7 & 1) == true) goto L9;
        r6.skipToGroupEnd();
        return;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-638448612, r7, -1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:150)");
    L11:
        Modifier r8 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(r6, 631210194, "CC(remember):TabRow.kt#9igjgp");
        boolean r1 = (r6.changed(this.$tabs) | r6.changed(this.$divider)) | r6.changed(this.$indicator);
        final Function2<Composer, Integer, Unit> r2 = this.$tabs;
        final Function2<Composer, Integer, Unit> r3 = this.$divider;
        final Function3<List<TabPosition>, Composer, Integer, Unit> r5 = this.$indicator;
        Object r4 = r6.rememberedValue();
        if (r1 == false) goto L14;
    L15:
        r4 = new TabRowKt$TabRow$2$$ExternalSyntheticLambda0(r2, r3, r5);
        r6.updateRememberedValue(r4);
    L16:
        ComposerKt.sourceInformationMarkerEnd(r6);
        SubcomposeLayoutKt.SubcomposeLayout(r8, (Function2) r4, r6, 6, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L22;
        ComposerKt.traceEventEnd();
        return;
    L22:
        return;
    L14:
        if (r4 != Composer.Companion.getEmpty()) goto L16;
    L5:
        r0 = false;
        goto L7
    }

    private static final MeasureResult invoke$lambda$8$lambda$7(Function2 r18, final Function2 r19, final Function3 r20, final SubcomposeMeasureScope r21, final Constraints r22) {
        final int r3 = Constraints.getMaxWidth-impl(r22.unbox-impl());
        List r0 = r21.subcompose(TabSlots.Tabs, r18);
        int r1 = r0.size();
        int r4 = r3 / r1;
        ArrayList r12 = new ArrayList(r0.size());
        int r13 = r0.size();
        int r15 = 0;
    L3:
        if (r15 >= r13) goto L5;
        int r6 = r4;
        r12.add(((Measurable) r0.get(r15)).measure-BRTryo0(Constraints.copy-Zbe2FdA$default(r22.unbox-impl(), r6, r6, 0, 0, 12, null)));
        r15 = r15 + 1;
        r4 = r6;
        r0 = r0;
        goto L3
    L5:
        final int r7 = r4;
        final ArrayList r14 = r12;
        if (r14.isEmpty() == false) goto L8;
        Object r5 = null;
        int r2 = 0;
    L15:
        Placeable r8 = (Placeable) r5;
        if (r8 == null) goto L18;
        int r9 = r8.getHeight();
    L19:
        ArrayList r10 = new ArrayList(r1);
        int r16 = r2;
    L20:
        if (r16 >= r1) goto L22;
        r10.add(new TabPosition(Dp.constructor-impl(r21.toDp-u2uoSUM(r7) * r16), r21.toDp-u2uoSUM(r7), null));
        r16 = r16 + 1;
        goto L20
    L22:
        final ArrayList r11 = r10;
        final int r17 = r9;
        return MeasureScope.layout$default((MeasureScope) r21, r3, r17, null, new TabRowKt$TabRow$2$$ExternalSyntheticLambda1(r14, r21, r19, r7, r22, r17, r20, r11, r3), 4, null);
    L18:
        r9 = r2;
        goto L19
    L8:
        r2 = 0;
        r5 = r14.get(0);
        int r23 = ((Placeable) r5).getHeight();
        int r24 = CollectionsKt.getLastIndex(r14);
        int r25 = 1;
        if (1 > r24) goto L15;
    L10:
        Object r110 = r14.get(r25);
        int r111 = ((Placeable) r110).getHeight();
        if (r23 >= r111) goto L13;
        r5 = r110;
        r23 = r111;
    L13:
        if (r25 == r24) goto L15;
        r25 = r25 + 1;
        goto L10
    }

    private static final Unit invoke$lambda$8$lambda$7$lambda$6(List r21, SubcomposeMeasureScope r22, Function2 r23, int r24, Constraints r25, int r26, final Function3 r27, final List r28, int r29, Placeable.PlacementScope r30) {
        int r3 = r21.size();
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        Placeable.PlacementScope.placeRelative$default(r30, (Placeable) r21.get(r5), r5 * r24, 0, 0.0f, 4, null);
        r5 = r5 + 1;
        goto L3
    L5:
        List r0 = r22.subcompose(TabSlots.Divider, r23);
        int r6 = r0.size();
        int r7 = 0;
    L6:
        if (r7 >= r6) goto L8;
        Placeable r15 = ((Measurable) r0.get(r7)).measure-BRTryo0(Constraints.copy-Zbe2FdA$default(r25.unbox-impl(), 0, 0, 0, 0, 11, null));
        Placeable.PlacementScope.placeRelative$default(r30, r15, 0, r26 - r15.getHeight(), 0.0f, 4, null);
        r7 = r7 + 1;
        goto L6
    L8:
        List r1 = r22.subcompose(TabSlots.Indicator, ComposableLambdaKt.composableLambdaInstance(-220665376, true, new TabRowKt$TabRow$2$1$1$1$3(r27, r28)));
        int r2 = r1.size();
    L9:
        if (r4 >= r2) goto L12;
        Placeable.PlacementScope.placeRelative$default(r30, ((Measurable) r1.get(r4)).measure-BRTryo0(Constraints.Companion.fixed-JhjzzOo(r29, r26)), 0, 0, 0.0f, 4, null);
        r4 = r4 + 1;
        goto L9
    L12:
        return Unit.INSTANCE;
    }
}
