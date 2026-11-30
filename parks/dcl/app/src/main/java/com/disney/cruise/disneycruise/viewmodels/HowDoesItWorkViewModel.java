package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.onboard.content.data.local.HowDoesItWorkViewModelCallback;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.onboard.content.domain.HowDoesItWorkUseCasesImpl;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class HowDoesItWorkViewModel extends AndroidViewModel {
    private final MutableLiveData<List<FutureCruiseSection>> futureCruiseHowDoesItWorkMutableLiveData;
    private final HowDoesItWorkUseCasesImpl howDoesItWorkUseCases;

    public HowDoesItWorkViewModel(Application application, HowDoesItWorkUseCasesImpl howDoesItWorkUseCases) {
        super(application);
        this.howDoesItWorkUseCases = howDoesItWorkUseCases;
        this.futureCruiseHowDoesItWorkMutableLiveData = new MutableLiveData<>();
        getLocalHowDoesItWorkContent();
    }

    public void getLocalHowDoesItWorkContent() {
        this.howDoesItWorkUseCases.getHowDoesItWorkData(new HowDoesItWorkViewModelCallback() { // from class: com.disney.cruise.disneycruise.viewmodels.HowDoesItWorkViewModel.1
            @Override // com.go.disney.disneycruise.onboard.content.data.local.HowDoesItWorkViewModelCallback
            public void onError() {
            }

            @Override // com.go.disney.disneycruise.onboard.content.data.local.HowDoesItWorkViewModelCallback
            public void onSuccess(List<FutureCruiseSection> section) {
                HowDoesItWorkViewModel.this.futureCruiseHowDoesItWorkMutableLiveData.postValue(section);
            }
        });
    }

    public LiveData<List<FutureCruiseSection>> getHowDoesItWorkInfo() {
        return this.futureCruiseHowDoesItWorkMutableLiveData;
    }
}
