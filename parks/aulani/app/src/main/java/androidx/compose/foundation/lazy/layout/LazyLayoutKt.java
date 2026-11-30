package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: LazyLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001aP\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u001d\u0010\t\u001a\u0019\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a9\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0011\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"LazyLayout", "", "itemProvider", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "modifier", "Landroidx/compose/ui/Modifier;", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "measurePolicy", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasurePolicy;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasurePolicy;Landroidx/compose/runtime/Composer;II)V", "MaxItemsToRetainForReuse", "", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LazyLayoutKt {
    private static final int MaxItemsToRetainForReuse = 7;

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$2, reason: invalid class name */
    /* JADX INFO: compiled from: LazyLayout.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<SaveableStateHolder, Composer, Integer, Unit> {
        final /* synthetic */ State<Function0<LazyLayoutItemProvider>> $currentItemProvider;
        final /* synthetic */ LazyLayoutMeasurePolicy $measurePolicy;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ LazyLayoutPrefetchState $prefetchState;

        /* JADX INFO: renamed from: $r8$lambda$Al5PVn_mW45-APwlGmJ8S9ucTzc, reason: not valid java name */
        public static /* synthetic */ DisposableEffectResult m1259$r8$lambda$Al5PVn_mW45APwlGmJ8S9ucTzc(LazyLayoutPrefetchState r0, LazyLayoutItemContentFactory r1, SubcomposeLayoutState r2, PrefetchScheduler r3, DisposableEffectScope r4) {
            return invoke$lambda$5$lambda$4(r0, r1, r2, r3, r4);
        }

        /* JADX INFO: renamed from: $r8$lambda$AuADrFew1M7xDLhV5Co4CIX8-dw, reason: not valid java name */
        public static /* synthetic */ MeasureResult m1260$r8$lambda$AuADrFew1M7xDLhV5Co4CIX8dw(LazyLayoutItemContentFactory r0, LazyLayoutMeasurePolicy r1, SubcomposeMeasureScope r2, Constraints r3) {
            return invoke$lambda$8$lambda$7(r0, r1, r2, r3);
        }

        public static /* synthetic */ LazyLayoutItemProvider $r8$lambda$KLG88cIKJSVIaK1M2bDRX_S6vUY(State r0) {
            return invoke$lambda$1$lambda$0(r0);
        }

        AnonymousClass2(LazyLayoutPrefetchState r1, Modifier r2, LazyLayoutMeasurePolicy r3, State<? extends Function0<? extends LazyLayoutItemProvider>> r4) {
            this.$prefetchState = r1;
            this.$modifier = r2;
            this.$measurePolicy = r3;
            this.$currentItemProvider = r4;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, Object r3) {
            invoke((SaveableStateHolder) r1, (Composer) r2, ((Number) r3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SaveableStateHolder r9, Composer r10, int r11) {
            ComposerKt.sourceInformation(r10, "CN(saveableStateHolder)115@5935L114,118@6086L101,137@6970L266,134@6843L404:LazyLayout.kt#wow0x6");
            if (ComposerKt.isTraceInProgress() == false) goto L5;
            ComposerKt.traceEventStart(-933153643, r11, -1, "androidx.compose.foundation.lazy.layout.LazyLayout.<anonymous> (LazyLayout.kt:115)");
        L5:
            ComposerKt.sourceInformationMarkerStart(r10, 887515911, "CC(remember):LazyLayout.kt#9igjgp");
            final State<Function0<LazyLayoutItemProvider>> r12 = this.$currentItemProvider;
            Object r1 = r10.rememberedValue();
            if (r1 != Composer.Companion.getEmpty()) goto L8;
            r1 = new LazyLayoutItemContentFactory(r9, new LazyLayoutKt$LazyLayout$2$$ExternalSyntheticLambda0(r12));
            r10.updateRememberedValue(r1);
        L8:
            final LazyLayoutItemContentFactory r2 = (LazyLayoutItemContentFactory) r1;
            ComposerKt.sourceInformationMarkerEnd(r10);
            ComposerKt.sourceInformationMarkerStart(r10, 887520730, "CC(remember):LazyLayout.kt#9igjgp");
            Object r13 = r10.rememberedValue();
            if (r13 != Composer.Companion.getEmpty()) goto L11;
            r13 = new SubcomposeLayoutState(new LazyLayoutItemReusePolicy(r2));
            r10.updateRememberedValue(r13);
        L11:
            final SubcomposeLayoutState r3 = (SubcomposeLayoutState) r13;
            ComposerKt.sourceInformationMarkerEnd(r10);
            if (this.$prefetchState == null) goto L23;
            r10.startReplaceGroup(1743490539);
            ComposerKt.sourceInformation(r10, "123@6419L404,123@6334L489");
            final PrefetchScheduler r14 = this.$prefetchState.getPrefetchScheduler$foundation_release();
            if (r14 != null) goto L16;
            r10.startReplaceGroup(887527095);
            ComposerKt.sourceInformation(r10, "122@6287L34");
            r14 = PrefetchScheduler_androidKt.rememberDefaultPrefetchScheduler(r10, 0);
        L17:
            r10.endReplaceGroup();
            Object[] r4 = {this.$prefetchState, r2, r3, r14};
            ComposerKt.sourceInformationMarkerStart(r10, 887531689, "CC(remember):LazyLayout.kt#9igjgp");
            boolean r5 = ((r10.changed(this.$prefetchState) | r10.changedInstance(r2)) | r10.changedInstance(r3)) | r10.changedInstance(r14);
            final LazyLayoutPrefetchState r6 = this.$prefetchState;
            Object r7 = r10.rememberedValue();
            if (r5 == false) goto L20;
        L21:
            r7 = new LazyLayoutKt$LazyLayout$2$$ExternalSyntheticLambda1(r6, r2, r3, r14);
            r10.updateRememberedValue(r7);
        L22:
            ComposerKt.sourceInformationMarkerEnd(r10);
            EffectsKt.DisposableEffect(r4, (Function1) r7, r10, 0);
            r10.endReplaceGroup();
        L24:
            Modifier r8 = LazyLayoutPrefetchStateKt.traversablePrefetchState(this.$modifier, this.$prefetchState);
            ComposerKt.sourceInformationMarkerStart(r10, 887549183, "CC(remember):LazyLayout.kt#9igjgp");
            boolean r15 = r10.changed(r2) | r10.changed(this.$measurePolicy);
            final LazyLayoutMeasurePolicy r16 = this.$measurePolicy;
            Object r17 = r10.rememberedValue();
            if (r15 == false) goto L27;
        L28:
            r17 = new LazyLayoutKt$LazyLayout$2$$ExternalSyntheticLambda2(r2, r16);
            r10.updateRememberedValue(r17);
        L29:
            ComposerKt.sourceInformationMarkerEnd(r10);
            SubcomposeLayoutKt.SubcomposeLayout(r3, r8, (Function2) r17, r10, SubcomposeLayoutState.$stable, 0);
            if (ComposerKt.isTraceInProgress() == false) goto L33;
            ComposerKt.traceEventEnd();
            return;
        L33:
            return;
        L27:
            if (r17 != Composer.Companion.getEmpty()) goto L29;
        L20:
            if (r7 != Composer.Companion.getEmpty()) goto L22;
        L16:
            r10.startReplaceGroup(887526010);
            goto L17
        L23:
            r10.startReplaceGroup(1744076749);
            r10.endReplaceGroup();
            goto L24
        }

        private static final LazyLayoutItemProvider invoke$lambda$1$lambda$0(State r0) {
            return (LazyLayoutItemProvider) ((Function0) r0.getValue()).invoke();
        }

        private static final DisposableEffectResult invoke$lambda$5$lambda$4(final LazyLayoutPrefetchState r0, LazyLayoutItemContentFactory r1, SubcomposeLayoutState r2, PrefetchScheduler r3, DisposableEffectScope r4) {
            r0.setPrefetchHandleProvider$foundation_release(new PrefetchHandleProvider(r1, r2, r3));
            return new LazyLayoutKt$LazyLayout$2$invoke$lambda$5$lambda$4$$inlined$onDispose$1(r0);
        }

        private static final MeasureResult invoke$lambda$8$lambda$7(LazyLayoutItemContentFactory r1, LazyLayoutMeasurePolicy r2, SubcomposeMeasureScope r3, Constraints r4) {
            return r2.mo1162measure0kLqBqw(new LazyLayoutMeasureScopeImpl(r1, r3), r4.unbox-impl());
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$GAbSfXyomTg3y-i0GBQ23Hu9xwc, reason: not valid java name */
    public static /* synthetic */ Unit m1258$r8$lambda$GAbSfXyomTg3yi0GBQ23Hu9xwc(Function0 r0, Modifier r1, LazyLayoutPrefetchState r2, LazyLayoutMeasurePolicy r3, int r4, int r5, Composer r6, int r7) {
        return LazyLayout$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ Unit $r8$lambda$QHhSiIdZGglThAZ7MKR_sDT0P3E(Function0 r0, Modifier r1, LazyLayoutPrefetchState r2, Function2 r3, int r4, int r5, Composer r6, int r7) {
        return LazyLayout$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7);
    }

    private static final Unit LazyLayout$lambda$0(Function0 r7, Modifier r8, LazyLayoutPrefetchState r9, Function2 r10, int r11, int r12, Composer r13, int r14) {
        LazyLayout(r7, r8, r9, r10, r13, RecomposeScopeImplKt.updateChangedFlags(r11 | 1), r12);
        return Unit.INSTANCE;
    }

    private static final Unit LazyLayout$lambda$1(Function0 r7, Modifier r8, LazyLayoutPrefetchState r9, LazyLayoutMeasurePolicy r10, int r11, int r12, Composer r13, int r14) {
        LazyLayout(r7, r8, r9, r10, r13, RecomposeScopeImplKt.updateChangedFlags(r11 | 1), r12);
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use overload with LazyLayoutMeasurePolicy")
    public static final /* synthetic */ void LazyLayout(final Function0 r13, Modifier r14, LazyLayoutPrefetchState r15, final Function2 r16, Composer r17, final int r18, final int r19) {
        Composer r10 = r17.startRestartGroup(2002163445);
        ComposerKt.sourceInformation(r10, "C(LazyLayout)N(itemProvider,modifier,prefetchState,measurePolicy)68@3296L89:LazyLayout.kt#wow0x6");
        if ((r19 & 1) == 0) goto L6;
        int r1 = r18 | 6;
    L13:
        int r2 = r19 & 2;
        if (r2 == 0) goto L17;
        r1 = r1 | 48;
    L23:
        int r3 = r19 & 4;
        if (r3 == 0) goto L27;
        r1 = r1 | 384;
    L34:
        if ((r19 & 8) == 0) goto L37;
        r1 = r1 | 3072;
    L44:
        if ((r1 & 1171) == 1170) goto L46;
        boolean r7 = true;
    L48:
        if (r10.shouldExecute(r7, r1 & 1) == false) goto L62;
        if (r2 == 0) goto L51;
        r14 = (Modifier) Modifier.Companion;
    L51:
        Modifier r8 = r14;
        if (r3 == 0) goto L54;
        LazyLayoutPrefetchState r9 = null;
    L56:
        if (ComposerKt.isTraceInProgress() == false) goto L58;
        ComposerKt.traceEventStart(2002163445, r1, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:68)");
    L58:
        LazyLayout(r13, r8, r9, new LazyLayoutKt$sam$androidx_compose_foundation_lazy_layout_LazyLayoutMeasurePolicy$0(r16), r10, r1 & 1022, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L61;
        ComposerKt.traceEventEnd();
    L61:
        final Modifier r4 = r8;
        final LazyLayoutPrefetchState r5 = r9;
    L63:
        ScopeUpdateScope r110 = r10.endRestartGroup();
        if (r110 == null) goto L67;
        r110.updateScope(new LazyLayoutKt$$ExternalSyntheticLambda0(r13, r4, r5, r16, r18, r19));
        return;
    L67:
        return;
    L54:
        r9 = r15;
        goto L56
    L62:
        r10.skipToGroupEnd();
        r4 = r14;
        r5 = r15;
        goto L63
    L46:
        r7 = false;
        goto L48
    L37:
        if ((r18 & 3072) != 0) goto L44;
        if (r10.changedInstance(r16) == false) goto L41;
        int r11 = 2048;
    L42:
        r1 = r1 | r11;
        goto L44
    L41:
        r11 = 1024;
        goto L42
    L27:
        if ((r18 & 384) != 0) goto L34;
        if (r10.changed(r15) == false) goto L31;
        int r12 = 256;
    L32:
        r1 = r1 | r12;
        goto L34
    L31:
        r12 = 128;
        goto L32
    L17:
        if ((r18 & 48) != 0) goto L23;
        if (r10.changed(r14) == false) goto L21;
        int r6 = 32;
    L22:
        r1 = r1 | r6;
        goto L23
    L21:
        r6 = 16;
        goto L22
    L6:
        if ((r18 & 6) == 0) goto L8;
        r1 = r18;
        goto L13
    L8:
        if (r10.changedInstance(r13) == false) goto L10;
        int r20 = 4;
    L11:
        r1 = r20 | r18;
        goto L13
    L10:
        r20 = 2;
        goto L11
    }

    public static final void LazyLayout(final Function0<? extends LazyLayoutItemProvider> r8, Modifier r9, LazyLayoutPrefetchState r10, final LazyLayoutMeasurePolicy r11, Composer r12, final int r13, final int r14) {
        Composer r15 = r12.startRestartGroup(1055276397);
        ComposerKt.sourceInformation(r15, "C(LazyLayout)N(itemProvider,modifier,prefetchState,measurePolicy)112@5805L34,114@5877L1376,114@5845L1408:LazyLayout.kt#wow0x6");
        if ((r14 & 1) == 0) goto L6;
        int r1 = r13 | 6;
    L13:
        int r2 = r14 & 2;
        if (r2 == 0) goto L17;
        r1 = r1 | 48;
    L23:
        int r3 = r14 & 4;
        if (r3 == 0) goto L27;
        r1 = r1 | 384;
    L34:
        if ((r14 & 8) == 0) goto L37;
        r1 = r1 | 3072;
    L47:
        if ((r1 & 1171) == 1170) goto L49;
        boolean r4 = true;
    L51:
        if (r15.shouldExecute(r4, r1 & 1) == false) goto L62;
        if (r2 == 0) goto L54;
        r9 = (Modifier) Modifier.Companion;
    L54:
        if (r3 == 0) goto L57;
        r10 = null;
    L57:
        if (ComposerKt.isTraceInProgress() == false) goto L59;
        ComposerKt.traceEventStart(1055276397, r1, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:111)");
    L59:
        LazySaveableStateHolderKt.LazySaveableStateHolderProvider(ComposableLambdaKt.rememberComposableLambda(-933153643, true, new AnonymousClass2(r10, r9, r11, SnapshotStateKt.rememberUpdatedState(r8, r15, r1 & 14)), r15, 54), r15, 6);
        if (ComposerKt.isTraceInProgress() == false) goto L63;
        ComposerKt.traceEventEnd();
    L63:
        final Modifier r5 = r9;
        final LazyLayoutPrefetchState r6 = r10;
        ScopeUpdateScope r16 = r15.endRestartGroup();
        if (r16 == null) goto L67;
        r16.updateScope(new LazyLayoutKt$$ExternalSyntheticLambda1(r8, r5, r6, r11, r13, r14));
        return;
    L67:
        return;
    L62:
        r15.skipToGroupEnd();
        goto L63
    L49:
        r4 = false;
        goto L51
    L37:
        if ((r13 & 3072) != 0) goto L47;
        if ((r13 & 4096) != 0) goto L41;
        boolean r7 = r15.changed(r11);
    L42:
        if (r7 == false) goto L44;
        int r17 = 2048;
    L45:
        r1 = r1 | r17;
        goto L47
    L44:
        r17 = 1024;
        goto L45
    L41:
        r7 = r15.changedInstance(r11);
        goto L42
    L27:
        if ((r13 & 384) != 0) goto L34;
        if (r15.changed(r10) == false) goto L31;
        int r18 = 256;
    L32:
        r1 = r1 | r18;
        goto L34
    L31:
        r18 = 128;
        goto L32
    L17:
        if ((r13 & 48) != 0) goto L23;
        if (r15.changed(r9) == false) goto L21;
        int r19 = 32;
    L22:
        r1 = r1 | r19;
        goto L23
    L21:
        r19 = 16;
        goto L22
    L6:
        if ((r13 & 6) == 0) goto L8;
        r1 = r13;
        goto L13
    L8:
        if (r15.changedInstance(r8) == false) goto L10;
        int r20 = 4;
    L11:
        r1 = r20 | r13;
        goto L13
    L10:
        r20 = 2;
        goto L11
    }
}
