package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.SingleLiveEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class BaseViewModel extends ViewModel {
    MutableLiveData<Boolean> progressDialog = new MutableLiveData<>();
    SingleLiveEvent<String> errorMsg = new SingleLiveEvent<>();

    public MutableLiveData<Boolean> getProgressDialog() {
        return this.progressDialog;
    }

    public SingleLiveEvent<String> getErrorMsg() {
        return this.errorMsg;
    }
}
