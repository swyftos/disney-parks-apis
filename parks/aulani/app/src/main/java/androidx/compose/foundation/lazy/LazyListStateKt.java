package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.DensityKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: LazyListState.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0005\u001a+\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u000b\"\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"rememberLazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "initialFirstVisibleItemIndex", "", "initialFirstVisibleItemScrollOffset", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/LazyListState;", "prefetchStrategy", "Landroidx/compose/foundation/lazy/LazyListPrefetchStrategy;", "(IILandroidx/compose/foundation/lazy/LazyListPrefetchStrategy;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/LazyListState;", "cacheWindow", "Landroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindow;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindow;IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/LazyListState;", "EmptyLazyListMeasureResult", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "NumberOfItemsToTeleport", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyListStateKt {
    private static final LazyListMeasureResult EmptyLazyListMeasureResult = null;
    private static final int NumberOfItemsToTeleport = 100;

    public static /* synthetic */ LazyListState $r8$lambda$L3uCaGA4C4h3wvj32i9QB85kMRE(LazyLayoutCacheWindow r0, int r1, int r2) {
        return rememberLazyListState$lambda$6$lambda$5(r0, r1, r2);
    }

    public static /* synthetic */ LazyListState $r8$lambda$V3GOoqN3YAacJ2ltizbDjFbkmcc(int r0, int r1, LazyListPrefetchStrategy r2) {
        return rememberLazyListState$lambda$4$lambda$3(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$lXH7vDPBmLKn_5Lu0eY-BuYTSw0, reason: not valid java name */
    public static /* synthetic */ LazyListState m1184$r8$lambda$lXH7vDPBmLKn_5Lu0eYBuYTSw0(int r0, int r1) {
        return rememberLazyListState$lambda$1$lambda$0(r0, r1);
    }

    public static final /* synthetic */ LazyListMeasureResult access$getEmptyLazyListMeasureResult$p() {
        return EmptyLazyListMeasureResult;
    }

    public static final LazyListState rememberLazyListState(final int r6, final int r7, Composer r8, int r9, int r10) {
        ComposerKt.sourceInformationMarkerStart(r8, 1470655220, "C(rememberLazyListState)N(initialFirstVisibleItemIndex,initialFirstVisibleItemScrollOffset)78@3732L96,78@3686L142:LazyListState.kt#428nma");
        if ((r10 & 1) == 0) goto L6;
        r6 = 0;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r7 = 0;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(1470655220, r9, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:77)");
    L11:
        Object[] r11 = new Object[0];
        Saver<LazyListState, ?> r0 = LazyListState.Companion.getSaver();
        ComposerKt.sourceInformationMarkerStart(r8, 255432788, "CC(remember):LazyListState.kt#9igjgp");
        boolean r4 = true;
        if (((r9 & 14) ^ 6) <= 4) goto L16;
        if (r8.changed(r6) == false) goto L16;
    L17:
        boolean r1 = true;
    L20:
        if (((r9 & 112) ^ 48) <= 32) goto L24;
        if (r8.changed(r7) == false) goto L24;
    L27:
        boolean r12 = r1 | r4;
        Object r2 = r8.rememberedValue();
        if (r12 == false) goto L30;
    L31:
        r2 = new LazyListStateKt$$ExternalSyntheticLambda0(r6, r7);
        r8.updateRememberedValue(r2);
    L32:
        ComposerKt.sourceInformationMarkerEnd(r8);
        LazyListState r13 = (LazyListState) RememberSaveableKt.rememberSaveable(r11, r0, (Function0) r2, r8, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L35;
        ComposerKt.traceEventEnd();
    L35:
        ComposerKt.sourceInformationMarkerEnd(r8);
        return r13;
    L30:
        if (r2 != Composer.Companion.getEmpty()) goto L32;
    L24:
        if ((r9 & 48) == 32) goto L27;
        r4 = false;
    L16:
        if ((r9 & 6) == 4) goto L17;
        r1 = false;
        goto L20
    }

    private static final LazyListState rememberLazyListState$lambda$1$lambda$0(int r1, int r2) {
        return new LazyListState(r1, r2);
    }

    public static final LazyListState rememberLazyListState(final int r6, final int r7, final LazyListPrefetchStrategy r8, Composer r9, int r10, int r11) {
        ComposerKt.sourceInformationMarkerStart(r9, 1287535208, "C(rememberLazyListState)N(initialFirstVisibleItemIndex,initialFirstVisibleItemScrollOffset,prefetchStrategy)100@4595L39,102@4748L161,102@4666L243:LazyListState.kt#428nma");
        if ((r11 & 1) == 0) goto L6;
        r6 = 0;
    L6:
        if ((r11 & 2) == 0) goto L8;
        r7 = 0;
    L8:
        boolean r4 = true;
        if ((r11 & 4) == 0) goto L15;
        ComposerKt.sourceInformationMarkerStart(r9, 370760335, "CC(remember):LazyListState.kt#9igjgp");
        Object r12 = r9.rememberedValue();
        if (r12 != Composer.Companion.getEmpty()) goto L13;
        r12 = LazyListPrefetchStrategyKt.LazyListPrefetchStrategy$default(0, 1, null);
        r9.updateRememberedValue(r12);
    L13:
        r8 = (LazyListPrefetchStrategy) r12;
        ComposerKt.sourceInformationMarkerEnd(r9);
    L15:
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventStart(1287535208, r10, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:101)");
    L17:
        Object[] r13 = {r8};
        Saver<LazyListState, ?> r1 = LazyListState.Companion.saver$foundation_release(r8);
        ComposerKt.sourceInformationMarkerStart(r9, 370765353, "CC(remember):LazyListState.kt#9igjgp");
        if (((r10 & 14) ^ 6) <= 4) goto L22;
        if (r9.changed(r6) == false) goto L22;
    L23:
        boolean r0 = true;
    L26:
        if (((r10 & 112) ^ 48) <= 32) goto L30;
        if (r9.changed(r7) == false) goto L30;
    L31:
        boolean r3 = true;
    L33:
        boolean r2 = r0 | r3;
        if (((r10 & 896) ^ 384) <= 256) goto L38;
        if (r9.changedInstance(r8) == false) goto L38;
    L41:
        boolean r14 = r2 | r4;
        Object r5 = r9.rememberedValue();
        if (r14 == false) goto L44;
    L45:
        r5 = new LazyListStateKt$$ExternalSyntheticLambda1(r6, r7, r8);
        r9.updateRememberedValue(r5);
    L46:
        ComposerKt.sourceInformationMarkerEnd(r9);
        LazyListState r15 = (LazyListState) RememberSaveableKt.rememberSaveable(r13, r1, (Function0) r5, r9, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L49;
        ComposerKt.traceEventEnd();
    L49:
        ComposerKt.sourceInformationMarkerEnd(r9);
        return r15;
    L44:
        if (r5 != Composer.Companion.getEmpty()) goto L46;
    L38:
        if ((r10 & 384) == 256) goto L41;
        r4 = false;
    L30:
        if ((r10 & 48) == 32) goto L31;
        r3 = false;
    L22:
        if ((r10 & 6) == 4) goto L23;
        r0 = false;
        goto L26
    }

    private static final LazyListState rememberLazyListState$lambda$4$lambda$3(int r1, int r2, LazyListPrefetchStrategy r3) {
        return new LazyListState(r1, r2, r3);
    }

    public static final LazyListState rememberLazyListState(final LazyLayoutCacheWindow r6, final int r7, final int r8, Composer r9, int r10, int r11) {
        ComposerKt.sourceInformationMarkerStart(r9, 1588550476, "C(rememberLazyListState)N(cacheWindow,initialFirstVisibleItemIndex,initialFirstVisibleItemScrollOffset)130@5782L156,130@5710L228:LazyListState.kt#428nma");
        if ((r11 & 2) == 0) goto L6;
        r7 = 0;
    L6:
        if ((r11 & 4) == 0) goto L9;
        r8 = 0;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(1588550476, r10, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:129)");
    L11:
        Object[] r12 = {r6};
        Saver<LazyListState, ?> r1 = LazyListState.Companion.saver$foundation_release(r6);
        ComposerKt.sourceInformationMarkerStart(r9, 1883627144, "CC(remember):LazyListState.kt#9igjgp");
        boolean r4 = true;
        if (((r10 & 14) ^ 6) <= 4) goto L16;
        if (r9.changed(r6) == false) goto L16;
    L17:
        boolean r0 = true;
    L20:
        if (((r10 & 112) ^ 48) <= 32) goto L24;
        if (r9.changed(r7) == false) goto L24;
    L25:
        boolean r3 = true;
    L27:
        boolean r2 = r0 | r3;
        if (((r10 & 896) ^ 384) <= 256) goto L32;
        if (r9.changed(r8) == false) goto L32;
    L35:
        boolean r13 = r2 | r4;
        Object r5 = r9.rememberedValue();
        if (r13 == false) goto L38;
    L39:
        r5 = new LazyListStateKt$$ExternalSyntheticLambda2(r6, r7, r8);
        r9.updateRememberedValue(r5);
    L40:
        ComposerKt.sourceInformationMarkerEnd(r9);
        LazyListState r14 = (LazyListState) RememberSaveableKt.rememberSaveable(r12, r1, (Function0) r5, r9, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L43;
        ComposerKt.traceEventEnd();
    L43:
        ComposerKt.sourceInformationMarkerEnd(r9);
        return r14;
    L38:
        if (r5 != Composer.Companion.getEmpty()) goto L40;
    L32:
        if ((r10 & 384) == 256) goto L35;
        r4 = false;
    L24:
        if ((r10 & 48) == 32) goto L25;
        r3 = false;
    L16:
        if ((r10 & 6) == 4) goto L17;
        r0 = false;
        goto L20
    }

    private static final LazyListState rememberLazyListState$lambda$6$lambda$5(LazyLayoutCacheWindow r1, int r2, int r3) {
        return new LazyListState(r1, r2, r3);
    }

    static {
        MeasureResult r0 = new LazyListStateKt$EmptyLazyListMeasureResult$1();
        List r13 = CollectionsKt.emptyList();
        Orientation r18 = Orientation.Vertical;
        MeasureResult r6 = r0;
        EmptyLazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, r6, 0.0f, false, CoroutineScopeKt.CoroutineScope(EmptyCoroutineContext.INSTANCE), DensityKt.Density$default(1.0f, 0.0f, 2, null), ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null), r13, 0, 0, 0, false, r18, 0, 0, null);
    }
}
