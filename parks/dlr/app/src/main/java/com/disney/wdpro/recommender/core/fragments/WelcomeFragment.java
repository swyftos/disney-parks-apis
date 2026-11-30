package com.disney.wdpro.recommender.core.fragments;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.CreatePartyAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.WelcomeAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.interfaces.ActivityActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.themer.MerlinBooleanType;
import com.disney.wdpro.recommender.core.themer.MerlinFloatType;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.core.viewmodels.event.Event;
import com.disney.wdpro.recommender.core.viewmodels.event.GetDateAndParkAttempt;
import com.disney.wdpro.recommender.core.viewmodels.event.OnboardingFlowV3Attempt;
import com.disney.wdpro.recommender.databinding.FragmentWelcomeBinding;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.ViewUtils;
import com.disney.wdpro.recommender.ui.lottie.LampState;
import com.disney.wdpro.recommender.ui.lottie.OnLampStateChangeListener;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 q2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001qB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0006J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0006J\r\u0010(\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0006J\r\u0010,\u001a\u00020\u0007¢\u0006\u0004\b,\u0010\u0006J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b5\u00104R(\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b7\u00108\u0012\u0004\b=\u0010\u0006\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010]\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010\u0011\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010^R\u0016\u0010_\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010^R(\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00070d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001b\u0010p\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o¨\u0006r"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/WelcomeFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "Lcom/disney/wdpro/recommender/ui/lottie/OnLampStateChangeListener;", "<init>", "()V", "", "specialGoodness", "updatePausedButtonState", "navigateAway", "", "hasSeenWelcomePage", "()Z", "showSelectDateAndParkPage", "showCreatePartyPage", "setupViewObserving", "checkOnboardingFlow", "loadDateAndPark", "loadLinkedGuests", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "onCurrentPageActivate", "onCurrentPageDeactivate", "showFragment", "hideFragment", "onStart", "onResume", "retryLoadDateAndPark", "Lcom/disney/wdpro/recommender/ui/lottie/LampState;", "state", "onStateChanged", "(Lcom/disney/wdpro/recommender/ui/lottie/LampState;)V", "", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/WelcomeAnalytics;", "welcomeAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/WelcomeAnalytics;", "getWelcomeAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/WelcomeAnalytics;", "setWelcomeAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/WelcomeAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;", "createPartyAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;", "getCreatePartyAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;", "setCreatePartyAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "waitingForResponse", "Z", "isPaused", "", "startTime", "Ljava/lang/Long;", "continueIfAuthenticated", "Lkotlin/Function0;", "primaryAction", "Lkotlin/jvm/functions/Function0;", "getPrimaryAction", "()Lkotlin/jvm/functions/Function0;", "setPrimaryAction", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/recommender/databinding/FragmentWelcomeBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentWelcomeBinding;", "binding", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWelcomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WelcomeFragment.kt\ncom/disney/wdpro/recommender/core/fragments/WelcomeFragment\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,484:1\n28#2,12:485\n28#2,12:497\n*S KotlinDebug\n*F\n+ 1 WelcomeFragment.kt\ncom/disney/wdpro/recommender/core/fragments/WelcomeFragment\n*L\n248#1:485,12\n257#1:497,12\n*E\n"})
public final class WelcomeFragment extends RecommenderBaseFragment implements ErrorBannerFragment.d, ViewPageActions, OnLampStateChangeListener {
    public static final long LOGIN_CHECK_DELAY = 750;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, WelcomeFragment$binding$2.INSTANCE);
    private boolean checkOnboardingFlow;
    private boolean continueIfAuthenticated;

    @Inject
    public CreatePartyAnalytics createPartyAnalytics;
    private boolean isPaused;

    @Inject
    public PicassoUtils picassoUtils;
    public Function0<Unit> primaryAction;

    @Inject
    public SharedPreferences sharedPreferences;

    @Nullable
    private Long startTime;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    private boolean waitingForResponse;

    @Inject
    public WelcomeAnalytics welcomeAnalytics;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(WelcomeFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentWelcomeBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/WelcomeFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/WelcomeFragment;", "args", "Landroid/os/Bundle;", "LOGIN_CHECK_DELAY", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ WelcomeFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final WelcomeFragment newInstance(@Nullable Bundle args) {
            WelcomeFragment welcomeFragment = new WelcomeFragment();
            welcomeFragment.setArguments(args);
            return welcomeFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LampState.values().length];
            try {
                iArr[LampState.OTHER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LampState.OUTRO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.WelcomeFragment$onStart$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.WelcomeFragment$onStart$1", f = "WelcomeFragment.kt", i = {}, l = {307}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayInMs;
        int label;
        final /* synthetic */ WelcomeFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j, WelcomeFragment welcomeFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$delayInMs = j;
            this.this$0 = welcomeFragment;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$delayInMs, this.this$0, continuation);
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
            View view = this.this$0.getBinding().welcomeGenieLamp;
            Intrinsics.checkNotNullExpressionValue(view, "welcomeGenieLamp");
            ViewUtils.accessibilityFocus(view);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void checkOnboardingFlow() {
        View view;
        if (hasSeenWelcomePage() && (view = getView()) != null) {
            view.setVisibility(8);
        }
        setPrimaryAction(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.r3
            public final Object invoke() {
                return WelcomeFragment.checkOnboardingFlow$lambda$0(this.a);
            }
        });
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.checkOnboardingFlow$recommender_lib_release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkOnboardingFlow$lambda$0(WelcomeFragment welcomeFragment) {
        welcomeFragment.showSelectDateAndParkPage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentWelcomeBinding getBinding() {
        return (FragmentWelcomeBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    public static /* synthetic */ void getSharedPreferences$annotations() {
    }

    private final boolean hasSeenWelcomePage() {
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            return prePlanningFragment.getHasSeenWelcomePage();
        }
        return false;
    }

    private final void loadDateAndPark() {
        this.waitingForResponse = true;
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showLoader(getRecommenderThemer().getString(MerlinStringType.DateParkLoadingDescription));
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.getDateAndPark$recommender_lib_release();
        }
    }

    private final void loadLinkedGuests() {
        this.waitingForResponse = true;
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showLoader(getRecommenderThemer().getString(MerlinStringType.CreatePartyLoadingDescription));
        }
        CreatePartyAnalytics createPartyAnalytics = getCreatePartyAnalytics();
        String simpleName = WelcomeFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        createPartyAnalytics.trackLoadingGuests(simpleName);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.getLinkedGuests$recommender_lib_release();
        }
    }

    private final void navigateAway() {
        PrePlanningFragment prePlanningFragment;
        PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
        if ((prePlanningFragment2 == null || !prePlanningFragment2.isDownForMaintenance()) && (prePlanningFragment = getPrePlanningFragment()) != null) {
            prePlanningFragment.fadeOut(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.q3
                public final Object invoke() {
                    return WelcomeFragment.navigateAway$lambda$0(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateAway$lambda$0(WelcomeFragment welcomeFragment) {
        if (welcomeFragment.isPaused) {
            welcomeFragment.getPrimaryAction().invoke();
        } else {
            PrePlanningFragment prePlanningFragment = welcomeFragment.getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.playOutro(welcomeFragment);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onResume$lambda$0(WelcomeFragment welcomeFragment) {
        if (welcomeFragment.hasSeenWelcomePage()) {
            if (((com.disney.wdpro.commons.f) welcomeFragment).authenticationManager.isUserAuthenticated()) {
                welcomeFragment.getPrimaryAction().invoke();
            } else {
                welcomeFragment.continueIfAuthenticated = true;
                ActivityActions activity = welcomeFragment.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.interfaces.ActivityActions");
                activity.getBaseNavigator().o(LightBoxNavigationEntry.Companion.getBuilderForSignIn(welcomeFragment).build());
            }
        }
        if (welcomeFragment.continueIfAuthenticated && ((com.disney.wdpro.commons.f) welcomeFragment).authenticationManager.isUserAuthenticated()) {
            welcomeFragment.continueIfAuthenticated = false;
            if (welcomeFragment.hasSeenWelcomePage()) {
                welcomeFragment.getPrimaryAction().invoke();
            } else {
                welcomeFragment.navigateAway();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(WelcomeFragment welcomeFragment, View view) {
        welcomeFragment.getWelcomeAnalytics().trackWelcomeBuildItinerary();
        if (((com.disney.wdpro.commons.f) welcomeFragment).authenticationManager.isUserAuthenticated()) {
            welcomeFragment.getSharedPreferences().edit().putLong(RecommenderConstants.WELCOME_PAGE_SEEN_TIME, com.disney.wdpro.commons.x.v().getTime()).putString(RecommenderConstants.LAST_USER_ID, ((com.disney.wdpro.commons.f) welcomeFragment).authenticationManager.getUserSwid()).apply();
            welcomeFragment.navigateAway();
            return;
        }
        welcomeFragment.continueIfAuthenticated = true;
        ActivityActions activity = welcomeFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.interfaces.ActivityActions");
        activity.getBaseNavigator().o(LightBoxNavigationEntry.Companion.getBuilderForSignIn(welcomeFragment).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(WelcomeFragment welcomeFragment, View view) {
        com.disney.wdpro.aligator.c baseNavigator;
        welcomeFragment.getWelcomeAnalytics().trackWelcomeSkipToTips();
        welcomeFragment.requireActivity().finish();
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(welcomeFragment.getRecommenderThemer().getString(MerlinStringType.WelcomeTipBoardDeepLink)).k();
        ActivityActions activityActions = welcomeFragment.getActivityActions();
        if (activityActions == null || (baseNavigator = activityActions.getBaseNavigator()) == null) {
            return;
        }
        baseNavigator.o(deepLinkNavigationEntryK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(WelcomeFragment welcomeFragment, View view) {
        welcomeFragment.isPaused = !welcomeFragment.isPaused;
        welcomeFragment.getSharedPreferences().edit().putBoolean(RecommenderConstants.PAUSE_ANIMATION, welcomeFragment.isPaused).apply();
        welcomeFragment.updatePausedButtonState();
        if (welcomeFragment.isPaused) {
            PrePlanningFragment prePlanningFragment = welcomeFragment.getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.pauseCharacter();
                return;
            }
            return;
        }
        PrePlanningFragment prePlanningFragment2 = welcomeFragment.getPrePlanningFragment();
        if (prePlanningFragment2 != null) {
            prePlanningFragment2.playIdle();
        }
    }

    private final void setupViewObserving() {
        androidx.lifecycle.r0<ErrorFragment.ErrorType> r0VarErrorType$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        androidx.lifecycle.m0<Event<GetDateAndParkAttempt>> getDateAndParkAttempt;
        androidx.lifecycle.m0<Event<OnboardingFlowV3Attempt>> onboardingFlowV3Attempt;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) != null) {
            r0VarOnboardingFlowEntryPoint$recommender_lib_release.observe(getViewLifecycleOwner(), new WelcomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.y3
                public final Object invoke(Object obj) {
                    return WelcomeFragment.setupViewObserving$lambda$0(this.a, (RecommenderEntryPoint) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (onboardingFlowV3Attempt = oldOnboardingViewModel2.getOnboardingFlowV3Attempt()) != null) {
            onboardingFlowV3Attempt.observe(getViewLifecycleOwner(), new WelcomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.z3
                public final Object invoke(Object obj) {
                    return WelcomeFragment.setupViewObserving$lambda$1(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 != null && (getDateAndParkAttempt = oldOnboardingViewModel3.getGetDateAndParkAttempt()) != null) {
            getDateAndParkAttempt.observe(getViewLifecycleOwner(), new WelcomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.m3
                public final Object invoke(Object obj) {
                    return WelcomeFragment.setupViewObserving$lambda$2(this.a, (Event) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        if (oldOnboardingViewModel4 != null && (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel4.linkedGuests$recommender_lib_release()) != null) {
            r0VarLinkedGuests$recommender_lib_release.observe(getViewLifecycleOwner(), new WelcomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.n3
                public final Object invoke(Object obj) {
                    return WelcomeFragment.setupViewObserving$lambda$3(this.a, (List) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
        if (oldOnboardingViewModel5 == null || (r0VarErrorType$recommender_lib_release = oldOnboardingViewModel5.errorType$recommender_lib_release()) == null) {
            return;
        }
        r0VarErrorType$recommender_lib_release.observe(getViewLifecycleOwner(), new WelcomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.o3
            public final Object invoke(Object obj) {
                return WelcomeFragment.setupViewObserving$lambda$4(this.a, (ErrorFragment.ErrorType) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$0(final WelcomeFragment welcomeFragment, RecommenderEntryPoint recommenderEntryPoint) {
        Function0<Unit> function0;
        if (recommenderEntryPoint == RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded || recommenderEntryPoint == RecommenderEntryPoint.Onboarding_DayOf_Onboarded || recommenderEntryPoint == RecommenderEntryPoint.Onboarding_PreArrival) {
            function0 = recommenderEntryPoint != RecommenderEntryPoint.Onboarding_PreArrival ? new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.v3
                public final Object invoke() {
                    return WelcomeFragment.setupViewObserving$lambda$0$0(this.a);
                }
            } : new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.w3
                public final Object invoke() {
                    return WelcomeFragment.setupViewObserving$lambda$0$1(this.a);
                }
            };
        } else {
            function0 = new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.x3
                public final Object invoke() {
                    return WelcomeFragment.setupViewObserving$lambda$0$2(this.a);
                }
            };
        }
        welcomeFragment.setPrimaryAction(function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$0$0(WelcomeFragment welcomeFragment) {
        welcomeFragment.checkOnboardingFlow();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$0$1(WelcomeFragment welcomeFragment) {
        welcomeFragment.showSelectDateAndParkPage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$0$2(WelcomeFragment welcomeFragment) {
        welcomeFragment.showCreatePartyPage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$1(WelcomeFragment welcomeFragment, Event event) {
        PrePlanningFragment prePlanningFragment = welcomeFragment.getPrePlanningFragment();
        if (prePlanningFragment != null && prePlanningFragment.isViewPagerOnFragment(welcomeFragment)) {
            OnboardingFlowV3Attempt onboardingFlowV3Attempt = (OnboardingFlowV3Attempt) event.peekContent();
            String error = onboardingFlowV3Attempt.getError();
            if (error == null || error.length() == 0) {
                welcomeFragment.getPrimaryAction().invoke();
            } else {
                onboardingFlowV3Attempt.getError();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$2(WelcomeFragment welcomeFragment, Event event) throws NoWhenBranchMatchedException {
        RecommenderBaseFragment conflictFragment;
        PrePlanningFragment prePlanningFragment;
        RecommenderBaseFragment conflictFragment2;
        if (welcomeFragment.waitingForResponse) {
            welcomeFragment.waitingForResponse = false;
            GetDateAndParkAttempt getDateAndParkAttempt = (GetDateAndParkAttempt) event.peekContent();
            Object[] objArr = (Object[]) getDateAndParkAttempt.getConflicts().getValue();
            if (objArr == null || objArr.length == 0) {
                PrePlanningFragment prePlanningFragment2 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment2 != null) {
                    prePlanningFragment2.hideLoader();
                }
                PrePlanningFragment prePlanningFragment3 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment3 != null && (conflictFragment = prePlanningFragment3.getConflictFragment()) != null && conflictFragment.isVisible() && (prePlanningFragment = welcomeFragment.getPrePlanningFragment()) != null && (conflictFragment2 = prePlanningFragment.getConflictFragment()) != null) {
                    conflictFragment2.hideFragment();
                }
                PrePlanningFragment prePlanningFragment4 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment4 != null) {
                    PrePlanningFragment.onContinuePressed$default(prePlanningFragment4, false, 1, null);
                }
            } else if (getDateAndParkAttempt.getConflicts().getValue() != null) {
                View view = welcomeFragment.getView();
                if (view != null) {
                    view.setVisibility(8);
                }
                PrePlanningFragment prePlanningFragment5 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment5 != null) {
                    Object value = getDateAndParkAttempt.getConflicts().getValue();
                    Intrinsics.checkNotNull(value);
                    prePlanningFragment5.conflictsCheck((Conflict[]) value);
                }
            } else {
                View view2 = welcomeFragment.getView();
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                PrePlanningFragment prePlanningFragment6 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment6 != null) {
                    PrePlanningFragment.fadeIn$default(prePlanningFragment6, null, 1, null);
                }
                PrePlanningFragment prePlanningFragment7 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment7 != null) {
                    prePlanningFragment7.hideLoader();
                }
                PrePlanningFragment prePlanningFragment8 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment8 != null) {
                    prePlanningFragment8.showCharacter();
                }
                PrePlanningFragment prePlanningFragment9 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment9 != null) {
                    prePlanningFragment9.playIntro();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$3(WelcomeFragment welcomeFragment, List list) throws NoWhenBranchMatchedException {
        if (welcomeFragment.waitingForResponse) {
            welcomeFragment.waitingForResponse = false;
            if (list == null || (list.isEmpty() && welcomeFragment.getDestinationCode() != DestinationCode.DLR)) {
                View view = welcomeFragment.getView();
                if (view != null) {
                    view.setVisibility(0);
                }
                PrePlanningFragment prePlanningFragment = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment != null) {
                    PrePlanningFragment.fadeIn$default(prePlanningFragment, null, 1, null);
                }
                PrePlanningFragment prePlanningFragment2 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment2 != null) {
                    prePlanningFragment2.hideLoader();
                }
                PrePlanningFragment prePlanningFragment3 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment3 != null) {
                    prePlanningFragment3.showCharacter();
                }
                PrePlanningFragment prePlanningFragment4 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment4 != null) {
                    prePlanningFragment4.playIntro();
                }
                welcomeFragment.showErrorBanner(welcomeFragment.getRecommenderThemer().getString(MerlinStringType.CreatePartyGetLinkedGuestsErrorMessage), welcomeFragment.getRecommenderThemer().getString(MerlinStringType.CreatePartyGetLinkedGuestsErrorTitle), null, false, false);
            } else {
                PrePlanningFragment prePlanningFragment5 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment5 != null) {
                    prePlanningFragment5.hideLoader();
                }
                PrePlanningFragment prePlanningFragment6 = welcomeFragment.getPrePlanningFragment();
                if (prePlanningFragment6 != null) {
                    PrePlanningFragment.onContinuePressed$default(prePlanningFragment6, false, 1, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$4(WelcomeFragment welcomeFragment, ErrorFragment.ErrorType errorType) {
        if (welcomeFragment.waitingForResponse) {
            welcomeFragment.waitingForResponse = false;
            View view = welcomeFragment.getView();
            if (view != null) {
                view.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    private final void showCreatePartyPage() {
        View view;
        if (hasSeenWelcomePage() && (view = getView()) != null) {
            view.setVisibility(8);
        }
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.clearLampStateChangeListener();
        }
        PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
        if (prePlanningFragment2 != null) {
            prePlanningFragment2.hideCharacter();
        }
        loadLinkedGuests();
    }

    private final void showSelectDateAndParkPage() {
        View view;
        if (hasSeenWelcomePage() && (view = getView()) != null) {
            view.setVisibility(8);
        }
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment == null || !prePlanningFragment.isDownForMaintenance()) {
            PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                prePlanningFragment2.clearLampStateChangeListener();
            }
            PrePlanningFragment prePlanningFragment3 = getPrePlanningFragment();
            if (prePlanningFragment3 != null) {
                prePlanningFragment3.hideCharacter();
            }
            loadDateAndPark();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @SuppressLint({"ClickableViewAccessibility"})
    private final void specialGoodness() throws NoWhenBranchMatchedException {
        if (getRecommenderThemer().getBoolean(MerlinBooleanType.WelcomeCharacterEnableSpecial)) {
            final float f = getRecommenderThemer().getFloat(MerlinFloatType.WelcomeCharacterSpecialThreshold);
            getBinding().placeholderAnimationView.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.recommender.core.fragments.l3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return WelcomeFragment.specialGoodness$lambda$0(this.a, f, view, motionEvent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean specialGoodness$lambda$0(WelcomeFragment welcomeFragment, float f, View view, MotionEvent motionEvent) {
        Long l;
        if (motionEvent.getAction() == 0) {
            welcomeFragment.startTime = Long.valueOf(System.currentTimeMillis());
        } else if (motionEvent.getAction() == 1 && (l = welcomeFragment.startTime) != null) {
            if (System.currentTimeMillis() - l.longValue() > ((long) (RecommenderConstants.RECOMMENDATION_VIEW_TYPE * f))) {
                androidx.lifecycle.e0 viewLifecycleOwner = welcomeFragment.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new WelcomeFragment$specialGoodness$1$1$1(f, welcomeFragment, null), 3, (Object) null);
            }
        }
        return true;
    }

    private final void updatePausedButtonState() {
        getBinding().pauseButton.setText(this.isPaused ? getRecommenderThemer().getPeptasiaIcon(MerlinIconType.WelcomeCharacterPauseIcon) : getRecommenderThemer().getPeptasiaIcon(MerlinIconType.WelcomeCharacterPlayIcon));
    }

    @NotNull
    public final CreatePartyAnalytics getCreatePartyAnalytics() {
        CreatePartyAnalytics createPartyAnalytics = this.createPartyAnalytics;
        if (createPartyAnalytics != null) {
            return createPartyAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("createPartyAnalytics");
        return null;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    @NotNull
    public final Function0<Unit> getPrimaryAction() {
        Function0<Unit> function0 = this.primaryAction;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("primaryAction");
        return null;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @NotNull
    public final WelcomeAnalytics getWelcomeAnalytics() {
        WelcomeAnalytics welcomeAnalytics = this.welcomeAnalytics;
        if (welcomeAnalytics != null) {
            return welcomeAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("welcomeAnalytics");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void hideFragment() {
        PrePlanningFragment prePlanningFragment;
        FragmentManager parentFragmentManager;
        if (isHidden() || (prePlanningFragment = getPrePlanningFragment()) == null || (parentFragmentManager = prePlanningFragment.getParentFragmentManager()) == null) {
            return;
        }
        androidx.fragment.app.n0 n0VarR = parentFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
        n0VarR.u(this);
        n0VarR.k();
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(activity, getViewModelFactory()).a(OldOnboardingViewModel.class);
        }
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_welcome, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        if (this.isPaused) {
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.showCharacter();
            }
            PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                prePlanningFragment2.pauseCharacter();
                return;
            }
            return;
        }
        PrePlanningFragment prePlanningFragment3 = getPrePlanningFragment();
        if (prePlanningFragment3 != null) {
            prePlanningFragment3.showCharacter();
        }
        PrePlanningFragment prePlanningFragment4 = getPrePlanningFragment();
        if (prePlanningFragment4 != null) {
            prePlanningFragment4.playIntro();
        }
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
        requireActivity().finish();
    }

    public void onErrorBannerRetry(@Nullable String tag) {
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        navigateAway();
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        if (hasSeenWelcomePage() && ((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated()) {
            getPrimaryAction().invoke();
            return;
        }
        View view = getView();
        if (view != null) {
            ViewUtils.delayOnLifecycle$default(view, 750L, null, new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.p3
                public final Object invoke() {
                    return WelcomeFragment.onResume$lambda$0(this.a);
                }
            }, 2, null);
        }
    }

    public void onStart() {
        if (com.disney.wdpro.support.util.b.r(requireContext()).t()) {
            androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(300L, this, null), 3, (Object) null);
        }
        super/*com.disney.wdpro.commons.f*/.onStart();
    }

    public void onStateChanged(@NotNull LampState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1 || i == 2) {
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.clearLampStateChangeListener();
            }
            getPrimaryAction().invoke();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        PrePlanningFragment prePlanningFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViewObserving();
        getBinding().welcomeHeader.setText(getRecommenderThemer().getString(MerlinStringType.WelcomeHeader));
        getBinding().welcomeDescription.setText(getRecommenderThemer().getString(MerlinStringType.WelcomeDescription));
        getBinding().welcomeBullet1Icon.setText(getRecommenderThemer().getPeptasiaIcon(MerlinIconType.WelcomeBullet1Icon));
        getBinding().welcomeBullet1Description.setText(getRecommenderThemer().getString(MerlinStringType.WelcomeBullet1Description));
        getBinding().welcomeBullet2Icon.setText(getRecommenderThemer().getPeptasiaIcon(MerlinIconType.WelcomeBullet2Icon));
        getBinding().welcomeBullet2Description.setText(getRecommenderThemer().getString(MerlinStringType.WelcomeBullet2Description));
        getBinding().welcomeBullet3Icon.setText(getRecommenderThemer().getPeptasiaIcon(MerlinIconType.WelcomeBullet3Icon));
        getBinding().welcomeBullet3Description.setText(getRecommenderThemer().getString(MerlinStringType.WelcomeBullet3Description));
        getBinding().primaryCtaButton.setText(getRecommenderThemer().getString(MerlinStringType.WelcomeContinueCta));
        getBinding().secondaryCtaButton.setText(getRecommenderThemer().getString(MerlinStringType.WelcomeSkipCta));
        Map<String, ? extends Object> mapMapOf = MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, getRecommenderThemer().getString(MerlinStringType.WelcomeAccessibilityGenieLamp)));
        getBinding().primaryCtaButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.s3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WelcomeFragment.onViewCreated$lambda$0(this.a, view2);
            }
        });
        getBinding().secondaryCtaButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.t3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WelcomeFragment.onViewCreated$lambda$1(this.a, view2);
            }
        });
        this.isPaused = getSharedPreferences().getBoolean(RecommenderConstants.PAUSE_ANIMATION, false);
        updatePausedButtonState();
        if (this.isPaused && (prePlanningFragment = getPrePlanningFragment()) != null) {
            prePlanningFragment.pauseCharacter();
        }
        getBinding().pauseButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.u3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WelcomeFragment.onViewCreated$lambda$2(this.a, view2);
            }
        });
        specialGoodness();
        com.disney.wdpro.support.util.b.z(getBinding().welcomeGenieLamp, new String[]{getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityImage, mapMapOf)});
        com.disney.wdpro.support.util.b.z(getBinding().welcomeHeader, new String[]{getRecommenderThemer().getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.TEXT, getBinding().welcomeHeader.getText())))});
        TextView textView = getBinding().welcomeDescription;
        CharSequence text = getBinding().welcomeDescription.getText();
        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type kotlin.String");
        com.disney.wdpro.support.util.b.z(textView, new String[]{text});
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        MerlinStringType merlinStringType = MerlinStringType.Bullet1Accessibility;
        CharSequence text2 = getBinding().welcomeBullet1Description.getText();
        Intrinsics.checkNotNull(text2, "null cannot be cast to non-null type kotlin.String");
        String string = recommenderThemer.getString(merlinStringType, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.DESCRIPTION, (String) text2)));
        RecommenderThemer recommenderThemer2 = getRecommenderThemer();
        MerlinStringType merlinStringType2 = MerlinStringType.Bullet2Accessibility;
        CharSequence text3 = getBinding().welcomeBullet2Description.getText();
        Intrinsics.checkNotNull(text3, "null cannot be cast to non-null type kotlin.String");
        String string2 = recommenderThemer2.getString(merlinStringType2, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.DESCRIPTION, (String) text3)));
        RecommenderThemer recommenderThemer3 = getRecommenderThemer();
        MerlinStringType merlinStringType3 = MerlinStringType.Bullet3Accessibility;
        CharSequence text4 = getBinding().welcomeBullet3Description.getText();
        Intrinsics.checkNotNull(text4, "null cannot be cast to non-null type kotlin.String");
        String string3 = recommenderThemer3.getString(merlinStringType3, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.DESCRIPTION, (String) text4)));
        com.disney.wdpro.support.util.b.z(getBinding().welcomeBullet1Wrapper, new String[]{string});
        com.disney.wdpro.support.util.b.z(getBinding().welcomeBullet2Wrapper, new String[]{string2});
        com.disney.wdpro.support.util.b.z(getBinding().welcomeBullet3Wrapper, new String[]{string3});
        Button button = getBinding().primaryCtaButton;
        CharSequence text5 = getBinding().primaryCtaButton.getText();
        Intrinsics.checkNotNull(text5, "null cannot be cast to non-null type kotlin.String");
        com.disney.wdpro.support.util.b.z(button, new String[]{text5});
        Button button2 = getBinding().secondaryCtaButton;
        CharSequence text6 = getBinding().secondaryCtaButton.getText();
        Intrinsics.checkNotNull(text6, "null cannot be cast to non-null type kotlin.String");
        com.disney.wdpro.support.util.b.z(button2, new String[]{text6});
        WelcomeAnalytics welcomeAnalytics = getWelcomeAnalytics();
        String simpleName = WelcomeFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        String itineraryAnalyticsEntitlements$recommender_lib_release = oldOnboardingViewModel != null ? oldOnboardingViewModel.getItineraryAnalyticsEntitlements$recommender_lib_release() : null;
        if (itineraryAnalyticsEntitlements$recommender_lib_release == null) {
            itineraryAnalyticsEntitlements$recommender_lib_release = "";
        }
        welcomeAnalytics.trackWelcomeLoaded(simpleName, itineraryAnalyticsEntitlements$recommender_lib_release);
    }

    public final void retryLoadDateAndPark() {
        loadDateAndPark();
    }

    public final void setCreatePartyAnalytics(@NotNull CreatePartyAnalytics createPartyAnalytics) {
        Intrinsics.checkNotNullParameter(createPartyAnalytics, "<set-?>");
        this.createPartyAnalytics = createPartyAnalytics;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setPrimaryAction(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.primaryAction = function0;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void setWelcomeAnalytics(@NotNull WelcomeAnalytics welcomeAnalytics) {
        Intrinsics.checkNotNullParameter(welcomeAnalytics, "<set-?>");
        this.welcomeAnalytics = welcomeAnalytics;
    }

    public final void showFragment() {
        PrePlanningFragment prePlanningFragment;
        FragmentManager parentFragmentManager;
        if (isVisible() || (prePlanningFragment = getPrePlanningFragment()) == null || (parentFragmentManager = prePlanningFragment.getParentFragmentManager()) == null) {
            return;
        }
        androidx.fragment.app.n0 n0VarR = parentFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
        n0VarR.v(R.id.welcome_fragment_container, this);
        n0VarR.k();
    }
}
