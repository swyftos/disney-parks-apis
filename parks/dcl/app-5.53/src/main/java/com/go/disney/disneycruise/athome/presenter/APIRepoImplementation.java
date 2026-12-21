package com.go.disney.disneycruise.athome.presenter;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.ServerError;
import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.httpclient.Uri;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.manager.ResponseListener;
import com.go.disney.disneycruise.athome.model.OlciPassportTokenParams;
import com.go.disney.disneycruise.athome.model.myplans.MyPlans;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.common.model.MyPlansScreenModel;
import com.go.disney.disneycruise.data.model.ResponseData;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.AtHomeStateEngine;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import javax.inject.Inject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class APIRepoImplementation implements APIRepo {
    private static final String ERROR_INVALID_ENDPOINT = "Invalid endpoint";
    private static final String ERROR_INVALID_RESERVATION_ID = "Invalid reservationId";
    private static final String SERVICE_URL = "my-disney-cruise/my-reservations/";
    private static final int TIMEOUT_MILLISECONDS = 30000;
    private final ApiHeaderProvider apiHeaderProvider;
    private final AtHomeGuestData atHomeGuestData;
    private final DclApiClientHelper dclApiClientHelper;
    private final AtHomeConfigPreference environment;
    private final GtmConfig gtmConfig;
    private final ParkAppConfiguration parkAppConfiguration;
    private final RequestMetricsAnalytics requestMetricsAnalytics;
    private final ResponseErrorHelper responseErrorHelper;
    private String swid;

    @Override // com.go.disney.disneycruise.athome.manager.APIRepo
    public void getExploreData(String shipName) {
    }

    @Inject
    public APIRepoImplementation(DclApiClientHelper dclApiClientHelper, AtHomeConfigPreference environment, ApiHeaderProvider apiHeaderProvider, RequestMetricsAnalytics requestMetricsAnalytics, GtmConfig gtmConfig, ParkAppConfiguration parkAppConfiguration, ResponseErrorHelper responseErrorHelper, AtHomeGuestData atHomeGuestData) {
        this.dclApiClientHelper = dclApiClientHelper;
        this.environment = environment;
        this.apiHeaderProvider = apiHeaderProvider;
        this.requestMetricsAnalytics = requestMetricsAnalytics;
        this.gtmConfig = gtmConfig;
        this.parkAppConfiguration = parkAppConfiguration;
        this.responseErrorHelper = responseErrorHelper;
        this.atHomeGuestData = atHomeGuestData;
    }

    private <T> void validateResponse(ResponseListener<T> listener, T response) {
        if (response == null) {
            listener.onError("");
        } else {
            listener.onSuccess(response);
        }
    }

    @Override // com.go.disney.disneycruise.athome.manager.APIRepo
    public void getMyPlansData(ResponseListener<MyPlans> listener, String swid, String confirmationNo) {
        this.swid = swid;
        String conversationId = this.apiHeaderProvider.getConversationId();
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        String string = Uri.parse(this.environment.getBaseDisneyCruiseUrl()).buildUpon().appendEncodedPath(SERVICE_URL).appendEncodedPath("api/mobile/cruise-reservations/").appendEncodedPath(swid).appendPath(confirmationNo).appendEncodedPath(Constants.MY_PLANS_SERVICE_LAST_WORD_END_POINT).build().toString();
        try {
            validateResponse(listener, (MyPlans) this.dclApiClientHelper.get(string, MyPlans.class).withHeader(WebConstants.CONVERSATION_ID_KEY, conversationId).withHeader(WebConstants.CORRELATION_ID_KEY, correlationId).acceptsJson().setJsonContentType().withResponseDecoder(new Decoder.GsonDecoder()).withConnectionTimeout(TIMEOUT_MILLISECONDS).withReadTimeout(TIMEOUT_MILLISECONDS).execute().getPayload());
        } catch (IOException | JsonParseException e) {
            recordFailedCall(conversationId, correlationId, string, e);
            listener.onError("");
        } catch (UnSuccessStatusException e2) {
            recordFailedCall(conversationId, correlationId, string, e2);
            listener.onError(String.valueOf(e2.getStatusCode()));
        }
    }

    @Override // com.go.disney.disneycruise.athome.manager.APIRepo
    public void getMyPlansScreenData(ResponseListener<MyPlansScreenModel> listener, String endPoint) {
        String string = Uri.parse(this.environment.getBaseDCLMReservationServiceV2Url()).buildUpon().appendEncodedPath(endPoint.replaceFirst("^/", "")).build().toString();
        String conversationId = this.apiHeaderProvider.getConversationId();
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        try {
            HttpApiClient.RequestBuilder requestBuilderWithReadTimeout = this.dclApiClientHelper.get(string, MyPlansScreenModel.class, true).withHeader(WebConstants.CONVERSATION_ID_KEY, conversationId).withHeader(WebConstants.CORRELATION_ID_KEY, correlationId).withResponseDecoder(new Decoder.GsonDecoder()).withConnectionTimeout(TIMEOUT_MILLISECONDS).withReadTimeout(TIMEOUT_MILLISECONDS);
            if (this.atHomeGuestData.getAtHomeStateEngine() == AtHomeStateEngine.PAST_RESERVATION) {
                requestBuilderWithReadTimeout.withHeader(WebConstants.SWID_KEY, this.environment.getSwidId());
            }
            listener.onSuccess((MyPlansScreenModel) requestBuilderWithReadTimeout.execute().getPayload());
        } catch (IOException | JsonParseException e) {
            recordFailedCall(conversationId, correlationId, string, e);
            listener.onError(e.getMessage());
        } catch (UnSuccessStatusException e2) {
            recordFailedCall(conversationId, correlationId, string, e2);
            listener.onError(String.valueOf(e2.getStatusCode()));
        }
    }

    @Override // com.go.disney.disneycruise.athome.manager.APIRepo
    public void cancelActivity(ResponseListener<String> listener, String confirmationNo, String confirmationId) {
        String conversationId = this.apiHeaderProvider.getConversationId();
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        String string = Uri.parse(this.environment.getBaseDisneyCruiseUrl()).buildUpon().appendEncodedPath(SERVICE_URL).appendEncodedPath("api/mobile/activity-bookings/").appendEncodedPath(this.swid).appendEncodedPath("cruise-activity-booking-service/reservations/").appendPath(confirmationNo).appendEncodedPath("activity-bookings/").appendPath(confirmationId).build().toString();
        try {
            this.dclApiClientHelper.delete(string, JSONObject.class).withHeader(WebConstants.CONVERSATION_ID_KEY, conversationId).withHeader(WebConstants.CORRELATION_ID_KEY, correlationId).acceptsJson().setJsonContentType().withResponseDecoder(new Decoder.JSONObjectDecoder()).withConnectionTimeout(TIMEOUT_MILLISECONDS).withReadTimeout(TIMEOUT_MILLISECONDS).execute().getStatusCode();
            listener.onSuccess(null);
        } catch (UnSuccessStatusException e) {
            recordFailedCall(conversationId, correlationId, string, e);
            listener.onError(String.valueOf(e.getStatusCode()));
        } catch (IOException | JsonParseException e2) {
            recordFailedCall(conversationId, correlationId, string, e2);
            listener.onError("");
        }
    }

    @Override // com.go.disney.disneycruise.athome.manager.APIRepo
    public void getReservationList(ResponseListener<ReservationDataClass> listener, String swidId) {
        boolean zIsMagicBandPlusEnabled = this.gtmConfig.isMagicBandPlusEnabled();
        boolean z = this.environment.isGuestJourneyFeatureEnabled() || this.gtmConfig.isGJEEnabled();
        boolean zIsPastVoyageConverterEnabled = this.gtmConfig.isPastVoyageConverterEnabled();
        String str = "{\"useMagicBandMockContent\":" + zIsMagicBandPlusEnabled + ", \"featureGuestJourney\":" + z + "}";
        String conversationId = this.apiHeaderProvider.getConversationId();
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        String reservationListUrl = getReservationListUrl(swidId);
        try {
            HttpApiClient.RequestBuilder requestBuilderWithReadTimeout = this.dclApiClientHelper.get(reservationListUrl, ReservationDataClass.class, true).withHeader(WebConstants.CONVERSATION_ID_KEY, conversationId).withHeader(WebConstants.CORRELATION_ID_KEY, correlationId).withHeader(WebConstants.CONFIG_OVERRIDE_KEY, str).withHeader("x-app-version", this.parkAppConfiguration.getAppVersionName()).withParam(AnalyticsConstants.START_DATE_REASON, AtHomeDateUtils.getCurrentDateString()).withParam(AnalyticsConstants.END_DATE_REASON, AtHomeDateUtils.pullReservationUptoTwoYears()).withParam("mediaKey", "characterSmall").withResponseDecoder(new Decoder.GsonDecoder()).withConnectionTimeout(TIMEOUT_MILLISECONDS).withReadTimeout(TIMEOUT_MILLISECONDS);
            if (zIsPastVoyageConverterEnabled) {
                requestBuilderWithReadTimeout.withHeader(WebConstants.PAST_VOYAGE_CONVERTER_KEY, this.gtmConfig.getPastVoyagesConverterValues());
            }
            validateResponse(listener, (ReservationDataClass) requestBuilderWithReadTimeout.execute().getPayload());
        } catch (UnSuccessStatusException e) {
            recordFailedCall(conversationId, correlationId, reservationListUrl, e);
            listener.onError(String.valueOf(e.getStatusCode()));
        } catch (IOException | JsonParseException e2) {
            recordFailedCall(conversationId, correlationId, reservationListUrl, e2);
            listener.onError("");
        }
    }

    @Override // com.go.disney.disneycruise.athome.manager.APIRepo
    public void getReservationDetails(ResponseListener<Item> listener, String reservationId) {
        String upcomingReservationDetailsUrl = this.environment.getUpcomingReservationDetailsUrl();
        if (upcomingReservationDetailsUrl == null || upcomingReservationDetailsUrl.trim().isEmpty()) {
            listener.onError(ERROR_INVALID_ENDPOINT);
            return;
        }
        if (reservationId == null || reservationId.trim().isEmpty()) {
            listener.onError(ERROR_INVALID_RESERVATION_ID);
            return;
        }
        String strReplace = upcomingReservationDetailsUrl.replace("{reservationId}", reservationId);
        String conversationId = this.apiHeaderProvider.getConversationId();
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        String string = Uri.parse(this.environment.getBaseDCLMReservationServiceV2Url()).buildUpon().appendEncodedPath(strReplace.replaceFirst("^/", "")).build().toString();
        try {
            validateResponse(listener, (Item) this.dclApiClientHelper.get(string, Item.class, true).withHeader(WebConstants.CONVERSATION_ID_KEY, conversationId).withHeader(WebConstants.CORRELATION_ID_KEY, correlationId).withHeader("x-app-version", this.parkAppConfiguration.getAppVersionName()).withResponseDecoder(new Decoder.GsonDecoder()).withConnectionTimeout(TIMEOUT_MILLISECONDS).withReadTimeout(TIMEOUT_MILLISECONDS).execute().getPayload());
        } catch (IOException | JsonParseException e) {
            recordFailedCall(conversationId, correlationId, string, e);
            listener.onError("");
        } catch (UnSuccessStatusException e2) {
            recordFailedCall(conversationId, correlationId, string, e2);
            listener.onError(String.valueOf(e2.getStatusCode()));
        }
    }

    @Override // com.go.disney.disneycruise.athome.manager.APIRepo
    public void getPassportToken(ResponseListener<String> listener, String swidId, String confirmationNo) {
        String string = Long.toString(Calendar.getInstance(TimeZone.getTimeZone(WebConstants.TIME_ZONE)).getTimeInMillis() + 900000);
        String conversationId = this.apiHeaderProvider.getConversationId();
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        String string2 = Uri.parse(this.environment.getBaseDisneyCruiseUrl()).buildUpon().appendEncodedPath(SERVICE_URL).appendEncodedPath("api/v1/cruise/").appendPath(swidId).appendEncodedPath("cruise-reservations/").appendPath(confirmationNo).appendEncodedPath("edocs-id/123/passport-token/").build().toString();
        try {
            validateResponse(listener, ((JSONObject) this.dclApiClientHelper.get(string2, JSONObject.class, true).withHeader(WebConstants.CONVERSATION_ID_KEY, conversationId).withHeader(WebConstants.CORRELATION_ID_KEY, correlationId).withParam("auth-time-zone", "Etc/UTC").withParam("auth-time-current", string).withResponseDecoder(new Decoder.JSONObjectDecoder()).withConnectionTimeout(TIMEOUT_MILLISECONDS).withReadTimeout(TIMEOUT_MILLISECONDS).execute().getPayload()).getString("passportToken"));
        } catch (IOException | JSONException e) {
            recordFailedCall(conversationId, correlationId, string2, e);
            listener.onError(String.valueOf(R.string.error_olci_unavailable));
        }
    }

    @Override // com.go.disney.disneycruise.athome.manager.APIRepo
    public void getClientPassToken(ResponseListener<String> listener, OlciPassportTokenParams olciPassportTokenParams) {
        String string;
        String conversationId = this.apiHeaderProvider.getConversationId();
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        if (this.environment.isFeatureOciEnabled()) {
            string = Uri.parse(this.environment.getOciTokenUrl()).toString();
        } else {
            string = Uri.parse(this.environment.getBaseOlciClientTokenUrl()).buildUpon().appendEncodedPath("dclm-reservation-svc/").appendEncodedPath("client-pass/dxp").build().toString();
        }
        try {
            validateResponse(listener, ((JSONObject) this.dclApiClientHelper.postDclAuthenticated(string, JSONObject.class).withHeader(WebConstants.CONVERSATION_ID_KEY, conversationId).withHeader(WebConstants.CORRELATION_ID_KEY, correlationId).withBody(olciPassportTokenParams).setJsonContentType().withResponseDecoder(new Decoder.JSONObjectDecoder()).withConnectionTimeout(TIMEOUT_MILLISECONDS).withReadTimeout(TIMEOUT_MILLISECONDS).execute().getPayload()).getString("client-pass-token"));
        } catch (IOException | JSONException e) {
            recordFailedCall(conversationId, correlationId, string, e);
            listener.onError(String.valueOf(R.string.error_olci_unavailable));
        }
    }

    private void recordFailedCall(String conversationId, String correlationId, String url, Exception exception) {
        String strValueOf;
        String localizedMessage;
        String localizedMessage2 = exception.getLocalizedMessage();
        if (!(exception instanceof UnSuccessStatusException)) {
            strValueOf = "";
        } else {
            UnSuccessStatusException unSuccessStatusException = (UnSuccessStatusException) exception;
            strValueOf = String.valueOf(unSuccessStatusException.getStatusCode());
            ServerError error = unSuccessStatusException.getError();
            if (error != null) {
                List errors = error.getErrors();
                if (errors == null || errors.size() <= 0) {
                    localizedMessage = exception.getLocalizedMessage();
                } else {
                    localizedMessage = ((ServerError.Error) errors.get(0)).getSystemErrorCode() + ' ' + ((ServerError.Error) errors.get(0)).getTypeId() + ' ' + ((ServerError.Error) errors.get(0)).getMessage();
                }
                localizedMessage2 = localizedMessage;
            }
        }
        String str = localizedMessage2;
        String str2 = strValueOf;
        this.requestMetricsAnalytics.recordFailCall(conversationId, correlationId, url, str2, str);
        this.responseErrorHelper.saveResponseData(correlationId, new ResponseData(correlationId, str2, str, url));
    }

    @VisibleForTesting
    public String getReservationListUrl(String swidId) {
        Uri.Builder builderBuildUpon = Uri.parse(this.environment.getBaseDCLMReservationServiceV2Url()).buildUpon();
        if (this.environment.isLiteReservationEnabled()) {
            builderBuildUpon.appendEncodedPath("dclm-reservation-svc").appendEncodedPath(this.environment.getLiteReservationsPath().replaceFirst("^/", "").replace("{swid}", Uri.encode(swidId, (String) null)));
        } else {
            builderBuildUpon.appendEncodedPath("dclm-reservation-svc").appendPath("guests").appendPath(swidId).appendEncodedPath("cruise-reservations");
        }
        return builderBuildUpon.build().toString();
    }
}
