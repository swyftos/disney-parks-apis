package androidx.compose.material;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Shape;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class BottomSheetScaffoldKt$BottomSheetScaffold$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Function3<PaddingValues, Composer, Integer, Unit> $content;
    final /* synthetic */ Function2<Composer, Integer, Unit> $floatingActionButton;
    final /* synthetic */ int $floatingActionButtonPosition;
    final /* synthetic */ BottomSheetScaffoldState $scaffoldState;
    final /* synthetic */ long $sheetBackgroundColor;
    final /* synthetic */ Function3<ColumnScope, Composer, Integer, Unit> $sheetContent;
    final /* synthetic */ long $sheetContentColor;
    final /* synthetic */ float $sheetElevation;
    final /* synthetic */ boolean $sheetGesturesEnabled;
    final /* synthetic */ float $sheetPeekHeight;
    final /* synthetic */ Shape $sheetShape;
    final /* synthetic */ Function3<SnackbarHostState, Composer, Integer, Unit> $snackbarHost;
    final /* synthetic */ Function2<Composer, Integer, Unit> $topBar;

    public static /* synthetic */ float $r8$lambda$AeEsa7OaQMZl439z1iYtCJ9o9N0(BottomSheetScaffoldState r0) {
        return invoke$lambda$1$lambda$0(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    BottomSheetScaffoldKt$BottomSheetScaffold$1(BottomSheetScaffoldState r1, Function2<? super Composer, ? super Integer, Unit> r2, Function2<? super Composer, ? super Integer, Unit> r3, float r4, int r5, Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> r6, boolean r7, Shape r8, float r9, long r10, long r12, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> r14, Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> r15) {
        this.$scaffoldState = r1;
        this.$topBar = r2;
        this.$floatingActionButton = r3;
        this.$sheetPeekHeight = r4;
        this.$floatingActionButtonPosition = r5;
        this.$content = r6;
        this.$sheetGesturesEnabled = r7;
        this.$sheetShape = r8;
        this.$sheetElevation = r9;
        this.$sheetBackgroundColor = r10;
        this.$sheetContentColor = r12;
        this.$sheetContent = r14;
        this.$snackbarHost = r15;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        invoke((Composer) r1, ((Number) r2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer r22, int r23) {
        ComposerKt.sourceInformation(r22, "C340@14401L52,341@14481L1220,366@15787L49,369@15968L50,338@14326L1776:BottomSheetScaffold.kt#jmzs0o");
        if ((r23 & 3) == 2) goto L5;
        boolean r2 = true;
    L7:
        if (r22.shouldExecute(r2, r23 & 1) == true) goto L9;
        r22.skipToGroupEnd();
        return;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-747577963, r23, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:338)");
    L11:
        BottomSheetState r8 = this.$scaffoldState.getBottomSheetState();
        Function2<Composer, Integer, Unit> r1 = this.$topBar;
        final Function3<PaddingValues, Composer, Integer, Unit> r3 = this.$content;
        final float r5 = this.$sheetPeekHeight;
        Function2 r4 = ComposableLambdaKt.rememberComposableLambda(601061661, true, new AnonymousClass1(r3, r5), r22, 54);
        final boolean r11 = this.$sheetGesturesEnabled;
        final BottomSheetScaffoldState r12 = this.$scaffoldState;
        final float r13 = this.$sheetPeekHeight;
        final Shape r14 = this.$sheetShape;
        final float r15 = this.$sheetElevation;
        final long r6 = this.$sheetBackgroundColor;
        final long r7 = this.$sheetContentColor;
        final Function3<ColumnScope, Composer, Integer, Unit> r9 = this.$sheetContent;
        Function2 r10 = ComposableLambdaKt.rememberComposableLambda(1835125948, true, new AnonymousClass2(r11, r12, r13, r14, r15, r6, r7, r9), r22, 54);
        Function2<Composer, Integer, Unit> r16 = this.$floatingActionButton;
        final Function3<SnackbarHostState, Composer, Integer, Unit> r17 = this.$snackbarHost;
        final BottomSheetScaffoldState r18 = this.$scaffoldState;
        Function2 r19 = ComposableLambdaKt.rememberComposableLambda(8287226, true, new AnonymousClass3(r17, r18), r22, 54);
        float r20 = this.$sheetPeekHeight;
        ComposerKt.sourceInformationMarkerStart(r22, -1162831097, "CC(remember):BottomSheetScaffold.kt#9igjgp");
        boolean r21 = r22.changed(this.$scaffoldState);
        final BottomSheetScaffoldState r110 = this.$scaffoldState;
        Object r111 = r22.rememberedValue();
        if (r21 == false) goto L14;
    L15:
        r111 = new BottomSheetScaffoldKt$BottomSheetScaffold$1$$ExternalSyntheticLambda0(r110);
        r22.updateRememberedValue(r111);
    L16:
        ComposerKt.sourceInformationMarkerEnd(r22);
        BottomSheetScaffoldKt.m2233access$BottomSheetScaffoldLayoutHJHHjMs(r1, r4, r10, r16, r19, r20, (Function0) r111, this.$floatingActionButtonPosition, r8, r22, 25008);
        if (ComposerKt.isTraceInProgress() == false) goto L22;
        ComposerKt.traceEventEnd();
        return;
    L22:
        return;
    L14:
        if (r111 != Composer.Companion.getEmpty()) goto L16;
    L5:
        r2 = false;
        goto L7
    }

    private static final float invoke$lambda$1$lambda$0(BottomSheetScaffoldState r0) {
        return r0.getBottomSheetState().requireOffset();
    }
}
