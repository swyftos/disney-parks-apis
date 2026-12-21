package com.go.disney.disneycruise.onboard.remote.xcontrol.models;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XControlRegisterDeviceRequest.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/remote/xcontrol/models/XControlRegisterDeviceRequest;", "", "deviceIp", "", "<init>", "(Ljava/lang/String;)V", "getDeviceIp", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class XControlRegisterDeviceRequest {
    private final String deviceIp;

    /* JADX WARN: Illegal instructions before constructor call */
    public XControlRegisterDeviceRequest() {
        String str = null;
        this(str, 1, str);
    }

    public static /* synthetic */ XControlRegisterDeviceRequest copy$default(XControlRegisterDeviceRequest xControlRegisterDeviceRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xControlRegisterDeviceRequest.deviceIp;
        }
        return xControlRegisterDeviceRequest.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceIp() {
        return this.deviceIp;
    }

    public final XControlRegisterDeviceRequest copy(String deviceIp) {
        Intrinsics.checkNotNullParameter(deviceIp, "deviceIp");
        return new XControlRegisterDeviceRequest(deviceIp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof XControlRegisterDeviceRequest) && Intrinsics.areEqual(this.deviceIp, ((XControlRegisterDeviceRequest) other).deviceIp);
    }

    public int hashCode() {
        return this.deviceIp.hashCode();
    }

    public String toString() {
        return "XControlRegisterDeviceRequest(deviceIp=" + this.deviceIp + ")";
    }

    public XControlRegisterDeviceRequest(String str) {
        Intrinsics.checkNotNullParameter(str, "deviceIp");
        this.deviceIp = str;
    }

    public /* synthetic */ XControlRegisterDeviceRequest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    public final String getDeviceIp() {
        return this.deviceIp;
    }
}
