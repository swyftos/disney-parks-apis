package com.disney.wdpro.shdr.deeplink.model;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/shdr/deeplink/model/DeepLinkResponse;", "Ljava/io/Serializable;", "code", "", "data", "Lcom/disney/wdpro/shdr/deeplink/model/DeepLinkData;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/shdr/deeplink/model/DeepLinkData;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/disney/wdpro/shdr/deeplink/model/DeepLinkData;", "isSuccess", "", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "deeplink_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DeepLinkResponse implements Serializable {
    private final String code;
    private final DeepLinkData data;

    public DeepLinkResponse(String str, DeepLinkData deepLinkData) {
        this.code = str;
        this.data = deepLinkData;
    }

    public static /* synthetic */ DeepLinkResponse copy$default(DeepLinkResponse deepLinkResponse, String str, DeepLinkData deepLinkData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deepLinkResponse.code;
        }
        if ((i & 2) != 0) {
            deepLinkData = deepLinkResponse.data;
        }
        return deepLinkResponse.copy(str, deepLinkData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeepLinkData getData() {
        return this.data;
    }

    public final DeepLinkResponse copy(String code, DeepLinkData data) {
        return new DeepLinkResponse(code, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeepLinkResponse)) {
            return false;
        }
        DeepLinkResponse deepLinkResponse = (DeepLinkResponse) other;
        return Intrinsics.areEqual(this.code, deepLinkResponse.code) && Intrinsics.areEqual(this.data, deepLinkResponse.data);
    }

    public final String getCode() {
        return this.code;
    }

    public final DeepLinkData getData() {
        return this.data;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        DeepLinkData deepLinkData = this.data;
        return iHashCode + (deepLinkData != null ? deepLinkData.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return Intrinsics.areEqual("0", this.code) && this.data != null;
    }

    public String toString() {
        return "DeepLinkResponse(code=" + this.code + ", data=" + this.data + ")";
    }
}
