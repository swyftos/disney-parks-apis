package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.support.dashboard.Action;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1$1$recommendedACards$1 extends FunctionReferenceImpl implements Function1<Action.DeepLink, Unit> {
    RecommenderGenieNextPlanDashboardProviderImpl$getRecommendedActivitiesList$recommendedActivities$1$1$recommendedACards$1(Object obj) {
        super(1, obj, OldOnboardingViewModel.class, "rATap", "rATap(Lcom/disney/wdpro/support/dashboard/Action$DeepLink;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Action.DeepLink) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Action.DeepLink deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "p0");
        ((OldOnboardingViewModel) ((CallableReference) this).receiver).rATap(deepLink);
    }
}
