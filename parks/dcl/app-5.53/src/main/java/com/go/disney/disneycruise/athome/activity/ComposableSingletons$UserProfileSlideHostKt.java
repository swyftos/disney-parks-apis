package com.go.disney.disneycruise.athome.activity;

import android.os.Bundle;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.fragment.compose.AndroidFragmentKt;
import androidx.fragment.compose.FragmentStateKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.fragment.UserProfileFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserProfileSlideHost.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ComposableSingletons$UserProfileSlideHostKt {
    public static final ComposableSingletons$UserProfileSlideHostKt INSTANCE = new ComposableSingletons$UserProfileSlideHostKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<AnimatedVisibilityScope, Composer, Integer, Unit> f0lambda1 = ComposableLambdaKt.composableLambdaInstance(212022074, false, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.athome.activity.ComposableSingletons$UserProfileSlideHostKt$lambda-1$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(animatedVisibilityScope, "$this$AnimatedVisibility");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(212022074, i, -1, "com.go.disney.disneycruise.athome.activity.ComposableSingletons$UserProfileSlideHostKt.lambda-1.<anonymous> (UserProfileSlideHost.kt:51)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            composer.startReplaceableGroup(1765406104);
            AndroidFragmentKt.AndroidFragment(UserProfileFragment.class, modifierFillMaxSize$default, FragmentStateKt.rememberFragmentState(composer, 0), Bundle.EMPTY, new Function1<UserProfileFragment, Unit>() { // from class: com.go.disney.disneycruise.athome.activity.ComposableSingletons$UserProfileSlideHostKt$lambda-1$1$invoke$$inlined$AndroidFragment$1
                public final void invoke(UserProfileFragment userProfileFragment) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((UserProfileFragment) obj);
                    return Unit.INSTANCE;
                }
            }, composer, 48, 0);
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$dcl_athome_release, reason: not valid java name */
    public final Function3<AnimatedVisibilityScope, Composer, Integer, Unit> m67getLambda1$dcl_athome_release() {
        return f0lambda1;
    }
}
