package com.go.disney.disneycruise.dcl_vga.data.remote.models;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualAssistantAuthenticationResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0003\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0019\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/data/remote/models/VirtualAssistantAuthenticationResponse;", "", "", "isSuccessful", "", Constants.TOKEN_KEY, "statusCode", "payload", "responseTime", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "()Z", "Ljava/lang/String;", "getToken", "getStatusCode", "getPayload", "getResponseTime", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class VirtualAssistantAuthenticationResponse {
    private final boolean isSuccessful;
    private final String payload;
    private final String responseTime;
    private final String statusCode;
    private final String token;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAssistantAuthenticationResponse)) {
            return false;
        }
        VirtualAssistantAuthenticationResponse virtualAssistantAuthenticationResponse = (VirtualAssistantAuthenticationResponse) other;
        return this.isSuccessful == virtualAssistantAuthenticationResponse.isSuccessful && Intrinsics.areEqual(this.token, virtualAssistantAuthenticationResponse.token) && Intrinsics.areEqual(this.statusCode, virtualAssistantAuthenticationResponse.statusCode) && Intrinsics.areEqual(this.payload, virtualAssistantAuthenticationResponse.payload) && Intrinsics.areEqual(this.responseTime, virtualAssistantAuthenticationResponse.responseTime);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSuccessful) * 31;
        String str = this.token;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.statusCode.hashCode()) * 31) + this.payload.hashCode()) * 31) + this.responseTime.hashCode();
    }

    public String toString() {
        return "VirtualAssistantAuthenticationResponse(isSuccessful=" + this.isSuccessful + ", token=" + this.token + ", statusCode=" + this.statusCode + ", payload=" + this.payload + ", responseTime=" + this.responseTime + ")";
    }

    public VirtualAssistantAuthenticationResponse(boolean z, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str2, "statusCode");
        Intrinsics.checkNotNullParameter(str3, "payload");
        Intrinsics.checkNotNullParameter(str4, "responseTime");
        this.isSuccessful = z;
        this.token = str;
        this.statusCode = str2;
        this.payload = str3;
        this.responseTime = str4;
    }

    public /* synthetic */ VirtualAssistantAuthenticationResponse(boolean z, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4);
    }

    /* JADX INFO: renamed from: isSuccessful, reason: from getter */
    public final boolean getIsSuccessful() {
        return this.isSuccessful;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getStatusCode() {
        return this.statusCode;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final String getResponseTime() {
        return this.responseTime;
    }
}
