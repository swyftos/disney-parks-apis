package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.services.HybridWebViewEnvironment;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.google.gson.Gson;
import com.sensorsdata.sf.ui.view.UIProperty;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/GetSourceInfoAction;", "Lcom/disney/wdpro/hybrid_framework/hybridactions/HybridAction;", "environment", "Lcom/disney/wdpro/hybrid_framework/services/HybridWebViewEnvironment;", "<init>", "(Lcom/disney/wdpro/hybrid_framework/services/HybridWebViewEnvironment;)V", "getEnvironment", "()Lcom/disney/wdpro/hybrid_framework/services/HybridWebViewEnvironment;", "setEnvironment", "onAction", "", "listener", "Lcom/disney/wdpro/hybrid_framework/ui/HybridListener;", "data", "", "function", "Lcom/disney/wdpro/hybrid_framework/bridge/CallBackFunction;", "SourceInfoResponse", "SourceInfoData", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetSourceInfoAction implements HybridAction {
    private HybridWebViewEnvironment environment;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/GetSourceInfoAction$SourceInfoData;", "", "sourceId", "", "<init>", "(Ljava/lang/String;)V", "getSourceId", "()Ljava/lang/String;", "setSourceId", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SourceInfoData {
        private String sourceId;

        /* JADX WARN: Multi-variable type inference failed */
        public SourceInfoData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public SourceInfoData(String str) {
            this.sourceId = str;
        }

        public /* synthetic */ SourceInfoData(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public static /* synthetic */ SourceInfoData copy$default(SourceInfoData sourceInfoData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sourceInfoData.sourceId;
            }
            return sourceInfoData.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSourceId() {
            return this.sourceId;
        }

        public final SourceInfoData copy(String sourceId) {
            return new SourceInfoData(sourceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SourceInfoData) && Intrinsics.areEqual(this.sourceId, ((SourceInfoData) other).sourceId);
        }

        public final String getSourceId() {
            return this.sourceId;
        }

        public int hashCode() {
            String str = this.sourceId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final void setSourceId(String str) {
            this.sourceId = str;
        }

        public String toString() {
            return "SourceInfoData(sourceId=" + this.sourceId + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/GetSourceInfoAction$SourceInfoResponse;", "Lcom/disney/wdpro/hybrid_framework/model/response/base/HybridResponse;", "sourceInfo", "Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/GetSourceInfoAction$SourceInfoData;", "<init>", "(Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/GetSourceInfoAction$SourceInfoData;)V", HybridActionConstants.ACTION_GET_SOURCE_INFO, "()Lcom/disney/wdpro/hybrid_framework/hybridactions/profile/GetSourceInfoAction$SourceInfoData;", "setSourceInfo", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SourceInfoResponse extends HybridResponse {
        private SourceInfoData sourceInfo;

        public SourceInfoResponse(SourceInfoData sourceInfo) {
            Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
            this.sourceInfo = sourceInfo;
        }

        public static /* synthetic */ SourceInfoResponse copy$default(SourceInfoResponse sourceInfoResponse, SourceInfoData sourceInfoData, int i, Object obj) {
            if ((i & 1) != 0) {
                sourceInfoData = sourceInfoResponse.sourceInfo;
            }
            return sourceInfoResponse.copy(sourceInfoData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SourceInfoData getSourceInfo() {
            return this.sourceInfo;
        }

        public final SourceInfoResponse copy(SourceInfoData sourceInfo) {
            Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
            return new SourceInfoResponse(sourceInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SourceInfoResponse) && Intrinsics.areEqual(this.sourceInfo, ((SourceInfoResponse) other).sourceInfo);
        }

        public final SourceInfoData getSourceInfo() {
            return this.sourceInfo;
        }

        public int hashCode() {
            return this.sourceInfo.hashCode();
        }

        public final void setSourceInfo(SourceInfoData sourceInfoData) {
            Intrinsics.checkNotNullParameter(sourceInfoData, "<set-?>");
            this.sourceInfo = sourceInfoData;
        }

        public String toString() {
            return "SourceInfoResponse(sourceInfo=" + this.sourceInfo + ")";
        }
    }

    @Inject
    public GetSourceInfoAction(HybridWebViewEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.environment = environment;
    }

    public final HybridWebViewEnvironment getEnvironment() {
        return this.environment;
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener listener, String data, CallBackFunction function) {
        SourceInfoResponse sourceInfoResponse = new SourceInfoResponse(new SourceInfoData(this.environment.getAuthzClientId()));
        sourceInfoResponse.setResultCode(0);
        if (function != null) {
            function.onCallBack(new Gson().toJson(sourceInfoResponse));
        }
    }

    public final void setEnvironment(HybridWebViewEnvironment hybridWebViewEnvironment) {
        Intrinsics.checkNotNullParameter(hybridWebViewEnvironment, "<set-?>");
        this.environment = hybridWebViewEnvironment;
    }
}
