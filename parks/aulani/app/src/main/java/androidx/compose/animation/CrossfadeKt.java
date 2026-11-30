package androidx.compose.animation;

import androidx.autofill.HintConstants;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.core.view.PointerIconCompat;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Crossfade.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aX\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u000e\u001aN\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u000f\u001a\u0086\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f2&\u0010\u000b\u001a\"\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\bX\u008a\u0084\u0002"}, d2 = {"Crossfade", "", "T", "targetState", "modifier", "Landroidx/compose/ui/Modifier;", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "label", "", "content", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/animation/core/Transition;", "contentKey", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "animation", "alpha"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CrossfadeKt {
    public static final <T> void Crossfade(final T r16, Modifier r17, FiniteAnimationSpec<Float> r18, String r19, final Function3<? super T, ? super Composer, ? super Integer, Unit> r20, Composer r21, final int r22, final int r23) {
        Composer r12 = r21.startRestartGroup(-513216493);
        ComposerKt.sourceInformation(r12, "C(Crossfade)P(4,3!1,2)56@2427L36,57@2479L53:Crossfade.kt#xbi5r1");
        if ((r23 & 1) == 0) goto L6;
        int r2 = r22 | 6;
    L16:
        int r3 = r23 & 2;
        if (r3 == 0) goto L20;
        r2 = r2 | 48;
    L26:
        Modifier r4 = r17;
    L27:
        int r5 = r23 & 4;
        if (r5 == 0) goto L31;
        r2 = r2 | 384;
    L37:
        FiniteAnimationSpec<Float> r7 = r18;
    L38:
        int r8 = r23 & 8;
        if (r8 == 0) goto L42;
        r2 = r2 | 3072;
    L50:
        if ((r23 & 16) == 0) goto L52;
        r2 = r2 | 24576;
        Function3<? super T, ? super Composer, ? super Integer, Unit> r11 = r20;
    L60:
        if ((r2 & 9363) == 9362) goto L62;
        boolean r10 = true;
    L64:
        if (r12.shouldExecute(r10, r2 & 1) == false) goto L81;
        if (r3 == 0) goto L67;
        Modifier r9 = (Modifier) Modifier.Companion;
        int r6 = r8;
    L68:
        if (r5 == 0) goto L70;
        FiniteAnimationSpec<Float> r13 = AnimationSpecKt.tween$default(0, 0, null, 7, null);
    L71:
        if (r6 == 0) goto L73;
        String r14 = "Crossfade";
    L75:
        if (ComposerKt.isTraceInProgress() == false) goto L77;
        ComposerKt.traceEventStart(-513216493, r2, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:55)");
    L77:
        Crossfade(androidx.compose.animation.core.TransitionKt.updateTransition(r16, r14, r12, (r2 & 14) | ((r2 >> 6) & 112), 0), r9, r13, null, r11, r12, r2 & 58352, 4);
        if (ComposerKt.isTraceInProgress() == false) goto L80;
        ComposerKt.traceEventEnd();
    L80:
        final String r15 = r14;
        final Modifier r24 = r9;
        final FiniteAnimationSpec<Float> r25 = r13;
    L82:
        ScopeUpdateScope r26 = r12.endRestartGroup();
        if (r26 == null) goto L86;
        r26.updateScope(new AnonymousClass1(r16, r24, r25, r15, r20, r22, r23));
        return;
    L86:
        return;
    L73:
        r14 = r19;
        goto L75
    L70:
        r13 = r7;
        goto L71
    L67:
        r6 = r8;
        r9 = r4;
        goto L68
    L81:
        r12.skipToGroupEnd();
        r24 = r4;
        r25 = r7;
        r15 = r19;
        goto L82
    L62:
        r10 = false;
        goto L64
    L52:
        r11 = r20;
        if ((r22 & 24576) != 0) goto L60;
        if (r12.changedInstance(r11) == false) goto L57;
        int r110 = 16384;
    L58:
        r2 = r2 | r110;
        goto L60
    L57:
        r110 = 8192;
        goto L58
    L42:
        if ((r22 & 3072) != 0) goto L50;
        if (r12.changed(r19) == false) goto L46;
        int r111 = 2048;
    L47:
        r2 = r2 | r111;
        goto L50
    L46:
        r111 = 1024;
        goto L47
    L31:
        if ((r22 & 384) != 0) goto L37;
        r7 = r18;
        if (r12.changedInstance(r7) == false) goto L35;
        int r27 = 256;
    L36:
        r2 = r2 | r27;
        goto L38
    L35:
        r27 = 128;
        goto L36
    L20:
        if ((r22 & 48) != 0) goto L26;
        r4 = r17;
        if (r12.changed(r4) == false) goto L24;
        int r28 = 32;
    L25:
        r2 = r2 | r28;
        goto L27
    L24:
        r28 = 16;
        goto L25
    L6:
        if ((r22 & 6) == 0) goto L8;
        r2 = r22;
        goto L16
    L8:
        if ((r22 & 8) != 0) goto L10;
        boolean r29 = r12.changed(r16);
    L11:
        if (r29 == false) goto L13;
        int r30 = 4;
    L14:
        r2 = r30 | r22;
        goto L16
    L13:
        r30 = 2;
        goto L14
    L10:
        r29 = r12.changedInstance(r16);
        goto L11
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Crossfade API now has a new label parameter added.")
    public static final /* synthetic */ void Crossfade(final Object r9, Modifier r10, TweenSpec r11, Function3 r12, Composer r13, final int r14, final int r15) {
        Composer r6 = r13.startRestartGroup(-160948176);
        ComposerKt.sourceInformation(r6, "C(Crossfade)P(3,2)69@2888L29,70@2933L53:Crossfade.kt#xbi5r1");
        if ((r15 & 1) == 0) goto L6;
        int r16 = r14 | 6;
    L16:
        int r2 = r15 & 2;
        if (r2 == 0) goto L20;
        r16 = r16 | 48;
    L26:
        int r3 = r15 & 4;
        if (r3 == 0) goto L30;
        r16 = r16 | 384;
    L37:
        if ((r15 & 8) == 0) goto L40;
        r16 = r16 | 3072;
    L47:
        if ((r16 & 1171) == 1170) goto L49;
        boolean r4 = true;
    L51:
        if (r6.shouldExecute(r4, r16 & 1) == false) goto L64;
        if (r2 == 0) goto L54;
        r10 = (Modifier) Modifier.Companion;
    L54:
        Modifier r5 = r10;
        if (r3 == 0) goto L57;
        r11 = AnimationSpecKt.tween$default(0, 0, null, 7, null);
    L57:
        FiniteAnimationSpec r7 = r11;
        if (ComposerKt.isTraceInProgress() == false) goto L60;
        ComposerKt.traceEventStart(-160948176, r16, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:68)");
    L60:
        Crossfade(androidx.compose.animation.core.TransitionKt.updateTransition(r9, null, r6, r16 & 14, 2), r5, r7, null, r12, r6, (r16 & PointerIconCompat.TYPE_TEXT) | ((r16 << 3) & 57344), 4);
        final Function3 r17 = r12;
        if (ComposerKt.isTraceInProgress() == false) goto L63;
        ComposerKt.traceEventEnd();
    L63:
        final Modifier r18 = r5;
        final FiniteAnimationSpec r19 = r7;
    L65:
        ScopeUpdateScope r0 = r6.endRestartGroup();
        if (r0 == null) goto L69;
        r0.updateScope(new AnonymousClass2(r9, r18, r19, r17, r14, r15));
        return;
    L69:
        return;
    L64:
        r17 = r12;
        r6.skipToGroupEnd();
        r19 = r11;
        r18 = r10;
        goto L65
    L49:
        r4 = false;
        goto L51
    L40:
        if ((r14 & 3072) != 0) goto L47;
        if (r6.changedInstance(r12) == false) goto L44;
        int r8 = 2048;
    L45:
        r16 = r16 | r8;
        goto L47
    L44:
        r8 = 1024;
        goto L45
    L30:
        if ((r14 & 384) != 0) goto L37;
        if (r6.changedInstance(r11) == false) goto L34;
        int r20 = 256;
    L35:
        r16 = r16 | r20;
        goto L37
    L34:
        r20 = 128;
        goto L35
    L20:
        if ((r14 & 48) != 0) goto L26;
        if (r6.changed(r10) == false) goto L24;
        int r21 = 32;
    L25:
        r16 = r16 | r21;
        goto L26
    L24:
        r21 = 16;
        goto L25
    L6:
        if ((r14 & 6) == 0) goto L8;
        r16 = r14;
        goto L16
    L8:
        if ((r14 & 8) != 0) goto L10;
        boolean r110 = r6.changed(r9);
    L11:
        if (r110 == false) goto L13;
        int r111 = 4;
    L14:
        r16 = r111 | r14;
        goto L16
    L13:
        r111 = 2;
        goto L14
    L10:
        r110 = r6.changedInstance(r9);
        goto L11
    }

    public static final <T> void Crossfade(final Transition<T> r17, Modifier r18, FiniteAnimationSpec<Float> r19, Function1<? super T, ? extends Object> r20, final Function3<? super T, ? super Composer, ? super Integer, Unit> r21, Composer r22, final int r23, final int r24) {
        final Transition<T> r1 = r17;
        Composer r2 = r22.startRestartGroup(-1877370462);
        ComposerKt.sourceInformation(r2, "C(Crossfade)P(3!1,2)100@4602L6,103@4692L64,104@4778L61,134@6037L111:Crossfade.kt#xbi5r1");
        if ((r24 & Integer.MIN_VALUE) == 0) goto L6;
        int r3 = r23 | 6;
    L13:
        int r7 = r24 & 1;
        if (r7 == 0) goto L17;
        r3 = r3 | 48;
    L23:
        Modifier r8 = r18;
    L24:
        int r9 = r24 & 2;
        if (r9 == 0) goto L28;
        r3 = r3 | 384;
    L34:
        FiniteAnimationSpec<Float> r10 = r19;
    L35:
        int r11 = r24 & 4;
        if (r11 == 0) goto L39;
        r3 = r3 | 3072;
    L45:
        Function1<? super T, ? extends Object> r12 = r20;
    L47:
        if ((r24 & 8) == 0) goto L50;
        r3 = r3 | 24576;
    L57:
        if ((r3 & 9363) == 9362) goto L59;
        boolean r13 = true;
    L61:
        if (r2.shouldExecute(r13, r3 & 1) == false) goto L143;
        if (r7 == 0) goto L64;
        r8 = (Modifier) Modifier.Companion;
    L64:
        if (r9 == 0) goto L67;
        r10 = AnimationSpecKt.tween$default(0, 0, null, 7, null);
    L67:
        if (r11 == 0) goto L72;
        ComposerKt.sourceInformationMarkerStart(r2, -266742840, "CC(remember):Crossfade.kt#9igjgp");
        CrossfadeKt$Crossfade$3$1 r14 = r2.rememberedValue();
        if (r14 != Composer.Companion.getEmpty()) goto L71;
        r14 = CrossfadeKt$Crossfade$3$1.INSTANCE;
        r2.updateRememberedValue(r14);
    L71:
        Function1<? super T, ? extends Object> r15 = (Function1) r14;
        ComposerKt.sourceInformationMarkerEnd(r2);
    L74:
        if (ComposerKt.isTraceInProgress() == false) goto L76;
        ComposerKt.traceEventStart(-1877370462, r3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
    L76:
        ComposerKt.sourceInformationMarkerStart(r2, -266739902, "CC(remember):Crossfade.kt#9igjgp");
        Object r0 = r2.rememberedValue();
        Object r4 = r0;
        if (r0 != Composer.Companion.getEmpty()) goto L79;
        SnapshotStateList r5 = SnapshotStateKt.mutableStateListOf();
        r5.add(r1.getCurrentState());
        r2.updateRememberedValue(r5);
        r4 = r5;
    L79:
        List r6 = (SnapshotStateList) r4;
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerStart(r2, -266737153, "CC(remember):Crossfade.kt#9igjgp");
        Object r16 = r2.rememberedValue();
        if (r16 != Composer.Companion.getEmpty()) goto L82;
        r16 = ScatterMapKt.mutableScatterMapOf();
        r2.updateRememberedValue(r16);
    L82:
        MutableScatterMap r110 = (MutableScatterMap) r16;
        ComposerKt.sourceInformationMarkerEnd(r2);
        if (Intrinsics.areEqual(r1.getCurrentState(), r1.getTargetState()) == false) goto L101;
        r2.startReplaceGroup(321189832);
        ComposerKt.sourceInformation(r2, "");
        if (r6.size() == 1) goto L87;
    L90:
        r2.startReplaceGroup(321324186);
        ComposerKt.sourceInformation(r2, "109@5153L21");
        List r25 = r6;
        ComposerKt.sourceInformationMarkerStart(r2, -266725193, "CC(remember):Crossfade.kt#9igjgp");
        if ((r3 & 14) != 4) goto L93;
        boolean r26 = true;
    L94:
        Object r27 = r2.rememberedValue();
        if (r26 == false) goto L97;
    L98:
        r27 = (Function1) new CrossfadeKt$Crossfade$4$1(r1);
        r2.updateRememberedValue(r27);
    L99:
        ComposerKt.sourceInformationMarkerEnd(r2);
        CollectionsKt.removeAll(r25, (Function1) r27);
        r110.clear();
        r2.endReplaceGroup();
    L100:
        r2.endReplaceGroup();
    L103:
        if (r110.contains(r1.getTargetState()) == true) goto L119;
        r2.startReplaceGroup(321581083);
        ComposerKt.sourceInformation(r2, "*124@5720L295");
        List r28 = r6;
        Iterator r29 = r28.iterator();
        int r30 = 0;
    L106:
        if (r29.hasNext() == false) goto L111;
        if (Intrinsics.areEqual(r15.invoke(r29.next()), r15.invoke(r1.getTargetState())) == true) goto L112;
        r30 = r30 + 1;
    L112:
        if (r30 != (-1)) goto L114;
        r6.add(r1.getTargetState());
    L115:
        r110.clear();
        int r31 = r28.size();
        int r32 = 0;
    L116:
        if (r32 >= r31) goto L118;
        Object r111 = r28.get(r32);
        r110.set(r111, ComposableLambdaKt.rememberComposableLambda(-934471669, true, new CrossfadeKt$Crossfade$5$1(r1, r10, r111, r21), r2, 54));
        r32 = r32 + 1;
        r1 = r17;
        r6 = r6;
        goto L116
    L118:
        List r112 = r6;
        r2.endReplaceGroup();
    L120:
        ComposerKt.sourceInformationMarkerStart(r2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy r33 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(r2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r34 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r2, 0));
        CompositionLocalMap r35 = r2.getCurrentCompositionLocalMap();
        Modifier r36 = ComposedModifierKt.materializeModifier(r2, r8);
        Function0 r37 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r2.getApplier() instanceof Applier) == true) goto L123;
        ComposablesKt.invalidApplier();
    L123:
        r2.startReusableNode();
        if (r2.getInserting() == false) goto L126;
        r2.createNode(r37);
    L127:
        Composer r38 = Updater.constructor-impl(r2);
        Updater.set-impl(r38, r33, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r38, r35, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r39 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r38.getInserting() == false) goto L130;
    L131:
        r38.updateRememberedValue(Integer.valueOf(r34));
        r38.apply(Integer.valueOf(r34), r39);
    L132:
        Updater.set-impl(r38, r36, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance r40 = BoxScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(r2, -2039243542, "C:Crossfade.kt#xbi5r1");
        r2.startReplaceGroup(-1312707512);
        ComposerKt.sourceInformation(r2, "");
        List r41 = r112;
        int r42 = r41.size();
        int r43 = 0;
    L133:
        if (r43 >= r42) goto L139;
        Object r44 = r41.get(r43);
        r2.startMovableGroup(1171574969, r15.invoke(r44));
        ComposerKt.sourceInformation(r2, "");
        Function2 r45 = (Function2) r110.get(r44);
        if (r45 != null) goto L137;
        r2.startReplaceGroup(1959122128);
        r2.endReplaceGroup();
    L138:
        r2.endMovableGroup();
        r43 = r43 + 1;
        goto L133
    L137:
        r2.startReplaceGroup(1171576145);
        ComposerKt.sourceInformation(r2, "135@6130L8");
        r45.invoke(r2, 0);
        r2.endReplaceGroup();
        goto L138
    L139:
        r2.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
        r2.endNode();
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
        ComposerKt.sourceInformationMarkerEnd(r2);
        if (ComposerKt.isTraceInProgress() == false) goto L142;
        ComposerKt.traceEventEnd();
    L142:
        final Function1<? super T, ? extends Object> r46 = r15;
    L144:
        final FiniteAnimationSpec<Float> r47 = r10;
        ScopeUpdateScope r48 = r2.endRestartGroup();
        if (r48 == null) goto L154;
        final Modifier r49 = r8;
        r48.updateScope(new AnonymousClass7(r17, r49, r47, r46, r21, r23, r24));
        return;
    L154:
        return;
    L130:
        if (Intrinsics.areEqual(r38.rememberedValue(), Integer.valueOf(r34)) == true) goto L132;
    L126:
        r2.useNode();
        goto L127
    L114:
        r6.set(r30, r1.getTargetState());
        goto L115
    L111:
        r30 = -1;
        goto L112
    L119:
        r112 = r6;
        r2.startReplaceGroup(322323936);
        r2.endReplaceGroup();
        goto L120
    L97:
        if (r27 != Composer.Companion.getEmpty()) goto L99;
    L93:
        r26 = false;
        goto L94
    L87:
        if (Intrinsics.areEqual(r6.get(0), r1.getTargetState()) == false) goto L90;
        r2.startReplaceGroup(321514464);
        r2.endReplaceGroup();
        goto L100
    L101:
        r2.startReplaceGroup(321520416);
        r2.endReplaceGroup();
        goto L103
    L72:
        r15 = r12;
        goto L74
    L143:
        r2.skipToGroupEnd();
        r46 = r12;
        goto L144
    L59:
        r13 = false;
        goto L61
    L50:
        if ((r23 & 24576) != 0) goto L57;
        if (r2.changedInstance(r21) == false) goto L54;
        int r113 = 16384;
    L55:
        r3 = r3 | r113;
        goto L57
    L54:
        r113 = 8192;
        goto L55
    L39:
        if ((r23 & 3072) != 0) goto L45;
        r12 = r20;
        if (r2.changedInstance(r12) == false) goto L43;
        int r114 = 2048;
    L44:
        r3 = r3 | r114;
        goto L47
    L43:
        r114 = 1024;
        goto L44
    L28:
        if ((r23 & 384) != 0) goto L34;
        r10 = r19;
        if (r2.changedInstance(r10) == false) goto L32;
        int r115 = 256;
    L33:
        r3 = r3 | r115;
        goto L35
    L32:
        r115 = 128;
        goto L33
    L17:
        if ((r23 & 48) != 0) goto L23;
        r8 = r18;
        if (r2.changed(r8) == false) goto L21;
        int r50 = 32;
    L22:
        r3 = r3 | r50;
        goto L24
    L21:
        r50 = 16;
        goto L22
    L6:
        if ((r23 & 6) == 0) goto L8;
        r3 = r23;
        goto L13
    L8:
        if (r2.changed(r1) == false) goto L10;
        int r51 = 4;
    L11:
        r3 = r51 | r23;
        goto L13
    L10:
        r51 = 2;
        goto L11
    }
}
