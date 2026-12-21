package com.go.disney.disneycruise.onboard.remote.xcontrol.models;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: XControlRegisterDeviceResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/remote/xcontrol/models/XControlRegisterDeviceResponse;", "", OnBoardMetricsAnalyticsConstants.MUSTER_SUCCESS_SCAN_RESULT, "", "code", "", "<init>", "(ZI)V", "getSuccess", "()Z", "getCode", "()I", "setCode", "(I)V", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class XControlRegisterDeviceResponse {
    private int code;
    private final boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public XControlRegisterDeviceResponse() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    public static /* synthetic */ XControlRegisterDeviceResponse copy$default(XControlRegisterDeviceResponse xControlRegisterDeviceResponse, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = xControlRegisterDeviceResponse.success;
        }
        if ((i2 & 2) != 0) {
            i = xControlRegisterDeviceResponse.code;
        }
        return xControlRegisterDeviceResponse.copy(z, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    public final XControlRegisterDeviceResponse copy(boolean success, int code) {
        return new XControlRegisterDeviceResponse(success, code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XControlRegisterDeviceResponse)) {
            return false;
        }
        XControlRegisterDeviceResponse xControlRegisterDeviceResponse = (XControlRegisterDeviceResponse) other;
        return this.success == xControlRegisterDeviceResponse.success && this.code == xControlRegisterDeviceResponse.code;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.success) * 31) + Integer.hashCode(this.code);
    }

    public String toString() {
        return "XControlRegisterDeviceResponse(success=" + this.success + ", code=" + this.code + ")";
    }

    public XControlRegisterDeviceResponse(boolean z, int i) {
        this.success = z;
        this.code = i;
    }

    public /* synthetic */ XControlRegisterDeviceResponse(boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 0 : i);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final int getCode() {
        return this.code;
    }

    public final void setCode(int i) {
        this.code = i;
    }
}
