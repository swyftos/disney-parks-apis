package com.go.disney.disneycruise.athome.presenter;

import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.httpclient.Uri;
import com.go.disney.disneycruise.analytics.RequestMetricsAnalytics;
import com.go.disney.disneycruise.athome.manager.LoginInterface;
import com.go.disney.disneycruise.athome.model.TokenValidationResponse;
import com.go.disney.disneycruise.athome.network.DclApiClientHelper;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.data.model.ResponseData;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.go.disney.disneycruise.util.ResponseErrorHelper;
import com.google.gson.JsonParseException;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CheckAuthPresenter implements LoginInterface {
    private static final String ENCODEDPATH = "validate";
    private final ApiHeaderProvider apiHeaderProvider;
    private final AtHomeAnalytics atHomeAnalytics;
    private final DclApiClientHelper dclApiClientHelper;
    private final AtHomeConfigPreference environment;
    private final RequestMetricsAnalytics requestMetricsAnalytics;
    private final ResponseErrorHelper responseErrorHelper;

    public CheckAuthPresenter(DclApiClientHelper dclApiClientHelper, AtHomeConfigPreference environment, AtHomeAnalytics atHomeAnalytics, ApiHeaderProvider apiHeaderProvider, RequestMetricsAnalytics requestMetricsAnalytics, ResponseErrorHelper responseErrorHelper) {
        this.dclApiClientHelper = dclApiClientHelper;
        this.environment = environment;
        this.atHomeAnalytics = atHomeAnalytics;
        this.apiHeaderProvider = apiHeaderProvider;
        this.requestMetricsAnalytics = requestMetricsAnalytics;
        this.responseErrorHelper = responseErrorHelper;
    }

    @Override // com.go.disney.disneycruise.athome.manager.LoginInterface
    public TokenValidationResponse checkLogin(String token) {
        String conversationId = this.apiHeaderProvider.getConversationId();
        String correlationId = this.apiHeaderProvider.getCorrelationId();
        String string = Uri.parse(this.environment.getAuthzServiceUrl()).buildUpon().appendEncodedPath(ENCODEDPATH).appendPath(token).build().toString();
        try {
            return (TokenValidationResponse) this.dclApiClientHelper.get(string, TokenValidationResponse.class, false).withHeader(WebConstants.CONVERSATION_ID_KEY, conversationId).withHeader(WebConstants.CORRELATION_ID_KEY, correlationId).execute().getPayload();
        } catch (IOException | JsonParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
            recordFailedCall(conversationId, correlationId, string, e);
            e.printStackTrace();
            return null;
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
