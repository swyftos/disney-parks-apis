package com.go.disney.disneycruise.athome.model;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class TokenValidationResponse {

    @SerializedName("affiliate_name")
    @Expose
    private String affiliateName;

    @SerializedName("assertion_category")
    @Expose
    private String assertionCategory;

    @SerializedName("authenticator")
    @Expose
    private String authenticator;

    @SerializedName("BLUE")
    @Expose
    private String blue;

    @SerializedName("client_id")
    @Expose
    private String clientId;

    @SerializedName("client_taxonomy_id")
    @Expose
    private Integer clientTaxonomyId;

    @SerializedName("high_trust_expires_in")
    @Expose
    private Integer highTrustExpiresIn;

    @SerializedName("initial_grant_in_chain_time")
    @Expose
    private Double initialGrantInChainTime;

    @SerializedName("refresh_ttl")
    @Expose
    private Integer refreshTtl;

    @SerializedName("scope")
    @Expose
    private String scope;

    @SerializedName(AnalyticsConstants.KEY_SWID)
    @Expose
    private String swid;

    @SerializedName("token_ttl")
    @Expose
    private Integer tokenTtl;

    public Integer getTokenTtl() {
        return this.tokenTtl;
    }

    public void setTokenTtl(Integer tokenTtl) {
        this.tokenTtl = tokenTtl;
    }

    public Integer getRefreshTtl() {
        return this.refreshTtl;
    }

    public void setRefreshTtl(Integer refreshTtl) {
        this.refreshTtl = refreshTtl;
    }

    public String getAssertionCategory() {
        return this.assertionCategory;
    }

    public void setAssertionCategory(String assertionCategory) {
        this.assertionCategory = assertionCategory;
    }

    public String getSwid() {
        return this.swid;
    }

    public void setSwid(String swid) {
        this.swid = swid;
    }

    public String getBLUE() {
        return this.blue;
    }

    public void setBLUE(String bLUE) {
        this.blue = bLUE;
    }

    public String getAuthenticator() {
        return this.authenticator;
    }

    public void setAuthenticator(String authenticator) {
        this.authenticator = authenticator;
    }

    public Double getInitialGrantInChainTime() {
        return this.initialGrantInChainTime;
    }

    public void setInitialGrantInChainTime(Double initialGrantInChainTime) {
        this.initialGrantInChainTime = initialGrantInChainTime;
    }

    public String getClientId() {
        return this.clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public Integer getClientTaxonomyId() {
        return this.clientTaxonomyId;
    }

    public void setClientTaxonomyId(Integer clientTaxonomyId) {
        this.clientTaxonomyId = clientTaxonomyId;
    }

    public Integer getHighTrustExpiresIn() {
        return this.highTrustExpiresIn;
    }

    public void setHighTrustExpiresIn(Integer highTrustExpiresIn) {
        this.highTrustExpiresIn = highTrustExpiresIn;
    }

    public String getScope() {
        return this.scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public String getAffiliateName() {
        return this.affiliateName;
    }

    public void setAffiliateName(String affiliateName) {
        this.affiliateName = affiliateName;
    }
}
