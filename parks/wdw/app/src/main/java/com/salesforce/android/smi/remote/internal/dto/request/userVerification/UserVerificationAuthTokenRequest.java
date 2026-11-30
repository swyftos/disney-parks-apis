package com.salesforce.android.smi.remote.internal.dto.request.userVerification;

import com.salesforce.android.smi.network.api.auth.UserVerificationToken;
import com.salesforce.android.smi.network.api.auth.UserVerificationTokenRequest;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import com.salesforce.android.smi.remote.internal.dto.request.unauthenticated.AuthorizationTokensRequest;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0003\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0014\u0010\b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006&"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/userVerification/UserVerificationAuthTokenRequest;", "Lcom/salesforce/android/smi/remote/internal/dto/request/unauthenticated/AuthorizationTokensRequest;", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationTokenRequest;", "orgId", "", "developerName", "deviceId", Auth.CAPABILITIES_KEY, "clientType", "userVerificationType", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken$UserVerificationType;", "customerIdentityToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken$UserVerificationType;Ljava/lang/String;)V", "getOrgId", "()Ljava/lang/String;", "getDeveloperName", "getDeviceId", "getCapabilitiesVersion", "getClientType", "getUserVerificationType", "()Lcom/salesforce/android/smi/network/api/auth/UserVerificationToken$UserVerificationType;", "getCustomerIdentityToken", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserVerificationAuthTokenRequest implements AuthorizationTokensRequest, UserVerificationTokenRequest {

    @NotNull
    private final String capabilitiesVersion;

    @NotNull
    private final String clientType;

    @NotNull
    private final String customerIdentityToken;

    @NotNull
    private final String developerName;

    @NotNull
    private final String deviceId;

    @NotNull
    private final String orgId;

    @NotNull
    private final UserVerificationToken.UserVerificationType userVerificationType;

    public UserVerificationAuthTokenRequest(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Json(name = "authorizationType") @NotNull UserVerificationToken.UserVerificationType userVerificationType, @NotNull String str6) {
        Intrinsics.checkNotNullParameter(str, "orgId");
        Intrinsics.checkNotNullParameter(str2, "developerName");
        Intrinsics.checkNotNullParameter(str3, "deviceId");
        Intrinsics.checkNotNullParameter(str4, Auth.CAPABILITIES_KEY);
        Intrinsics.checkNotNullParameter(str5, "clientType");
        Intrinsics.checkNotNullParameter(userVerificationType, "userVerificationType");
        Intrinsics.checkNotNullParameter(str6, "customerIdentityToken");
        this.orgId = str;
        this.developerName = str2;
        this.deviceId = str3;
        this.capabilitiesVersion = str4;
        this.clientType = str5;
        this.userVerificationType = userVerificationType;
        this.customerIdentityToken = str6;
    }

    public static /* synthetic */ UserVerificationAuthTokenRequest copy$default(UserVerificationAuthTokenRequest userVerificationAuthTokenRequest, String str, String str2, String str3, String str4, String str5, UserVerificationToken.UserVerificationType userVerificationType, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userVerificationAuthTokenRequest.orgId;
        }
        if ((i & 2) != 0) {
            str2 = userVerificationAuthTokenRequest.developerName;
        }
        if ((i & 4) != 0) {
            str3 = userVerificationAuthTokenRequest.deviceId;
        }
        if ((i & 8) != 0) {
            str4 = userVerificationAuthTokenRequest.capabilitiesVersion;
        }
        if ((i & 16) != 0) {
            str5 = userVerificationAuthTokenRequest.clientType;
        }
        if ((i & 32) != 0) {
            userVerificationType = userVerificationAuthTokenRequest.userVerificationType;
        }
        if ((i & 64) != 0) {
            str6 = userVerificationAuthTokenRequest.customerIdentityToken;
        }
        UserVerificationToken.UserVerificationType userVerificationType2 = userVerificationType;
        String str7 = str6;
        String str8 = str5;
        String str9 = str3;
        return userVerificationAuthTokenRequest.copy(str, str2, str9, str4, str8, userVerificationType2, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrgId() {
        return this.orgId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeveloperName() {
        return this.developerName;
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
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final UserVerificationToken.UserVerificationType getUserVerificationType() {
        return this.userVerificationType;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCustomerIdentityToken() {
        return this.customerIdentityToken;
    }

    @NotNull
    public final UserVerificationAuthTokenRequest copy(@NotNull String orgId, @NotNull String developerName, @NotNull String deviceId, @NotNull String capabilitiesVersion, @NotNull String clientType, @Json(name = "authorizationType") @NotNull UserVerificationToken.UserVerificationType userVerificationType, @NotNull String customerIdentityToken) {
        Intrinsics.checkNotNullParameter(orgId, "orgId");
        Intrinsics.checkNotNullParameter(developerName, "developerName");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(capabilitiesVersion, Auth.CAPABILITIES_KEY);
        Intrinsics.checkNotNullParameter(clientType, "clientType");
        Intrinsics.checkNotNullParameter(userVerificationType, "userVerificationType");
        Intrinsics.checkNotNullParameter(customerIdentityToken, "customerIdentityToken");
        return new UserVerificationAuthTokenRequest(orgId, developerName, deviceId, capabilitiesVersion, clientType, userVerificationType, customerIdentityToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserVerificationAuthTokenRequest)) {
            return false;
        }
        UserVerificationAuthTokenRequest userVerificationAuthTokenRequest = (UserVerificationAuthTokenRequest) other;
        return Intrinsics.areEqual(this.orgId, userVerificationAuthTokenRequest.orgId) && Intrinsics.areEqual(this.developerName, userVerificationAuthTokenRequest.developerName) && Intrinsics.areEqual(this.deviceId, userVerificationAuthTokenRequest.deviceId) && Intrinsics.areEqual(this.capabilitiesVersion, userVerificationAuthTokenRequest.capabilitiesVersion) && Intrinsics.areEqual(this.clientType, userVerificationAuthTokenRequest.clientType) && this.userVerificationType == userVerificationAuthTokenRequest.userVerificationType && Intrinsics.areEqual(this.customerIdentityToken, userVerificationAuthTokenRequest.customerIdentityToken);
    }

    @Override // com.salesforce.android.smi.remote.internal.dto.request.unauthenticated.AuthorizationTokensRequest
    @NotNull
    public String getCapabilitiesVersion() {
        return this.capabilitiesVersion;
    }

    @Override // com.salesforce.android.smi.remote.internal.dto.request.unauthenticated.AuthorizationTokensRequest
    @NotNull
    public String getClientType() {
        return this.clientType;
    }

    @Override // com.salesforce.android.smi.network.api.auth.UserVerificationTokenRequest
    @NotNull
    public String getCustomerIdentityToken() {
        return this.customerIdentityToken;
    }

    @Override // com.salesforce.android.smi.remote.internal.dto.request.unauthenticated.AuthorizationTokensRequest
    @NotNull
    public String getDeveloperName() {
        return this.developerName;
    }

    @Override // com.salesforce.android.smi.remote.internal.dto.request.unauthenticated.AuthorizationTokensRequest
    @NotNull
    public String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.salesforce.android.smi.remote.internal.dto.request.unauthenticated.AuthorizationTokensRequest
    @NotNull
    public String getOrgId() {
        return this.orgId;
    }

    @Override // com.salesforce.android.smi.network.api.auth.UserVerificationTokenRequest
    @NotNull
    public UserVerificationToken.UserVerificationType getUserVerificationType() {
        return this.userVerificationType;
    }

    public int hashCode() {
        return (((((((((((this.orgId.hashCode() * 31) + this.developerName.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.capabilitiesVersion.hashCode()) * 31) + this.clientType.hashCode()) * 31) + this.userVerificationType.hashCode()) * 31) + this.customerIdentityToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserVerificationAuthTokenRequest(orgId=" + this.orgId + ", developerName=" + this.developerName + ", deviceId=" + this.deviceId + ", capabilitiesVersion=" + this.capabilitiesVersion + ", clientType=" + this.clientType + ", userVerificationType=" + this.userVerificationType + ", customerIdentityToken=" + this.customerIdentityToken + ")";
    }
}
