package com.disney.wdpro.share_lib.response;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/disney/wdpro/share_lib/response/ShareConfigsResponse;", "Ljava/io/Serializable;", "success", "", "status", "", "message", "data", "Lcom/disney/wdpro/share_lib/response/ShareConfigs;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/share_lib/response/ShareConfigs;)V", "getSuccess", "()Z", "setSuccess", "(Z)V", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "getMessage", "setMessage", "getData", "()Lcom/disney/wdpro/share_lib/response/ShareConfigs;", "setData", "(Lcom/disney/wdpro/share_lib/response/ShareConfigs;)V", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShareConfigsResponse implements Serializable {
    private ShareConfigs data;
    private String message;
    private String status;
    private boolean success;

    public ShareConfigsResponse(boolean z, String status, String message, ShareConfigs data) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(data, "data");
        this.success = z;
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public static /* synthetic */ ShareConfigsResponse copy$default(ShareConfigsResponse shareConfigsResponse, boolean z, String str, String str2, ShareConfigs shareConfigs, int i, Object obj) {
        if ((i & 1) != 0) {
            z = shareConfigsResponse.success;
        }
        if ((i & 2) != 0) {
            str = shareConfigsResponse.status;
        }
        if ((i & 4) != 0) {
            str2 = shareConfigsResponse.message;
        }
        if ((i & 8) != 0) {
            shareConfigs = shareConfigsResponse.data;
        }
        return shareConfigsResponse.copy(z, str, str2, shareConfigs);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ShareConfigs getData() {
        return this.data;
    }

    public final ShareConfigsResponse copy(boolean success, String status, String message, ShareConfigs data) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(data, "data");
        return new ShareConfigsResponse(success, status, message, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareConfigsResponse)) {
            return false;
        }
        ShareConfigsResponse shareConfigsResponse = (ShareConfigsResponse) other;
        return this.success == shareConfigsResponse.success && Intrinsics.areEqual(this.status, shareConfigsResponse.status) && Intrinsics.areEqual(this.message, shareConfigsResponse.message) && Intrinsics.areEqual(this.data, shareConfigsResponse.data);
    }

    public final ShareConfigs getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getStatus() {
        return this.status;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.success) * 31) + this.status.hashCode()) * 31) + this.message.hashCode()) * 31) + this.data.hashCode();
    }

    public final void setData(ShareConfigs shareConfigs) {
        Intrinsics.checkNotNullParameter(shareConfigs, "<set-?>");
        this.data = shareConfigs;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }

    public String toString() {
        return "ShareConfigsResponse(success=" + this.success + ", status=" + this.status + ", message=" + this.message + ", data=" + this.data + ")";
    }
}
