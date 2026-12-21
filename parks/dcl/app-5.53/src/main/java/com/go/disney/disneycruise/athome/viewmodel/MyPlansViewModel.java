package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.analytics.MyTripMissingDataAnalytics;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.manager.ResponseListener;
import com.go.disney.disneycruise.athome.model.myplans.MyPlans;
import com.go.disney.disneycruise.athome.utils.Constants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class MyPlansViewModel extends BaseViewModel {
    private APIRepo apiRepo;
    private final AppMetricsHelper appMetricsHelper;
    private MutableLiveData<String> cancelActivityResponse;
    private MutableLiveData<MyPlans> myPlansResponse = new MutableLiveData<>();
    public boolean isMyPlansFetchingData = false;

    public MyPlansViewModel(APIRepo apiRepo, AppMetricsHelper appMetricsHelper) {
        this.apiRepo = apiRepo;
        this.appMetricsHelper = appMetricsHelper;
    }

    public void makeMyPlansRequest(String swidId, String confirmationNo) {
        this.progressDialog.setValue(Boolean.TRUE);
        this.isMyPlansFetchingData = true;
        this.apiRepo.getMyPlansData(new MyPlansListener(), swidId, confirmationNo);
    }

    public void makeCancelActivityRequest(String confirmationNo, String eventId) {
        this.progressDialog.setValue(Boolean.TRUE);
        this.apiRepo.cancelActivity(new CancelActivityListener(), confirmationNo, eventId);
    }

    public class MyPlansListener implements ResponseListener<MyPlans> {
        public MyPlansListener() {
        }

        @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
        public void onSuccess(MyPlans myPlans) {
            MyPlansViewModel myPlansViewModel = MyPlansViewModel.this;
            myPlansViewModel.isMyPlansFetchingData = false;
            myPlansViewModel.progressDialog.postValue(Boolean.FALSE);
            if (myPlans != null && myPlans.getDays() != null) {
                MyPlansViewModel.this.myPlansResponse.postValue(myPlans);
                if (MyPlansViewModel.this.appMetricsHelper != null) {
                    new MyTripMissingDataAnalytics(MyPlansViewModel.this.appMetricsHelper).trackMyTrip(myPlans);
                    return;
                }
                return;
            }
            MyPlansViewModel.this.errorMsg.postValue("");
        }

        @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
        public void onError(String msg) {
            MyPlansViewModel myPlansViewModel = MyPlansViewModel.this;
            myPlansViewModel.isMyPlansFetchingData = false;
            myPlansViewModel.progressDialog.postValue(Boolean.FALSE);
            MyPlansViewModel.this.errorMsg.postValue(msg);
        }
    }

    public class CancelActivityListener implements ResponseListener<String> {
        public CancelActivityListener() {
        }

        @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
        public void onSuccess(String s) {
            MyPlansViewModel.this.progressDialog.postValue(Boolean.FALSE);
            MyPlansViewModel.this.cancelActivityResponse.postValue(s);
        }

        @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
        public void onError(String msg) {
            MyPlansViewModel.this.progressDialog.postValue(Boolean.FALSE);
            MyPlansViewModel.this.errorMsg.postValue(Constants.MY_PLAN_CANCEL_ACTIVITY);
        }
    }

    public MutableLiveData<MyPlans> getMyPlans() {
        return this.myPlansResponse;
    }

    public MutableLiveData<String> getCancelActivityResponse() {
        if (this.cancelActivityResponse == null) {
            this.cancelActivityResponse = new MutableLiveData<>();
        }
        return this.cancelActivityResponse;
    }
}
