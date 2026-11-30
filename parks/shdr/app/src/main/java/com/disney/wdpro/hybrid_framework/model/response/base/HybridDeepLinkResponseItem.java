package com.disney.wdpro.hybrid_framework.model.response.base;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridDeepLinkResponseItem;", "", "callbackId", "", "data", "Lcom/disney/wdpro/hybrid_framework/model/response/base/Data;", "handlerName", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hybrid_framework/model/response/base/Data;Ljava/lang/String;)V", "getCallbackId", "()Ljava/lang/String;", "getData", "()Lcom/disney/wdpro/hybrid_framework/model/response/base/Data;", "getHandlerName", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HybridDeepLinkResponseItem {
    private final String callbackId;
    private final Data data;
    private final String handlerName;

    public HybridDeepLinkResponseItem(String callbackId, Data data, String handlerName) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(handlerName, "handlerName");
        this.callbackId = callbackId;
        this.data = data;
        this.handlerName = handlerName;
    }

    public static /* synthetic */ HybridDeepLinkResponseItem copy$default(HybridDeepLinkResponseItem hybridDeepLinkResponseItem, String str, Data data, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hybridDeepLinkResponseItem.callbackId;
        }
        if ((i & 2) != 0) {
            data = hybridDeepLinkResponseItem.data;
        }
        if ((i & 4) != 0) {
            str2 = hybridDeepLinkResponseItem.handlerName;
        }
        return hybridDeepLinkResponseItem.copy(str, data, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCallbackId() {
        return this.callbackId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Data getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHandlerName() {
        return this.handlerName;
    }

    public final HybridDeepLinkResponseItem copy(String callbackId, Data data, String handlerName) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(handlerName, "handlerName");
        return new HybridDeepLinkResponseItem(callbackId, data, handlerName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HybridDeepLinkResponseItem)) {
            return false;
        }
        HybridDeepLinkResponseItem hybridDeepLinkResponseItem = (HybridDeepLinkResponseItem) other;
        return Intrinsics.areEqual(this.callbackId, hybridDeepLinkResponseItem.callbackId) && Intrinsics.areEqual(this.data, hybridDeepLinkResponseItem.data) && Intrinsics.areEqual(this.handlerName, hybridDeepLinkResponseItem.handlerName);
    }

    public final String getCallbackId() {
        return this.callbackId;
    }

    public final Data getData() {
        return this.data;
    }

    public final String getHandlerName() {
        return this.handlerName;
    }

    public int hashCode() {
        return (((this.callbackId.hashCode() * 31) + this.data.hashCode()) * 31) + this.handlerName.hashCode();
    }

    public String toString() {
        return "HybridDeepLinkResponseItem(callbackId=" + this.callbackId + ", data=" + this.data + ", handlerName=" + this.handlerName + ")";
    }
}
