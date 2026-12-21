package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import apptentive.com.android.util.StringUtilsKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.manager.ResponseListener;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.common.model.MyPlansScreenModel;
import com.go.disney.disneycruise.util.AtHomeStateEngine;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MyPlansEmptyStateViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001cJ\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001eJ\u0006\u0010\"\u001a\u00020\u001cJ\u0006\u0010#\u001a\u00020\u001cJ\u0006\u0010$\u001a\u00020\u001cJ\u0006\u0010%\u001a\u00020\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/MyPlansEmptyStateViewModel;", "Lcom/go/disney/disneycruise/athome/viewmodel/BaseViewModel;", "apiRepo", "Lcom/go/disney/disneycruise/athome/manager/APIRepo;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "voyageShipData", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "<init>", "(Lcom/go/disney/disneycruise/athome/manager/APIRepo;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/cache/VoyageShipData;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;)V", "_myPlansData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/common/model/MyPlansScreenModel;", "myPlansData", "Landroidx/lifecycle/LiveData;", "getMyPlansData", "()Landroidx/lifecycle/LiveData;", "myPlansServiceExecuting", "", "getMyPlansServiceExecuting", "()Z", "setMyPlansServiceExecuting", "(Z)V", "makeMyPlansRequest", "", "getMyPlansUrl", "", "hideLoader", "showError", "msg", "trackMyPlansState", "trackMyPlansTapAddReservation", "trackMyPlansTapSwitchReservation", "trackMyPlansTapFindACruise", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MyPlansEmptyStateViewModel extends BaseViewModel {
    private static final String EMPTY_STRING = "";
    private static final String NO_RESERVATION_MY_PLANS_DEFAULT_URL = "/dclm-reservation-svc/screens/my-plans";
    private static final String NO_RESERVATION_MY_PLANS_URL = "noReservationMyPlans";
    private static final String POST_VOYAGE_MY_PLANS_DEFAULT_URL = "/dclm-reservation-svc/reservations/{confirmationNumber}/screens/my-plans";
    private static final String POST_VOYAGE_MY_PLANS_URL = "postCruiseMyPlans";
    private final MutableLiveData<MyPlansScreenModel> _myPlansData;
    private final APIRepo apiRepo;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeGuestData atHomeGuestData;
    private boolean myPlansServiceExecuting;
    private final VoyageShipData voyageShipData;
    public static final int $stable = 8;

    @Inject
    public MyPlansEmptyStateViewModel(APIRepo aPIRepo, AtHomeAnalytics atHomeAnalytics, VoyageShipData voyageShipData, AtHomeGuestData atHomeGuestData, AtHomeConfigPreference atHomeConfigPreference) {
        Intrinsics.checkNotNullParameter(aPIRepo, "apiRepo");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(voyageShipData, "voyageShipData");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        this.apiRepo = aPIRepo;
        this.atHomeAnalytics = atHomeAnalytics;
        this.voyageShipData = voyageShipData;
        this.atHomeGuestData = atHomeGuestData;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this._myPlansData = new MutableLiveData<>();
    }

    public final LiveData<MyPlansScreenModel> getMyPlansData() {
        return this._myPlansData;
    }

    public final boolean getMyPlansServiceExecuting() {
        return this.myPlansServiceExecuting;
    }

    public final void setMyPlansServiceExecuting(boolean z) {
        this.myPlansServiceExecuting = z;
    }

    public final void makeMyPlansRequest() {
        if (this.myPlansServiceExecuting) {
            return;
        }
        this.progressDialog.postValue(Boolean.TRUE);
        this.myPlansServiceExecuting = true;
        this.apiRepo.getMyPlansScreenData(new ResponseListener<MyPlansScreenModel>() { // from class: com.go.disney.disneycruise.athome.viewmodel.MyPlansEmptyStateViewModel.makeMyPlansRequest.1
            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onSuccess(MyPlansScreenModel myPlansScreenResponse) {
                Intrinsics.checkNotNullParameter(myPlansScreenResponse, "myPlansScreenResponse");
                MyPlansEmptyStateViewModel.this.setMyPlansServiceExecuting(false);
                MyPlansEmptyStateViewModel.this.errorMsg.postValue(null);
                MyPlansEmptyStateViewModel.this._myPlansData.postValue(myPlansScreenResponse);
            }

            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onError(String msg) {
                MyPlansEmptyStateViewModel.this.setMyPlansServiceExecuting(false);
                MyPlansEmptyStateViewModel.this.progressDialog.postValue(Boolean.FALSE);
                MyPlansEmptyStateViewModel.this.errorMsg.postValue(msg);
            }
        }, getMyPlansUrl());
    }

    public final String getMyPlansUrl() {
        if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.NO_RESERVATION) {
            String str = this.atHomeConfigPreference.getFlutterUrls().get(NO_RESERVATION_MY_PLANS_URL);
            return str == null ? NO_RESERVATION_MY_PLANS_DEFAULT_URL : str;
        }
        if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.PAST_RESERVATION) {
            String str2 = this.atHomeConfigPreference.getFlutterUrls().get(POST_VOYAGE_MY_PLANS_URL);
            if (str2 == null) {
                str2 = POST_VOYAGE_MY_PLANS_DEFAULT_URL;
            }
            String str3 = str2;
            String voyageNumber = this.voyageShipData.getVoyageNumber();
            return StringUtilsKt.isNotNullOrEmpty(voyageNumber) ? StringsKt.replace$default(str3, WebConstants.CONFIRMATION_NUMBER_PATH_PLACEHOLDER, voyageNumber, false, 4, (Object) null) : str3;
        }
        AtHomeAnalytics atHomeAnalytics = this.atHomeAnalytics;
        AtHomeStateEngine atHomeStateEngine = this.atHomeGuestData.getAtHomeStateEngine();
        atHomeAnalytics.recordHandledException(new Exception("Unexpected atHomeStateEngineState (" + (atHomeStateEngine != null ? atHomeStateEngine.getState() : null) + ")"));
        return "";
    }

    public final void hideLoader() {
        this.progressDialog.postValue(Boolean.FALSE);
    }

    public final void showError(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.errorMsg.postValue(msg);
    }

    public final void trackMyPlansState() {
        if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.NO_RESERVATION) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.ENTITY_TYPE, "My Plans").trackState(AnalyticsConstants.MY_PLANS_STATE_NO_RESERVATION);
        } else if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.PAST_RESERVATION) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.ENTITY_TYPE, "My Plans").trackState(AnalyticsConstants.MY_PLANS_STATE_POST_VOYAGE);
        }
    }

    public final void trackMyPlansTapAddReservation() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData("link.category=", "My Plans").trackAction("addreservation");
    }

    public final void trackMyPlansTapSwitchReservation() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData("link.category=", "My Plans").trackAction(AnalyticsConstants.ACTION_MY_PLANS_SWITCH_RESERVATION);
    }

    public final void trackMyPlansTapFindACruise() {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData("link.category=", "My Plans").trackAction(AnalyticsConstants.ACTION_MY_PLANS_FIND_A_CRUISE);
    }
}
