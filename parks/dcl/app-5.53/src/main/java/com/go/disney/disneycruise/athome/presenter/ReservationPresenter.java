package com.go.disney.disneycruise.athome.presenter;

import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.httpclient.Uri;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.athome.manager.ReservationInterface;
import com.go.disney.disneycruise.athome.model.reservation.AddReservationBody;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.data.model.ResponseData;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ReservationPresenter implements ReservationInterface {
    private final ApiHeaderProvider apiHeaderProvider;
    private final AtHomeAnalytics atHomeAnalytics;
    private final DclApiClientHelper dclApiClientHelper;
    private final AtHomeConfigPreference environment;
    private final RequestMetricsAnalytics requestMetricsAnalytics;
    private final ResponseErrorHelper responseErrorHelper;

    public ReservationPresenter(DclApiClientHelper dclApiClientHelper, AtHomeConfigPreference environment, ApiHeaderProvider apiHeaderProvider, AtHomeAnalytics atHomeAnalytics, RequestMetricsAnalytics requestMetricsAnalytics, ResponseErrorHelper responseErrorHelper) {
        this.dclApiClientHelper = dclApiClientHelper;
        this.environment = environment;
        this.apiHeaderProvider = apiHeaderProvider;
        this.atHomeAnalytics = atHomeAnalytics;
        this.requestMetricsAnalytics = requestMetricsAnalytics;
        this.responseErrorHelper = responseErrorHelper;
    }

    @Override // com.go.disney.disneycruise.athome.manager.ReservationInterface
    public ReservationInterface.ReservationEvent addReservation(String swid, String dateOfBirth, String id, String lastName) {
        ReservationInterface.ReservationEvent reservationEvent = new ReservationInterface.ReservationEvent();
        String conversationId = this.apiHeaderProvider.getConversationId();
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        String string = Uri.parse(this.environment.getBaseDisneyCruiseUrl()).buildUpon().appendEncodedPath("my-disney-cruise/my-reservations/").appendEncodedPath("api/v1/claim-and-link/").appendPath(swid).appendEncodedPath(id).build().toString();
        try {
            this.dclApiClientHelper.postDclAuthenticated(string, JSONObject.class).withHeader(WebConstants.CONVERSATION_ID_KEY, conversationId).withHeader(WebConstants.CORRELATION_ID_KEY, correlationId).withBody(new AddReservationBody(id, dateOfBirth, lastName)).acceptsJson().setJsonContentType().execute();
            reservationEvent.setResult(true);
            return reservationEvent;
        } catch (IOException e) {
            this.atHomeAnalytics.recordHandledException(e);
            recordFailedCall(conversationId, correlationId, string, e);
            e.printStackTrace();
            reservationEvent.setException(e);
            return reservationEvent;
        }
    }

    private void recordFailedCall(String conversationId, String correlationId, String url, Exception exception) {
        String strValueOf;
        if (!(exception instanceof UnSuccessStatusException)) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(((UnSuccessStatusException) exception).getStatusCode());
        }
        String str = strValueOf;
        this.requestMetricsAnalytics.recordFailCall(conversationId, correlationId, url, str, exception.getLocalizedMessage());
        this.responseErrorHelper.saveResponseData(correlationId, new ResponseData(correlationId, str, exception.getLocalizedMessage(), url));
    }
}
