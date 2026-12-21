package com.go.disney.disneycruise.onboard.content.data.model;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FutureCruiseInput {

    @SerializedName("code")
    private String code;

    @SerializedName(AnalyticsConstants.WEB_FLOW_ERROR)
    private String error;

    @SerializedName("maxLength")
    private int maxLength;

    @SerializedName("pattern")
    private String pattern;

    @SerializedName("placeholder")
    private String placeholder;

    public String getPlaceholder() {
        return this.placeholder;
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
    }

    public String getError() {
        return this.error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getPattern() {
        return this.pattern;
    }

    public void setPattern(String pattern) {
        this.pattern = pattern;
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    public void setMaxLength(int maxLength) {
        this.maxLength = maxLength;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
