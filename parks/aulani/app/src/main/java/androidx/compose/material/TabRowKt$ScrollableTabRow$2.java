package androidx.compose.material;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class TabRowKt$ScrollableTabRow$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Function2<Composer, Integer, Unit> $divider;
    final /* synthetic */ float $edgePadding;
    final /* synthetic */ Function3<List<TabPosition>, Composer, Integer, Unit> $indicator;
    final /* synthetic */ int $selectedTabIndex;
    final /* synthetic */ Function2<Composer, Integer, Unit> $tabs;

    /* JADX INFO: renamed from: $r8$lambda$-AUmpDx0wMP3dykwqsIENJPplW8, reason: not valid java name */
    public static /* synthetic */ Unit m2555$r8$lambda$AUmpDx0wMP3dykwqsIENJPplW8(int r0, List r1, SubcomposeMeasureScope r2, Function2 r3, ScrollableTabData r4, int r5, Constraints r6, Ref.IntRef r7, Ref.IntRef r8, Function3 r9, Placeable.PlacementScope r10) {
        return invoke$lambda$8$lambda$7$lambda$6(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public static /* synthetic */ MeasureResult $r8$lambda$5r5mBzOpPGS_TfptGY_26p6Z_Z4(float r0, Function2 r1, Function2 r2, ScrollableTabData r3, int r4, Function3 r5, SubcomposeMeasureScope r6, Constraints r7) {
        return invoke$lambda$8$lambda$7(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    TabRowKt$ScrollableTabRow$2(float r1, Function2<? super Composer, ? super Integer, Unit> r2, Function2<? super Composer, ? super Integer, Unit> r3, Function3<? super List<TabPosition>, ? super Composer, ? super Integer, Unit> r4, int r5) {
        this.$edgePadding = r1;
        this.$tabs = r2;
        this.$divider = r3;
        this.$indicator = r4;
        this.$selectedTabIndex = r5;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        invoke((Composer) r1, ((Number) r2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer r19, int r20) {
        ComposerKt.sourceInformation(r19, "C236@11913L21,237@11964L24,239@12033L147,248@12431L2377,242@12189L2619:TabRow.kt#jmzs0o");
        if ((r20 & 3) == 2) goto L5;
        boolean r3 = true;
    L7:
        if (r19.shouldExecute(r3, r20 & 1) == true) goto L9;
        r19.skipToGroupEnd();
        return;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-1575164555, r20, -1, "androidx.compose.material.ScrollableTabRow.<anonymous> (TabRow.kt:236)");
    L11:
        ScrollState r10 = ScrollKt.rememberScrollState(0, r19, 0, 1);
        ComposerKt.sourceInformationMarkerStart(r19, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r19, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object r2 = r19.rememberedValue();
        if (r2 != Composer.Companion.getEmpty()) goto L14;
        r2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r19);
        r19.updateRememberedValue(r2);
    L14:
        CoroutineScope r4 = (CoroutineScope) r2;
        ComposerKt.sourceInformationMarkerEnd(r19);
        ComposerKt.sourceInformationMarkerEnd(r19);
        ComposerKt.sourceInformationMarkerStart(r19, -1904644280, "CC(remember):TabRow.kt#9igjgp");
        boolean r5 = r19.changed(r10) | r19.changed(r4);
        Object r8 = r19.rememberedValue();
        if (r5 == false) goto L17;
    L18:
        r8 = new ScrollableTabData(r10, r4);
        r19.updateRememberedValue(r8);
    L19:
        final ScrollableTabData r9 = (ScrollableTabData) r8;
        ComposerKt.sourceInformationMarkerEnd(r19);
        Modifier r6 = ClipKt.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), Alignment.Companion.getCenterStart(), false, 2, null), r10, false, null, false, 14, null)));
        ComposerKt.sourceInformationMarkerStart(r19, -1904629314, "CC(remember):TabRow.kt#9igjgp");
        boolean r7 = ((((r19.changed(this.$edgePadding) | r19.changed(this.$tabs)) | r19.changed(this.$divider)) | r19.changed(this.$indicator)) | r19.changedInstance(r9)) | r19.changed(this.$selectedTabIndex);
        final float r12 = this.$edgePadding;
        final Function2<Composer, Integer, Unit> r13 = this.$tabs;
        final Function2<Composer, Integer, Unit> r14 = this.$divider;
        final int r11 = this.$selectedTabIndex;
        final Function3<List<TabPosition>, Composer, Integer, Unit> r0 = this.$indicator;
        Object r15 = r19.rememberedValue();
        if (r7 == false) goto L22;
    L23:
        Function2 r16 = new TabRowKt$ScrollableTabRow$2$$ExternalSyntheticLambda0(r12, r13, r14, r9, r11, r0);
        r19.updateRememberedValue(r16);
        r15 = r16;
    L24:
        ComposerKt.sourceInformationMarkerEnd(r19);
        SubcomposeLayoutKt.SubcomposeLayout(r6, (Function2) r15, r19, 0, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L30;
        ComposerKt.traceEventEnd();
        return;
    L30:
        return;
    L22:
        if (r15 != Composer.Companion.getEmpty()) goto L24;
    L17:
        if (r8 != Composer.Companion.getEmpty()) goto L19;
    L5:
        r3 = false;
        goto L7
    }

    private static final MeasureResult invoke$lambda$8$lambda$7(float r14, Function2 r15, final Function2 r16, final ScrollableTabData r17, final int r18, final Function3 r19, final SubcomposeMeasureScope r20, final Constraints r21) {
        int r6 = r20.roundToPx-0680j_4(TabRowKt.access$getScrollableTabRowMinimumTabWidth$p());
        final int r1 = r20.roundToPx-0680j_4(r14);
        int r7 = 0;
        long r4 = Constraints.copy-Zbe2FdA$default(r21.unbox-impl(), r6, 0, 0, 0, 14, null);
        List r0 = r20.subcompose(TabSlots.Tabs, r15);
        ArrayList r2 = new ArrayList(r0.size());
        int r8 = r0.size();
        int r9 = 0;
    L3:
        if (r9 >= r8) goto L5;
        r2.add(((Measurable) r0.get(r9)).measure-BRTryo0(r4));
        r9 = r9 + 1;
        goto L3
    L5:
        final ArrayList r3 = r2;
        final Ref.IntRef r10 = new Ref.IntRef();
        r10.element = r1 * 2;
        final Ref.IntRef r11 = new Ref.IntRef();
        int r5 = r3.size();
    L6:
        if (r7 >= r5) goto L9;
        Placeable r12 = (Placeable) r3.get(r7);
        r10.element += r12.getWidth();
        r11.element = Math.max(r11.element, r12.getHeight());
        r7 = r7 + 1;
        goto L6
    L9:
        return MeasureScope.layout$default((MeasureScope) r20, r10.element, r11.element, null, new TabRowKt$ScrollableTabRow$2$$ExternalSyntheticLambda1(r1, r3, r20, r16, r17, r18, r21, r10, r11, r19), 4, null);
    }

    private static final Unit invoke$lambda$8$lambda$7$lambda$6(int r22, List r23, SubcomposeMeasureScope r24, Function2 r25, ScrollableTabData r26, int r27, Constraints r28, Ref.IntRef r29, Ref.IntRef r30, final Function3 r31, Placeable.PlacementScope r32) {
        final ArrayList r4 = new ArrayList();
        int r5 = r23.size();
        int r6 = 0;
        int r10 = r22;
        int r7 = 0;
    L3:
        if (r7 >= r5) goto L5;
        Placeable r9 = (Placeable) r23.get(r7);
        Placeable.PlacementScope.placeRelative$default(r32, r9, r10, 0, 0.0f, 4, null);
        r4.add(new TabPosition(r24.toDp-u2uoSUM(r10), r24.toDp-u2uoSUM(r9.getWidth()), null));
        r10 = r10 + r9.getWidth();
        r7 = r7 + 1;
        goto L3
    L5:
        List r0 = r24.subcompose(TabSlots.Divider, r25);
        int r8 = r0.size();
        int r11 = 0;
    L6:
        if (r11 >= r8) goto L8;
        Placeable r16 = ((Measurable) r0.get(r11)).measure-BRTryo0(Constraints.copy-Zbe2FdA$default(r28.unbox-impl(), r29.element, r29.element, 0, 0, 8, null));
        Placeable.PlacementScope.placeRelative$default(r32, r16, 0, r30.element - r16.getHeight(), 0.0f, 4, null);
        r11 = r11 + 1;
        goto L6
    L8:
        List r1 = r24.subcompose(TabSlots.Indicator, ComposableLambdaKt.composableLambdaInstance(-43203918, true, new TabRowKt$ScrollableTabRow$2$1$1$2$3(r31, r4)));
        int r12 = r1.size();
    L9:
        if (r6 >= r12) goto L11;
        Placeable.PlacementScope.placeRelative$default(r32, ((Measurable) r1.get(r6)).measure-BRTryo0(Constraints.Companion.fixed-JhjzzOo(r29.element, r30.element)), 0, 0, 0.0f, 4, null);
        r6 = r6 + 1;
        goto L9
    L11:
        r26.onLaidOut((Density) r24, r22, r4, r27);
        return Unit.INSTANCE;
    }
}
