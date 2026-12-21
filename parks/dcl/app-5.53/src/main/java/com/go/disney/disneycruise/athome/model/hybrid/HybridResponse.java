package com.go.disney.disneycruise.athome.model.hybrid;

import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class HybridResponse implements Serializable {

    @SerializedName("conversationId")
    private String conversationId;

    @SerializedName("correlationId")
    private String correlationId;

    @SerializedName("errors")
    private List<Errors> errors;

    @SerializedName(OnBoardMetricsAnalyticsConstants.MUSTER_SUCCESS_SCAN_RESULT)
    private Success success;

    @SerializedName("webFlowId")
    private String webFlowId;

    public String getConversationId() {
        return this.conversationId;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public String getCorrelationId() {
        return this.correlationId;
    }

    public void setCorrelationId(String correlationId) {
        this.correlationId = correlationId;
    }

    public String getWebFlowId() {
        return this.webFlowId;
    }

    public void setWebFlowId(String webFlowId) {
        this.webFlowId = webFlowId;
    }

    public Success getSuccess() {
        return this.success;
    }

    public void setSuccess(Success success) {
        this.success = success;
    }

    public List<Errors> getErrors() {
        return this.errors;
    }

    public void setErrors(List<Errors> errors) {
        this.errors = errors;
    }
}
