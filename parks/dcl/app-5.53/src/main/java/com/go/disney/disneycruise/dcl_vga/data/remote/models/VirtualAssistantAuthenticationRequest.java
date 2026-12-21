package com.go.disney.disneycruise.dcl_vga.data.remote.models;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualAssistantAuthenticationRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0017\u0010\fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_vga/data/remote/models/VirtualAssistantAuthenticationRequest;", "", "", AnalyticsConstants.CASTAWAY_ID, "shipName", "platform", "appVersion", "", "useGenAi", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCastawayId", "getShipName", "getPlatform", "getAppVersion", "Z", "getUseGenAi", "()Z", "dcl-vga_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class VirtualAssistantAuthenticationRequest {
    private final String appVersion;
    private final String castawayId;
    private final String platform;
    private final String shipName;

    @SerializedName("use_genai")
    private final boolean useGenAi;

    public VirtualAssistantAuthenticationRequest() {
        this(null, null, null, null, false, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAssistantAuthenticationRequest)) {
            return false;
        }
        VirtualAssistantAuthenticationRequest virtualAssistantAuthenticationRequest = (VirtualAssistantAuthenticationRequest) other;
        return Intrinsics.areEqual(this.castawayId, virtualAssistantAuthenticationRequest.castawayId) && Intrinsics.areEqual(this.shipName, virtualAssistantAuthenticationRequest.shipName) && Intrinsics.areEqual(this.platform, virtualAssistantAuthenticationRequest.platform) && Intrinsics.areEqual(this.appVersion, virtualAssistantAuthenticationRequest.appVersion) && this.useGenAi == virtualAssistantAuthenticationRequest.useGenAi;
    }

    public int hashCode() {
        return (((((((this.castawayId.hashCode() * 31) + this.shipName.hashCode()) * 31) + this.platform.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + Boolean.hashCode(this.useGenAi);
    }

    public String toString() {
        return "VirtualAssistantAuthenticationRequest(castawayId=" + this.castawayId + ", shipName=" + this.shipName + ", platform=" + this.platform + ", appVersion=" + this.appVersion + ", useGenAi=" + this.useGenAi + ")";
    }

    public VirtualAssistantAuthenticationRequest(String str, String str2, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.CASTAWAY_ID);
        Intrinsics.checkNotNullParameter(str2, "shipName");
        Intrinsics.checkNotNullParameter(str3, "platform");
        Intrinsics.checkNotNullParameter(str4, "appVersion");
        this.castawayId = str;
        this.shipName = str2;
        this.platform = str3;
        this.appVersion = str4;
        this.useGenAi = z;
    }

    public /* synthetic */ VirtualAssistantAuthenticationRequest(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "Android" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? false : z);
    }
}
