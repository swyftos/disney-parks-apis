package com.disney.wdpro.recommender.core;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.r0;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalBaseFragment;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.fragments.PrePlanningFragment;
import com.disney.wdpro.recommender.core.interfaces.ActivityActions;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.google.common.base.s;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 W2\u00020\u0001:\u0001WB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010%\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0004¢\u0006\u0004\b%\u0010&J9\u0010)\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0004¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0003J\u0019\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010G\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010N\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR \u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00150T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006X"}, d2 = {"Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalBaseFragment;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function0;", "action", "executeSecureBinding", "(Lkotlin/jvm/functions/Function0;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "listener", "", "enableRetry", "isTransactional", "showGenericErrorBanner", "(Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;ZZ)V", "errorMessage", "errorTitle", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;ZZ)V", "hideFragment", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "getEntryPoint", "(Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "getAnalyticsUtils", "()Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "setAnalyticsUtils", "(Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;)V", "Lcom/disney/wdpro/recommender/core/interfaces/ActivityActions;", "activityActions", "Lcom/disney/wdpro/recommender/core/interfaces/ActivityActions;", "getActivityActions", "()Lcom/disney/wdpro/recommender/core/interfaces/ActivityActions;", "setActivityActions", "(Lcom/disney/wdpro/recommender/core/interfaces/ActivityActions;)V", "Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "prePlanningFragment", "Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "getPrePlanningFragment", "()Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "setPrePlanningFragment", "(Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;)V", "Landroidx/lifecycle/r0;", "secureBinding", "Landroidx/lifecycle/r0;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class RecommenderBaseFragment extends DaggerOptionalBaseFragment {

    @NotNull
    private static final String ERROR_BANNER_TAG = "BannerAlertDialog";

    @Nullable
    private ActivityActions activityActions;

    @Inject
    public AnalyticsUtils analyticsUtils;

    @Inject
    public DestinationCode destinationCode;

    @Nullable
    private PrePlanningFragment prePlanningFragment;

    @Inject
    public RecommenderThemer recommenderThemer;

    @NotNull
    private final r0<Function0<Unit>> secureBinding = new r0<>();
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    protected final void executeSecureBinding(@NotNull Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.secureBinding.postValue(action);
    }

    @Nullable
    public final ActivityActions getActivityActions() {
        return this.activityActions;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final AnalyticsUtils getAnalyticsUtils() {
        AnalyticsUtils analyticsUtils = this.analyticsUtils;
        if (analyticsUtils != null) {
            return analyticsUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtils");
        return null;
    }

    @NotNull
    public final DestinationCode getDestinationCode() {
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode != null) {
            return destinationCode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destinationCode");
        return null;
    }

    @NotNull
    public RecommenderEntryPoint getEntryPoint(@Nullable OldOnboardingViewModel viewModel) {
        String string;
        r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        RecommenderEntryPoint recommenderEntryPoint;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(RecommenderConstants.ENTRY_POINT)) == null) {
            string = (viewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = viewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null || (recommenderEntryPoint = (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) == null) ? null : recommenderEntryPoint.toString();
        }
        if (string == null) {
            string = RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.toString();
        }
        return RecommenderEntryPoint.valueOf(string);
    }

    @Nullable
    public final PrePlanningFragment getPrePlanningFragment() {
        return this.prePlanningFragment;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public void hideFragment() {
    }

    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        provider.getRecommenderComponent().inject(this);
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (getActivity() instanceof ActivityActions) {
            ActivityActions activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.interfaces.ActivityActions");
            this.activityActions = activity;
        }
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        inject((RecommenderComponentProvider) applicationContext);
        super/*com.disney.wdpro.commons.f*/.onAttach(context);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_base, container, false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        this.secureBinding.observe(getViewLifecycleOwner(), new RecommenderBaseFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.a
            public final Object invoke(Object obj) {
                return RecommenderBaseFragment.onViewCreated$lambda$0((Function0) obj);
            }
        }));
    }

    public final void setActivityActions(@Nullable ActivityActions activityActions) {
        this.activityActions = activityActions;
    }

    public final void setAnalyticsUtils(@NotNull AnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(analyticsUtils, "<set-?>");
        this.analyticsUtils = analyticsUtils;
    }

    public final void setDestinationCode(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "<set-?>");
        this.destinationCode = destinationCode;
    }

    public final void setPrePlanningFragment(@Nullable PrePlanningFragment prePlanningFragment) {
        this.prePlanningFragment = prePlanningFragment;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    protected final void showErrorBanner(@NotNull String errorMessage, @NotNull String errorTitle, @Nullable ErrorBannerFragment.d listener, boolean enableRetry, boolean isTransactional) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        s.u(errorMessage, "Error: banner message must not be null.", new Object[0]);
        FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.o0(ERROR_BANNER_TAG) == null) {
            c.e();
            c.b bVar = new c.b(errorMessage, ERROR_BANNER_TAG, getActivity());
            if (listener != null) {
                bVar.c(listener);
            }
            if (!TextUtils.isEmpty(errorTitle)) {
                bVar.C(errorTitle);
            }
            if (enableRetry) {
                bVar.B();
            } else if (isTransactional) {
                bVar.z();
            }
            bVar.y();
        }
    }

    protected final void showGenericErrorBanner(@Nullable ErrorBannerFragment.d listener, boolean enableRetry, boolean isTransactional) {
        showErrorBanner(getRecommenderThemer().getString(MerlinStringType.ErrorBannersGenericErrorMessage), getRecommenderThemer().getString(MerlinStringType.ErrorBannersGenericErrorTitle), listener, enableRetry, isTransactional);
    }
}
