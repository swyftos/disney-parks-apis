package com.disney.wdpro.recommender.core.fragments;

import android.widget.LinearLayout;
import com.disney.wdpro.recommender.services.model.ViewUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.PreferencesFragment$handleContinue$1$1", f = "PreferencesFragment.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class PreferencesFragment$handleContinue$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayInMs;
    int label;
    final /* synthetic */ PreferencesFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreferencesFragment$handleContinue$1$1(long j, PreferencesFragment preferencesFragment, Continuation<? super PreferencesFragment$handleContinue$1$1> continuation) {
        super(2, continuation);
        this.$delayInMs = j;
        this.this$0 = preferencesFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(PreferencesFragment preferencesFragment) {
        LinearLayout linearLayout = preferencesFragment.getBinding().spinnerAnimationView;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "spinnerAnimationView");
        ViewUtils.accessibilityFocus(linearLayout);
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreferencesFragment$handleContinue$1$1(this.$delayInMs, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$delayInMs;
            this.label = 1;
            if (kotlinx.coroutines.z0.b(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final PreferencesFragment preferencesFragment = this.this$0;
        preferencesFragment.executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.k3
            public final Object invoke() {
                return PreferencesFragment$handleContinue$1$1.invokeSuspend$lambda$0(preferencesFragment);
            }
        });
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
