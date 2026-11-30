package androidx.compose.animation;

import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Crossfade.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {2, 0, 0}, xi = 48)
final class CrossfadeKt$Crossfade$5$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ FiniteAnimationSpec<Float> $animationSpec;
    final /* synthetic */ Function3<T, Composer, Integer, Unit> $content;
    final /* synthetic */ T $stateForContent;
    final /* synthetic */ Transition<T> $this_Crossfade;

    /* JADX WARN: Multi-variable type inference failed */
    CrossfadeKt$Crossfade$5$1(Transition<T> r1, FiniteAnimationSpec<Float> r2, T r3, Function3<? super T, ? super Composer, ? super Integer, Unit> r4) {
        this.$this_Crossfade = r1;
        this.$animationSpec = r2;
        this.$stateForContent = r3;
        this.$content = r4;
        super(2);
    }

    public static final /* synthetic */ float access$invoke$lambda$1(State r0) {
        return invoke$lambda$1(r0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        invoke((Composer) r1, ((Number) r2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer r18, int r19) {
        ComposerKt.sourceInformation(r18, "C126@5771L134,129@5949L22,129@5922L79:Crossfade.kt#xbi5r1");
        if ((r19 & 3) == 2) goto L5;
        boolean r2 = true;
    L7:
        if (r18.shouldExecute(r2, r19 & 1) == true) goto L9;
        r18.skipToGroupEnd();
        return;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-934471669, r19, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous> (Crossfade.kt:125)");
    L11:
        final Transition<T> r1 = this.$this_Crossfade;
        final FiniteAnimationSpec<Float> r4 = this.$animationSpec;
        Function3 r3 = new CrossfadeKt$Crossfade$5$1$alpha$2(r4);
        T r5 = this.$stateForContent;
        ComposerKt.sourceInformationMarkerStart(r18, 844118987, "CC(animateFloat)N(transitionSpec,label,targetValueByState)1951@83597L78:Transition.kt#pdpnli");
        TwoWayConverter<Float, AnimationVector1D> r6 = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
        ComposerKt.sourceInformationMarkerStart(r18, 1143035377, "CC(animateValue)N(typeConverter,transitionSpec,label,targetValueByState)1848@78638L32,1855@79111L49,1855@79092L75,1856@79207L45,1856@79192L67,1858@79272L89:Transition.kt#pdpnli");
        if (r1.isSeeking() == true) goto L28;
        r18.startReplaceGroup(1666599280);
        ComposerKt.sourceInformation(r18, "1844@78495L67");
        ComposerKt.sourceInformationMarkerStart(r18, -1054611820, "CC(remember):Transition.kt#9igjgp");
        boolean r7 = r18.changed(r1);
        Object r11 = r18.rememberedValue();
        if (r7 == false) goto L16;
    L17:
        Snapshot.Companion r8 = Snapshot.Companion;
        Snapshot r12 = r8.getCurrentThreadSnapshot();
        if (r12 == null) goto L20;
        Function1 r13 = r12.getReadObserver();
    L21:
        Snapshot r14 = r8.makeCurrentNonObservable(r12);
        Object r15 = r1.getCurrentState();     // Catch: Throwable -> L25
        r8.restoreNonObservable(r12, r14, r13);
        r18.updateRememberedValue(r15);
        r11 = r15;
    L24:
        ComposerKt.sourceInformationMarkerEnd(r18);
        r18.endReplaceGroup();
    L29:
        r18.startReplaceGroup(1378811975);
        ComposerKt.sourceInformation(r18, "C:Crossfade.kt#xbi5r1");
        if (ComposerKt.isTraceInProgress() == false) goto L33;
        ComposerKt.traceEventStart(1378811975, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:127)");
    L33:
        if (Intrinsics.areEqual(r11, r5) == false) goto L35;
        float r16 = 1.0f;
    L37:
        if (ComposerKt.isTraceInProgress() == false) goto L39;
        ComposerKt.traceEventEnd();
    L39:
        r18.endReplaceGroup();
        Float r17 = Float.valueOf(r16);
        ComposerKt.sourceInformationMarkerStart(r18, -1054592126, "CC(remember):Transition.kt#9igjgp");
        boolean r110 = r18.changed(r1);
        Object r111 = r18.rememberedValue();
        if (r110 == false) goto L42;
    L43:
        r111 = SnapshotStateKt.derivedStateOf(new CrossfadeKt$Crossfade$5$1$invoke$$inlined$animateFloat$1(r1));
        r18.updateRememberedValue(r111);
    L44:
        ComposerKt.sourceInformationMarkerEnd(r18);
        Object r112 = ((State) r111).getValue();
        r18.startReplaceGroup(1378811975);
        ComposerKt.sourceInformation(r18, "C:Crossfade.kt#xbi5r1");
        if (ComposerKt.isTraceInProgress() == false) goto L48;
        ComposerKt.traceEventStart(1378811975, 0, -1, "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:127)");
    L48:
        if (Intrinsics.areEqual(r112, r5) == false) goto L50;
        float r113 = 1.0f;
    L52:
        if (ComposerKt.isTraceInProgress() == false) goto L54;
        ComposerKt.traceEventEnd();
    L54:
        r18.endReplaceGroup();
        Float r9 = Float.valueOf(r113);
        ComposerKt.sourceInformationMarkerStart(r18, -1054589058, "CC(remember):Transition.kt#9igjgp");
        boolean r10 = r18.changed(r1);
        Object r20 = r18.rememberedValue();
        if (r10 == false) goto L57;
    L58:
        r20 = SnapshotStateKt.derivedStateOf(new CrossfadeKt$Crossfade$5$1$invoke$$inlined$animateFloat$2(r1));
        r18.updateRememberedValue(r20);
    L59:
        ComposerKt.sourceInformationMarkerEnd(r18);
        final State r21 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r1, r17, r9, (FiniteAnimationSpec) r3.invoke(((State) r20).getValue(), r18, 0), r6, "FloatAnimation", r18, 0);
        ComposerKt.sourceInformationMarkerEnd(r18);
        ComposerKt.sourceInformationMarkerEnd(r18);
        Modifier r22 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r18, -379101695, "CC(remember):Crossfade.kt#9igjgp");
        boolean r23 = r18.changed(r21);
        Object r24 = r18.rememberedValue();
        if (r23 == false) goto L62;
    L63:
        r24 = (Function1) new CrossfadeKt$Crossfade$5$1$1$1(r21);
        r18.updateRememberedValue(r24);
    L64:
        ComposerKt.sourceInformationMarkerEnd(r18);
        Modifier r25 = GraphicsLayerModifierKt.graphicsLayer(r22, (Function1) r24);
        Function3<T, Composer, Integer, Unit> r26 = this.$content;
        T r0 = this.$stateForContent;
        ComposerKt.sourceInformationMarkerStart(r18, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy r27 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r18, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r28 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r18, 0));
        CompositionLocalMap r29 = r18.getCurrentCompositionLocalMap();
        Modifier r30 = ComposedModifierKt.materializeModifier(r18, r25);
        Function0 r31 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r18, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r18.getApplier() instanceof Applier) == true) goto L67;
        ComposablesKt.invalidApplier();
    L67:
        r18.startReusableNode();
        if (r18.getInserting() == false) goto L70;
        r18.createNode(r31);
    L71:
        Composer r32 = Updater.constructor-impl(r18);
        Updater.set-impl(r32, r27, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r32, r29, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r33 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r32.getInserting() == false) goto L74;
    L75:
        r32.updateRememberedValue(Integer.valueOf(r28));
        r32.apply(Integer.valueOf(r28), r33);
    L76:
        Updater.set-impl(r32, r30, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r18, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance r34 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r18, -191227322, "C129@5975L24:Crossfade.kt#xbi5r1");
        r26.invoke(r0, r18, 0);
        ComposerKt.sourceInformationMarkerEnd(r18);
        ComposerKt.sourceInformationMarkerEnd(r18);
        r18.endNode();
        ComposerKt.sourceInformationMarkerEnd(r18);
        ComposerKt.sourceInformationMarkerEnd(r18);
        ComposerKt.sourceInformationMarkerEnd(r18);
        if (ComposerKt.isTraceInProgress() == false) goto L84;
        ComposerKt.traceEventEnd();
        return;
    L84:
        return;
    L74:
        if (Intrinsics.areEqual(r32.rememberedValue(), Integer.valueOf(r28)) == true) goto L76;
    L70:
        r18.useNode();
        goto L71
    L62:
        if (r24 != Composer.Companion.getEmpty()) goto L64;
    L57:
        if (r20 != Composer.Companion.getEmpty()) goto L59;
    L50:
        r113 = 0.0f;
        goto L52
    L42:
        if (r111 != Composer.Companion.getEmpty()) goto L44;
    L35:
        r16 = 0.0f;
    L25:
        th = move-exception;
        r8.restoreNonObservable(r12, r14, r13);
        throw th;
    L20:
        r13 = null;
        goto L21
    L16:
        if (r11 != Composer.Companion.getEmpty()) goto L24;
    L28:
        r18.startReplaceGroup(1666853325);
        r18.endReplaceGroup();
        r11 = r1.getCurrentState();
        goto L29
    L5:
        r2 = false;
        goto L7
    }

    private static final float invoke$lambda$1(State<Float> r0) {
        return ((Number) r0.getValue()).floatValue();
    }
}
