package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.onboard.feature.dashboard.data.DashboardRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import com.go.disney.disneycruise.util.VersionUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnboardBookablesViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eJ\u0006\u0010\u000f\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/OnboardBookablesViewModel;", "Landroidx/lifecycle/ViewModel;", "dashboardRepository", "Lcom/go/disney/disneycruise/onboard/feature/dashboard/data/DashboardRepository;", "refreshSchedulerLiveData", "Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;", "<init>", "(Lcom/go/disney/disneycruise/onboard/feature/dashboard/data/DashboardRepository;Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;)V", "onboardBookableToggleLiveData", "Landroidx/lifecycle/MediatorLiveData;", "", "onDataRefresh", "", "getOnboardBookableToggleLiveData", "Landroidx/lifecycle/LiveData;", "shouldShowBookablesSection", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OnboardBookablesViewModel extends ViewModel {
    private final DashboardRepository dashboardRepository;
    private final MediatorLiveData<Boolean> onboardBookableToggleLiveData;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;

    public OnboardBookablesViewModel(DashboardRepository dashboardRepository, RefreshSchedulerLiveData refreshSchedulerLiveData) {
        Intrinsics.checkNotNullParameter(dashboardRepository, "dashboardRepository");
        Intrinsics.checkNotNullParameter(refreshSchedulerLiveData, "refreshSchedulerLiveData");
        this.dashboardRepository = dashboardRepository;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.onboardBookableToggleLiveData = mediatorLiveData;
        mediatorLiveData.postValue(Boolean.valueOf(shouldShowBookablesSection()));
        mediatorLiveData.addSource(refreshSchedulerLiveData, new OnboardBookablesViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.viewmodels.OnboardBookablesViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return OnboardBookablesViewModel._init_$lambda$0(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(OnboardBookablesViewModel onboardBookablesViewModel, Boolean bool) {
        onboardBookablesViewModel.onboardBookableToggleLiveData.postValue(Boolean.valueOf(onboardBookablesViewModel.shouldShowBookablesSection()));
        return Unit.INSTANCE;
    }

    public final void onDataRefresh() {
        this.refreshSchedulerLiveData.refreshNow();
    }

    public final LiveData<Boolean> getOnboardBookableToggleLiveData() {
        return this.onboardBookableToggleLiveData;
    }

    public final boolean shouldShowBookablesSection() {
        return this.dashboardRepository.isOnboardBookableToggleEnabled() && VersionUtil.compareVersion("5.53.0", this.dashboardRepository.getOnboardBookableMinVersion()) <= 0;
    }
}
