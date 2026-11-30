package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import android.os.Handler;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.cruise.disneycruise.feature.futurecruise.viewstate.VacationPlanningDeskViewState;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentViewModelCallback;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseLandingUseCasesImpl;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VacationPlanningDeskRefactorViewModel extends AndroidViewModel {
    private FutureCruiseLandingUseCasesImpl futureCruiseLandingUseCases;
    private List<FutureCruiseSection> futureCruiseSections;
    private final MutableLiveData<List<FutureCruiseSection>> futureCruiseVacationPlanningMutableLiveData;
    private boolean loadingTimerFinished;
    private boolean remoteContentLoaded;
    private MutableLiveData<VacationPlanningDeskViewState> vacationPlanningDeskViewStateLiveData;

    public VacationPlanningDeskRefactorViewModel(Application application, FutureCruiseLandingUseCasesImpl futureCruiseLandingUseCases) {
        super(application);
        this.futureCruiseLandingUseCases = futureCruiseLandingUseCases;
        this.futureCruiseVacationPlanningMutableLiveData = new MutableLiveData<>();
        this.vacationPlanningDeskViewStateLiveData = new MutableLiveData<>();
        getLocalFutureCruiseContent(false);
    }

    public void getLocalFutureCruiseContent(final boolean bookingLoading) {
        this.futureCruiseLandingUseCases.getFutureCruiseData(new FutureCruiseContentViewModelCallback() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskRefactorViewModel.1
            @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentViewModelCallback
            public void onSuccess(List<FutureCruiseSection> sections) {
                if (bookingLoading) {
                    VacationPlanningDeskRefactorViewModel.this.remoteContentLoaded = true;
                    VacationPlanningDeskRefactorViewModel.this.futureCruiseSections = sections;
                    VacationPlanningDeskRefactorViewModel.this.validateShouldSendData();
                } else {
                    VacationPlanningDeskRefactorViewModel.this.futureCruiseVacationPlanningMutableLiveData.postValue(sections);
                }
                VacationPlanningDeskRefactorViewModel.this.vacationPlanningDeskViewStateLiveData.postValue(VacationPlanningDeskViewState.Success.INSTANCE);
            }

            @Override // com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentViewModelCallback
            public void onError() {
                VacationPlanningDeskRefactorViewModel.this.vacationPlanningDeskViewStateLiveData.postValue(VacationPlanningDeskViewState.Failure.INSTANCE);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void validateShouldSendData() {
        if (this.loadingTimerFinished && this.remoteContentLoaded) {
            this.futureCruiseVacationPlanningMutableLiveData.postValue(this.futureCruiseSections);
        }
    }

    public void startRemoteFutureCruiseContentState() {
        this.remoteContentLoaded = false;
        this.loadingTimerFinished = false;
        new Handler().postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.viewmodels.VacationPlanningDeskRefactorViewModel$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$startRemoteFutureCruiseContentState$0();
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRemoteFutureCruiseContentState$0() {
        this.loadingTimerFinished = true;
        validateShouldSendData();
    }

    public LiveData<List<FutureCruiseSection>> getFutureCruiseInfo() {
        return this.futureCruiseVacationPlanningMutableLiveData;
    }

    public LiveData<VacationPlanningDeskViewState> getVacationPlanningDeskViewState() {
        return this.vacationPlanningDeskViewStateLiveData;
    }
}
