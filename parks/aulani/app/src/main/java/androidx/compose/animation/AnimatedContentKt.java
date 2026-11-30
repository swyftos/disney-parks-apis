package androidx.compose.animation;

import androidx.autofill.HintConstants;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000z\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a´\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001f\b\u0002\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2%\b\u0002\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000721\u0010\u0013\u001a-\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u0017\u001aP\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2>\b\u0002\u0010\u001c\u001a8\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0 0\u0014\u001a\u0015\u0010!\u001a\u00020\t*\u00020\"2\u0006\u0010#\u001a\u00020$H\u0086\u0004\u001a\u0015\u0010%\u001a\u00020\t*\u00020\"2\u0006\u0010#\u001a\u00020$H\u0087\u0004\u001a¬\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020(2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001f\b\u0002\u0010\u0006\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2%\b\u0002\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000721\u0010\u0013\u001a-\u0012\u0004\u0012\u00020\u0015\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010)\"\u0010\u0010&\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010'¨\u0006*"}, d2 = {"AnimatedContent", "", "S", "targetState", "modifier", "Landroidx/compose/ui/Modifier;", "transitionSpec", "Lkotlin/Function1;", "Landroidx/compose/animation/AnimatedContentTransitionScope;", "Landroidx/compose/animation/ContentTransform;", "Lkotlin/ExtensionFunctionType;", "contentAlignment", "Landroidx/compose/ui/Alignment;", "label", "", "contentKey", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "", "content", "Lkotlin/Function2;", "Landroidx/compose/animation/AnimatedContentScope;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Alignment;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "SizeTransform", "Landroidx/compose/animation/SizeTransform;", "clip", "", "sizeAnimationSpec", "Landroidx/compose/ui/unit/IntSize;", "initialSize", "targetSize", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "togetherWith", "Landroidx/compose/animation/EnterTransition;", "exit", "Landroidx/compose/animation/ExitTransition;", "with", "UnspecifiedSize", "J", "Landroidx/compose/animation/core/Transition;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Alignment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "animation"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AnimatedContentKt {
    private static final long UnspecifiedSize = 0;

    public static final /* synthetic */ long access$getUnspecifiedSize$p() {
        return UnspecifiedSize;
    }

    public static final <S> void AnimatedContent(final S r19, Modifier r20, Function1<? super AnimatedContentTransitionScope<S>, ContentTransform> r21, Alignment r22, String r23, Function1<? super S, ? extends Object> r24, final Function4<? super AnimatedContentScope, ? super S, ? super Composer, ? super Integer, Unit> r25, Composer r26, final int r27, final int r28) {
        Composer r15 = r26.startRestartGroup(1501828832);
        ComposerKt.sourceInformation(r15, "C(AnimatedContent)P(5,4,6,1,3,2)131@7139L226,138@7503L6,141@7610L58,142@7684L137:AnimatedContent.kt#xbi5r1");
        if ((r28 & 1) == 0) goto L6;
        int r2 = r27 | 6;
    L16:
        int r3 = r28 & 2;
        if (r3 == 0) goto L20;
        r2 = r2 | 48;
    L27:
        int r5 = r28 & 4;
        if (r5 == 0) goto L31;
        r2 = r2 | 384;
    L37:
        Function1<? super AnimatedContentTransitionScope<S>, ContentTransform> r6 = r21;
    L38:
        int r7 = r28 & 8;
        if (r7 == 0) goto L42;
        r2 = r2 | 3072;
    L48:
        Alignment r9 = r22;
    L49:
        int r10 = r28 & 16;
        if (r10 == 0) goto L53;
        r2 = r2 | 24576;
    L60:
        int r12 = r28 & 32;
        if (r12 == 0) goto L64;
        r2 = r2 | 196608;
    L70:
        Function1<? super S, ? extends Object> r13 = r24;
    L72:
        if ((r28 & 64) == 0) goto L75;
        r2 = r2 | 1572864;
    L81:
        Function4<? super AnimatedContentScope, ? super S, ? super Composer, ? super Integer, Unit> r14 = r25;
    L83:
        if ((r2 & 599187) == 599186) goto L85;
        boolean r0 = true;
    L87:
        if (r15.shouldExecute(r0, r2 & 1) == false) goto L116;
        if (r3 == 0) goto L90;
        Modifier r11 = (Modifier) Modifier.Companion;
        int r1 = r10;
    L92:
        if (r5 == 0) goto L97;
        ComposerKt.sourceInformationMarkerStart(r15, 148502018, "CC(remember):AnimatedContent.kt#9igjgp");
        AnimatedContentKt$AnimatedContent$1$1 r8 = r15.rememberedValue();
        if (r8 != Composer.Companion.getEmpty()) goto L96;
        r8 = AnimatedContentKt$AnimatedContent$1$1.INSTANCE;
        r15.updateRememberedValue(r8);
    L96:
        ComposerKt.sourceInformationMarkerEnd(r15);
        Function1<? super AnimatedContentTransitionScope<S>, ContentTransform> r16 = (Function1) r8;
    L98:
        if (r7 == 0) goto L100;
        Alignment r17 = Alignment.Companion.getTopStart();
        int r18 = r12;
    L101:
        if (r1 == 0) goto L103;
        String r4 = "AnimatedContent";
    L104:
        if (r18 == 0) goto L110;
        ComposerKt.sourceInformationMarkerStart(r15, 148513446, "CC(remember):AnimatedContent.kt#9igjgp");
        AnimatedContentKt$AnimatedContent$2$1 r29 = r15.rememberedValue();
        if (r29 != Composer.Companion.getEmpty()) goto L108;
        r29 = AnimatedContentKt$AnimatedContent$2$1.INSTANCE;
        r15.updateRememberedValue(r29);
    L108:
        ComposerKt.sourceInformationMarkerEnd(r15);
        r13 = (Function1) r29;
    L110:
        if (ComposerKt.isTraceInProgress() == false) goto L112;
        ComposerKt.traceEventStart(1501828832, r2, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:140)");
    L112:
        Transition r30 = androidx.compose.animation.core.TransitionKt.updateTransition(r19, r4, r15, (r2 & 14) | ((r2 >> 9) & 112), 0);
        int r31 = r2 & 8176;
        int r32 = r2 >> 3;
        AnimatedContent(r30, r11, r16, r17, r13, r14, r15, (r31 | (57344 & r32)) | (r32 & 458752), 0);
        if (ComposerKt.isTraceInProgress() == false) goto L115;
        ComposerKt.traceEventEnd();
    L115:
        final String r33 = r4;
        final Modifier r34 = r11;
        final Function1<? super AnimatedContentTransitionScope<S>, ContentTransform> r35 = r16;
        final Alignment r36 = r17;
    L117:
        final Function1<? super S, ? extends Object> r37 = r13;
        ScopeUpdateScope r110 = r15.endRestartGroup();
        if (r110 == null) goto L121;
        r110.updateScope(new AnonymousClass3(r19, r34, r35, r36, r33, r37, r25, r27, r28));
        return;
    L121:
        return;
    L103:
        r4 = r23;
        goto L104
    L100:
        r18 = r12;
        r17 = r9;
        goto L101
    L97:
        r16 = r6;
        goto L98
    L90:
        r1 = r10;
        r11 = r20;
        goto L92
    L116:
        r15.skipToGroupEnd();
        r34 = r20;
        r33 = r23;
        r35 = r6;
        r36 = r9;
        goto L117
    L85:
        r0 = false;
        goto L87
    L75:
        if ((r27 & 1572864) != 0) goto L81;
        r14 = r25;
        if (r15.changedInstance(r14) == false) goto L79;
        int r111 = 1048576;
    L80:
        r2 = r2 | r111;
        goto L83
    L79:
        r111 = 524288;
        goto L80
    L64:
        if ((196608 & r27) != 0) goto L70;
        r13 = r24;
        if (r15.changedInstance(r13) == false) goto L68;
        int r112 = 131072;
    L69:
        r2 = r2 | r112;
        goto L72
    L68:
        r112 = 65536;
        goto L69
    L53:
        if ((r27 & 24576) != 0) goto L60;
        if (r15.changed(r23) == false) goto L57;
        int r113 = 16384;
    L58:
        r2 = r2 | r113;
        goto L60
    L57:
        r113 = 8192;
        goto L58
    L42:
        if ((r27 & 3072) != 0) goto L48;
        r9 = r22;
        if (r15.changed(r9) == false) goto L46;
        int r114 = 2048;
    L47:
        r2 = r2 | r114;
        goto L49
    L46:
        r114 = 1024;
        goto L47
    L31:
        if ((r27 & 384) != 0) goto L37;
        r6 = r21;
        if (r15.changedInstance(r6) == false) goto L35;
        int r38 = 256;
    L36:
        r2 = r2 | r38;
        goto L38
    L35:
        r38 = 128;
        goto L36
    L20:
        if ((r27 & 48) != 0) goto L27;
        if (r15.changed(r20) == false) goto L24;
        int r39 = 32;
    L25:
        r2 = r2 | r39;
        goto L27
    L24:
        r39 = 16;
        goto L25
    L6:
        if ((r27 & 6) == 0) goto L8;
        r2 = r27;
        goto L16
    L8:
        if ((r27 & 8) != 0) goto L10;
        boolean r40 = r15.changed(r19);
    L11:
        if (r40 == false) goto L13;
        int r41 = 4;
    L14:
        r2 = r41 | r27;
        goto L16
    L13:
        r41 = 2;
        goto L14
    L10:
        r40 = r15.changedInstance(r19);
        goto L11
    }

    public static /* synthetic */ SizeTransform SizeTransform$default(boolean r0, AnonymousClass1 r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r0 = true;
    L6:
        if ((r2 & 2) == 0) goto L9;
        r1 = AnonymousClass1.INSTANCE;
    L9:
        return SizeTransform(r0, r1);
    }

    public static final SizeTransform SizeTransform(boolean r1, Function2<? super IntSize, ? super IntSize, ? extends FiniteAnimationSpec<IntSize>> r2) {
        return new SizeTransformImpl(r1, r2);
    }

    public static final ContentTransform togetherWith(EnterTransition r7, ExitTransition r8) {
        float r3 = 0.0f;
        SizeTransform r4 = null;
        return new ContentTransform(r7, r8, r3, r4, 12, null);
    }

    @Deprecated(message = "Infix fun EnterTransition.with(ExitTransition) has been renamed to togetherWith", replaceWith = @ReplaceWith(expression = "togetherWith(exit)", imports = {}))
    public static final ContentTransform with(EnterTransition r7, ExitTransition r8) {
        float r3 = 0.0f;
        SizeTransform r4 = null;
        return new ContentTransform(r7, r8, r3, r4, 12, null);
    }

    public static final <S> void AnimatedContent(final Transition<S> r18, Modifier r19, Function1<? super AnimatedContentTransitionScope<S>, ContentTransform> r20, Alignment r21, Function1<? super S, ? extends Object> r22, final Function4<? super AnimatedContentScope, ? super S, ? super Composer, ? super Integer, Unit> r23, Composer r24, final int r25, final int r26) {
        final Transition<S> r1 = r18;
        Composer r8 = r24.startRestartGroup(511725103);
        ComposerKt.sourceInformation(r8, "C(AnimatedContent)P(3,4,1,2)765@38134L226,771@38459L6,774@38592L7,776@38628L114,780@38830L51,781@38903L69,867@43438L58,868@43530L45,874@43785L52,869@43580L264:AnimatedContent.kt#xbi5r1");
        if ((r26 & Integer.MIN_VALUE) == 0) goto L6;
        int r2 = r25 | 6;
    L13:
        int r4 = r26 & 1;
        if (r4 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r5 = r19;
    L24:
        int r6 = r26 & 2;
        if (r6 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        Function1<? super AnimatedContentTransitionScope<S>, ContentTransform> r9 = r20;
    L35:
        int r10 = r26 & 4;
        if (r10 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        Alignment r11 = r21;
    L46:
        int r12 = r26 & 8;
        if (r12 == 0) goto L50;
        r2 = r2 | 24576;
    L56:
        Function1<? super S, ? extends Object> r13 = r22;
    L58:
        if ((r26 & 16) == 0) goto L61;
        r2 = r2 | 196608;
    L67:
        Function4<? super AnimatedContentScope, ? super S, ? super Composer, ? super Integer, Unit> r14 = r23;
    L69:
        if ((74899 & r2) == 74898) goto L71;
        boolean r3 = true;
    L73:
        if (r8.shouldExecute(r3, r2 & 1) == false) goto L193;
        if (r4 == 0) goto L76;
        Modifier r15 = (Modifier) Modifier.Companion;
    L77:
        String r7 = "CC(remember):AnimatedContent.kt#9igjgp";
        if (r6 == 0) goto L83;
        ComposerKt.sourceInformationMarkerStart(r8, 2141559249, "CC(remember):AnimatedContent.kt#9igjgp");
        AnimatedContentKt$AnimatedContent$4$1 r16 = r8.rememberedValue();
        if (r16 != Composer.Companion.getEmpty()) goto L82;
        r16 = AnimatedContentKt$AnimatedContent$4$1.INSTANCE;
        r8.updateRememberedValue(r16);
    L82:
        ComposerKt.sourceInformationMarkerEnd(r8);
        r9 = (Function1) r16;
    L83:
        if (r10 == 0) goto L85;
        r11 = Alignment.Companion.getTopStart();
    L85:
        if (r12 == 0) goto L91;
        ComposerKt.sourceInformationMarkerStart(r8, 2141569429, "CC(remember):AnimatedContent.kt#9igjgp");
        AnimatedContentKt$AnimatedContent$5$1 r17 = r8.rememberedValue();
        if (r17 != Composer.Companion.getEmpty()) goto L89;
        r17 = AnimatedContentKt$AnimatedContent$5$1.INSTANCE;
        r8.updateRememberedValue(r17);
    L89:
        ComposerKt.sourceInformationMarkerEnd(r8);
        r13 = (Function1) r17;
    L91:
        if (ComposerKt.isTraceInProgress() == false) goto L93;
        ComposerKt.traceEventStart(511725103, r2, -1, "androidx.compose.animation.AnimatedContent (AnimatedContent.kt:773)");
    L93:
        CompositionLocal r27 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(r8, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r28 = r8.consume(r27);
        ComposerKt.sourceInformationMarkerEnd(r8);
        LayoutDirection r29 = (LayoutDirection) r28;
        ComposerKt.sourceInformationMarkerStart(r8, 2141574945, "CC(remember):AnimatedContent.kt#9igjgp");
        int r30 = r2 & 14;
        if (r30 != 4) goto L96;
        boolean r31 = true;
    L97:
        Object r110 = r8.rememberedValue();
        if (r31 == false) goto L100;
    L101:
        r110 = new AnimatedContentTransitionScopeImpl(r1, r11, r29);
        r8.updateRememberedValue(r110);
    L102:
        AnimatedContentTransitionScopeImpl r111 = (AnimatedContentTransitionScopeImpl) r110;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, 2141581346, "CC(remember):AnimatedContent.kt#9igjgp");
        if (r30 != 4) goto L105;
        boolean r32 = true;
    L106:
        Object r112 = r8.rememberedValue();
        if (r32 == false) goto L109;
    L110:
        r112 = SnapshotStateKt.mutableStateListOf(new Object[]{r1.getCurrentState()});
        r8.updateRememberedValue(r112);
    L111:
        List r113 = (SnapshotStateList) r112;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, 2141583700, "CC(remember):AnimatedContent.kt#9igjgp");
        if (r30 != 4) goto L114;
        boolean r33 = true;
    L115:
        Object r34 = r8.rememberedValue();
        if (r33 == false) goto L118;
    L119:
        r34 = ScatterMapKt.mutableScatterMapOf();
        r8.updateRememberedValue(r34);
    L120:
        MutableScatterMap r35 = (MutableScatterMap) r34;
        ComposerKt.sourceInformationMarkerEnd(r8);
        if (r113.contains(r1.getCurrentState()) == true) goto L124;
        r113.clear();
        r113.add(r1.getCurrentState());
    L124:
        if (Intrinsics.areEqual(r1.getCurrentState(), r1.getTargetState()) == false) goto L137;
        if (r113.size() == 1) goto L128;
    L129:
        r113.clear();
        r113.add(r1.getCurrentState());
    L131:
        if (r35.getSize() == 1) goto L133;
    L134:
        r35.clear();
    L135:
        r111.setContentAlignment(r11);
        r111.setLayoutDirection$animation(r29);
        goto L137
    L133:
        if (r35.containsKey(r1.getCurrentState()) == false) goto L135;
    L128:
        if (Intrinsics.areEqual(r113.get(0), r1.getCurrentState()) == true) goto L131;
    L137:
        if (Intrinsics.areEqual(r1.getCurrentState(), r1.getTargetState()) == true) goto L153;
        if (r113.contains(r1.getTargetState()) == true) goto L153;
        Iterator r36 = r113.iterator();
        int r37 = 0;
    L142:
        if (r36.hasNext() == false) goto L147;
        if (Intrinsics.areEqual(r13.invoke(r36.next()), r13.invoke(r1.getTargetState())) == true) goto L149;
        r37 = r37 + 1;
    L149:
        if (r37 != (-1)) goto L151;
        Boolean.valueOf(r113.add(r1.getTargetState()));
        goto L153
    L151:
        r113.set(r37, r1.getTargetState());
        Unit r0 = Unit.INSTANCE;
        goto L153
    L147:
        r37 = -1;
    L153:
        if (r35.containsKey(r1.getTargetState()) == true) goto L155;
    L158:
        r8.startReplaceGroup(1966468977);
        ComposerKt.sourceInformation(r8, "*817@40849L2545");
        r35.clear();
        List r38 = r113;
        int r39 = r38.size();
        int r40 = 0;
    L159:
        if (r40 >= r39) goto L161;
        MutableScatterMap r41 = r35;
        final Object r42 = r38.get(r40);
        int r114 = r40;
        final List r43 = r113;
        int r115 = r39;
        final AnimatedContentTransitionScopeImpl r44 = r111;
        final Function4<? super AnimatedContentScope, ? super S, ? super Composer, ? super Integer, Unit> r45 = r14;
        String r116 = r7;
        final Function1<? super AnimatedContentTransitionScope<S>, ContentTransform> r46 = r9;
        r41.set(r42, ComposableLambdaKt.rememberComposableLambda(-23915175, true, new AnimatedContentKt$AnimatedContent$6$1(r1, r42, r46, r44, r43, r45), r8, 54));
        r1 = r18;
        r9 = r46;
        r35 = r41;
        r7 = r116;
        r14 = r23;
        r111 = r44;
        r39 = r115;
        r113 = r43;
        r40 = r114 + 1;
        r38 = r38;
        goto L159
    L161:
        String r117 = r7;
        final Function1<? super AnimatedContentTransitionScope<S>, ContentTransform> r47 = r9;
        AnimatedContentTransitionScopeImpl r48 = r111;
        List r49 = r113;
        MutableScatterMap r118 = r35;
        r8.endReplaceGroup();
    L162:
        Transition.Segment<S> r50 = r18.getSegment();
        ComposerKt.sourceInformationMarkerStart(r8, 2141728809, r117);
        boolean r51 = r8.changed(r50) | r8.changed(r48);
        Object r52 = r8.rememberedValue();
        if (r51 == false) goto L165;
    L166:
        r52 = (ContentTransform) r47.invoke(r48);
        r8.updateRememberedValue(r52);
    L167:
        ComposerKt.sourceInformationMarkerEnd(r8);
        Modifier r53 = r15.then(r48.createSizeAnimationModifier$animation((ContentTransform) r52, r8, 0));
        ComposerKt.sourceInformationMarkerStart(r8, 2141739907, r117);
        Object r54 = r8.rememberedValue();
        if (r54 != Composer.Companion.getEmpty()) goto L170;
        r54 = new AnimatedContentMeasurePolicy(r48);
        r8.updateRememberedValue(r54);
    L170:
        AnimatedContentMeasurePolicy r55 = (AnimatedContentMeasurePolicy) r54;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r56 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r8, 0));
        CompositionLocalMap r57 = r8.getCurrentCompositionLocalMap();
        Modifier r58 = ComposedModifierKt.materializeModifier(r8, r53);
        Function0 r59 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r8, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r8.getApplier() instanceof Applier) == true) goto L173;
        ComposablesKt.invalidApplier();
    L173:
        r8.startReusableNode();
        if (r8.getInserting() == false) goto L176;
        r8.createNode(r59);
    L177:
        Composer r60 = Updater.constructor-impl(r8);
        Updater.set-impl(r60, r55, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r60, r57, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r61 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r60.getInserting() == false) goto L180;
    L181:
        r60.updateRememberedValue(Integer.valueOf(r56));
        r60.apply(Integer.valueOf(r56), r61);
    L182:
        Updater.set-impl(r60, r58, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r8, -895590996, "C:AnimatedContent.kt#xbi5r1");
        r8.startReplaceGroup(-860173498);
        ComposerKt.sourceInformation(r8, "");
        List r119 = r49;
        int r62 = r119.size();
        int r63 = 0;
    L183:
        if (r63 >= r62) goto L189;
        Object r64 = r119.get(r63);
        r8.startMovableGroup(-2026002954, r13.invoke(r64));
        ComposerKt.sourceInformation(r8, "");
        Function2 r65 = (Function2) r118.get(r64);
        if (r65 != null) goto L187;
        r8.startReplaceGroup(1618454323);
        r8.endReplaceGroup();
    L188:
        r8.endMovableGroup();
        r63 = r63 + 1;
        goto L183
    L187:
        r8.startReplaceGroup(-2026001778);
        ComposerKt.sourceInformation(r8, "872@43737L8");
        r65.invoke(r8, 0);
        r8.endReplaceGroup();
        Unit r66 = Unit.INSTANCE;
        goto L188
    L189:
        r8.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(r8);
        r8.endNode();
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerEnd(r8);
        if (ComposerKt.isTraceInProgress() == false) goto L192;
        ComposerKt.traceEventEnd();
    L192:
        final Modifier r67 = r15;
    L194:
        final Alignment r68 = r11;
        final Function1<? super S, ? extends Object> r69 = r13;
        ScopeUpdateScope r70 = r8.endRestartGroup();
        if (r70 == null) goto L204;
        r70.updateScope(new AnonymousClass9(r18, r67, r47, r68, r69, r23, r25, r26));
        return;
    L204:
        return;
    L180:
        if (Intrinsics.areEqual(r60.rememberedValue(), Integer.valueOf(r56)) == true) goto L182;
    L176:
        r8.useNode();
        goto L177
    L165:
        if (r52 != Composer.Companion.getEmpty()) goto L167;
    L155:
        if (r35.containsKey(r1.getCurrentState()) == false) goto L158;
        r8.startReplaceGroup(1969054067);
        r8.endReplaceGroup();
        r117 = "CC(remember):AnimatedContent.kt#9igjgp";
        r47 = r9;
        r48 = r111;
        r49 = r113;
        r118 = r35;
        goto L162
    L118:
        if (r34 != Composer.Companion.getEmpty()) goto L120;
    L114:
        r33 = false;
        goto L115
    L109:
        if (r112 != Composer.Companion.getEmpty()) goto L111;
    L105:
        r32 = false;
        goto L106
    L100:
        if (r110 != Composer.Companion.getEmpty()) goto L102;
    L96:
        r31 = false;
        goto L97
    L76:
        r15 = r5;
        goto L77
    L193:
        r8.skipToGroupEnd();
        r67 = r5;
        r47 = r9;
        goto L194
    L71:
        r3 = false;
        goto L73
    L61:
        if ((r25 & 196608) != 0) goto L67;
        r14 = r23;
        if (r8.changedInstance(r14) == false) goto L65;
        int r120 = 131072;
    L66:
        r2 = r2 | r120;
        goto L69
    L65:
        r120 = 65536;
        goto L66
    L50:
        if ((r25 & 24576) != 0) goto L56;
        r13 = r22;
        if (r8.changedInstance(r13) == false) goto L54;
        int r121 = 16384;
    L55:
        r2 = r2 | r121;
        goto L58
    L54:
        r121 = 8192;
        goto L55
    L39:
        if ((r25 & 3072) != 0) goto L45;
        r11 = r21;
        if (r8.changed(r11) == false) goto L43;
        int r122 = 2048;
    L44:
        r2 = r2 | r122;
        goto L46
    L43:
        r122 = 1024;
        goto L44
    L28:
        if ((r25 & 384) != 0) goto L34;
        r9 = r20;
        if (r8.changedInstance(r9) == false) goto L32;
        int r123 = 256;
    L33:
        r2 = r2 | r123;
        goto L35
    L32:
        r123 = 128;
        goto L33
    L17:
        if ((r25 & 48) != 0) goto L23;
        r5 = r19;
        if (r8.changed(r5) == false) goto L21;
        int r71 = 32;
    L22:
        r2 = r2 | r71;
        goto L24
    L21:
        r71 = 16;
        goto L22
    L6:
        if ((r25 & 6) == 0) goto L8;
        r2 = r25;
        goto L13
    L8:
        if (r8.changed(r1) == false) goto L10;
        int r72 = 4;
    L11:
        r2 = r72 | r25;
        goto L13
    L10:
        r72 = 2;
        goto L11
    }

    static {
        long r0 = Integer.MIN_VALUE;
        UnspecifiedSize = IntSize.constructor-impl((r0 & 4294967295L) | (r0 << 32));
    }
}
