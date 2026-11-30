package com.disney.hkdlprofile.profile.apimodels;

import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/hkdlprofile/profile/apimodels/GetQrCodeResponse;", "", UXProxyConstants.FlowControl.TYPE_KEY, "", "base64", "myDisneyFansId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getBase64", "getMyDisneyFansId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetQrCodeResponse {
    private final String base64;
    private final String myDisneyFansId;
    private final String type;

    public GetQrCodeResponse(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, UXProxyConstants.FlowControl.TYPE_KEY);
        Intrinsics.checkNotNullParameter(str2, "base64");
        Intrinsics.checkNotNullParameter(str3, "myDisneyFansId");
        this.type = str;
        this.base64 = str2;
        this.myDisneyFansId = str3;
    }

    public static /* synthetic */ GetQrCodeResponse copy$default(GetQrCodeResponse getQrCodeResponse, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getQrCodeResponse.type;
        }
        if ((i & 2) != 0) {
            str2 = getQrCodeResponse.base64;
        }
        if ((i & 4) != 0) {
            str3 = getQrCodeResponse.myDisneyFansId;
        }
        return getQrCodeResponse.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBase64() {
        return this.base64;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMyDisneyFansId() {
        return this.myDisneyFansId;
    }

    public final GetQrCodeResponse copy(String type, String base64, String myDisneyFansId) {
        Intrinsics.checkNotNullParameter(type, UXProxyConstants.FlowControl.TYPE_KEY);
        Intrinsics.checkNotNullParameter(base64, "base64");
        Intrinsics.checkNotNullParameter(myDisneyFansId, "myDisneyFansId");
        return new GetQrCodeResponse(type, base64, myDisneyFansId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetQrCodeResponse)) {
            return false;
        }
        GetQrCodeResponse getQrCodeResponse = (GetQrCodeResponse) other;
        return Intrinsics.areEqual(this.type, getQrCodeResponse.type) && Intrinsics.areEqual(this.base64, getQrCodeResponse.base64) && Intrinsics.areEqual(this.myDisneyFansId, getQrCodeResponse.myDisneyFansId);
    }

    public final String getBase64() {
        return this.base64;
    }

    public final String getMyDisneyFansId() {
        return this.myDisneyFansId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.base64.hashCode()) * 31) + this.myDisneyFansId.hashCode();
    }

    public String toString() {
        return "GetQrCodeResponse(type=" + this.type + ", base64=" + this.base64 + ", myDisneyFansId=" + this.myDisneyFansId + ")";
    }
}
