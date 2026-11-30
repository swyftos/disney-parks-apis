package com.salesforce.android.smi.remote.internal.dto.request.unauthenticated;

import com.salesforce.android.smi.network.data.domain.auth.Auth;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/unauthenticated/UnauthenticatedRenewTokenRequest;", "", "accessToken", "", "refreshToken", "deviceId", Auth.CAPABILITIES_KEY, "clientType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken", "getDeviceId", "getCapabilitiesVersion", "getClientType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UnauthenticatedRenewTokenRequest {

    @NotNull
    private final String accessToken;

    @NotNull
    private final String capabilitiesVersion;

    @NotNull
    private final String clientType;

    @NotNull
    private final String deviceId;

    @NotNull
    private final String refreshToken;

    public UnauthenticatedRenewTokenRequest(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "accessToken");
        Intrinsics.checkNotNullParameter(str2, "refreshToken");
        Intrinsics.checkNotNullParameter(str3, "deviceId");
        Intrinsics.checkNotNullParameter(str4, Auth.CAPABILITIES_KEY);
        Intrinsics.checkNotNullParameter(str5, "clientType");
        this.accessToken = str;
        this.refreshToken = str2;
        this.deviceId = str3;
        this.capabilitiesVersion = str4;
        this.clientType = str5;
    }

    public static /* synthetic */ UnauthenticatedRenewTokenRequest copy$default(UnauthenticatedRenewTokenRequest unauthenticatedRenewTokenRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = unauthenticatedRenewTokenRequest.accessToken;
        }
        if ((i & 2) != 0) {
            str2 = unauthenticatedRenewTokenRequest.refreshToken;
        }
        if ((i & 4) != 0) {
            str3 = unauthenticatedRenewTokenRequest.deviceId;
        }
        if ((i & 8) != 0) {
            str4 = unauthenticatedRenewTokenRequest.capabilitiesVersion;
        }
        if ((i & 16) != 0) {
            str5 = unauthenticatedRenewTokenRequest.clientType;
        }
        String str6 = str5;
        String str7 = str3;
        return unauthenticatedRenewTokenRequest.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCapabilitiesVersion() {
        return this.capabilitiesVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClientType() {
        return this.clientType;
    }

    @NotNull
    public final UnauthenticatedRenewTokenRequest copy(@NotNull String accessToken, @NotNull String refreshToken, @NotNull String deviceId, @NotNull String capabilitiesVersion, @NotNull String clientType) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(capabilitiesVersion, Auth.CAPABILITIES_KEY);
        Intrinsics.checkNotNullParameter(clientType, "clientType");
        return new UnauthenticatedRenewTokenRequest(accessToken, refreshToken, deviceId, capabilitiesVersion, clientType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnauthenticatedRenewTokenRequest)) {
            return false;
        }
        UnauthenticatedRenewTokenRequest unauthenticatedRenewTokenRequest = (UnauthenticatedRenewTokenRequest) other;
        return Intrinsics.areEqual(this.accessToken, unauthenticatedRenewTokenRequest.accessToken) && Intrinsics.areEqual(this.refreshToken, unauthenticatedRenewTokenRequest.refreshToken) && Intrinsics.areEqual(this.deviceId, unauthenticatedRenewTokenRequest.deviceId) && Intrinsics.areEqual(this.capabilitiesVersion, unauthenticatedRenewTokenRequest.capabilitiesVersion) && Intrinsics.areEqual(this.clientType, unauthenticatedRenewTokenRequest.clientType);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final String getCapabilitiesVersion() {
        return this.capabilitiesVersion;
    }

    @NotNull
    public final String getClientType() {
        return this.clientType;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public int hashCode() {
        return (((((((this.accessToken.hashCode() * 31) + this.refreshToken.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.capabilitiesVersion.hashCode()) * 31) + this.clientType.hashCode();
    }

    @NotNull
    public String toString() {
        return "UnauthenticatedRenewTokenRequest(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", deviceId=" + this.deviceId + ", capabilitiesVersion=" + this.capabilitiesVersion + ", clientType=" + this.clientType + ")";
    }
}
