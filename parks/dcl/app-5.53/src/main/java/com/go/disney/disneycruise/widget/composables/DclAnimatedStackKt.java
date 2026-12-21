package com.go.disney.disneycruise.widget.composables;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.IntOffset;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.tagmanager.DataLayer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DclAnimatedStack.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\\\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "visible", "Lkotlin/Function0;", "", "onEnter", "onExit", "Lkotlin/Function1;", "Landroidx/compose/animation/AnimatedVisibilityScope;", "Lkotlin/ExtensionFunctionType;", "content", "DclAnimatedStack", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/animation/EnterTransition;", "enterVerticallyAnimation", "Landroidx/compose/animation/EnterTransition;", "Landroidx/compose/animation/ExitTransition;", "exitVerticallyAnimation", "Landroidx/compose/animation/ExitTransition;", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDclAnimatedStack.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclAnimatedStack.kt\ncom/go/disney/disneycruise/widget/composables/DclAnimatedStackKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,101:1\n1247#2,6:102\n1247#2,6:108\n1247#2,6:115\n1247#2,6:121\n1247#2,6:127\n75#3:114\n64#4,5:133\n*S KotlinDebug\n*F\n+ 1 DclAnimatedStack.kt\ncom/go/disney/disneycruise/widget/composables/DclAnimatedStackKt\n*L\n45#1:102,6\n46#1:108,6\n52#1:115,6\n77#1:121,6\n81#1:127,6\n50#1:114\n67#1:133,5\n*E\n"})
public final class DclAnimatedStackKt {
    private static final EnterTransition enterVerticallyAnimation;
    private static final ExitTransition exitVerticallyAnimation;

    /* JADX INFO: compiled from: DclAnimatedStack.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DclAnimatedStack$lambda$11$lambda$10(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int DclAnimatedStack$lambda$13$lambda$12(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DclAnimatedStack$lambda$14(Modifier modifier, boolean z, Function0 function0, Function0 function1, Function3 function3, int i, int i2, Composer composer, int i3) {
        DclAnimatedStack(modifier, z, function0, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int enterVerticallyAnimation$lambda$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int exitVerticallyAnimation$lambda$1(int i) {
        return i;
    }

    static {
        IntOffset.Companion companion = IntOffset.Companion;
        enterVerticallyAnimation = EnterExitTransitionKt.slideInVertically(AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(companion)), 1, (Object) null), new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return Integer.valueOf(DclAnimatedStackKt.enterVerticallyAnimation$lambda$0(((Integer) obj).intValue()));
            }
        });
        exitVerticallyAnimation = EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.box-impl(VisibilityThresholdsKt.getVisibilityThreshold(companion)), 1, (Object) null), new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return Integer.valueOf(DclAnimatedStackKt.exitVerticallyAnimation$lambda$1(((Integer) obj).intValue()));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018c  */
    /* JADX WARN: Code duplicated, block: B:103:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x0103  */
    /* JADX WARN: Code duplicated, block: B:84:0x011e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0120  */
    /* JADX WARN: Code duplicated, block: B:89:0x0128  */
    /* JADX WARN: Code duplicated, block: B:92:0x0135  */
    /* JADX WARN: Code duplicated, block: B:94:0x013d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0167  */
    public static final void DclAnimatedStack(Modifier modifier, boolean z, Function0<Unit> function0, Function0<Unit> function1, final Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        int i4;
        final Function0<Unit> function2;
        int i5;
        int i6;
        final Function0<Unit> function4;
        int i7;
        int i8;
        final Modifier modifier3;
        final LifecycleOwner lifecycleOwner;
        boolean z3;
        boolean zChangedInstance;
        Object objRememberedValue;
        Object objRememberedValue2;
        Composer.Companion companion;
        Object objRememberedValue3;
        final boolean z4;
        Object objRememberedValue4;
        Object objRememberedValue5;
        final Function0<Unit> function5;
        final Function0<Unit> function6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(function3, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1912032301);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function2 = function0;
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function4 = function1;
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i2 & 16) != 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i3 |= i8;
                    }
                    if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                        if (i9 != 0) {
                            modifier3 = Modifier.Companion;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i10 != 0) {
                            z2 = false;
                        }
                        if (i4 != 0) {
                            composerStartRestartGroup.startReplaceGroup(-446974296);
                            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                                objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function2 = (Function0) objRememberedValue5;
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceGroup(-446973432);
                            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                                objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                            }
                            composerStartRestartGroup.endReplaceGroup();
                            function4 = (Function0) objRememberedValue4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                        }
                        lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                        composerStartRestartGroup.startReplaceGroup(-446968122);
                        if ((i3 & 896) == 256) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                                public final Object invoke(Object obj) {
                                    return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                        TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                        composerStartRestartGroup.startReplaceGroup(-446950868);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        companion = Composer.Companion;
                        if (objRememberedValue2 == companion.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                                public final Object invoke(Object obj) {
                                    return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        EnterTransition enterTransitionSlideInVertically = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default, (Function1) objRememberedValue2);
                        TweenSpec tweenSpecTween$default2 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                        composerStartRestartGroup.startReplaceGroup(-446946612);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == companion.getEmpty()) {
                            objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                                public final Object invoke(Object obj) {
                                    return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        ExitTransition exitTransitionSlideOutVertically = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default2, (Function1) objRememberedValue3);
                        int i11 = ((i3 >> 3) & 14) | 3456;
                        int i12 = i3 << 3;
                        boolean z5 = z2;
                        AnimatedVisibilityKt.AnimatedVisibility(z5, modifier3, enterTransitionSlideInVertically, exitTransitionSlideOutVertically, (String) null, function3, composerStartRestartGroup, i11 | (i12 & 112) | (i12 & 458752), 16);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        z4 = z5;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        z4 = z2;
                    }
                    function5 = function2;
                    function6 = function4;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda5
                            public final Object invoke(Object obj, Object obj2) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$14(modifier3, z4, function5, function6, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                function4 = function1;
                if ((i2 & 16) != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) == 9362) {
                    if (i9 != 0) {
                        modifier3 = Modifier.Companion;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i10 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446974296);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function0) objRememberedValue5;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446973432);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function0) objRememberedValue4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                    }
                    lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                    composerStartRestartGroup.startReplaceGroup(-446968122);
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    TweenSpec tweenSpecTween$default3 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446950868);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    companion = Composer.Companion;
                    if (objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EnterTransition enterTransitionSlideInVertically2 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default3, (Function1) objRememberedValue2);
                    TweenSpec tweenSpecTween$default4 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446946612);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ExitTransition exitTransitionSlideOutVertically2 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default4, (Function1) objRememberedValue3);
                    int i13 = ((i3 >> 3) & 14) | 3456;
                    int i14 = i3 << 3;
                    boolean z6 = z2;
                    AnimatedVisibilityKt.AnimatedVisibility(z6, modifier3, enterTransitionSlideInVertically2, exitTransitionSlideOutVertically2, (String) null, function3, composerStartRestartGroup, i13 | (i14 & 112) | (i14 & 458752), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z6;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.Companion;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i10 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446974296);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function0) objRememberedValue5;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446973432);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function0) objRememberedValue4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                    }
                    lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                    composerStartRestartGroup.startReplaceGroup(-446968122);
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    TweenSpec tweenSpecTween$default5 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446950868);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    companion = Composer.Companion;
                    if (objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EnterTransition enterTransitionSlideInVertically3 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default5, (Function1) objRememberedValue2);
                    TweenSpec tweenSpecTween$default6 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446946612);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ExitTransition exitTransitionSlideOutVertically3 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default6, (Function1) objRememberedValue3);
                    int i15 = ((i3 >> 3) & 14) | 3456;
                    int i16 = i3 << 3;
                    boolean z7 = z2;
                    AnimatedVisibilityKt.AnimatedVisibility(z7, modifier3, enterTransitionSlideInVertically3, exitTransitionSlideOutVertically3, (String) null, function3, composerStartRestartGroup, i15 | (i16 & 112) | (i16 & 458752), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z7;
                }
                function5 = function2;
                function6 = function4;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj, Object obj2) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$14(modifier3, z4, function5, function6, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function2 = function0;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function1;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i2 & 16) != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) == 9362) {
                    if (i9 != 0) {
                        modifier3 = Modifier.Companion;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i10 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446974296);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function0) objRememberedValue5;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446973432);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function0) objRememberedValue4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                    }
                    lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                    composerStartRestartGroup.startReplaceGroup(-446968122);
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    TweenSpec tweenSpecTween$default7 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446950868);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    companion = Composer.Companion;
                    if (objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EnterTransition enterTransitionSlideInVertically4 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default7, (Function1) objRememberedValue2);
                    TweenSpec tweenSpecTween$default8 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446946612);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ExitTransition exitTransitionSlideOutVertically4 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default8, (Function1) objRememberedValue3);
                    int i17 = ((i3 >> 3) & 14) | 3456;
                    int i18 = i3 << 3;
                    boolean z8 = z2;
                    AnimatedVisibilityKt.AnimatedVisibility(z8, modifier3, enterTransitionSlideInVertically4, exitTransitionSlideOutVertically4, (String) null, function3, composerStartRestartGroup, i17 | (i18 & 112) | (i18 & 458752), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z8;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.Companion;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i10 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446974296);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function0) objRememberedValue5;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446973432);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function0) objRememberedValue4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                    }
                    lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                    composerStartRestartGroup.startReplaceGroup(-446968122);
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    TweenSpec tweenSpecTween$default9 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446950868);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    companion = Composer.Companion;
                    if (objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EnterTransition enterTransitionSlideInVertically5 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default9, (Function1) objRememberedValue2);
                    TweenSpec tweenSpecTween$default10 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446946612);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ExitTransition exitTransitionSlideOutVertically5 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default10, (Function1) objRememberedValue3);
                    int i19 = ((i3 >> 3) & 14) | 3456;
                    int i110 = i3 << 3;
                    boolean z9 = z2;
                    AnimatedVisibilityKt.AnimatedVisibility(z9, modifier3, enterTransitionSlideInVertically5, exitTransitionSlideOutVertically5, (String) null, function3, composerStartRestartGroup, i19 | (i110 & 112) | (i110 & 458752), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z9;
                }
                function5 = function2;
                function6 = function4;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj, Object obj2) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$14(modifier3, z4, function5, function6, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function4 = function1;
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) == 9362) {
                if (i9 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i10 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446974296);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function0) objRememberedValue5;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446973432);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function0) objRememberedValue4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                }
                lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                composerStartRestartGroup.startReplaceGroup(-446968122);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                TweenSpec tweenSpecTween$default11 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446950868);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.Companion;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                EnterTransition enterTransitionSlideInVertically6 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default11, (Function1) objRememberedValue2);
                TweenSpec tweenSpecTween$default12 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446946612);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                ExitTransition exitTransitionSlideOutVertically6 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default12, (Function1) objRememberedValue3);
                int i111 = ((i3 >> 3) & 14) | 3456;
                int i112 = i3 << 3;
                boolean z10 = z2;
                AnimatedVisibilityKt.AnimatedVisibility(z10, modifier3, enterTransitionSlideInVertically6, exitTransitionSlideOutVertically6, (String) null, function3, composerStartRestartGroup, i111 | (i112 & 112) | (i112 & 458752), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z10;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i10 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446974296);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function0) objRememberedValue5;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446973432);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function0) objRememberedValue4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                }
                lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                composerStartRestartGroup.startReplaceGroup(-446968122);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                TweenSpec tweenSpecTween$default13 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446950868);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.Companion;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                EnterTransition enterTransitionSlideInVertically7 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default13, (Function1) objRememberedValue2);
                TweenSpec tweenSpecTween$default14 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446946612);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                ExitTransition exitTransitionSlideOutVertically7 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default14, (Function1) objRememberedValue3);
                int i113 = ((i3 >> 3) & 14) | 3456;
                int i114 = i3 << 3;
                boolean z11 = z2;
                AnimatedVisibilityKt.AnimatedVisibility(z11, modifier3, enterTransitionSlideInVertically7, exitTransitionSlideOutVertically7, (String) null, function3, composerStartRestartGroup, i113 | (i114 & 112) | (i114 & 458752), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z11;
            }
            function5 = function2;
            function6 = function4;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj, Object obj2) {
                        return DclAnimatedStackKt.DclAnimatedStack$lambda$14(modifier3, z4, function5, function6, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function2 = function0;
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function1;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i2 & 16) != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) == 9362) {
                    if (i9 != 0) {
                        modifier3 = Modifier.Companion;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i10 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446974296);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function0) objRememberedValue5;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446973432);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function0) objRememberedValue4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                    }
                    lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                    composerStartRestartGroup.startReplaceGroup(-446968122);
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    TweenSpec tweenSpecTween$default15 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446950868);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    companion = Composer.Companion;
                    if (objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EnterTransition enterTransitionSlideInVertically8 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default15, (Function1) objRememberedValue2);
                    TweenSpec tweenSpecTween$default16 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446946612);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ExitTransition exitTransitionSlideOutVertically8 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default16, (Function1) objRememberedValue3);
                    int i115 = ((i3 >> 3) & 14) | 3456;
                    int i116 = i3 << 3;
                    boolean z12 = z2;
                    AnimatedVisibilityKt.AnimatedVisibility(z12, modifier3, enterTransitionSlideInVertically8, exitTransitionSlideOutVertically8, (String) null, function3, composerStartRestartGroup, i115 | (i116 & 112) | (i116 & 458752), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z12;
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.Companion;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i10 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446974296);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function2 = (Function0) objRememberedValue5;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(-446973432);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function4 = (Function0) objRememberedValue4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                    }
                    lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                    composerStartRestartGroup.startReplaceGroup(-446968122);
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    TweenSpec tweenSpecTween$default17 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446950868);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    companion = Composer.Companion;
                    if (objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    EnterTransition enterTransitionSlideInVertically9 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default17, (Function1) objRememberedValue2);
                    TweenSpec tweenSpecTween$default18 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                    composerStartRestartGroup.startReplaceGroup(-446946612);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == companion.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ExitTransition exitTransitionSlideOutVertically9 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default18, (Function1) objRememberedValue3);
                    int i117 = ((i3 >> 3) & 14) | 3456;
                    int i118 = i3 << 3;
                    boolean z13 = z2;
                    AnimatedVisibilityKt.AnimatedVisibility(z13, modifier3, enterTransitionSlideInVertically9, exitTransitionSlideOutVertically9, (String) null, function3, composerStartRestartGroup, i117 | (i118 & 112) | (i118 & 458752), 16);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z13;
                }
                function5 = function2;
                function6 = function4;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj, Object obj2) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$14(modifier3, z4, function5, function6, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function4 = function1;
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) == 9362) {
                if (i9 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i10 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446974296);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function0) objRememberedValue5;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446973432);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function0) objRememberedValue4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                }
                lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                composerStartRestartGroup.startReplaceGroup(-446968122);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                TweenSpec tweenSpecTween$default19 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446950868);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.Companion;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                EnterTransition enterTransitionSlideInVertically10 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default19, (Function1) objRememberedValue2);
                TweenSpec tweenSpecTween$default110 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446946612);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                ExitTransition exitTransitionSlideOutVertically10 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default110, (Function1) objRememberedValue3);
                int i119 = ((i3 >> 3) & 14) | 3456;
                int i1110 = i3 << 3;
                boolean z14 = z2;
                AnimatedVisibilityKt.AnimatedVisibility(z14, modifier3, enterTransitionSlideInVertically10, exitTransitionSlideOutVertically10, (String) null, function3, composerStartRestartGroup, i119 | (i1110 & 112) | (i1110 & 458752), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z14;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i10 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446974296);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function0) objRememberedValue5;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446973432);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function0) objRememberedValue4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                }
                lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                composerStartRestartGroup.startReplaceGroup(-446968122);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                TweenSpec tweenSpecTween$default111 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446950868);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.Companion;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                EnterTransition enterTransitionSlideInVertically11 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default111, (Function1) objRememberedValue2);
                TweenSpec tweenSpecTween$default112 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446946612);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                ExitTransition exitTransitionSlideOutVertically11 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default112, (Function1) objRememberedValue3);
                int i1111 = ((i3 >> 3) & 14) | 3456;
                int i1112 = i3 << 3;
                boolean z15 = z2;
                AnimatedVisibilityKt.AnimatedVisibility(z15, modifier3, enterTransitionSlideInVertically11, exitTransitionSlideOutVertically11, (String) null, function3, composerStartRestartGroup, i1111 | (i1112 & 112) | (i1112 & 458752), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z15;
            }
            function5 = function2;
            function6 = function4;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj, Object obj2) {
                        return DclAnimatedStackKt.DclAnimatedStack$lambda$14(modifier3, z4, function5, function6, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function2 = function0;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function4 = function1;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) == 9362) {
                if (i9 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i10 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446974296);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function0) objRememberedValue5;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446973432);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function0) objRememberedValue4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                }
                lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                composerStartRestartGroup.startReplaceGroup(-446968122);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                TweenSpec tweenSpecTween$default113 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446950868);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.Companion;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                EnterTransition enterTransitionSlideInVertically12 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default113, (Function1) objRememberedValue2);
                TweenSpec tweenSpecTween$default114 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446946612);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                ExitTransition exitTransitionSlideOutVertically12 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default114, (Function1) objRememberedValue3);
                int i1113 = ((i3 >> 3) & 14) | 3456;
                int i1114 = i3 << 3;
                boolean z16 = z2;
                AnimatedVisibilityKt.AnimatedVisibility(z16, modifier3, enterTransitionSlideInVertically12, exitTransitionSlideOutVertically12, (String) null, function3, composerStartRestartGroup, i1113 | (i1114 & 112) | (i1114 & 458752), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z16;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i10 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446974296);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function2 = (Function0) objRememberedValue5;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(-446973432);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function4 = (Function0) objRememberedValue4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
                }
                lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                composerStartRestartGroup.startReplaceGroup(-446968122);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                TweenSpec tweenSpecTween$default115 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446950868);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.Companion;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                EnterTransition enterTransitionSlideInVertically13 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default115, (Function1) objRememberedValue2);
                TweenSpec tweenSpecTween$default116 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
                composerStartRestartGroup.startReplaceGroup(-446946612);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                ExitTransition exitTransitionSlideOutVertically13 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default116, (Function1) objRememberedValue3);
                int i1115 = ((i3 >> 3) & 14) | 3456;
                int i1116 = i3 << 3;
                boolean z17 = z2;
                AnimatedVisibilityKt.AnimatedVisibility(z17, modifier3, enterTransitionSlideInVertically13, exitTransitionSlideOutVertically13, (String) null, function3, composerStartRestartGroup, i1115 | (i1116 & 112) | (i1116 & 458752), 16);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z17;
            }
            function5 = function2;
            function6 = function4;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj, Object obj2) {
                        return DclAnimatedStackKt.DclAnimatedStack$lambda$14(modifier3, z4, function5, function6, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function1;
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((i3 & 9363) == 9362) {
            if (i9 != 0) {
                modifier3 = Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (i10 != 0) {
                z2 = false;
            }
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(-446974296);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                function2 = (Function0) objRememberedValue5;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(-446973432);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                function4 = (Function0) objRememberedValue4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
            }
            lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            composerStartRestartGroup.startReplaceGroup(-446968122);
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            TweenSpec tweenSpecTween$default117 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
            composerStartRestartGroup.startReplaceGroup(-446950868);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            companion = Composer.Companion;
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            EnterTransition enterTransitionSlideInVertically14 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default117, (Function1) objRememberedValue2);
            TweenSpec tweenSpecTween$default118 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
            composerStartRestartGroup.startReplaceGroup(-446946612);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            ExitTransition exitTransitionSlideOutVertically14 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default118, (Function1) objRememberedValue3);
            int i1117 = ((i3 >> 3) & 14) | 3456;
            int i1118 = i3 << 3;
            boolean z18 = z2;
            AnimatedVisibilityKt.AnimatedVisibility(z18, modifier3, enterTransitionSlideInVertically14, exitTransitionSlideOutVertically14, (String) null, function3, composerStartRestartGroup, i1117 | (i1118 & 112) | (i1118 & 458752), 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z18;
        } else {
            if (i9 != 0) {
                modifier3 = Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (i10 != 0) {
                z2 = false;
            }
            if (i4 != 0) {
                composerStartRestartGroup.startReplaceGroup(-446974296);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                function2 = (Function0) objRememberedValue5;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(-446973432);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                function4 = (Function0) objRememberedValue4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1912032301, i3, -1, "com.go.disney.disneycruise.widget.composables.DclAnimatedStack (DclAnimatedStack.kt:47)");
            }
            lifecycleOwner = (LifecycleOwner) composerStartRestartGroup.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            composerStartRestartGroup.startReplaceGroup(-446968122);
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            zChangedInstance = z3 | ((i3 & 7168) == 2048) | composerStartRestartGroup.changedInstance(lifecycleOwner);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8(lifecycleOwner, function2, function4, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            TweenSpec tweenSpecTween$default119 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
            composerStartRestartGroup.startReplaceGroup(-446950868);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            companion = Composer.Companion;
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$11$lambda$10(((Integer) obj).intValue()));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            EnterTransition enterTransitionSlideInVertically15 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default119, (Function1) objRememberedValue2);
            TweenSpec tweenSpecTween$default1110 = AnimationSpecKt.tween$default(500, 0, (Easing) null, 6, (Object) null);
            composerStartRestartGroup.startReplaceGroup(-446946612);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(DclAnimatedStackKt.DclAnimatedStack$lambda$13$lambda$12(((Integer) obj).intValue()));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            ExitTransition exitTransitionSlideOutVertically15 = EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default1110, (Function1) objRememberedValue3);
            int i1119 = ((i3 >> 3) & 14) | 3456;
            int i11110 = i3 << 3;
            boolean z19 = z2;
            AnimatedVisibilityKt.AnimatedVisibility(z19, modifier3, enterTransitionSlideInVertically15, exitTransitionSlideOutVertically15, (String) null, function3, composerStartRestartGroup, i1119 | (i11110 & 112) | (i11110 & 458752), 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z19;
        }
        function5 = function2;
        function6 = function4;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return DclAnimatedStackKt.DclAnimatedStack$lambda$14(modifier3, z4, function5, function6, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult DclAnimatedStack$lambda$9$lambda$8(final LifecycleOwner lifecycleOwner, final Function0 function0, final Function0 function1, DisposableEffectScope disposableEffectScope) {
        Intrinsics.checkNotNullParameter(disposableEffectScope, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$$ExternalSyntheticLambda8
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                DclAnimatedStackKt.DclAnimatedStack$lambda$9$lambda$8$lambda$6(function0, function1, lifecycleOwner2, event);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt$DclAnimatedStack$lambda$9$lambda$8$$inlined$onDispose$1
            public void dispose() {
                lifecycleOwner.getLifecycle().removeObserver(lifecycleEventObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DclAnimatedStack$lambda$9$lambda$8$lambda$6(Function0 function0, Function0 function1, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, DataLayer.EVENT_KEY);
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1) {
            function0.invoke();
        } else {
            if (i != 2) {
                return;
            }
            function1.invoke();
        }
    }
}
