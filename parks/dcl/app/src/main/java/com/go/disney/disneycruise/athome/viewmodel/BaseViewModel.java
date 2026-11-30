package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.SingleLiveEvent;

/* JADX INFO: loaded from: classes5.dex */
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
