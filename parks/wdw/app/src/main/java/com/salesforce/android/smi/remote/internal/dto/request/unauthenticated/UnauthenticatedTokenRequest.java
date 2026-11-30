package com.salesforce.android.smi.remote.internal.dto.request.unauthenticated;

import com.salesforce.android.smi.network.data.domain.auth.Auth;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/dto/request/unauthenticated/UnauthenticatedTokenRequest;", "Lcom/salesforce/android/smi/remote/internal/dto/request/unauthenticated/AuthorizationTokensRequest;", "orgId", "", "developerName", "deviceId", Auth.CAPABILITIES_KEY, "clientType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOrgId", "()Ljava/lang/String;", "getDeveloperName", "getDeviceId", "getCapabilitiesVersion", "getClientType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UnauthenticatedTokenRequest implements AuthorizationTokensRequest {

    @NotNull
    private final String capabilitiesVersion;

    @NotNull
    private final String clientType;

    @NotNull
    private final String developerName;

    @NotNull
    private final String deviceId;

    @NotNull
    private final String orgId;

    public UnauthenticatedTokenRequest(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "orgId");
        Intrinsics.checkNotNullParameter(str2, "developerName");
        Intrinsics.checkNotNullParameter(str3, "deviceId");
        Intrinsics.checkNotNullParameter(str4, Auth.CAPABILITIES_KEY);
        Intrinsics.checkNotNullParameter(str5, "clientType");
        this.orgId = str;
        this.developerName = str2;
        this.deviceId = str3;
        this.capabilitiesVersion = str4;
        this.clientType = str5;
    }

    public static /* synthetic */ UnauthenticatedTokenRequest copy$default(UnauthenticatedTokenRequest unauthenticatedTokenRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = unauthenticatedTokenRequest.orgId;
        }
        if ((i & 2) != 0) {
            str2 = unauthenticatedTokenRequest.developerName;
        }
        if ((i & 4) != 0) {
            str3 = unauthenticatedTokenRequest.deviceId;
        }
        if ((i & 8) != 0) {
            str4 = unauthenticatedTokenRequest.capabilitiesVersion;
        }
        if ((i & 16) != 0) {
            str5 = unauthenticatedTokenRequest.clientType;
        }
        String str6 = str5;
        String str7 = str3;
        return unauthenticatedTokenRequest.copy(str, str2, str7, str4, str6);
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
    public final UnauthenticatedTokenRequest copy(@NotNull String orgId, @NotNull String developerName, @NotNull String deviceId, @NotNull String capabilitiesVersion, @NotNull String clientType) {
        Intrinsics.checkNotNullParameter(orgId, "orgId");
        Intrinsics.checkNotNullParameter(developerName, "developerName");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(capabilitiesVersion, Auth.CAPABILITIES_KEY);
        Intrinsics.checkNotNullParameter(clientType, "clientType");
        return new UnauthenticatedTokenRequest(orgId, developerName, deviceId, capabilitiesVersion, clientType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnauthenticatedTokenRequest)) {
            return false;
        }
        UnauthenticatedTokenRequest unauthenticatedTokenRequest = (UnauthenticatedTokenRequest) other;
        return Intrinsics.areEqual(this.orgId, unauthenticatedTokenRequest.orgId) && Intrinsics.areEqual(this.developerName, unauthenticatedTokenRequest.developerName) && Intrinsics.areEqual(this.deviceId, unauthenticatedTokenRequest.deviceId) && Intrinsics.areEqual(this.capabilitiesVersion, unauthenticatedTokenRequest.capabilitiesVersion) && Intrinsics.areEqual(this.clientType, unauthenticatedTokenRequest.clientType);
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

    public int hashCode() {
        return (((((((this.orgId.hashCode() * 31) + this.developerName.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.capabilitiesVersion.hashCode()) * 31) + this.clientType.hashCode();
    }

    @NotNull
    public String toString() {
        return "UnauthenticatedTokenRequest(orgId=" + this.orgId + ", developerName=" + this.developerName + ", deviceId=" + this.deviceId + ", capabilitiesVersion=" + this.capabilitiesVersion + ", clientType=" + this.clientType + ")";
    }
}
