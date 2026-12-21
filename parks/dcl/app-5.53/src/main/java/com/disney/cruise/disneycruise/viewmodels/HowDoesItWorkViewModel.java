package com.disney.cruise.disneycruise.viewmodels;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.onboard.content.data.local.HowDoesItWorkViewModelCallback;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.onboard.content.domain.HowDoesItWorkUseCasesImpl;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
            public void onError() {
            }

            public void onSuccess(List<FutureCruiseSection> section) {
                HowDoesItWorkViewModel.this.futureCruiseHowDoesItWorkMutableLiveData.postValue(section);
            }
        });
    }

    public LiveData<List<FutureCruiseSection>> getHowDoesItWorkInfo() {
        return this.futureCruiseHowDoesItWorkMutableLiveData;
    }
}
