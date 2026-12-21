package com.go.disney.disneycruise.athome.activity;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: UserProfileSlideHost.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\r\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u000fR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/UserProfileSlideHost;", "", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "animateEnter", "", "<init>", "(Landroidx/compose/ui/platform/ComposeView;Z)V", "visibleState", "Landroidx/compose/animation/core/MutableTransitionState;", "onExited", "Ljava/lang/Runnable;", "slideOut", "", "Content", "(Landroidx/compose/runtime/Composer;I)V", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nUserProfileSlideHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserProfileSlideHost.kt\ncom/go/disney/disneycruise/athome/activity/UserProfileSlideHost\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,60:1\n1#2:61\n1247#3,6:62\n1247#3,6:68\n1247#3,6:74\n*S KotlinDebug\n*F\n+ 1 UserProfileSlideHost.kt\ncom/go/disney/disneycruise/athome/activity/UserProfileSlideHost\n*L\n42#1:62,6\n49#1:68,6\n50#1:74,6\n*E\n"})
public final class UserProfileSlideHost {

    @Deprecated
    public static final int SLIDE_DURATION_MILLIS = 300;
    private Runnable onExited;
    private final MutableTransitionState<Boolean> visibleState;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Content$lambda$3$lambda$2(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Content$lambda$5$lambda$4(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$6(UserProfileSlideHost userProfileSlideHost, int i, Composer composer, int i2) {
        userProfileSlideHost.Content(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public UserProfileSlideHost(ComposeView composeView, boolean z) {
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        MutableTransitionState<Boolean> mutableTransitionState = new MutableTransitionState<>(Boolean.valueOf(!z));
        mutableTransitionState.setTargetState(Boolean.TRUE);
        this.visibleState = mutableTransitionState;
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1942940015, true, new Function2<Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.athome.activity.UserProfileSlideHost.1
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1942940015, i, -1, "com.go.disney.disneycruise.athome.activity.UserProfileSlideHost.<anonymous> (UserProfileSlideHost.kt:29)");
                }
                UserProfileSlideHost.this.Content(composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
    }

    public final void slideOut(Runnable onExited) {
        Intrinsics.checkNotNullParameter(onExited, "onExited");
        this.onExited = onExited;
        this.visibleState.setTargetState(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Content(Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-303191278);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-303191278, i2, -1, "com.go.disney.disneycruise.athome.activity.UserProfileSlideHost.Content (UserProfileSlideHost.kt:39)");
            }
            composerStartRestartGroup.startReplaceGroup(2123333183);
            if (!((Boolean) this.visibleState.getTargetState()).booleanValue() && this.visibleState.isIdle()) {
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(2123335750);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new UserProfileSlideHost$Content$1$1(this, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue, composerStartRestartGroup, 6);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableTransitionState<Boolean> mutableTransitionState = this.visibleState;
            TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(SLIDE_DURATION_MILLIS, 0, (Easing) null, 6, (Object) null);
            composerStartRestartGroup.startReplaceGroup(2123342207);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.athome.activity.UserProfileSlideHost$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(UserProfileSlideHost.Content$lambda$3$lambda$2(((Integer) obj).intValue()));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            EnterTransition enterTransitionSlideInHorizontally = EnterExitTransitionKt.slideInHorizontally(tweenSpecTween$default, (Function1) objRememberedValue2);
            TweenSpec tweenSpecTween$default2 = AnimationSpecKt.tween$default(SLIDE_DURATION_MILLIS, 0, (Easing) null, 6, (Object) null);
            composerStartRestartGroup.startReplaceGroup(2123345407);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.athome.activity.UserProfileSlideHost$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(UserProfileSlideHost.Content$lambda$5$lambda$4(((Integer) obj).intValue()));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            AnimatedVisibilityKt.AnimatedVisibility(mutableTransitionState, (Modifier) null, enterTransitionSlideInHorizontally, EnterExitTransitionKt.slideOutHorizontally(tweenSpecTween$default2, (Function1) objRememberedValue3), (String) null, ComposableSingletons$UserProfileSlideHostKt.INSTANCE.m67getLambda1$dcl_athome_release(), composerStartRestartGroup, MutableTransitionState.$stable | 200064, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.athome.activity.UserProfileSlideHost$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return UserProfileSlideHost.Content$lambda$6(this.f$0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: compiled from: UserProfileSlideHost.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/UserProfileSlideHost$Companion;", "", "<init>", "()V", "SLIDE_DURATION_MILLIS", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
