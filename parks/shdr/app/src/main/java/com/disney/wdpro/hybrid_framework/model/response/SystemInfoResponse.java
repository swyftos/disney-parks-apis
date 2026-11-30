package com.disney.wdpro.hybrid_framework.model.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003JO\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006+"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/SystemInfoResponse;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", "deviceModel", "", "deviceId", "deviceSystemVersion", "deviceBrand", "timestamp", "nonce", "signature", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceModel", "()Ljava/lang/String;", "setDeviceModel", "(Ljava/lang/String;)V", "getDeviceId", "setDeviceId", "getDeviceSystemVersion", "setDeviceSystemVersion", "getDeviceBrand", "setDeviceBrand", "getTimestamp", "setTimestamp", "getNonce", "setNonce", "getSignature", "setSignature", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SystemInfoResponse extends HybridResponse {
    private String deviceBrand;
    private String deviceId;
    private String deviceModel;
    private String deviceSystemVersion;
    private String nonce;
    private String signature;
    private String timestamp;

    public SystemInfoResponse(String deviceModel, String deviceId, String deviceSystemVersion, String deviceBrand, String timestamp, String nonce, String signature) {
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(deviceSystemVersion, "deviceSystemVersion");
        Intrinsics.checkNotNullParameter(deviceBrand, "deviceBrand");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.deviceModel = deviceModel;
        this.deviceId = deviceId;
        this.deviceSystemVersion = deviceSystemVersion;
        this.deviceBrand = deviceBrand;
        this.timestamp = timestamp;
        this.nonce = nonce;
        this.signature = signature;
    }

    public static /* synthetic */ SystemInfoResponse copy$default(SystemInfoResponse systemInfoResponse, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = systemInfoResponse.deviceModel;
        }
        if ((i & 2) != 0) {
            str2 = systemInfoResponse.deviceId;
        }
        if ((i & 4) != 0) {
            str3 = systemInfoResponse.deviceSystemVersion;
        }
        if ((i & 8) != 0) {
            str4 = systemInfoResponse.deviceBrand;
        }
        if ((i & 16) != 0) {
            str5 = systemInfoResponse.timestamp;
        }
        if ((i & 32) != 0) {
            str6 = systemInfoResponse.nonce;
        }
        if ((i & 64) != 0) {
            str7 = systemInfoResponse.signature;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return systemInfoResponse.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceSystemVersion() {
        return this.deviceSystemVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeviceBrand() {
        return this.deviceBrand;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    public final SystemInfoResponse copy(String deviceModel, String deviceId, String deviceSystemVersion, String deviceBrand, String timestamp, String nonce, String signature) {
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(deviceSystemVersion, "deviceSystemVersion");
        Intrinsics.checkNotNullParameter(deviceBrand, "deviceBrand");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(signature, "signature");
        return new SystemInfoResponse(deviceModel, deviceId, deviceSystemVersion, deviceBrand, timestamp, nonce, signature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SystemInfoResponse)) {
            return false;
        }
        SystemInfoResponse systemInfoResponse = (SystemInfoResponse) other;
        return Intrinsics.areEqual(this.deviceModel, systemInfoResponse.deviceModel) && Intrinsics.areEqual(this.deviceId, systemInfoResponse.deviceId) && Intrinsics.areEqual(this.deviceSystemVersion, systemInfoResponse.deviceSystemVersion) && Intrinsics.areEqual(this.deviceBrand, systemInfoResponse.deviceBrand) && Intrinsics.areEqual(this.timestamp, systemInfoResponse.timestamp) && Intrinsics.areEqual(this.nonce, systemInfoResponse.nonce) && Intrinsics.areEqual(this.signature, systemInfoResponse.signature);
    }

    public final String getDeviceBrand() {
        return this.deviceBrand;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getDeviceSystemVersion() {
        return this.deviceSystemVersion;
    }

    public final String getNonce() {
        return this.nonce;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((((((((((this.deviceModel.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.deviceSystemVersion.hashCode()) * 31) + this.deviceBrand.hashCode()) * 31) + this.timestamp.hashCode()) * 31) + this.nonce.hashCode()) * 31) + this.signature.hashCode();
    }

    public final void setDeviceBrand(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceBrand = str;
    }

    public final void setDeviceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceId = str;
    }

    public final void setDeviceModel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceModel = str;
    }

    public final void setDeviceSystemVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceSystemVersion = str;
    }

    public final void setNonce(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nonce = str;
    }

    public final void setSignature(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.signature = str;
    }

    public final void setTimestamp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timestamp = str;
    }

    public String toString() {
        return "SystemInfoResponse(deviceModel=" + this.deviceModel + ", deviceId=" + this.deviceId + ", deviceSystemVersion=" + this.deviceSystemVersion + ", deviceBrand=" + this.deviceBrand + ", timestamp=" + this.timestamp + ", nonce=" + this.nonce + ", signature=" + this.signature + ")";
    }
}
