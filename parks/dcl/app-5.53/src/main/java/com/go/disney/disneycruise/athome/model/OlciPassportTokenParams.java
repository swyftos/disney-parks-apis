package com.go.disney.disneycruise.athome.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OlciPassportTokenParams.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/OlciPassportTokenParams;", "", AnalyticsConstants.KEY_SWID, "", "accessToken", "isTravelAgent", "", "emailAddress", "callBackUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getSwid", "()Ljava/lang/String;", "getAccessToken", "()Z", "getEmailAddress", "getCallBackUrl", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class OlciPassportTokenParams {
    public static final int $stable = 0;

    @SerializedName("access_token")
    private final String accessToken;

    @SerializedName("callbackURL")
    private final String callBackUrl;
    private final String emailAddress;
    private final boolean isTravelAgent;
    private final String swid;

    public static /* synthetic */ OlciPassportTokenParams copy$default(OlciPassportTokenParams olciPassportTokenParams, String str, String str2, boolean z, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = olciPassportTokenParams.swid;
        }
        if ((i & 2) != 0) {
            str2 = olciPassportTokenParams.accessToken;
        }
        if ((i & 4) != 0) {
            z = olciPassportTokenParams.isTravelAgent;
        }
        if ((i & 8) != 0) {
            str3 = olciPassportTokenParams.emailAddress;
        }
        if ((i & 16) != 0) {
            str4 = olciPassportTokenParams.callBackUrl;
        }
        String str5 = str4;
        boolean z2 = z;
        return olciPassportTokenParams.copy(str, str2, z2, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsTravelAgent() {
        return this.isTravelAgent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCallBackUrl() {
        return this.callBackUrl;
    }

    public final OlciPassportTokenParams copy(String swid, String accessToken, boolean isTravelAgent, String emailAddress, String callBackUrl) {
        Intrinsics.checkNotNullParameter(swid, AnalyticsConstants.KEY_SWID);
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(emailAddress, "emailAddress");
        Intrinsics.checkNotNullParameter(callBackUrl, "callBackUrl");
        return new OlciPassportTokenParams(swid, accessToken, isTravelAgent, emailAddress, callBackUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OlciPassportTokenParams)) {
            return false;
        }
        OlciPassportTokenParams olciPassportTokenParams = (OlciPassportTokenParams) other;
        return Intrinsics.areEqual(this.swid, olciPassportTokenParams.swid) && Intrinsics.areEqual(this.accessToken, olciPassportTokenParams.accessToken) && this.isTravelAgent == olciPassportTokenParams.isTravelAgent && Intrinsics.areEqual(this.emailAddress, olciPassportTokenParams.emailAddress) && Intrinsics.areEqual(this.callBackUrl, olciPassportTokenParams.callBackUrl);
    }

    public int hashCode() {
        return (((((((this.swid.hashCode() * 31) + this.accessToken.hashCode()) * 31) + Boolean.hashCode(this.isTravelAgent)) * 31) + this.emailAddress.hashCode()) * 31) + this.callBackUrl.hashCode();
    }

    public String toString() {
        return "OlciPassportTokenParams(swid=" + this.swid + ", accessToken=" + this.accessToken + ", isTravelAgent=" + this.isTravelAgent + ", emailAddress=" + this.emailAddress + ", callBackUrl=" + this.callBackUrl + ")";
    }

    public OlciPassportTokenParams(String str, String str2, boolean z, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.KEY_SWID);
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "emailAddress");
        Intrinsics.checkNotNullParameter(str4, "callBackUrl");
        this.swid = str;
        this.accessToken = str2;
        this.isTravelAgent = z;
        this.emailAddress = str3;
        this.callBackUrl = str4;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }

    public final boolean isTravelAgent() {
        return this.isTravelAgent;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final String getCallBackUrl() {
        return this.callBackUrl;
    }
}
