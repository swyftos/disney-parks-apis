package androidx.compose.animation;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimatedVisibility.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a[\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a_\u0010\u0000\u001a\u00020\u0001*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u0013\u001a_\u0010\u0000\u001a\u00020\u0001*\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u0015\u001aa\u0010\u0000\u001a\u00020\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u0018\u001ae\u0010\u0000\u001a\u00020\u0001*\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u0019\u001ae\u0010\u0000\u001a\u00020\u0001*\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u001a\u001am\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u0002H\u001b0\u001c2\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u0002H\u001b\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u001d\u001ak\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001c2\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u0002H\u001b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010 \u001a\u0091\u0001\u0010!\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001c2\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u0002H\u001b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00030#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010'\u001a9\u0010+\u001a\u00020$\"\u0004\b\u0000\u0010\u001b*\b\u0012\u0004\u0012\u0002H\u001b0\u001c2\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u0002H\u001b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010,\u001a\u0002H\u001bH\u0003¢\u0006\u0002\u0010-\"\u001e\u0010(\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020$0\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006.²\u0006\u001c\u0010/\u001a\u0014\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00030#X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020\u0003X\u008a\u0084\u0002"}, d2 = {"AnimatedVisibility", "", "visible", "", "modifier", "Landroidx/compose/ui/Modifier;", "enter", "Landroidx/compose/animation/EnterTransition;", "exit", "Landroidx/compose/animation/ExitTransition;", "label", "", "content", "Lkotlin/Function1;", "Landroidx/compose/animation/AnimatedVisibilityScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/RowScope;", "(Landroidx/compose/foundation/layout/RowScope;ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/ColumnScope;", "(Landroidx/compose/foundation/layout/ColumnScope;ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "visibleState", "Landroidx/compose/animation/core/MutableTransitionState;", "(Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "T", "Landroidx/compose/animation/core/Transition;", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "AnimatedVisibilityImpl", "transition", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "AnimatedEnterExitImpl", "shouldDisposeBlock", "Lkotlin/Function2;", "Landroidx/compose/animation/EnterExitState;", "onLookaheadMeasured", "Landroidx/compose/animation/OnLookaheadMeasured;", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Lkotlin/jvm/functions/Function2;Landroidx/compose/animation/OnLookaheadMeasured;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "exitFinished", "getExitFinished", "(Landroidx/compose/animation/core/Transition;)Z", "targetEnterExit", "targetState", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/EnterExitState;", "animation", "shouldDisposeBlockUpdated", "shouldDisposeAfterExit"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AnimatedVisibilityKt {
    public static final /* synthetic */ Function2 access$AnimatedEnterExitImpl$lambda$9(State r0) {
        return AnimatedEnterExitImpl$lambda$9(r0);
    }

    public static final /* synthetic */ boolean access$getExitFinished(Transition r0) {
        return getExitFinished(r0);
    }

    public static final void AnimatedVisibility(boolean r23, Modifier r24, EnterTransition r25, ExitTransition r26, String r27, final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r28, Composer r29, final int r30, final int r31) {
        Composer r14 = r29.startRestartGroup(-1448730565);
        ComposerKt.sourceInformation(r14, "C(AnimatedVisibility)P(5,4,1,2,3)131@7032L32,132@7104L6,132@7069L84:AnimatedVisibility.kt#xbi5r1");
        if ((r31 & 1) == 0) goto L6;
        int r2 = r30 | 6;
        final boolean r1 = r23;
    L13:
        int r3 = r31 & 2;
        if (r3 == 0) goto L17;
        r2 = r2 | 48;
    L23:
        Modifier r4 = r24;
    L24:
        int r5 = r31 & 4;
        if (r5 == 0) goto L28;
        r2 = r2 | 384;
    L34:
        EnterTransition r6 = r25;
    L35:
        int r8 = r31 & 8;
        if (r8 == 0) goto L39;
        r2 = r2 | 3072;
    L45:
        ExitTransition r9 = r26;
    L46:
        int r10 = r31 & 16;
        if (r10 == 0) goto L50;
        r2 = r2 | 24576;
    L58:
        if ((r31 & 32) == 0) goto L60;
        r2 = r2 | 196608;
        Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r13 = r28;
    L68:
        if ((74899 & r2) == 74898) goto L70;
        boolean r12 = true;
    L72:
        if (r14.shouldExecute(r12, r2 & 1) == false) goto L96;
        if (r3 == 0) goto L75;
        Modifier r11 = (Modifier) Modifier.Companion;
        int r7 = r10;
    L77:
        if (r5 == 0) goto L79;
        EnterTransition r15 = EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.expandIn$default(null, null, false, null, 15, null));
    L80:
        if (r8 == 0) goto L82;
        ExitTransition r16 = EnterExitTransitionKt.shrinkOut$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null));
    L83:
        if (r7 == 0) goto L85;
        String r17 = "AnimatedVisibility";
    L87:
        if (ComposerKt.isTraceInProgress() == false) goto L89;
        ComposerKt.traceEventStart(-1448730565, r2, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:130)");
    L89:
        Transition r18 = androidx.compose.animation.core.TransitionKt.updateTransition(Boolean.valueOf(r1), r17, r14, (r2 & 14) | ((r2 >> 9) & 112), 0);
        ComposerKt.sourceInformationMarkerStart(r14, -660656063, "CC(remember):AnimatedVisibility.kt#9igjgp");
        AnimatedVisibilityKt$AnimatedVisibility$1$1 r0 = r14.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L92;
        r0 = AnimatedVisibilityKt$AnimatedVisibility$1$1.INSTANCE;
        r14.updateRememberedValue(r0);
    L92:
        Function1 r19 = (Function1) r0;
        ComposerKt.sourceInformationMarkerEnd(r14);
        int r20 = r2 << 3;
        AnimatedVisibilityImpl(r18, r19, r11, r15, r16, r13, r14, ((r20 & 57344) | (((r20 & 896) | 48) | (r20 & 7168))) | (r2 & 458752));
        if (ComposerKt.isTraceInProgress() == false) goto L95;
        ComposerKt.traceEventEnd();
    L95:
        final String r21 = r17;
        final Modifier r22 = r11;
        final EnterTransition r32 = r15;
        final ExitTransition r33 = r16;
    L97:
        ScopeUpdateScope r34 = r14.endRestartGroup();
        if (r34 == null) goto L101;
        r34.updateScope(new AnonymousClass2(r1, r22, r32, r33, r21, r28, r30, r31));
        return;
    L101:
        return;
    L85:
        r17 = r27;
        goto L87
    L82:
        r16 = r9;
        goto L83
    L79:
        r15 = r6;
        goto L80
    L75:
        r7 = r10;
        r11 = r4;
        goto L77
    L96:
        r14.skipToGroupEnd();
        r21 = r27;
        r22 = r4;
        r32 = r6;
        r33 = r9;
        goto L97
    L70:
        r12 = false;
        goto L72
    L60:
        r13 = r28;
        if ((r30 & 196608) != 0) goto L68;
        if (r14.changedInstance(r13) == false) goto L65;
        int r110 = 131072;
    L66:
        r2 = r2 | r110;
        goto L68
    L65:
        r110 = 65536;
        goto L66
    L50:
        if ((r30 & 24576) != 0) goto L58;
        if (r14.changed(r27) == false) goto L54;
        int r111 = 16384;
    L55:
        r2 = r2 | r111;
        goto L58
    L54:
        r111 = 8192;
        goto L55
    L39:
        if ((r30 & 3072) != 0) goto L45;
        r9 = r26;
        if (r14.changed(r9) == false) goto L43;
        int r112 = 2048;
    L44:
        r2 = r2 | r112;
        goto L46
    L43:
        r112 = 1024;
        goto L44
    L28:
        if ((r30 & 384) != 0) goto L34;
        r6 = r25;
        if (r14.changed(r6) == false) goto L32;
        int r35 = 256;
    L33:
        r2 = r2 | r35;
        goto L35
    L32:
        r35 = 128;
        goto L33
    L17:
        if ((r30 & 48) != 0) goto L23;
        r4 = r24;
        if (r14.changed(r4) == false) goto L21;
        int r36 = 32;
    L22:
        r2 = r2 | r36;
        goto L24
    L21:
        r36 = 16;
        goto L22
    L6:
        if ((r30 & 6) != 0) goto L12;
        r1 = r23;
        if (r14.changed(r1) == false) goto L10;
        int r37 = 4;
    L11:
        r2 = r37 | r30;
        goto L13
    L10:
        r37 = 2;
        goto L11
    L12:
        r1 = r23;
        r2 = r30;
        goto L13
    }

    public static final void AnimatedVisibility(final RowScope r23, boolean r24, Modifier r25, EnterTransition r26, ExitTransition r27, String r28, final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r29, Composer r30, final int r31, final int r32) {
        Composer r15 = r30.startRestartGroup(234057107);
        ComposerKt.sourceInformation(r15, "C(AnimatedVisibility)P(5,4,1,2,3)205@11418L32,206@11490L6,206@11455L84:AnimatedVisibility.kt#xbi5r1");
        if ((r32 & 1) == 0) goto L5;
        int r1 = r31 | 48;
        final boolean r2 = r24;
    L13:
        int r3 = r32 & 2;
        if (r3 == 0) goto L17;
        r1 = r1 | 384;
    L23:
        Modifier r4 = r25;
    L24:
        int r5 = r32 & 4;
        if (r5 == 0) goto L28;
        r1 = r1 | 3072;
    L34:
        EnterTransition r6 = r26;
    L35:
        int r7 = r32 & 8;
        if (r7 == 0) goto L39;
        r1 = r1 | 24576;
    L45:
        ExitTransition r9 = r27;
    L46:
        int r10 = r32 & 16;
        if (r10 == 0) goto L50;
        r1 = r1 | 196608;
    L58:
        if ((r32 & 32) == 0) goto L60;
        r1 = r1 | 1572864;
        Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r14 = r29;
    L68:
        if ((599185 & r1) == 599184) goto L70;
        boolean r12 = true;
    L72:
        if (r15.shouldExecute(r12, r1 & 1) == false) goto L95;
        if (r3 == 0) goto L75;
        Modifier r11 = (Modifier) Modifier.Companion;
    L77:
        if (r5 == 0) goto L79;
        r6 = EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.expandHorizontally$default(null, null, false, null, 15, null));
    L79:
        if (r7 == 0) goto L81;
        ExitTransition r13 = EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.shrinkHorizontally$default(null, null, false, null, 15, null));
    L82:
        if (r10 == 0) goto L84;
        String r8 = "AnimatedVisibility";
    L86:
        if (ComposerKt.isTraceInProgress() == false) goto L88;
        ComposerKt.traceEventStart(234057107, r1, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:204)");
    L88:
        int r16 = r1 >> 3;
        Transition r17 = androidx.compose.animation.core.TransitionKt.updateTransition(Boolean.valueOf(r2), r8, r15, (r16 & 14) | ((r1 >> 12) & 112), 0);
        ComposerKt.sourceInformationMarkerStart(r15, 1590594329, "CC(remember):AnimatedVisibility.kt#9igjgp");
        AnimatedVisibilityKt$AnimatedVisibility$3$1 r0 = r15.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L91;
        r0 = AnimatedVisibilityKt$AnimatedVisibility$3$1.INSTANCE;
        r15.updateRememberedValue(r0);
    L91:
        ComposerKt.sourceInformationMarkerEnd(r15);
        EnterTransition r18 = r6;
        AnimatedVisibilityImpl(r17, (Function1) r0, r11, r18, r13, r14, r15, ((((r1 & 896) | 48) | (r1 & 7168)) | (r1 & 57344)) | (458752 & r16));
        if (ComposerKt.isTraceInProgress() == false) goto L94;
        ComposerKt.traceEventEnd();
    L94:
        final String r19 = r8;
        final Modifier r20 = r11;
        final EnterTransition r21 = r18;
        final ExitTransition r22 = r13;
    L96:
        ScopeUpdateScope r110 = r15.endRestartGroup();
        if (r110 == null) goto L100;
        r110.updateScope(new C00634(r23, r2, r20, r21, r22, r19, r29, r31, r32));
        return;
    L100:
        return;
    L84:
        r8 = r28;
        goto L86
    L81:
        r13 = r9;
        goto L82
    L75:
        r11 = r4;
        goto L77
    L95:
        r15.skipToGroupEnd();
        r20 = r4;
        r21 = r6;
        r22 = r9;
        r19 = r28;
        goto L96
    L70:
        r12 = false;
        goto L72
    L60:
        r14 = r29;
        if ((r31 & 1572864) != 0) goto L68;
        if (r15.changedInstance(r14) == false) goto L65;
        int r111 = 1048576;
    L66:
        r1 = r1 | r111;
        goto L68
    L65:
        r111 = 524288;
        goto L66
    L50:
        if ((196608 & r31) != 0) goto L58;
        if (r15.changed(r28) == false) goto L54;
        int r112 = 131072;
    L55:
        r1 = r1 | r112;
        goto L58
    L54:
        r112 = 65536;
        goto L55
    L39:
        if ((r31 & 24576) != 0) goto L45;
        r9 = r27;
        if (r15.changed(r9) == false) goto L43;
        int r113 = 16384;
    L44:
        r1 = r1 | r113;
        goto L46
    L43:
        r113 = 8192;
        goto L44
    L28:
        if ((r31 & 3072) != 0) goto L34;
        r6 = r26;
        if (r15.changed(r6) == false) goto L32;
        int r33 = 2048;
    L33:
        r1 = r1 | r33;
        goto L35
    L32:
        r33 = 1024;
        goto L33
    L17:
        if ((r31 & 384) != 0) goto L23;
        r4 = r25;
        if (r15.changed(r4) == false) goto L21;
        int r34 = 256;
    L22:
        r1 = r1 | r34;
        goto L24
    L21:
        r34 = 128;
        goto L22
    L5:
        r2 = r24;
        if ((r31 & 48) == 0) goto L8;
        r1 = r31;
        goto L13
    L8:
        if (r15.changed(r2) == false) goto L10;
        int r35 = 32;
    L11:
        r1 = r35 | r31;
        goto L13
    L10:
        r35 = 16;
        goto L11
    }

    public static final void AnimatedVisibility(final ColumnScope r23, boolean r24, Modifier r25, EnterTransition r26, ExitTransition r27, String r28, final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r29, Composer r30, final int r31, final int r32) {
        Composer r15 = r30.startRestartGroup(1799879339);
        ComposerKt.sourceInformation(r15, "C(AnimatedVisibility)P(5,4,1,2,3)278@15785L32,279@15857L6,279@15822L84:AnimatedVisibility.kt#xbi5r1");
        if ((r32 & 1) == 0) goto L5;
        int r1 = r31 | 48;
        final boolean r2 = r24;
    L13:
        int r3 = r32 & 2;
        if (r3 == 0) goto L17;
        r1 = r1 | 384;
    L23:
        Modifier r4 = r25;
    L24:
        int r5 = r32 & 4;
        if (r5 == 0) goto L28;
        r1 = r1 | 3072;
    L34:
        EnterTransition r6 = r26;
    L35:
        int r7 = r32 & 8;
        if (r7 == 0) goto L39;
        r1 = r1 | 24576;
    L45:
        ExitTransition r9 = r27;
    L46:
        int r10 = r32 & 16;
        if (r10 == 0) goto L50;
        r1 = r1 | 196608;
    L58:
        if ((r32 & 32) == 0) goto L60;
        r1 = r1 | 1572864;
        Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r14 = r29;
    L68:
        if ((599185 & r1) == 599184) goto L70;
        boolean r12 = true;
    L72:
        if (r15.shouldExecute(r12, r1 & 1) == false) goto L95;
        if (r3 == 0) goto L75;
        Modifier r11 = (Modifier) Modifier.Companion;
    L77:
        if (r5 == 0) goto L79;
        r6 = EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.expandVertically$default(null, null, false, null, 15, null));
    L79:
        if (r7 == 0) goto L81;
        ExitTransition r13 = EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.shrinkVertically$default(null, null, false, null, 15, null));
    L82:
        if (r10 == 0) goto L84;
        String r8 = "AnimatedVisibility";
    L86:
        if (ComposerKt.isTraceInProgress() == false) goto L88;
        ComposerKt.traceEventStart(1799879339, r1, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:277)");
    L88:
        int r16 = r1 >> 3;
        Transition r17 = androidx.compose.animation.core.TransitionKt.updateTransition(Boolean.valueOf(r2), r8, r15, (r16 & 14) | ((r1 >> 12) & 112), 0);
        ComposerKt.sourceInformationMarkerStart(r15, -1187761711, "CC(remember):AnimatedVisibility.kt#9igjgp");
        AnimatedVisibilityKt$AnimatedVisibility$5$1 r0 = r15.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L91;
        r0 = AnimatedVisibilityKt$AnimatedVisibility$5$1.INSTANCE;
        r15.updateRememberedValue(r0);
    L91:
        ComposerKt.sourceInformationMarkerEnd(r15);
        EnterTransition r18 = r6;
        AnimatedVisibilityImpl(r17, (Function1) r0, r11, r18, r13, r14, r15, ((((r1 & 896) | 48) | (r1 & 7168)) | (r1 & 57344)) | (458752 & r16));
        if (ComposerKt.isTraceInProgress() == false) goto L94;
        ComposerKt.traceEventEnd();
    L94:
        final String r19 = r8;
        final Modifier r20 = r11;
        final EnterTransition r21 = r18;
        final ExitTransition r22 = r13;
    L96:
        ScopeUpdateScope r110 = r15.endRestartGroup();
        if (r110 == null) goto L100;
        r110.updateScope(new AnonymousClass6(r23, r2, r20, r21, r22, r19, r29, r31, r32));
        return;
    L100:
        return;
    L84:
        r8 = r28;
        goto L86
    L81:
        r13 = r9;
        goto L82
    L75:
        r11 = r4;
        goto L77
    L95:
        r15.skipToGroupEnd();
        r20 = r4;
        r21 = r6;
        r22 = r9;
        r19 = r28;
        goto L96
    L70:
        r12 = false;
        goto L72
    L60:
        r14 = r29;
        if ((r31 & 1572864) != 0) goto L68;
        if (r15.changedInstance(r14) == false) goto L65;
        int r111 = 1048576;
    L66:
        r1 = r1 | r111;
        goto L68
    L65:
        r111 = 524288;
        goto L66
    L50:
        if ((196608 & r31) != 0) goto L58;
        if (r15.changed(r28) == false) goto L54;
        int r112 = 131072;
    L55:
        r1 = r1 | r112;
        goto L58
    L54:
        r112 = 65536;
        goto L55
    L39:
        if ((r31 & 24576) != 0) goto L45;
        r9 = r27;
        if (r15.changed(r9) == false) goto L43;
        int r113 = 16384;
    L44:
        r1 = r1 | r113;
        goto L46
    L43:
        r113 = 8192;
        goto L44
    L28:
        if ((r31 & 3072) != 0) goto L34;
        r6 = r26;
        if (r15.changed(r6) == false) goto L32;
        int r33 = 2048;
    L33:
        r1 = r1 | r33;
        goto L35
    L32:
        r33 = 1024;
        goto L33
    L17:
        if ((r31 & 384) != 0) goto L23;
        r4 = r25;
        if (r15.changed(r4) == false) goto L21;
        int r34 = 256;
    L22:
        r1 = r1 | r34;
        goto L24
    L21:
        r34 = 128;
        goto L22
    L5:
        r2 = r24;
        if ((r31 & 48) == 0) goto L8;
        r1 = r31;
        goto L13
    L8:
        if (r15.changed(r2) == false) goto L10;
        int r35 = 32;
    L11:
        r1 = r35 | r31;
        goto L13
    L10:
        r35 = 16;
        goto L11
    }

    public static final void AnimatedVisibility(final MutableTransitionState<Boolean> r23, Modifier r24, EnterTransition r25, ExitTransition r26, String r27, final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r28, Composer r29, final int r30, final int r31) {
        Composer r14 = r29.startRestartGroup(657024243);
        ComposerKt.sourceInformation(r14, "C(AnimatedVisibility)P(5,4,1,2,3)377@21247L39,378@21326L6,378@21291L84:AnimatedVisibility.kt#xbi5r1");
        if ((r31 & 1) == 0) goto L6;
        int r2 = r30 | 6;
    L16:
        int r3 = r31 & 2;
        if (r3 == 0) goto L20;
        r2 = r2 | 48;
    L26:
        Modifier r4 = r24;
    L27:
        int r5 = r31 & 4;
        if (r5 == 0) goto L31;
        r2 = r2 | 384;
    L37:
        EnterTransition r6 = r25;
    L38:
        int r8 = r31 & 8;
        if (r8 == 0) goto L42;
        r2 = r2 | 3072;
    L48:
        ExitTransition r9 = r26;
    L49:
        int r10 = r31 & 16;
        if (r10 == 0) goto L53;
        r2 = r2 | 24576;
    L61:
        if ((r31 & 32) == 0) goto L63;
        r2 = r2 | 196608;
        Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r13 = r28;
    L71:
        if ((74899 & r2) == 74898) goto L73;
        boolean r12 = true;
    L75:
        if (r14.shouldExecute(r12, r2 & 1) == false) goto L99;
        if (r3 == 0) goto L78;
        Modifier r11 = (Modifier) Modifier.Companion;
        int r7 = r10;
    L80:
        if (r5 == 0) goto L82;
        EnterTransition r15 = EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.expandIn$default(null, null, false, null, 15, null));
    L83:
        if (r8 == 0) goto L85;
        ExitTransition r16 = EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.shrinkOut$default(null, null, false, null, 15, null));
    L86:
        if (r7 == 0) goto L88;
        String r17 = "AnimatedVisibility";
    L90:
        if (ComposerKt.isTraceInProgress() == false) goto L92;
        ComposerKt.traceEventStart(657024243, r2, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:376)");
    L92:
        Transition r18 = androidx.compose.animation.core.TransitionKt.rememberTransition(r23, r17, r14, (MutableTransitionState.$stable | (r2 & 14)) | ((r2 >> 9) & 112), 0);
        ComposerKt.sourceInformationMarkerStart(r14, 40119161, "CC(remember):AnimatedVisibility.kt#9igjgp");
        AnimatedVisibilityKt$AnimatedVisibility$7$1 r0 = r14.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L95;
        r0 = AnimatedVisibilityKt$AnimatedVisibility$7$1.INSTANCE;
        r14.updateRememberedValue(r0);
    L95:
        Function1 r19 = (Function1) r0;
        ComposerKt.sourceInformationMarkerEnd(r14);
        int r1 = r2 << 3;
        AnimatedVisibilityImpl(r18, r19, r11, r15, r16, r13, r14, ((r1 & 57344) | (((r1 & 896) | 48) | (r1 & 7168))) | (r2 & 458752));
        if (ComposerKt.isTraceInProgress() == false) goto L98;
        ComposerKt.traceEventEnd();
    L98:
        final String r20 = r17;
        final Modifier r21 = r11;
        final EnterTransition r22 = r15;
        final ExitTransition r32 = r16;
    L100:
        ScopeUpdateScope r33 = r14.endRestartGroup();
        if (r33 == null) goto L104;
        r33.updateScope(new AnonymousClass8(r23, r21, r22, r32, r20, r28, r30, r31));
        return;
    L104:
        return;
    L88:
        r17 = r27;
        goto L90
    L85:
        r16 = r9;
        goto L86
    L82:
        r15 = r6;
        goto L83
    L78:
        r7 = r10;
        r11 = r4;
        goto L80
    L99:
        r14.skipToGroupEnd();
        r20 = r27;
        r21 = r4;
        r22 = r6;
        r32 = r9;
        goto L100
    L73:
        r12 = false;
        goto L75
    L63:
        r13 = r28;
        if ((r30 & 196608) != 0) goto L71;
        if (r14.changedInstance(r13) == false) goto L68;
        int r110 = 131072;
    L69:
        r2 = r2 | r110;
        goto L71
    L68:
        r110 = 65536;
        goto L69
    L53:
        if ((r30 & 24576) != 0) goto L61;
        if (r14.changed(r27) == false) goto L57;
        int r111 = 16384;
    L58:
        r2 = r2 | r111;
        goto L61
    L57:
        r111 = 8192;
        goto L58
    L42:
        if ((r30 & 3072) != 0) goto L48;
        r9 = r26;
        if (r14.changed(r9) == false) goto L46;
        int r112 = 2048;
    L47:
        r2 = r2 | r112;
        goto L49
    L46:
        r112 = 1024;
        goto L47
    L31:
        if ((r30 & 384) != 0) goto L37;
        r6 = r25;
        if (r14.changed(r6) == false) goto L35;
        int r34 = 256;
    L36:
        r2 = r2 | r34;
        goto L38
    L35:
        r34 = 128;
        goto L36
    L20:
        if ((r30 & 48) != 0) goto L26;
        r4 = r24;
        if (r14.changed(r4) == false) goto L24;
        int r35 = 32;
    L25:
        r2 = r2 | r35;
        goto L27
    L24:
        r35 = 16;
        goto L25
    L6:
        if ((r30 & 6) == 0) goto L8;
        r2 = r30;
        goto L16
    L8:
        if ((r30 & 8) != 0) goto L10;
        boolean r36 = r14.changed(r23);
    L11:
        if (r36 == false) goto L13;
        int r37 = 4;
    L14:
        r2 = r37 | r30;
        goto L16
    L13:
        r37 = 2;
        goto L14
    L10:
        r36 = r14.changedInstance(r23);
        goto L11
    }

    public static final void AnimatedVisibility(final RowScope r23, final MutableTransitionState<Boolean> r24, Modifier r25, EnterTransition r26, ExitTransition r27, String r28, final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r29, Composer r30, final int r31, final int r32) {
        Composer r15 = r30.startRestartGroup(1763490971);
        ComposerKt.sourceInformation(r15, "C(AnimatedVisibility)P(5,4,1,2,3)449@25685L39,450@25764L6,450@25729L84:AnimatedVisibility.kt#xbi5r1");
        if ((r32 & 1) == 0) goto L6;
        int r1 = r31 | 48;
    L16:
        int r3 = r32 & 2;
        if (r3 == 0) goto L20;
        r1 = r1 | 384;
    L26:
        Modifier r4 = r25;
    L27:
        int r5 = r32 & 4;
        if (r5 == 0) goto L31;
        r1 = r1 | 3072;
    L37:
        EnterTransition r6 = r26;
    L38:
        int r7 = r32 & 8;
        if (r7 == 0) goto L42;
        r1 = r1 | 24576;
    L48:
        ExitTransition r9 = r27;
    L49:
        int r10 = r32 & 16;
        if (r10 == 0) goto L53;
        r1 = r1 | 196608;
    L61:
        if ((r32 & 32) == 0) goto L63;
        r1 = r1 | 1572864;
        Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r14 = r29;
    L71:
        if ((599185 & r1) == 599184) goto L73;
        boolean r12 = true;
    L75:
        if (r15.shouldExecute(r12, r1 & 1) == false) goto L98;
        if (r3 == 0) goto L78;
        Modifier r11 = (Modifier) Modifier.Companion;
    L80:
        if (r5 == 0) goto L82;
        r6 = EnterExitTransitionKt.expandHorizontally$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
    L82:
        if (r7 == 0) goto L84;
        ExitTransition r13 = EnterExitTransitionKt.shrinkHorizontally$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null));
    L85:
        if (r10 == 0) goto L87;
        String r8 = "AnimatedVisibility";
    L89:
        if (ComposerKt.isTraceInProgress() == false) goto L91;
        ComposerKt.traceEventStart(1763490971, r1, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:448)");
    L91:
        int r16 = r1 >> 3;
        Transition r17 = androidx.compose.animation.core.TransitionKt.rememberTransition(r24, r8, r15, (MutableTransitionState.$stable | (r16 & 14)) | ((r1 >> 12) & 112), 0);
        ComposerKt.sourceInformationMarkerStart(r15, -1797243743, "CC(remember):AnimatedVisibility.kt#9igjgp");
        AnimatedVisibilityKt$AnimatedVisibility$9$1 r0 = r15.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L94;
        r0 = AnimatedVisibilityKt$AnimatedVisibility$9$1.INSTANCE;
        r15.updateRememberedValue(r0);
    L94:
        ComposerKt.sourceInformationMarkerEnd(r15);
        EnterTransition r18 = r6;
        AnimatedVisibilityImpl(r17, (Function1) r0, r11, r18, r13, r14, r15, ((((r1 & 896) | 48) | (r1 & 7168)) | (r1 & 57344)) | (458752 & r16));
        if (ComposerKt.isTraceInProgress() == false) goto L97;
        ComposerKt.traceEventEnd();
    L97:
        final String r19 = r8;
        final Modifier r20 = r11;
        final EnterTransition r21 = r18;
        final ExitTransition r22 = r13;
    L99:
        ScopeUpdateScope r110 = r15.endRestartGroup();
        if (r110 == null) goto L103;
        r110.updateScope(new AnonymousClass10(r23, r24, r20, r21, r22, r19, r29, r31, r32));
        return;
    L103:
        return;
    L87:
        r8 = r28;
        goto L89
    L84:
        r13 = r9;
        goto L85
    L78:
        r11 = r4;
        goto L80
    L98:
        r15.skipToGroupEnd();
        r20 = r4;
        r21 = r6;
        r22 = r9;
        r19 = r28;
        goto L99
    L73:
        r12 = false;
        goto L75
    L63:
        r14 = r29;
        if ((r31 & 1572864) != 0) goto L71;
        if (r15.changedInstance(r14) == false) goto L68;
        int r111 = 1048576;
    L69:
        r1 = r1 | r111;
        goto L71
    L68:
        r111 = 524288;
        goto L69
    L53:
        if ((196608 & r31) != 0) goto L61;
        if (r15.changed(r28) == false) goto L57;
        int r112 = 131072;
    L58:
        r1 = r1 | r112;
        goto L61
    L57:
        r112 = 65536;
        goto L58
    L42:
        if ((r31 & 24576) != 0) goto L48;
        r9 = r27;
        if (r15.changed(r9) == false) goto L46;
        int r113 = 16384;
    L47:
        r1 = r1 | r113;
        goto L49
    L46:
        r113 = 8192;
        goto L47
    L31:
        if ((r31 & 3072) != 0) goto L37;
        r6 = r26;
        if (r15.changed(r6) == false) goto L35;
        int r33 = 2048;
    L36:
        r1 = r1 | r33;
        goto L38
    L35:
        r33 = 1024;
        goto L36
    L20:
        if ((r31 & 384) != 0) goto L26;
        r4 = r25;
        if (r15.changed(r4) == false) goto L24;
        int r34 = 256;
    L25:
        r1 = r1 | r34;
        goto L27
    L24:
        r34 = 128;
        goto L25
    L6:
        if ((r31 & 48) == 0) goto L8;
        r1 = r31;
        goto L16
    L8:
        if ((r31 & 64) != 0) goto L10;
        boolean r2 = r15.changed(r24);
    L11:
        if (r2 == false) goto L13;
        int r35 = 32;
    L14:
        r1 = r35 | r31;
        goto L16
    L13:
        r35 = 16;
        goto L14
    L10:
        r2 = r15.changedInstance(r24);
        goto L11
    }

    public static final void AnimatedVisibility(final ColumnScope r23, final MutableTransitionState<Boolean> r24, Modifier r25, EnterTransition r26, ExitTransition r27, String r28, final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r29, Composer r30, final int r31, final int r32) {
        Composer r15 = r30.startRestartGroup(-1238803325);
        ComposerKt.sourceInformation(r15, "C(AnimatedVisibility)P(5,4,1,2,3)523@30218L39,524@30297L6,524@30262L84:AnimatedVisibility.kt#xbi5r1");
        if ((r32 & 1) == 0) goto L6;
        int r1 = r31 | 48;
    L16:
        int r3 = r32 & 2;
        if (r3 == 0) goto L20;
        r1 = r1 | 384;
    L26:
        Modifier r4 = r25;
    L27:
        int r5 = r32 & 4;
        if (r5 == 0) goto L31;
        r1 = r1 | 3072;
    L37:
        EnterTransition r6 = r26;
    L38:
        int r7 = r32 & 8;
        if (r7 == 0) goto L42;
        r1 = r1 | 24576;
    L48:
        ExitTransition r9 = r27;
    L49:
        int r10 = r32 & 16;
        if (r10 == 0) goto L53;
        r1 = r1 | 196608;
    L61:
        if ((r32 & 32) == 0) goto L63;
        r1 = r1 | 1572864;
        Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r14 = r29;
    L71:
        if ((599185 & r1) == 599184) goto L73;
        boolean r12 = true;
    L75:
        if (r15.shouldExecute(r12, r1 & 1) == false) goto L98;
        if (r3 == 0) goto L78;
        Modifier r11 = (Modifier) Modifier.Companion;
    L80:
        if (r5 == 0) goto L82;
        r6 = EnterExitTransitionKt.expandVertically$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
    L82:
        if (r7 == 0) goto L84;
        ExitTransition r13 = EnterExitTransitionKt.shrinkVertically$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null));
    L85:
        if (r10 == 0) goto L87;
        String r8 = "AnimatedVisibility";
    L89:
        if (ComposerKt.isTraceInProgress() == false) goto L91;
        ComposerKt.traceEventStart(-1238803325, r1, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:522)");
    L91:
        int r16 = r1 >> 3;
        Transition r17 = androidx.compose.animation.core.TransitionKt.rememberTransition(r24, r8, r15, (MutableTransitionState.$stable | (r16 & 14)) | ((r1 >> 12) & 112), 0);
        ComposerKt.sourceInformationMarkerStart(r15, -784039319, "CC(remember):AnimatedVisibility.kt#9igjgp");
        AnimatedVisibilityKt$AnimatedVisibility$11$1 r0 = r15.rememberedValue();
        if (r0 != Composer.Companion.getEmpty()) goto L94;
        r0 = AnimatedVisibilityKt$AnimatedVisibility$11$1.INSTANCE;
        r15.updateRememberedValue(r0);
    L94:
        ComposerKt.sourceInformationMarkerEnd(r15);
        EnterTransition r18 = r6;
        AnimatedVisibilityImpl(r17, (Function1) r0, r11, r18, r13, r14, r15, ((((r1 & 896) | 48) | (r1 & 7168)) | (r1 & 57344)) | (458752 & r16));
        if (ComposerKt.isTraceInProgress() == false) goto L97;
        ComposerKt.traceEventEnd();
    L97:
        final String r19 = r8;
        final Modifier r20 = r11;
        final EnterTransition r21 = r18;
        final ExitTransition r22 = r13;
    L99:
        ScopeUpdateScope r110 = r15.endRestartGroup();
        if (r110 == null) goto L103;
        r110.updateScope(new AnonymousClass12(r23, r24, r20, r21, r22, r19, r29, r31, r32));
        return;
    L103:
        return;
    L87:
        r8 = r28;
        goto L89
    L84:
        r13 = r9;
        goto L85
    L78:
        r11 = r4;
        goto L80
    L98:
        r15.skipToGroupEnd();
        r20 = r4;
        r21 = r6;
        r22 = r9;
        r19 = r28;
        goto L99
    L73:
        r12 = false;
        goto L75
    L63:
        r14 = r29;
        if ((r31 & 1572864) != 0) goto L71;
        if (r15.changedInstance(r14) == false) goto L68;
        int r111 = 1048576;
    L69:
        r1 = r1 | r111;
        goto L71
    L68:
        r111 = 524288;
        goto L69
    L53:
        if ((196608 & r31) != 0) goto L61;
        if (r15.changed(r28) == false) goto L57;
        int r112 = 131072;
    L58:
        r1 = r1 | r112;
        goto L61
    L57:
        r112 = 65536;
        goto L58
    L42:
        if ((r31 & 24576) != 0) goto L48;
        r9 = r27;
        if (r15.changed(r9) == false) goto L46;
        int r113 = 16384;
    L47:
        r1 = r1 | r113;
        goto L49
    L46:
        r113 = 8192;
        goto L47
    L31:
        if ((r31 & 3072) != 0) goto L37;
        r6 = r26;
        if (r15.changed(r6) == false) goto L35;
        int r33 = 2048;
    L36:
        r1 = r1 | r33;
        goto L38
    L35:
        r33 = 1024;
        goto L36
    L20:
        if ((r31 & 384) != 0) goto L26;
        r4 = r25;
        if (r15.changed(r4) == false) goto L24;
        int r34 = 256;
    L25:
        r1 = r1 | r34;
        goto L27
    L24:
        r34 = 128;
        goto L25
    L6:
        if ((r31 & 48) == 0) goto L8;
        r1 = r31;
        goto L16
    L8:
        if ((r31 & 64) != 0) goto L10;
        boolean r2 = r15.changed(r24);
    L11:
        if (r2 == false) goto L13;
        int r35 = 32;
    L14:
        r1 = r35 | r31;
        goto L16
    L13:
        r35 = 16;
        goto L14
    L10:
        r2 = r15.changedInstance(r24);
        goto L11
    }

    public static final <T> void AnimatedVisibility(final Transition<T> r21, final Function1<? super T, Boolean> r22, Modifier r23, EnterTransition r24, ExitTransition r25, final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r26, Composer r27, final int r28, final int r29) {
        Composer r14 = r27.startRestartGroup(-1699747442);
        ComposerKt.sourceInformation(r14, "C(AnimatedVisibility)P(4,3,1,2)593@34536L79:AnimatedVisibility.kt#xbi5r1");
        if ((r29 & Integer.MIN_VALUE) == 0) goto L5;
        int r1 = r28 | 6;
        Transition<T> r8 = r21;
    L14:
        if ((r29 & 1) == 0) goto L16;
        r1 = r1 | 48;
        Function1<? super T, Boolean> r9 = r22;
    L23:
        int r2 = r29 & 2;
        if (r2 == 0) goto L27;
        r1 = r1 | 384;
    L33:
        final Modifier r3 = r23;
    L34:
        int r4 = r29 & 4;
        if (r4 == 0) goto L38;
        r1 = r1 | 3072;
    L44:
        EnterTransition r5 = r24;
    L45:
        int r6 = r29 & 8;
        if (r6 == 0) goto L49;
        r1 = r1 | 24576;
    L57:
        if ((r29 & 16) == 0) goto L59;
        r1 = r1 | 196608;
        Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r13 = r26;
    L67:
        if ((74899 & r1) == 74898) goto L69;
        boolean r11 = true;
    L71:
        if (r14.shouldExecute(r11, r1 & 1) == false) goto L89;
        if (r2 == 0) goto L74;
        Modifier r10 = (Modifier) Modifier.Companion;
    L76:
        if (r4 == 0) goto L78;
        EnterTransition r7 = EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null).plus(EnterExitTransitionKt.expandIn$default(null, null, false, null, 15, null));
    L79:
        if (r6 == 0) goto L81;
        ExitTransition r12 = EnterExitTransitionKt.shrinkOut$default(null, null, false, null, 15, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null));
    L83:
        if (ComposerKt.isTraceInProgress() == false) goto L85;
        ComposerKt.traceEventStart(-1699747442, r1, -1, "androidx.compose.animation.AnimatedVisibility (AnimatedVisibility.kt:593)");
    L85:
        EnterTransition r15 = r7;
        AnimatedVisibilityImpl(r8, r9, r10, r15, r12, r13, r14, r1 & 524286);
        if (ComposerKt.isTraceInProgress() == false) goto L88;
        ComposerKt.traceEventEnd();
    L88:
        r3 = r10;
        final EnterTransition r16 = r15;
        final ExitTransition r17 = r12;
    L90:
        ScopeUpdateScope r18 = r14.endRestartGroup();
        if (r18 == null) goto L94;
        r18.updateScope(new AnonymousClass13(r21, r22, r3, r16, r17, r26, r28, r29));
        return;
    L94:
        return;
    L81:
        r12 = r25;
        goto L83
    L78:
        r7 = r5;
        goto L79
    L74:
        r10 = r3;
        goto L76
    L89:
        r14.skipToGroupEnd();
        r16 = r5;
        r17 = r25;
        goto L90
    L69:
        r11 = false;
        goto L71
    L59:
        r13 = r26;
        if ((r28 & 196608) != 0) goto L67;
        if (r14.changedInstance(r13) == false) goto L64;
        int r19 = 131072;
    L65:
        r1 = r1 | r19;
        goto L67
    L64:
        r19 = 65536;
        goto L65
    L49:
        if ((r28 & 24576) != 0) goto L57;
        if (r14.changed(r25) == false) goto L53;
        int r110 = 16384;
    L54:
        r1 = r1 | r110;
        goto L57
    L53:
        r110 = 8192;
        goto L54
    L38:
        if ((r28 & 3072) != 0) goto L44;
        r5 = r24;
        if (r14.changed(r5) == false) goto L42;
        int r20 = 2048;
    L43:
        r1 = r1 | r20;
        goto L45
    L42:
        r20 = 1024;
        goto L43
    L27:
        if ((r28 & 384) != 0) goto L33;
        r3 = r23;
        if (r14.changed(r3) == false) goto L31;
        int r30 = 256;
    L32:
        r1 = r1 | r30;
        goto L34
    L31:
        r30 = 128;
        goto L32
    L16:
        r9 = r22;
        if ((r28 & 48) != 0) goto L23;
        if (r14.changedInstance(r9) == false) goto L21;
        int r31 = 32;
    L22:
        r1 = r1 | r31;
        goto L23
    L21:
        r31 = 16;
        goto L22
    L5:
        r8 = r21;
        if ((r28 & 6) == 0) goto L8;
        r1 = r28;
        goto L14
    L8:
        if (r14.changed(r8) == false) goto L10;
        int r32 = 4;
    L11:
        r1 = r32 | r28;
        goto L14
    L10:
        r32 = 2;
        goto L11
    }

    public static final <T> void AnimatedVisibilityImpl(final Transition<T> r17, final Function1<? super T, Boolean> r18, final Modifier r19, final EnterTransition r20, final ExitTransition r21, final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r22, Composer r23, final int r24) {
        Composer r8 = r23.startRestartGroup(1706321816);
        ComposerKt.sourceInformation(r8, "C(AnimatedVisibilityImpl)P(4,5,3,1,2)682@38821L423,694@39319L62,678@38691L724:AnimatedVisibility.kt#xbi5r1");
        if ((r24 & 6) == 0) goto L5;
        int r3 = r24;
    L11:
        if ((r24 & 48) != 0) goto L18;
        if (r8.changedInstance(r18) == false) goto L15;
        int r5 = 32;
    L16:
        r3 = r3 | r5;
        goto L18
    L15:
        r5 = 16;
    L18:
        if ((r24 & 384) != 0) goto L25;
        if (r8.changed(r19) == false) goto L22;
        int r6 = 256;
    L23:
        r3 = r3 | r6;
        goto L25
    L22:
        r6 = 128;
    L25:
        if ((r24 & 3072) != 0) goto L33;
        if (r8.changed(r20) == false) goto L29;
        int r7 = 2048;
    L30:
        r3 = r3 | r7;
        goto L33
    L29:
        r7 = 1024;
    L33:
        if ((r24 & 24576) != 0) goto L39;
        ExitTransition r9 = r21;
        if (r8.changed(r9) == false) goto L37;
        int r10 = 16384;
    L38:
        r3 = r3 | r10;
    L41:
        if ((r24 & 196608) != 0) goto L48;
        if (r8.changedInstance(r22) == false) goto L45;
        int r13 = 131072;
    L46:
        r3 = r3 | r13;
        goto L48
    L45:
        r13 = 65536;
    L48:
        boolean r15 = false;
        if ((74899 & r3) == 74898) goto L51;
        boolean r14 = true;
    L53:
        if (r8.shouldExecute(r14, r3 & 1) == true) goto L55;
        r8.skipToGroupEnd();
    L76:
        ScopeUpdateScope r11 = r8.endRestartGroup();
        if (r11 == null) goto L80;
        r11.updateScope(new AnonymousClass3(r17, r18, r19, r20, r21, r22, r24));
        return;
    L80:
        return;
    L55:
        if (ComposerKt.isTraceInProgress() == false) goto L57;
        ComposerKt.traceEventStart(1706321816, r3, -1, "androidx.compose.animation.AnimatedVisibilityImpl (AnimatedVisibility.kt:677)");
    L57:
        ComposerKt.sourceInformationMarkerStart(r8, -902228929, "CC(remember):AnimatedVisibility.kt#9igjgp");
        int r2 = r3 & 112;
        if (r2 != 32) goto L60;
        boolean r12 = true;
    L61:
        int r16 = r3 & 14;
        if (r16 != 4) goto L64;
        r15 = true;
    L64:
        boolean r4 = r12 | r15;
        Object r25 = r8.rememberedValue();
        if (r4 == false) goto L67;
    L68:
        r25 = (Function3) new AnimatedVisibilityKt$AnimatedVisibilityImpl$1$1(r18, r17);
        r8.updateRememberedValue(r25);
    L69:
        ComposerKt.sourceInformationMarkerEnd(r8);
        Modifier r26 = LayoutModifierKt.layout(r19, (Function3) r25);
        ComposerKt.sourceInformationMarkerStart(r8, -902213354, "CC(remember):AnimatedVisibility.kt#9igjgp");
        AnimatedVisibilityKt$AnimatedVisibilityImpl$2$1 r27 = r8.rememberedValue();
        if (r27 != Composer.Companion.getEmpty()) goto L72;
        r27 = AnimatedVisibilityKt$AnimatedVisibilityImpl$2$1.INSTANCE;
        r8.updateRememberedValue(r27);
    L72:
        ComposerKt.sourceInformationMarkerEnd(r8);
        AnimatedEnterExitImpl(r17, r18, r26, r20, r9, (Function2) r27, null, r22, r8, (((r2 | (196608 | r16)) | (r3 & 7168)) | (57344 & r3)) | ((r3 << 6) & 29360128), 64);
        if (ComposerKt.isTraceInProgress() == false) goto L76;
        ComposerKt.traceEventEnd();
        goto L76
    L67:
        if (r25 != Composer.Companion.getEmpty()) goto L69;
    L60:
        r12 = false;
        goto L61
    L51:
        r14 = false;
        goto L53
    L37:
        r10 = 8192;
        goto L38
    L39:
        r9 = r21;
        goto L41
    L5:
        if (r8.changed(r17) == false) goto L7;
        int r28 = 4;
    L8:
        r3 = r28 | r24;
        goto L11
    L7:
        r28 = 2;
        goto L8
    }

    public static final <T> void AnimatedEnterExitImpl(final Transition<T> r22, final Function1<? super T, Boolean> r23, final Modifier r24, final EnterTransition r25, final ExitTransition r26, final Function2<? super EnterExitState, ? super EnterExitState, Boolean> r27, OnLookaheadMeasured r28, final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> r29, Composer r30, final int r31, final int r32) {
        OnLookaheadMeasured r1 = r28;
        Composer r4 = r30.startRestartGroup(1912839215);
        ComposerKt.sourceInformation(r4, "C(AnimatedEnterExitImpl)P(6,7,3,1,2,5,4):AnimatedVisibility.kt#xbi5r1");
        if ((r32 & 1) == 0) goto L6;
        int r3 = r31 | 6;
    L14:
        if ((r32 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L24:
        if ((r32 & 4) == 0) goto L27;
        r3 = r3 | 384;
    L34:
        if ((r32 & 8) == 0) goto L36;
        r3 = r3 | 3072;
        EnterTransition r13 = r25;
    L44:
        if ((r32 & 16) == 0) goto L46;
        r3 = r3 | 24576;
        ExitTransition r14 = r26;
    L54:
        if ((r32 & 32) == 0) goto L57;
        r3 = r3 | 196608;
    L63:
        int r5 = r32 & 64;
        int r16 = 1572864;
        if (r5 == 0) goto L67;
    L65:
        r3 = r3 | r16;
    L76:
        if ((r32 & 128) == 0) goto L79;
        r3 = r3 | 12582912;
    L85:
        int r15 = r3;
        int r21 = 1;
        if ((4793491 & r15) == 4793490) goto L88;
        boolean r6 = true;
    L90:
        if (r4.shouldExecute(r6, r15 & 1) == false) goto L193;
        if (r5 == 0) goto L93;
        r1 = null;
    L93:
        OnLookaheadMeasured r12 = r1;
        if (ComposerKt.isTraceInProgress() == false) goto L97;
        ComposerKt.traceEventStart(1912839215, r15, -1, "androidx.compose.animation.AnimatedEnterExitImpl (AnimatedVisibility.kt:715)");
    L97:
        if (((Boolean) r23.invoke(r22.getTargetState())).booleanValue() == false) goto L99;
    L106:
        r4.startReplaceGroup(-232323267);
        ComposerKt.sourceInformation(r4, "723@40225L124,727@40392L40,733@40641L529,730@40484L686");
        int r2 = r15 & 14;
        int r7 = r2 | 48;
        ComposerKt.sourceInformationMarkerStart(r4, -539313577, "CC(createChildTransition)N(label,transformToChildState)1768@75281L36,1769@75341L74,1770@75438L39,1771@75489L63:Transition.kt#pdpnli");
        ComposerKt.sourceInformationMarkerStart(r4, 1410703355, "CC(remember):Transition.kt#9igjgp");
        int r8 = r7 & 14;
        if ((r8 ^ 6) <= 4) goto L111;
        if (r4.changed(r22) == false) goto L111;
    L112:
        boolean r9 = true;
    L114:
        Object r10 = r4.rememberedValue();
        if (r9 == false) goto L117;
    L118:
        r10 = r22.getCurrentState();
        r4.updateRememberedValue(r10);
    L119:
        ComposerKt.sourceInformationMarkerEnd(r4);
        if (r22.isSeeking() == false) goto L122;
        r10 = r22.getCurrentState();
    L122:
        r4.startReplaceGroup(1844425648);
        ComposerKt.sourceInformation(r4, "C724@40307L28:AnimatedVisibility.kt#xbi5r1");
        if (ComposerKt.isTraceInProgress() == false) goto L125;
        ComposerKt.traceEventStart(1844425648, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:724)");
    L125:
        int r11 = r15 & 126;
        EnterExitState r17 = targetEnterExit(r22, r23, r10, r4, r11);
        if (ComposerKt.isTraceInProgress() == false) goto L128;
        ComposerKt.traceEventEnd();
    L128:
        r4.endReplaceGroup();
        T r18 = r22.getTargetState();
        r4.startReplaceGroup(1844425648);
        ComposerKt.sourceInformation(r4, "C724@40307L28:AnimatedVisibility.kt#xbi5r1");
        if (ComposerKt.isTraceInProgress() == false) goto L131;
        int r19 = 0;
        ComposerKt.traceEventStart(1844425648, 0, -1, "androidx.compose.animation.AnimatedEnterExitImpl.<anonymous> (AnimatedVisibility.kt:724)");
    L132:
        EnterExitState r20 = targetEnterExit(r22, r23, r18, r4, r11);
        if (ComposerKt.isTraceInProgress() == false) goto L135;
        ComposerKt.traceEventEnd();
    L135:
        r4.endReplaceGroup();
        int r110 = r19;
        Transition r111 = androidx.compose.animation.core.TransitionKt.createChildTransitionInternal(r22, r17, r20, "EnterExitTransition", r4, r8 | 3072);
        ComposerKt.sourceInformationMarkerEnd(r4);
        State r0 = SnapshotStateKt.rememberUpdatedState(r27, r4, (r15 >> 15) & 14);
        Object r33 = r27.invoke(r111.getCurrentState(), r111.getTargetState());
        ComposerKt.sourceInformationMarkerStart(r4, -7480960, "CC(remember):AnimatedVisibility.kt#9igjgp");
        boolean r34 = r4.changed(r111) | r4.changed(r0);
        AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1 r35 = r4.rememberedValue();
        if (r34 == false) goto L138;
    L139:
        r35 = new AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1(r111, r0, null);
        r4.updateRememberedValue(r35);
    L140:
        ComposerKt.sourceInformationMarkerEnd(r4);
        State r36 = SnapshotStateKt.produceState(r33, (Function2) r35, r4, r110);
        if (getExitFinished(r111) == true) goto L143;
    L146:
        r4.startReplaceGroup(-231293261);
        ComposerKt.sourceInformation(r4, "749@41268L69,755@41536L47,769@42351L50,750@41350L1066");
        ComposerKt.sourceInformationMarkerStart(r4, -7461356, "CC(remember):AnimatedVisibility.kt#9igjgp");
        if (r2 != 4) goto L149;
        int r37 = 1;
    L150:
        Object r38 = r4.rememberedValue();
        if (r37 == 0) goto L153;
    L154:
        r38 = new AnimatedVisibilityScopeImpl(r111);
        r4.updateRememberedValue(r38);
    L155:
        AnimatedVisibilityScopeImpl r39 = (AnimatedVisibilityScopeImpl) r38;
        ComposerKt.sourceInformationMarkerEnd(r4);
        int r40 = r15 >> 6;
        final OnLookaheadMeasured r41 = r12;
        Modifier r42 = EnterExitTransitionKt.createModifier(r111, r13, r14, null, "Built-in", r4, ((r40 & 112) | 24576) | (r40 & 896), 4);
        Composer r112 = r4;
        if (r41 == null) goto L171;
        r112.startReplaceGroup(-230873924);
        ComposerKt.sourceInformation(r112, "758@41738L479");
        Modifier r113 = Modifier.Companion;
        ComposerKt.sourceInformationMarkerStart(r112, -7445906, "CC(remember):AnimatedVisibility.kt#9igjgp");
        if ((3670016 & r15) != 1048576) goto L160;
    L165:
        Object r43 = r112.rememberedValue();
        if (r21 == 0) goto L168;
    L169:
        r43 = (Function3) new AnimatedVisibilityKt$AnimatedEnterExitImpl$2$1(r41);
        r112.updateRememberedValue(r43);
    L170:
        ComposerKt.sourceInformationMarkerEnd(r112);
        Modifier r44 = LayoutModifierKt.layout(r113, (Function3) r43);
        r112.endReplaceGroup();
    L172:
        Modifier r45 = r24.then(r42.then(r44));
        ComposerKt.sourceInformationMarkerStart(r112, -7426719, "CC(remember):AnimatedVisibility.kt#9igjgp");
        Object r46 = r112.rememberedValue();
        if (r46 != Composer.Companion.getEmpty()) goto L175;
        r46 = new AnimatedEnterExitMeasurePolicy(r39);
        r112.updateRememberedValue(r46);
    L175:
        ComposerKt.sourceInformationMarkerEnd(r112);
        AnimatedEnterExitMeasurePolicy r47 = (AnimatedEnterExitMeasurePolicy) r46;
        ComposerKt.sourceInformationMarkerStart(r112, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int r48 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(r112, r110));
        CompositionLocalMap r114 = r112.getCurrentCompositionLocalMap();
        Modifier r49 = ComposedModifierKt.materializeModifier(r112, r45);
        Function0 r115 = ComposeUiNode.Companion.getConstructor();
        ComposerKt.sourceInformationMarkerStart(r112, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if ((r112.getApplier() instanceof Applier) == true) goto L178;
        ComposablesKt.invalidApplier();
    L178:
        r112.startReusableNode();
        if (r112.getInserting() == false) goto L181;
        r112.createNode(r115);
    L182:
        Composer r116 = Updater.constructor-impl(r112);
        Updater.set-impl(r116, r47, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(r116, r114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 r50 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (r116.getInserting() == false) goto L185;
    L186:
        r116.updateRememberedValue(Integer.valueOf(r48));
        r116.apply(Integer.valueOf(r48), r50);
    L187:
        Updater.set-impl(r116, r49, ComposeUiNode.Companion.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(r112, -1766274760, "C751@41392L9:AnimatedVisibility.kt#xbi5r1");
        r29.invoke(r39, r112, Integer.valueOf((r15 >> 18) & 112));
        ComposerKt.sourceInformationMarkerEnd(r112);
        r112.endNode();
        ComposerKt.sourceInformationMarkerEnd(r112);
        ComposerKt.sourceInformationMarkerEnd(r112);
        r112.endReplaceGroup();
    L188:
        r112.endReplaceGroup();
    L190:
        if (ComposerKt.isTraceInProgress() == false) goto L192;
        ComposerKt.traceEventEnd();
    L192:
        r1 = r41;
    L194:
        ScopeUpdateScope r117 = r112.endRestartGroup();
        if (r117 == null) goto L198;
        final OnLookaheadMeasured r51 = r1;
        r117.updateScope(new AnonymousClass4(r22, r23, r24, r25, r26, r27, r51, r29, r31, r32));
        return;
    L198:
        return;
    L185:
        if (Intrinsics.areEqual(r116.rememberedValue(), Integer.valueOf(r48)) == true) goto L187;
    L181:
        r112.useNode();
        goto L182
    L168:
        if (r43 != Composer.Companion.getEmpty()) goto L170;
    L160:
        if ((r15 & 2097152) != 0) goto L162;
    L164:
        r21 = r110;
        goto L165
    L162:
        if (r112.changedInstance(r41) == false) goto L164;
    L171:
        r112.startReplaceGroup(-7429769);
        r112.endReplaceGroup();
        r44 = Modifier.Companion;
        goto L172
    L153:
        if (r38 != Composer.Companion.getEmpty()) goto L155;
    L149:
        r37 = r110;
        goto L150
    L143:
        if (AnimatedEnterExitImpl$lambda$11(r36) == false) goto L146;
        r4.startReplaceGroup(-230155437);
        r4.endReplaceGroup();
        r41 = r12;
        r112 = r4;
        goto L188
    L138:
        if (r35 != Composer.Companion.getEmpty()) goto L140;
    L131:
        r19 = 0;
        goto L132
    L117:
        if (r10 != Composer.Companion.getEmpty()) goto L119;
    L111:
        if ((r7 & 6) == 4) goto L112;
        r9 = false;
        goto L114
    L99:
        if (((Boolean) r23.invoke(r22.getCurrentState())).booleanValue() == true) goto L106;
        if (r22.isSeeking() == true) goto L106;
        if (r22.getHasInitialValueAnimations() == true) goto L106;
        r4.startReplaceGroup(-230149485);
        r4.endReplaceGroup();
        r112 = r4;
        r41 = r12;
        goto L190
    L193:
        r112 = r4;
        r112.skipToGroupEnd();
        goto L194
    L88:
        r6 = false;
        goto L90
    L79:
        if ((r31 & 12582912) != 0) goto L85;
        if (r4.changedInstance(r29) == false) goto L83;
        int r118 = 8388608;
    L84:
        r3 = r3 | r118;
        goto L85
    L83:
        r118 = 4194304;
        goto L84
    L67:
        if ((r31 & 1572864) != 0) goto L76;
        if ((r31 & 2097152) != 0) goto L71;
        boolean r119 = r4.changed(r1);
    L72:
        if (r119 == false) goto L74;
        r16 = 1048576;
        goto L65
    L74:
        r16 = 524288;
        goto L65
    L71:
        r119 = r4.changedInstance(r1);
        goto L72
    L57:
        if ((r31 & 196608) != 0) goto L63;
        if (r4.changedInstance(r27) == false) goto L61;
        int r52 = 131072;
    L62:
        r3 = r3 | r52;
        goto L63
    L61:
        r52 = 65536;
        goto L62
    L46:
        r14 = r26;
        if ((r31 & 24576) != 0) goto L54;
        if (r4.changed(r14) == false) goto L51;
        int r53 = 16384;
    L52:
        r3 = r3 | r53;
        goto L54
    L51:
        r53 = 8192;
        goto L52
    L36:
        r13 = r25;
        if ((r31 & 3072) != 0) goto L44;
        if (r4.changed(r13) == false) goto L41;
        int r54 = 2048;
    L42:
        r3 = r3 | r54;
        goto L44
    L41:
        r54 = 1024;
        goto L42
    L27:
        if ((r31 & 384) != 0) goto L34;
        if (r4.changed(r24) == false) goto L31;
        int r55 = 256;
    L32:
        r3 = r3 | r55;
        goto L34
    L31:
        r55 = 128;
        goto L32
    L17:
        if ((r31 & 48) != 0) goto L24;
        if (r4.changedInstance(r23) == false) goto L21;
        int r56 = 32;
    L22:
        r3 = r3 | r56;
        goto L24
    L21:
        r56 = 16;
        goto L22
    L6:
        if ((r31 & 6) == 0) goto L8;
        r3 = r31;
        goto L14
    L8:
        if (r4.changed(r22) == false) goto L10;
        int r57 = 4;
    L11:
        r3 = r57 | r31;
        goto L14
    L10:
        r57 = 2;
        goto L11
    }

    private static final boolean getExitFinished(Transition<EnterExitState> r2) {
        if (r2.getCurrentState() == EnterExitState.PostExit) goto L5;
        return false;
    L5:
        if (r2.getTargetState() != EnterExitState.PostExit) goto L10;
        return true;
    L10:
        return false;
    }

    private static final <T> EnterExitState targetEnterExit(Transition<T> r3, Function1<? super T, Boolean> r4, T r5, Composer r6, int r7) {
        ComposerKt.sourceInformationMarkerStart(r6, 361571134, "C(targetEnterExit)P(1):AnimatedVisibility.kt#xbi5r1");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(361571134, r7, -1, "androidx.compose.animation.targetEnterExit (AnimatedVisibility.kt:833)");
    L5:
        r6.startMovableGroup(-422486105, r3);
        ComposerKt.sourceInformation(r6, "");
        if (r3.isSeeking() == false) goto L14;
        r6.startReplaceGroup(-212146657);
        r6.endReplaceGroup();
        if (((Boolean) r4.invoke(r5)).booleanValue() == false) goto L11;
        EnterExitState r8 = EnterExitState.Visible;
    L28:
        r6.endMovableGroup();
        if (ComposerKt.isTraceInProgress() == false) goto L31;
        ComposerKt.traceEventEnd();
    L31:
        ComposerKt.sourceInformationMarkerEnd(r6);
        return r8;
    L11:
        if (((Boolean) r4.invoke(r3.getCurrentState())).booleanValue() == false) goto L13;
        r8 = EnterExitState.PostExit;
        goto L28
    L13:
        r8 = EnterExitState.PreEnter;
        goto L28
    L14:
        r6.startReplaceGroup(-211872524);
        ComposerKt.sourceInformation(r6, "845@44894L34");
        ComposerKt.sourceInformationMarkerStart(r6, -422476000, "CC(remember):AnimatedVisibility.kt#9igjgp");
        Object r9 = r6.rememberedValue();
        if (r9 != Composer.Companion.getEmpty()) goto L17;
        r9 = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        r6.updateRememberedValue(r9);
    L17:
        MutableState r10 = (MutableState) r9;
        ComposerKt.sourceInformationMarkerEnd(r6);
        if (((Boolean) r4.invoke(r3.getCurrentState())).booleanValue() == false) goto L21;
        r10.setValue(true);
    L21:
        if (((Boolean) r4.invoke(r5)).booleanValue() == false) goto L24;
        r8 = EnterExitState.Visible;
    L27:
        r6.endReplaceGroup();
        goto L28
    L24:
        if (((Boolean) r10.getValue()).booleanValue() == false) goto L26;
        r8 = EnterExitState.PostExit;
        goto L27
    L26:
        r8 = EnterExitState.PreEnter;
        goto L27
    }

    private static final Function2<EnterExitState, EnterExitState, Boolean> AnimatedEnterExitImpl$lambda$9(State<? extends Function2<? super EnterExitState, ? super EnterExitState, Boolean>> r0) {
        return (Function2) r0.getValue();
    }

    private static final boolean AnimatedEnterExitImpl$lambda$11(State<Boolean> r0) {
        return ((Boolean) r0.getValue()).booleanValue();
    }
}
