package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.manager.ResponseListener;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.util.AtHomeUrlsProvider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class EdocsViewModel extends BaseViewModel {
    private APIRepo apiRepo;
    private MutableLiveData<String> passportToken = new MutableLiveData<>();
    private final AtHomeUrlsProvider urlsProvider;

    public EdocsViewModel(APIRepo repo, AtHomeUrlsProvider urlsProvider) {
        this.apiRepo = repo;
        this.urlsProvider = urlsProvider;
    }

    public void makePassportTokenCall(String swidId, String confirmationNo) {
        getProgressDialog().postValue(Boolean.TRUE);
        this.apiRepo.getPassportToken(new PassportTokenListener(), swidId, confirmationNo);
    }

    private class PassportTokenListener implements ResponseListener<String> {
        private PassportTokenListener() {
        }

        @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
        public void onSuccess(String token) {
            EdocsViewModel.this.getProgressDialog().postValue(Boolean.FALSE);
            EdocsViewModel.this.passportToken.postValue(token);
        }

        @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
        public void onError(String msg) {
            EdocsViewModel.this.getProgressDialog().postValue(Boolean.FALSE);
            EdocsViewModel.this.getErrorMsg().postValue(msg);
        }
    }

    public MutableLiveData<String> getPassportToken() {
        return this.passportToken;
    }

    public String getOLCIDomainName(Settings settings) {
        return this.urlsProvider.getOLCIUrl(settings.getEnvironmentName());
    }
}
