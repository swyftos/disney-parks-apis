package com.disney.cruise.disneycruise.repositories;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.disney.cruise.disneycruise.model.AuthenticationErrorType;
import com.disney.cruise.disneycruise.repositories.sources.AuthenticationRemoteDataSource;
import com.disney.cruise.disneycruise.utils.Utils;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.model.AuthenticationInfo;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.model.ReservationInfo;
import com.go.disney.disneycruise.onboard.remote.DclApiCallback;
import com.go.disney.disneycruise.vo.Resource;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import javax.inject.Inject;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class AuthenticationRepository {
    private final AuthenticationRemoteDataSource authenticationRemoteDataSource;
    private final GuestData guestData;
    private MyAccountAnalytics myAccountAnalytics;
    private final OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper;

    @Inject
    public AuthenticationRepository(GuestData guestData, AuthenticationRemoteDataSource authenticationRemoteDataSource, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper, OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper) {
        this.guestData = guestData;
        this.authenticationRemoteDataSource = authenticationRemoteDataSource;
        this.onBoardMetricsAnalyticsHelper = onBoardMetricsAnalyticsHelper;
        this.myAccountAnalytics = new MyAccountAnalytics(dclOnBoardAnalyticsHelper);
    }

    public LiveData<Resource<Object>> login(final ReservationInfo reservationInfo) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Resource.loading((Object) null));
        this.authenticationRemoteDataSource.login(reservationInfo, new DclApiCallback<AuthenticationInfo>() { // from class: com.disney.cruise.disneycruise.repositories.AuthenticationRepository.1
            public void onResponseSuccess(AuthenticationInfo authenticationInfo, boolean fromCache) {
                AuthenticationRepository.this.guestData.setAuthenticationInfo(reservationInfo.getFirstName(), reservationInfo.getLastName(), authenticationInfo);
                AuthenticationRepository.this.onBoardMetricsAnalyticsHelper.setGuestDataAttrs(AuthenticationRepository.this.guestData);
                AuthenticationRepository.this.myAccountAnalytics.setCastawayId(AuthenticationRepository.this.guestData.getCastawayId());
                AuthenticationRepository.this.myAccountAnalytics.trackLinkStateroomLinkedLoad();
                AuthenticationRepository.this.myAccountAnalytics.trackLinkReservationConfirmationState();
                mutableLiveData.setValue(Resource.success((Object) null));
            }

            public void onResponseError(int errorCode, ResponseBody responseBody) {
                if (errorCode == 403 && AuthenticationRepository.this.authenticationError(responseBody).equals(Utils.MINOR_FORBIDDEN)) {
                    mutableLiveData.setValue(Resource.error(Utils.MINOR_FORBIDDEN, Integer.valueOf(errorCode)));
                } else {
                    mutableLiveData.setValue(Resource.error((String) null, Integer.valueOf(errorCode)));
                }
            }

            public void onFailure(Throwable e) {
                mutableLiveData.setValue(Resource.error((String) null, 0));
            }
        });
        return mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String authenticationError(ResponseBody response) {
        try {
            AuthenticationErrorType.PrimaryError primaryError = (AuthenticationErrorType.PrimaryError) GsonInstrumentation.fromJson(new Gson(), response.charStream(), AuthenticationErrorType.PrimaryError.class);
            if (primaryError != null && primaryError.getErrors() != null && primaryError.getErrors().size() > 0) {
                for (AuthenticationErrorType.MinorError minorError : primaryError.getErrors()) {
                    if (minorError.getErrorCode() != null && minorError.getErrorCode().equals(Utils.MINOR_FORBIDDEN)) {
                        return minorError.getErrorCode();
                    }
                }
                return "";
            }
            return "";
        } catch (JsonParseException unused) {
            return "";
        }
    }
}
