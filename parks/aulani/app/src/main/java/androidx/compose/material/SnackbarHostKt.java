package androidx.compose.material;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AccessibilityManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.util.ListUtilsKt;
import androidx.core.view.PointerIconCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u001a:\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0019\b\u0002\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\tH\u0007¢\u0006\u0002\u0010\n\u001a\u001e\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0000\u001a:\u0010\u0012\u001a\u00020\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\tH\u0003¢\u0006\u0002\u0010\u0015\u001a9\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e2\u0006\u0010\u001f\u001a\u00020\u000f2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0003¢\u0006\u0002\u0010!\u001a)\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e2\u0006\u0010\u001f\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010#\"\u000e\u0010$\u001a\u00020%X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020%X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010'\u001a\u00020%X\u0082T¢\u0006\u0002\n\u0000*b\b\u0002\u0010\u0016\"-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\t¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\t2-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\t¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\t¨\u0006("}, d2 = {"SnackbarHost", "", "hostState", "Landroidx/compose/material/SnackbarHostState;", "modifier", "Landroidx/compose/ui/Modifier;", "snackbar", "Lkotlin/Function1;", "Landroidx/compose/material/SnackbarData;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/material/SnackbarHostState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "toMillis", "", "Landroidx/compose/material/SnackbarDuration;", "hasAction", "", "accessibilityManager", "Landroidx/compose/ui/platform/AccessibilityManager;", "FadeInFadeOutWithScale", "current", "content", "(Landroidx/compose/material/SnackbarData;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "FadeInFadeOutTransition", "Lkotlin/Function0;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "animatedOpacity", "Landroidx/compose/runtime/State;", "", "animation", "Landroidx/compose/animation/core/AnimationSpec;", "visible", "onAnimationFinish", "(Landroidx/compose/animation/core/AnimationSpec;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animatedScale", "(Landroidx/compose/animation/core/AnimationSpec;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "SnackbarFadeInMillis", "", "SnackbarFadeOutMillis", "SnackbarInBetweenDelayMillis", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SnackbarHostKt {
    private static final int SnackbarFadeInMillis = 150;
    private static final int SnackbarFadeOutMillis = 75;
    private static final int SnackbarInBetweenDelayMillis = 0;

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r0 = new int[SnackbarDuration.values().length];
            r0[SnackbarDuration.Indefinite.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[SnackbarDuration.Long.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[SnackbarDuration.Short.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$mIIiGlh5fvZqP16T9SBbwX89lvs(SnackbarHostState r0, Modifier r1, Function3 r2, int r3, int r4, Composer r5, int r6) {
        return SnackbarHost$lambda$1(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ Unit $r8$lambda$uDzpZ9zVhcdqo0pIQPAv74JWxYs() {
        return animatedOpacity$lambda$9$lambda$8();
    }

    /* JADX INFO: renamed from: $r8$lambda$wA-0mxg5tKKqC4pgJ5uUh32sm78, reason: not valid java name */
    public static /* synthetic */ Unit m2486$r8$lambda$wA0mxg5tKKqC4pgJ5uUh32sm78(SnackbarData r0, Modifier r1, Function3 r2, int r3, int r4, Composer r5, int r6) {
        return FadeInFadeOutWithScale$lambda$7(r0, r1, r2, r3, r4, r5, r6);
    }

    private static final Unit FadeInFadeOutWithScale$lambda$7(SnackbarData r6, Modifier r7, Function3 r8, int r9, int r10, Composer r11, int r12) {
        FadeInFadeOutWithScale(r6, r7, r8, r11, RecomposeScopeImplKt.updateChangedFlags(r9 | 1), r10);
        return Unit.INSTANCE;
    }

    private static final Unit SnackbarHost$lambda$1(SnackbarHostState r6, Modifier r7, Function3 r8, int r9, int r10, Composer r11, int r12) {
        SnackbarHost(r6, r7, r8, r11, RecomposeScopeImplKt.updateChangedFlags(r9 | 1), r10);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ State access$animatedOpacity(AnimationSpec r0, boolean r1, Function0 r2, Composer r3, int r4, int r5) {
        return animatedOpacity(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ State access$animatedScale(AnimationSpec r0, boolean r1, Composer r2, int r3) {
        return animatedScale(r0, r1, r2, r3);
    }

    public static final void SnackbarHost(final SnackbarHostState r11, Modifier r12, Function3<? super SnackbarData, ? super Composer, ? super Integer, Unit> r13, Composer r14, final int r15, final int r16) {
        Composer r8 = r14.startRestartGroup(1351125615);
        ComposerKt.sourceInformation(r8, "C(SnackbarHost)N(hostState,modifier,snackbar)157@6684L7,158@6732L333,158@6696L369,169@7070L135:SnackbarHost.kt#jmzs0o");
        if ((r16 & 1) == 0) goto L6;
        int r1 = r15 | 6;
    L13:
        int r2 = r16 & 2;
        if (r2 == 0) goto L17;
        r1 = r1 | 48;
    L23:
        int r3 = r16 & 4;
        if (r3 == 0) goto L27;
        r1 = r1 | 384;
    L34:
        if ((r1 & 147) == 146) goto L36;
        boolean r5 = true;
    L38:
        if (r8.shouldExecute(r5, r1 & 1) == false) goto L56;
        if (r2 == 0) goto L41;
        r12 = (Modifier) Modifier.Companion;
    L41:
        Modifier r6 = r12;
        if (r3 == 0) goto L45;
        r13 = ComposableSingletons$SnackbarHostKt.INSTANCE.getLambda$1890101041$material();
    L45:
        if (ComposerKt.isTraceInProgress() == false) goto L47;
        ComposerKt.traceEventStart(1351125615, r1, -1, "androidx.compose.material.SnackbarHost (SnackbarHost.kt:155)");
    L47:
        SnackbarData r17 = r11.getCurrentSnackbarData();
        CompositionLocal r0 = CompositionLocalsKt.getLocalAccessibilityManager();
        ComposerKt.sourceInformationMarkerStart(r8, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r4 = r8.consume(r0);
        ComposerKt.sourceInformationMarkerEnd(r8);
        AccessibilityManager r7 = (AccessibilityManager) r4;
        ComposerKt.sourceInformationMarkerStart(r8, 1351603740, "CC(remember):SnackbarHost.kt#9igjgp");
        boolean r9 = r8.changedInstance(r17) | r8.changedInstance(r7);
        SnackbarHostKt$SnackbarHost$1$1 r10 = r8.rememberedValue();
        if (r9 == false) goto L50;
    L51:
        r10 = new SnackbarHostKt$SnackbarHost$1$1(r17, r7, null);
        r8.updateRememberedValue(r10);
    L52:
        ComposerKt.sourceInformationMarkerEnd(r8);
        EffectsKt.LaunchedEffect(r17, (Function2) r10, r8, 0);
        Function3<? super SnackbarData, ? super Composer, ? super Integer, Unit> r18 = r13;
        FadeInFadeOutWithScale(r11.getCurrentSnackbarData(), r6, r18, r8, r1 & PointerIconCompat.TYPE_TEXT, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L55;
        ComposerKt.traceEventEnd();
    L55:
        final Modifier r19 = r6;
        final Function3<? super SnackbarData, ? super Composer, ? super Integer, Unit> r20 = r18;
    L57:
        ScopeUpdateScope r110 = r8.endRestartGroup();
        if (r110 == null) goto L61;
        r110.updateScope(new SnackbarHostKt$$ExternalSyntheticLambda2(r11, r19, r20, r15, r16));
        return;
    L61:
        return;
    L50:
        if (r10 != Composer.Companion.getEmpty()) goto L52;
    L56:
        r8.skipToGroupEnd();
        r19 = r12;
        r20 = r13;
        goto L57
    L36:
        r5 = false;
        goto L38
    L27:
        if ((r15 & 384) != 0) goto L34;
        if (r8.changedInstance(r13) == false) goto L31;
        int r21 = 256;
    L32:
        r1 = r1 | r21;
        goto L34
    L31:
        r21 = 128;
        goto L32
    L17:
        if ((r15 & 48) != 0) goto L23;
        if (r8.changed(r12) == false) goto L21;
        int r22 = 32;
    L22:
        r1 = r1 | r22;
        goto L23
    L21:
        r22 = 16;
        goto L22
    L6:
        if ((r15 & 6) == 0) goto L8;
        r1 = r15;
        goto L13
    L8:
        if (r8.changed(r11) == false) goto L10;
        int r23 = 4;
    L11:
        r1 = r23 | r15;
        goto L13
    L10:
        r23 = 2;
        goto L11
    }

    public static final long toMillis(SnackbarDuration r8, boolean r9, AccessibilityManager r10) {
        int r11 = WhenMappings.$EnumSwitchMapping$0[r8.ordinal()];
        if (r11 != 1) goto L5;
        long r0 = Long.MAX_VALUE;
    L13:
        long r3 = r0;
        if (r10 != null) goto L17;
        return r3;
    L17:
        return r10.calculateRecommendedTimeoutMillis(r3, true, true, r9);
    L5:
        if (r11 != 2) goto L7;
        r0 = 10000;
        goto L13
    L7:
        if (r11 != 3) goto L10;
        r0 = 4000;
        goto L13
    L10:
        throw new NoWhenBranchMatchedException();
    }

    private static final void FadeInFadeOutWithScale(final SnackbarData r18, Modifier r19, final Function3<? super SnackbarData, ? super Composer, ? super Integer, Unit> r20, Composer r21, final int r22, final int r23) {
        SnackbarData r1 = r18;
        Composer r8 = r21.startRestartGroup(1354335728);
        ComposerKt.sourceInformation(r8, "C(FadeInFadeOutWithScale)N(current,modifier,content)246@9399L48,247@9472L36,315@12255L162:SnackbarHost.kt#jmzs0o");
        if ((r23 & 1) == 0) goto L6;
        int r2 = r22 | 6;
    L16:
        int r3 = r23 & 2;
        if (r3 == 0) goto L20;
        r2 = r2 | 48;
    L26:
        Modifier r4 = r19;
    L28:
        if ((r23 & 4) == 0) goto L31;
        r2 = r2 | 384;
    L38:
        if ((r2 & 147) == 146) goto L40;
        boolean r5 = true;
    L42:
        if (r8.shouldExecute(r5, r2 & 1) == false) goto L84;
        if (r3 == 0) goto L45;
        Modifier r9 = (Modifier) Modifier.Companion;
    L47:
        if (ComposerKt.isTraceInProgress() == false) goto L49;
        ComposerKt.traceEventStart(1354335728, r2, -1, "androidx.compose.material.FadeInFadeOutWithScale (SnackbarHost.kt:245)");
    L49:
        ComposerKt.sourceInformationMarkerStart(r8, 141549728, "CC(remember):SnackbarHost.kt#9igjgp");
        Object r0 = r8.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L52;
        r0 = new FadeInFadeOutState();
        r8.updateRememberedValue(r0);
    L52:
        FadeInFadeOutState r6 = (FadeInFadeOutState) r0;
        ComposerKt.sourceInformationMarkerEnd(r8);
        int r12 = 6;
        String r7 = Strings_androidKt.m2512getString4foXLRw(Strings.Companion.m2511getSnackbarPaneTitleUdPEhr4(), r8, 6);
        if (Intrinsics.areEqual(r1, r6.getCurrent()) == true) goto L64;
        r8.startReplaceGroup(141556995);
        ComposerKt.sourceInformation(r8, "*256@9859L2375");
        r6.setCurrent(r1);
        List r10 = r6.getItems();
        ArrayList r11 = new ArrayList(r10.size());
        int r13 = r10.size();
        int r14 = 0;
    L55:
        if (r14 >= r13) goto L57;
        r11.add((SnackbarData) ((FadeInFadeOutAnimationItem) r10.get(r14)).getKey());
        r14 = r14 + 1;
        r12 = r12;
        goto L55
    L57:
        int r110 = r12;
        List r15 = CollectionsKt.toMutableList(r11);
        if (r15.contains(r1) == true) goto L60;
        r15.add(r1);
    L60:
        r6.getItems().clear();
        List r16 = ListUtilsKt.fastFilterNotNull(r15);
        List r17 = r6.getItems();
        int r111 = r16.size();
        int r24 = 0;
    L61:
        if (r24 >= r111) goto L63;
        SnackbarData r25 = (SnackbarData) r16.get(r24);
        r17.add(new FadeInFadeOutAnimationItem(r25, ComposableLambdaKt.rememberComposableLambda(-1032415134, true, new SnackbarHostKt$FadeInFadeOutWithScale$1$1(r25, r1, r15, r6, r7), r8, 54)));
        r24 = r24 + 1;
        r1 = r18;
        goto L61
    L63:
        r8.endReplaceGroup();
    L65:
        ComposerKt.sourceInformationMarkerStart(r8, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
        MeasurePolicy r26 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r8, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
        int r27 = ComposablesKt.getCurrentCompositeKeyHash(r8, 0);
        CompositionLocalMap r28 = r8.getCurrentCompositionLocalMap();
        Modifier r29 = ComposedModifierKt.materializeModifier(r8, r9);
        Function0 r30 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r8, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
        if ((r8.getApplier() instanceof Applier) == true) goto L68;
        ComposablesKt.invalidApplier();
    L68:
        r8.startReusableNode();
        if (r8.getInserting() == false) goto L71;
        r8.createNode(r30);
    L72:
        Composer r31 = Updater.constructor-impl(r8);
        Updater.set-impl(r31, r26, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r31, r28, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r32 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r31.getInserting() == false) goto L75;
    L76:
        r31.updateRememberedValue(Integer.valueOf(r27));
        r31.apply(Integer.valueOf(r27), r32);
    L77:
        Updater.set-impl(r31, r29, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r8, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
        BoxScopeInstance r33 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r8, 1344811861, "C316@12293L21:SnackbarHost.kt#jmzs0o");
        r6.setScope(ComposablesKt.getCurrentRecomposeScope(r8, 0));
        r8.startReplaceGroup(-1757732554);
        ComposerKt.sourceInformation(r8, "");
        List r34 = r6.getItems();
        int r35 = r34.size();
        int r112 = 0;
    L78:
        if (r112 >= r35) goto L80;
        FadeInFadeOutAnimationItem r36 = (FadeInFadeOutAnimationItem) r34.get(r112);
        final SnackbarData r37 = (SnackbarData) r36.component1();
        Function3<Function2<? super Composer, ? super Integer, Unit>, Composer, Integer, Unit> r38 = r36.component2();
        r8.startMovableGroup(-1515535286, r37);
        ComposerKt.sourceInformation(r8, "317@12388L19,317@12380L27");
        r38.invoke(ComposableLambdaKt.rememberComposableLambda(2017516783, true, new SnackbarHostKt$FadeInFadeOutWithScale$2$1$1(r20, r37), r8, 54), r8, Integer.valueOf(r110));
        r8.endMovableGroup();
        r112 = r112 + 1;
        goto L78
    L80:
        r8.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerEnd(r8);
        r8.endNode();
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerEnd(r8);
        if (ComposerKt.isTraceInProgress() == false) goto L83;
        ComposerKt.traceEventEnd();
    L83:
        final Modifier r39 = r9;
    L85:
        ScopeUpdateScope r40 = r8.endRestartGroup();
        if (r40 == null) goto L92;
        r40.updateScope(new SnackbarHostKt$$ExternalSyntheticLambda1(r18, r39, r20, r22, r23));
        return;
    L92:
        return;
    L75:
        if (Intrinsics.areEqual(r31.rememberedValue(), Integer.valueOf(r27)) == true) goto L77;
    L71:
        r8.useNode();
        goto L72
    L64:
        r110 = 6;
        r8.startReplaceGroup(95900978);
        r8.endReplaceGroup();
        goto L65
    L45:
        r9 = r4;
        goto L47
    L84:
        r8.skipToGroupEnd();
        r39 = r4;
        goto L85
    L40:
        r5 = false;
        goto L42
    L31:
        if ((r22 & 384) != 0) goto L38;
        if (r8.changedInstance(r20) == false) goto L35;
        int r41 = 256;
    L36:
        r2 = r2 | r41;
        goto L38
    L35:
        r41 = 128;
        goto L36
    L20:
        if ((r22 & 48) != 0) goto L26;
        r4 = r19;
        if (r8.changed(r4) == false) goto L24;
        int r42 = 32;
    L25:
        r2 = r2 | r42;
        goto L28
    L24:
        r42 = 16;
        goto L25
    L6:
        if ((r22 & 6) == 0) goto L8;
        r2 = r22;
        goto L16
    L8:
        if ((r22 & 8) != 0) goto L10;
        boolean r43 = r8.changed(r1);
    L11:
        if (r43 == false) goto L13;
        int r44 = 4;
    L14:
        r2 = r44 | r22;
        goto L16
    L13:
        r44 = 2;
        goto L14
    L10:
        r43 = r8.changedInstance(r1);
        goto L11
    }

    private static final Unit animatedOpacity$lambda$9$lambda$8() {
        return Unit.INSTANCE;
    }

    private static final State<Float> animatedOpacity(AnimationSpec<Float> r8, boolean r9, Function0<Unit> r10, Composer r11, int r12, int r13) {
        ComposerKt.sourceInformationMarkerStart(r11, 1016418159, "C(animatedOpacity)N(animation,visible,onAnimationFinish)339@13029L2,341@13067L49,342@13145L111,342@13121L135:SnackbarHost.kt#jmzs0o");
        if ((r13 & 4) == 0) goto L8;
        ComposerKt.sourceInformationMarkerStart(r11, 1820278961, "CC(remember):SnackbarHost.kt#9igjgp");
        Object r14 = r11.rememberedValue();
        if (r14 != Composer.Companion.getEmpty()) goto L7;
        r14 = new SnackbarHostKt$$ExternalSyntheticLambda0();
        r11.updateRememberedValue(r14);
    L7:
        r10 = (Function0) r14;
        ComposerKt.sourceInformationMarkerEnd(r11);
    L8:
        Function0<Unit> r6 = r10;
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(1016418159, r12, -1, "androidx.compose.material.animatedOpacity (SnackbarHost.kt:340)");
    L11:
        ComposerKt.sourceInformationMarkerStart(r11, 1820280224, "CC(remember):SnackbarHost.kt#9igjgp");
        Object r15 = r11.rememberedValue();
        if (r15 == Composer.Companion.getEmpty()) goto L14;
    L18:
        Animatable r3 = (Animatable) r15;
        ComposerKt.sourceInformationMarkerEnd(r11);
        Boolean r16 = Boolean.valueOf(r9);
        ComposerKt.sourceInformationMarkerStart(r11, 1820282782, "CC(remember):SnackbarHost.kt#9igjgp");
        boolean r17 = r11.changedInstance(r3);
        boolean r1 = false;
        if (((r12 & 112) ^ 48) <= 32) goto L23;
        if (r11.changed(r9) == false) goto L23;
    L24:
        boolean r0 = true;
    L26:
        boolean r18 = (r17 | r0) | r11.changedInstance(r8);
        if (((r12 & 896) ^ 384) <= 256) goto L31;
        if (r11.changed(r6) == false) goto L31;
    L32:
        r1 = true;
    L33:
        boolean r19 = r18 | r1;
        SnackbarHostKt$animatedOpacity$2$1 r2 = r11.rememberedValue();
        if (r19 == false) goto L36;
    L37:
        r2 = new SnackbarHostKt$animatedOpacity$2$1(r3, r9, r8, r6, null);
        r11.updateRememberedValue(r2);
    L38:
        ComposerKt.sourceInformationMarkerEnd(r11);
        EffectsKt.LaunchedEffect(r16, (Function2) r2, r11, (r12 >> 3) & 14);
        State<Float> r20 = r3.asState();
        if (ComposerKt.isTraceInProgress() == false) goto L41;
        ComposerKt.traceEventEnd();
    L41:
        ComposerKt.sourceInformationMarkerEnd(r11);
        return r20;
    L36:
        if (r2 != Composer.Companion.getEmpty()) goto L38;
    L31:
        if ((r12 & 384) != 256) goto L33;
    L23:
        if ((r12 & 48) == 32) goto L24;
        r0 = false;
        goto L26
    L14:
        if (r9 == true) goto L16;
        float r110 = 1.0f;
    L17:
        r15 = AnimatableKt.Animatable$default(r110, 0.0f, 2, null);
        r11.updateRememberedValue(r15);
        goto L18
    L16:
        r110 = 0.0f;
        goto L17
    }

    private static final State<Float> animatedScale(AnimationSpec<Float> r6, boolean r7, Composer r8, int r9) {
        ComposerKt.sourceInformationMarkerStart(r8, 2003504988, "C(animatedScale)N(animation,visible)351@13408L51,352@13488L85,352@13464L109:SnackbarHost.kt#jmzs0o");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(2003504988, r9, -1, "androidx.compose.material.animatedScale (SnackbarHost.kt:350)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r8, 1222948783, "CC(remember):SnackbarHost.kt#9igjgp");
        Object r0 = r8.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L11;
        if (r7 == true) goto L9;
        float r1 = 1.0f;
    L10:
        r0 = AnimatableKt.Animatable$default(r1, 0.0f, 2, null);
        r8.updateRememberedValue(r0);
        goto L11
    L9:
        r1 = 0.8f;
    L11:
        Animatable r2 = (Animatable) r0;
        ComposerKt.sourceInformationMarkerEnd(r8);
        Boolean r3 = Boolean.valueOf(r7);
        ComposerKt.sourceInformationMarkerStart(r8, 1222951377, "CC(remember):SnackbarHost.kt#9igjgp");
        boolean r4 = r8.changedInstance(r2);
        if (((r9 & 112) ^ 48) <= 32) goto L16;
        if (r8.changed(r7) == false) goto L16;
    L17:
        boolean r5 = true;
    L19:
        boolean r10 = (r4 | r5) | r8.changedInstance(r6);
        SnackbarHostKt$animatedScale$1$1 r11 = r8.rememberedValue();
        if (r10 == false) goto L22;
    L23:
        r11 = new SnackbarHostKt$animatedScale$1$1(r2, r7, r6, null);
        r8.updateRememberedValue(r11);
    L24:
        ComposerKt.sourceInformationMarkerEnd(r8);
        EffectsKt.LaunchedEffect(r3, (Function2) r11, r8, (r9 >> 3) & 14);
        State<Float> r12 = r2.asState();
        if (ComposerKt.isTraceInProgress() == false) goto L27;
        ComposerKt.traceEventEnd();
    L27:
        ComposerKt.sourceInformationMarkerEnd(r8);
        return r12;
    L22:
        if (r11 != Composer.Companion.getEmpty()) goto L24;
    L16:
        if ((r9 & 48) == 32) goto L17;
        r5 = false;
        goto L19
    }
}
