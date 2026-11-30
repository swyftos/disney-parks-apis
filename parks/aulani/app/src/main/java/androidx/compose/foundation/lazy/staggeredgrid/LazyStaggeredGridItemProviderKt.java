package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty0;

/* JADX INFO: compiled from: LazyStaggeredGridItemProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"rememberStaggeredGridItemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyStaggeredGridItemProviderKt {
    /* JADX INFO: renamed from: $r8$lambda$YSqTrsdlPXF1Nlin7-0voGZ1HiE, reason: not valid java name */
    public static /* synthetic */ LazyStaggeredGridIntervalContent m1329$r8$lambda$YSqTrsdlPXF1Nlin70voGZ1HiE(State r0) {
        return rememberStaggeredGridItemProviderLambda$lambda$2$lambda$0(r0);
    }

    public static /* synthetic */ LazyStaggeredGridItemProviderImpl $r8$lambda$iBFJTQ3Vc4MQ3kr3qgs3fOksbpo(State r0, LazyStaggeredGridState r1) {
        return rememberStaggeredGridItemProviderLambda$lambda$2$lambda$1(r0, r1);
    }

    public static final Function0<LazyStaggeredGridItemProvider> rememberStaggeredGridItemProviderLambda(final LazyStaggeredGridState r3, Function1<? super LazyStaggeredGridScope, Unit> r4, Composer r5, int r6) {
        ComposerKt.sourceInformationMarkerStart(r5, 690901732, "C(rememberStaggeredGridItemProviderLambda)N(state,content)38@1584L29,39@1625L687:LazyStaggeredGridItemProvider.kt#fzvcnm");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(690901732, r6, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberStaggeredGridItemProviderLambda (LazyStaggeredGridItemProvider.kt:37)");
    L5:
        final State r7 = SnapshotStateKt.rememberUpdatedState(r4, r5, (r6 >> 3) & 14);
        ComposerKt.sourceInformationMarkerStart(r5, -1763357581, "CC(remember):LazyStaggeredGridItemProvider.kt#9igjgp");
        if (((r6 & 14) ^ 6) <= 4) goto L10;
        if (r5.changed(r3) == false) goto L10;
    L11:
        boolean r8 = true;
    L13:
        Object r0 = r5.rememberedValue();
        if (r8 == false) goto L16;
    L17:
        final State r9 = SnapshotStateKt.derivedStateOf(SnapshotStateKt.referentialEqualityPolicy(), new LazyStaggeredGridItemProviderKt$$ExternalSyntheticLambda0(r7));
        final State r10 = SnapshotStateKt.derivedStateOf(SnapshotStateKt.referentialEqualityPolicy(), new LazyStaggeredGridItemProviderKt$$ExternalSyntheticLambda1(r9, r3));
        r0 = (KProperty0) new LazyStaggeredGridItemProviderKt$rememberStaggeredGridItemProviderLambda$1$1(r10);
        r5.updateRememberedValue(r0);
    L18:
        Function0<LazyStaggeredGridItemProvider> r1 = (KProperty0) r0;
        ComposerKt.sourceInformationMarkerEnd(r5);
        if (ComposerKt.isTraceInProgress() == false) goto L21;
        ComposerKt.traceEventEnd();
    L21:
        ComposerKt.sourceInformationMarkerEnd(r5);
        return r1;
    L16:
        if (r0 != Composer.Companion.getEmpty()) goto L18;
    L10:
        if ((r6 & 6) == 4) goto L11;
        r8 = false;
        goto L13
    }

    private static final LazyStaggeredGridIntervalContent rememberStaggeredGridItemProviderLambda$lambda$2$lambda$0(State r1) {
        return new LazyStaggeredGridIntervalContent((Function1) r1.getValue());
    }

    private static final LazyStaggeredGridItemProviderImpl rememberStaggeredGridItemProviderLambda$lambda$2$lambda$1(State r3, LazyStaggeredGridState r4) {
        LazyStaggeredGridIntervalContent r5 = (LazyStaggeredGridIntervalContent) r3.getValue();
        return new LazyStaggeredGridItemProviderImpl(r4, r5, new NearestRangeKeyIndexMap(r4.getNearestRange$foundation_release(), r5));
    }
}
