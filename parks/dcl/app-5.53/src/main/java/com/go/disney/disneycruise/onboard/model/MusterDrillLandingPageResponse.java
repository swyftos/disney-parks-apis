package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.JsonElement;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse;", "Ljava/io/Serializable;", OnBoardMetricsAnalyticsConstants.MUSTER_LANDING, "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$Landing;", "musterDrillLearnMore", "Lcom/go/disney/disneycruise/onboard/model/GenericResponse;", "checkInFlow", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$Landing;Lcom/go/disney/disneycruise/onboard/model/GenericResponse;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow;)V", "getMusterLanding", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$Landing;", "getMusterDrillLearnMore", "()Lcom/go/disney/disneycruise/onboard/model/GenericResponse;", "getCheckInFlow", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Landing", "CheckInFlow", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MusterDrillLandingPageResponse implements Serializable {
    private final CheckInFlow checkInFlow;
    private final GenericResponse musterDrillLearnMore;
    private final Landing musterLanding;

    public static /* synthetic */ MusterDrillLandingPageResponse copy$default(MusterDrillLandingPageResponse musterDrillLandingPageResponse, Landing landing, GenericResponse genericResponse, CheckInFlow checkInFlow, int i, Object obj) {
        if ((i & 1) != 0) {
            landing = musterDrillLandingPageResponse.musterLanding;
        }
        if ((i & 2) != 0) {
            genericResponse = musterDrillLandingPageResponse.musterDrillLearnMore;
        }
        if ((i & 4) != 0) {
            checkInFlow = musterDrillLandingPageResponse.checkInFlow;
        }
        return musterDrillLandingPageResponse.copy(landing, genericResponse, checkInFlow);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Landing getMusterLanding() {
        return this.musterLanding;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GenericResponse getMusterDrillLearnMore() {
        return this.musterDrillLearnMore;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CheckInFlow getCheckInFlow() {
        return this.checkInFlow;
    }

    public final MusterDrillLandingPageResponse copy(Landing musterLanding, GenericResponse musterDrillLearnMore, CheckInFlow checkInFlow) {
        Intrinsics.checkNotNullParameter(musterDrillLearnMore, "musterDrillLearnMore");
        Intrinsics.checkNotNullParameter(checkInFlow, "checkInFlow");
        return new MusterDrillLandingPageResponse(musterLanding, musterDrillLearnMore, checkInFlow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MusterDrillLandingPageResponse)) {
            return false;
        }
        MusterDrillLandingPageResponse musterDrillLandingPageResponse = (MusterDrillLandingPageResponse) other;
        return Intrinsics.areEqual(this.musterLanding, musterDrillLandingPageResponse.musterLanding) && Intrinsics.areEqual(this.musterDrillLearnMore, musterDrillLandingPageResponse.musterDrillLearnMore) && Intrinsics.areEqual(this.checkInFlow, musterDrillLandingPageResponse.checkInFlow);
    }

    public int hashCode() {
        Landing landing = this.musterLanding;
        return ((((landing == null ? 0 : landing.hashCode()) * 31) + this.musterDrillLearnMore.hashCode()) * 31) + this.checkInFlow.hashCode();
    }

    public String toString() {
        return "MusterDrillLandingPageResponse(musterLanding=" + this.musterLanding + ", musterDrillLearnMore=" + this.musterDrillLearnMore + ", checkInFlow=" + this.checkInFlow + ")";
    }

    public MusterDrillLandingPageResponse(Landing landing, GenericResponse genericResponse, CheckInFlow checkInFlow) {
        Intrinsics.checkNotNullParameter(genericResponse, "musterDrillLearnMore");
        Intrinsics.checkNotNullParameter(checkInFlow, "checkInFlow");
        this.musterLanding = landing;
        this.musterDrillLearnMore = genericResponse;
        this.checkInFlow = checkInFlow;
    }

    public /* synthetic */ MusterDrillLandingPageResponse(Landing landing, GenericResponse genericResponse, CheckInFlow checkInFlow, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : landing, genericResponse, checkInFlow);
    }

    public final Landing getMusterLanding() {
        return this.musterLanding;
    }

    public final GenericResponse getMusterDrillLearnMore() {
        return this.musterDrillLearnMore;
    }

    public final CheckInFlow getCheckInFlow() {
        return this.checkInFlow;
    }

    /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$Landing;", "", "code", "", OnBoardMetricsAnalyticsConstants.HEADER, "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", OnBoardMetricsAnalyticsConstants.SECTIONS, "Lcom/google/gson/JsonElement;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;Lcom/google/gson/JsonElement;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getCode", "()Ljava/lang/String;", "getHeader", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "getSections", "()Lcom/google/gson/JsonElement;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class Landing {
        private final String code;
        private final Analytics dismissAnalytics;
        private final Template210 header;
        private final JsonElement sections;
        private final Analytics stateAnalytics;

        public static /* synthetic */ Landing copy$default(Landing landing, String str, Template210 template210, JsonElement jsonElement, Analytics analytics, Analytics analytics2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = landing.code;
            }
            if ((i & 2) != 0) {
                template210 = landing.header;
            }
            if ((i & 4) != 0) {
                jsonElement = landing.sections;
            }
            if ((i & 8) != 0) {
                analytics = landing.stateAnalytics;
            }
            if ((i & 16) != 0) {
                analytics2 = landing.dismissAnalytics;
            }
            Analytics analytics3 = analytics2;
            JsonElement jsonElement2 = jsonElement;
            return landing.copy(str, template210, jsonElement2, analytics, analytics3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Template210 getHeader() {
            return this.header;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getSections() {
            return this.sections;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Analytics getStateAnalytics() {
            return this.stateAnalytics;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Analytics getDismissAnalytics() {
            return this.dismissAnalytics;
        }

        public final Landing copy(String code, Template210 header, JsonElement sections, Analytics stateAnalytics, Analytics dismissAnalytics) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(header, OnBoardMetricsAnalyticsConstants.HEADER);
            Intrinsics.checkNotNullParameter(stateAnalytics, "stateAnalytics");
            Intrinsics.checkNotNullParameter(dismissAnalytics, "dismissAnalytics");
            return new Landing(code, header, sections, stateAnalytics, dismissAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Landing)) {
                return false;
            }
            Landing landing = (Landing) other;
            return Intrinsics.areEqual(this.code, landing.code) && Intrinsics.areEqual(this.header, landing.header) && Intrinsics.areEqual(this.sections, landing.sections) && Intrinsics.areEqual(this.stateAnalytics, landing.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, landing.dismissAnalytics);
        }

        public int hashCode() {
            int iHashCode = ((this.code.hashCode() * 31) + this.header.hashCode()) * 31;
            JsonElement jsonElement = this.sections;
            return ((((iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31) + this.stateAnalytics.hashCode()) * 31) + this.dismissAnalytics.hashCode();
        }

        public String toString() {
            return "Landing(code=" + this.code + ", header=" + this.header + ", sections=" + this.sections + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ")";
        }

        public Landing(String str, Template210 template210, JsonElement jsonElement, Analytics analytics, Analytics analytics2) {
            Intrinsics.checkNotNullParameter(str, "code");
            Intrinsics.checkNotNullParameter(template210, OnBoardMetricsAnalyticsConstants.HEADER);
            Intrinsics.checkNotNullParameter(analytics, "stateAnalytics");
            Intrinsics.checkNotNullParameter(analytics2, "dismissAnalytics");
            this.code = str;
            this.header = template210;
            this.sections = jsonElement;
            this.stateAnalytics = analytics;
            this.dismissAnalytics = analytics2;
        }

        public final String getCode() {
            return this.code;
        }

        public final Template210 getHeader() {
            return this.header;
        }

        public final JsonElement getSections() {
            return this.sections;
        }

        public final Analytics getStateAnalytics() {
            return this.stateAnalytics;
        }

        public final Analytics getDismissAnalytics() {
            return this.dismissAnalytics;
        }
    }

    /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0005*+,-.BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J]\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006/"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow;", "", "status", "", "flowState", "mapScreen", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen;", "directionScreen", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$DirectionScreen;", "confirmPartyScreen", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen;", "drillInstructionsScreen", "scanSignScreen", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$DirectionScreen;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen;)V", "getStatus", "()Ljava/lang/String;", "getFlowState", "getMapScreen", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen;", "getDirectionScreen", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$DirectionScreen;", "getConfirmPartyScreen", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen;", "getDrillInstructionsScreen", "getScanSignScreen", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "DirectionScreen", "MapScreen", "Section", "CheckInScreen", "ScanSignScreen", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class CheckInFlow {
        private final CheckInScreen confirmPartyScreen;
        private final DirectionScreen directionScreen;
        private final CheckInScreen drillInstructionsScreen;
        private final String flowState;
        private final MapScreen mapScreen;
        private final ScanSignScreen scanSignScreen;
        private final String status;

        public static /* synthetic */ CheckInFlow copy$default(CheckInFlow checkInFlow, String str, String str2, MapScreen mapScreen, DirectionScreen directionScreen, CheckInScreen checkInScreen, CheckInScreen checkInScreen2, ScanSignScreen scanSignScreen, int i, Object obj) {
            if ((i & 1) != 0) {
                str = checkInFlow.status;
            }
            if ((i & 2) != 0) {
                str2 = checkInFlow.flowState;
            }
            if ((i & 4) != 0) {
                mapScreen = checkInFlow.mapScreen;
            }
            if ((i & 8) != 0) {
                directionScreen = checkInFlow.directionScreen;
            }
            if ((i & 16) != 0) {
                checkInScreen = checkInFlow.confirmPartyScreen;
            }
            if ((i & 32) != 0) {
                checkInScreen2 = checkInFlow.drillInstructionsScreen;
            }
            if ((i & 64) != 0) {
                scanSignScreen = checkInFlow.scanSignScreen;
            }
            CheckInScreen checkInScreen3 = checkInScreen2;
            ScanSignScreen scanSignScreen2 = scanSignScreen;
            CheckInScreen checkInScreen4 = checkInScreen;
            MapScreen mapScreen2 = mapScreen;
            return checkInFlow.copy(str, str2, mapScreen2, directionScreen, checkInScreen4, checkInScreen3, scanSignScreen2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFlowState() {
            return this.flowState;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MapScreen getMapScreen() {
            return this.mapScreen;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final DirectionScreen getDirectionScreen() {
            return this.directionScreen;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final CheckInScreen getConfirmPartyScreen() {
            return this.confirmPartyScreen;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final CheckInScreen getDrillInstructionsScreen() {
            return this.drillInstructionsScreen;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final ScanSignScreen getScanSignScreen() {
            return this.scanSignScreen;
        }

        public final CheckInFlow copy(String status, String flowState, MapScreen mapScreen, DirectionScreen directionScreen, CheckInScreen confirmPartyScreen, CheckInScreen drillInstructionsScreen, ScanSignScreen scanSignScreen) {
            return new CheckInFlow(status, flowState, mapScreen, directionScreen, confirmPartyScreen, drillInstructionsScreen, scanSignScreen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckInFlow)) {
                return false;
            }
            CheckInFlow checkInFlow = (CheckInFlow) other;
            return Intrinsics.areEqual(this.status, checkInFlow.status) && Intrinsics.areEqual(this.flowState, checkInFlow.flowState) && Intrinsics.areEqual(this.mapScreen, checkInFlow.mapScreen) && Intrinsics.areEqual(this.directionScreen, checkInFlow.directionScreen) && Intrinsics.areEqual(this.confirmPartyScreen, checkInFlow.confirmPartyScreen) && Intrinsics.areEqual(this.drillInstructionsScreen, checkInFlow.drillInstructionsScreen) && Intrinsics.areEqual(this.scanSignScreen, checkInFlow.scanSignScreen);
        }

        public int hashCode() {
            String str = this.status;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.flowState;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            MapScreen mapScreen = this.mapScreen;
            int iHashCode3 = (iHashCode2 + (mapScreen == null ? 0 : mapScreen.hashCode())) * 31;
            DirectionScreen directionScreen = this.directionScreen;
            int iHashCode4 = (iHashCode3 + (directionScreen == null ? 0 : directionScreen.hashCode())) * 31;
            CheckInScreen checkInScreen = this.confirmPartyScreen;
            int iHashCode5 = (iHashCode4 + (checkInScreen == null ? 0 : checkInScreen.hashCode())) * 31;
            CheckInScreen checkInScreen2 = this.drillInstructionsScreen;
            int iHashCode6 = (iHashCode5 + (checkInScreen2 == null ? 0 : checkInScreen2.hashCode())) * 31;
            ScanSignScreen scanSignScreen = this.scanSignScreen;
            return iHashCode6 + (scanSignScreen != null ? scanSignScreen.hashCode() : 0);
        }

        public String toString() {
            return "CheckInFlow(status=" + this.status + ", flowState=" + this.flowState + ", mapScreen=" + this.mapScreen + ", directionScreen=" + this.directionScreen + ", confirmPartyScreen=" + this.confirmPartyScreen + ", drillInstructionsScreen=" + this.drillInstructionsScreen + ", scanSignScreen=" + this.scanSignScreen + ")";
        }

        public CheckInFlow(String str, String str2, MapScreen mapScreen, DirectionScreen directionScreen, CheckInScreen checkInScreen, CheckInScreen checkInScreen2, ScanSignScreen scanSignScreen) {
            this.status = str;
            this.flowState = str2;
            this.mapScreen = mapScreen;
            this.directionScreen = directionScreen;
            this.confirmPartyScreen = checkInScreen;
            this.drillInstructionsScreen = checkInScreen2;
            this.scanSignScreen = scanSignScreen;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getFlowState() {
            return this.flowState;
        }

        public final MapScreen getMapScreen() {
            return this.mapScreen;
        }

        public final DirectionScreen getDirectionScreen() {
            return this.directionScreen;
        }

        public final CheckInScreen getConfirmPartyScreen() {
            return this.confirmPartyScreen;
        }

        public final CheckInScreen getDrillInstructionsScreen() {
            return this.drillInstructionsScreen;
        }

        public final ScanSignScreen getScanSignScreen() {
            return this.scanSignScreen;
        }

        /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$DirectionScreen;", "", "content", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$DirectionScreen$Content;", "contentAccessibility", "directions", "", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$Section;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$DirectionScreen$Content;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$DirectionScreen$Content;Ljava/util/List;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getContent", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$DirectionScreen$Content;", "getContentAccessibility", "getDirections", "()Ljava/util/List;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Content", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class DirectionScreen {
            private final Content content;
            private final Content contentAccessibility;
            private final List<Section> directions;
            private final Analytics dismissAnalytics;
            private final Analytics stateAnalytics;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DirectionScreen copy$default(DirectionScreen directionScreen, Content content, Content content2, List list, Analytics analytics, Analytics analytics2, int i, Object obj) {
                if ((i & 1) != 0) {
                    content = directionScreen.content;
                }
                if ((i & 2) != 0) {
                    content2 = directionScreen.contentAccessibility;
                }
                if ((i & 4) != 0) {
                    list = directionScreen.directions;
                }
                if ((i & 8) != 0) {
                    analytics = directionScreen.stateAnalytics;
                }
                if ((i & 16) != 0) {
                    analytics2 = directionScreen.dismissAnalytics;
                }
                Analytics analytics3 = analytics2;
                List list2 = list;
                return directionScreen.copy(content, content2, list2, analytics, analytics3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Content getContent() {
                return this.content;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Content getContentAccessibility() {
                return this.contentAccessibility;
            }

            public final List<Section> component3() {
                return this.directions;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final Analytics getStateAnalytics() {
                return this.stateAnalytics;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final Analytics getDismissAnalytics() {
                return this.dismissAnalytics;
            }

            public final DirectionScreen copy(Content content, Content contentAccessibility, List<Section> directions, Analytics stateAnalytics, Analytics dismissAnalytics) {
                Intrinsics.checkNotNullParameter(stateAnalytics, "stateAnalytics");
                Intrinsics.checkNotNullParameter(dismissAnalytics, "dismissAnalytics");
                return new DirectionScreen(content, contentAccessibility, directions, stateAnalytics, dismissAnalytics);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DirectionScreen)) {
                    return false;
                }
                DirectionScreen directionScreen = (DirectionScreen) other;
                return Intrinsics.areEqual(this.content, directionScreen.content) && Intrinsics.areEqual(this.contentAccessibility, directionScreen.contentAccessibility) && Intrinsics.areEqual(this.directions, directionScreen.directions) && Intrinsics.areEqual(this.stateAnalytics, directionScreen.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, directionScreen.dismissAnalytics);
            }

            public int hashCode() {
                Content content = this.content;
                int iHashCode = (content == null ? 0 : content.hashCode()) * 31;
                Content content2 = this.contentAccessibility;
                int iHashCode2 = (iHashCode + (content2 == null ? 0 : content2.hashCode())) * 31;
                List<Section> list = this.directions;
                return ((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.stateAnalytics.hashCode()) * 31) + this.dismissAnalytics.hashCode();
            }

            public String toString() {
                return "DirectionScreen(content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", directions=" + this.directions + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ")";
            }

            public DirectionScreen(Content content, Content content2, List<Section> list, Analytics analytics, Analytics analytics2) {
                Intrinsics.checkNotNullParameter(analytics, "stateAnalytics");
                Intrinsics.checkNotNullParameter(analytics2, "dismissAnalytics");
                this.content = content;
                this.contentAccessibility = content2;
                this.directions = list;
                this.stateAnalytics = analytics;
                this.dismissAnalytics = analytics2;
            }

            public final Content getContent() {
                return this.content;
            }

            public final Content getContentAccessibility() {
                return this.contentAccessibility;
            }

            public final List<Section> getDirections() {
                return this.directions;
            }

            public final Analytics getStateAnalytics() {
                return this.stateAnalytics;
            }

            public final Analytics getDismissAnalytics() {
                return this.dismissAnalytics;
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$DirectionScreen$Content;", "", OnBoardMetricsAnalyticsConstants.HEADER, "", "<init>", "(Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Content {
                private final String header;

                public static /* synthetic */ Content copy$default(Content content, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = content.header;
                    }
                    return content.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getHeader() {
                    return this.header;
                }

                public final Content copy(String header) {
                    return new Content(header);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Content) && Intrinsics.areEqual(this.header, ((Content) other).header);
                }

                public int hashCode() {
                    String str = this.header;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Content(header=" + this.header + ")";
                }

                public Content(String str) {
                    this.header = str;
                }

                public final String getHeader() {
                    return this.header;
                }
            }
        }

        /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
        @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0006234567BO\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u0010HÆ\u0003Ja\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u000201HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00068"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen;", "", "mapMedia", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$MapMedia;", AnalyticsConstants.WEB_FLOW_ERROR, "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Error;", "content", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Content;", "contentAccessibility", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$ContentAccessibility;", "buttons", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Buttons;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "functionalAnalytics", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$FunctionalAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$MapMedia;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Error;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Content;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$ContentAccessibility;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Buttons;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$FunctionalAnalytics;)V", "getMapMedia", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$MapMedia;", "getError", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Error;", "getContent", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Content;", "getContentAccessibility", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$ContentAccessibility;", "getButtons", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Buttons;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "getFunctionalAnalytics", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$FunctionalAnalytics;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "MapMedia", AnalyticsConstants.RESERVATION_LIST_ERROR_PAGE_VARIANT, "Content", "ContentAccessibility", "Buttons", "FunctionalAnalytics", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class MapScreen {
            private final Buttons buttons;
            private final Content content;
            private final ContentAccessibility contentAccessibility;
            private final Analytics dismissAnalytics;
            private final Error error;
            private final FunctionalAnalytics functionalAnalytics;
            private final MapMedia mapMedia;
            private final Analytics stateAnalytics;

            public static /* synthetic */ MapScreen copy$default(MapScreen mapScreen, MapMedia mapMedia, Error error, Content content, ContentAccessibility contentAccessibility, Buttons buttons, Analytics analytics, Analytics analytics2, FunctionalAnalytics functionalAnalytics, int i, Object obj) {
                if ((i & 1) != 0) {
                    mapMedia = mapScreen.mapMedia;
                }
                if ((i & 2) != 0) {
                    error = mapScreen.error;
                }
                if ((i & 4) != 0) {
                    content = mapScreen.content;
                }
                if ((i & 8) != 0) {
                    contentAccessibility = mapScreen.contentAccessibility;
                }
                if ((i & 16) != 0) {
                    buttons = mapScreen.buttons;
                }
                if ((i & 32) != 0) {
                    analytics = mapScreen.stateAnalytics;
                }
                if ((i & 64) != 0) {
                    analytics2 = mapScreen.dismissAnalytics;
                }
                if ((i & 128) != 0) {
                    functionalAnalytics = mapScreen.functionalAnalytics;
                }
                Analytics analytics3 = analytics2;
                FunctionalAnalytics functionalAnalytics2 = functionalAnalytics;
                Buttons buttons2 = buttons;
                Analytics analytics4 = analytics;
                return mapScreen.copy(mapMedia, error, content, contentAccessibility, buttons2, analytics4, analytics3, functionalAnalytics2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MapMedia getMapMedia() {
                return this.mapMedia;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Error getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Content getContent() {
                return this.content;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final ContentAccessibility getContentAccessibility() {
                return this.contentAccessibility;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final Buttons getButtons() {
                return this.buttons;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final Analytics getStateAnalytics() {
                return this.stateAnalytics;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final Analytics getDismissAnalytics() {
                return this.dismissAnalytics;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final FunctionalAnalytics getFunctionalAnalytics() {
                return this.functionalAnalytics;
            }

            public final MapScreen copy(MapMedia mapMedia, Error error, Content content, ContentAccessibility contentAccessibility, Buttons buttons, Analytics stateAnalytics, Analytics dismissAnalytics, FunctionalAnalytics functionalAnalytics) {
                Intrinsics.checkNotNullParameter(error, AnalyticsConstants.WEB_FLOW_ERROR);
                Intrinsics.checkNotNullParameter(stateAnalytics, "stateAnalytics");
                Intrinsics.checkNotNullParameter(dismissAnalytics, "dismissAnalytics");
                Intrinsics.checkNotNullParameter(functionalAnalytics, "functionalAnalytics");
                return new MapScreen(mapMedia, error, content, contentAccessibility, buttons, stateAnalytics, dismissAnalytics, functionalAnalytics);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MapScreen)) {
                    return false;
                }
                MapScreen mapScreen = (MapScreen) other;
                return Intrinsics.areEqual(this.mapMedia, mapScreen.mapMedia) && Intrinsics.areEqual(this.error, mapScreen.error) && Intrinsics.areEqual(this.content, mapScreen.content) && Intrinsics.areEqual(this.contentAccessibility, mapScreen.contentAccessibility) && Intrinsics.areEqual(this.buttons, mapScreen.buttons) && Intrinsics.areEqual(this.stateAnalytics, mapScreen.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, mapScreen.dismissAnalytics) && Intrinsics.areEqual(this.functionalAnalytics, mapScreen.functionalAnalytics);
            }

            public int hashCode() {
                MapMedia mapMedia = this.mapMedia;
                int iHashCode = (((mapMedia == null ? 0 : mapMedia.hashCode()) * 31) + this.error.hashCode()) * 31;
                Content content = this.content;
                int iHashCode2 = (iHashCode + (content == null ? 0 : content.hashCode())) * 31;
                ContentAccessibility contentAccessibility = this.contentAccessibility;
                int iHashCode3 = (iHashCode2 + (contentAccessibility == null ? 0 : contentAccessibility.hashCode())) * 31;
                Buttons buttons = this.buttons;
                return ((((((iHashCode3 + (buttons != null ? buttons.hashCode() : 0)) * 31) + this.stateAnalytics.hashCode()) * 31) + this.dismissAnalytics.hashCode()) * 31) + this.functionalAnalytics.hashCode();
            }

            public String toString() {
                return "MapScreen(mapMedia=" + this.mapMedia + ", error=" + this.error + ", content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", buttons=" + this.buttons + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ", functionalAnalytics=" + this.functionalAnalytics + ")";
            }

            public MapScreen(MapMedia mapMedia, Error error, Content content, ContentAccessibility contentAccessibility, Buttons buttons, Analytics analytics, Analytics analytics2, FunctionalAnalytics functionalAnalytics) {
                Intrinsics.checkNotNullParameter(error, AnalyticsConstants.WEB_FLOW_ERROR);
                Intrinsics.checkNotNullParameter(analytics, "stateAnalytics");
                Intrinsics.checkNotNullParameter(analytics2, "dismissAnalytics");
                Intrinsics.checkNotNullParameter(functionalAnalytics, "functionalAnalytics");
                this.mapMedia = mapMedia;
                this.error = error;
                this.content = content;
                this.contentAccessibility = contentAccessibility;
                this.buttons = buttons;
                this.stateAnalytics = analytics;
                this.dismissAnalytics = analytics2;
                this.functionalAnalytics = functionalAnalytics;
            }

            public final MapMedia getMapMedia() {
                return this.mapMedia;
            }

            public final Error getError() {
                return this.error;
            }

            public final Content getContent() {
                return this.content;
            }

            public final ContentAccessibility getContentAccessibility() {
                return this.contentAccessibility;
            }

            public final Buttons getButtons() {
                return this.buttons;
            }

            public final Analytics getStateAnalytics() {
                return this.stateAnalytics;
            }

            public final Analytics getDismissAnalytics() {
                return this.dismissAnalytics;
            }

            public final FunctionalAnalytics getFunctionalAnalytics() {
                return this.functionalAnalytics;
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$MapMedia;", "", "type", "", "url", "alt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getUrl", "getAlt", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class MapMedia {
                private final String alt;
                private final String type;
                private final String url;

                public static /* synthetic */ MapMedia copy$default(MapMedia mapMedia, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = mapMedia.type;
                    }
                    if ((i & 2) != 0) {
                        str2 = mapMedia.url;
                    }
                    if ((i & 4) != 0) {
                        str3 = mapMedia.alt;
                    }
                    return mapMedia.copy(str, str2, str3);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getUrl() {
                    return this.url;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getAlt() {
                    return this.alt;
                }

                public final MapMedia copy(String type, String url, String alt) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    return new MapMedia(type, url, alt);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof MapMedia)) {
                        return false;
                    }
                    MapMedia mapMedia = (MapMedia) other;
                    return Intrinsics.areEqual(this.type, mapMedia.type) && Intrinsics.areEqual(this.url, mapMedia.url) && Intrinsics.areEqual(this.alt, mapMedia.alt);
                }

                public int hashCode() {
                    String str = this.type;
                    int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.url.hashCode()) * 31;
                    String str2 = this.alt;
                    return iHashCode + (str2 != null ? str2.hashCode() : 0);
                }

                public String toString() {
                    return "MapMedia(type=" + this.type + ", url=" + this.url + ", alt=" + this.alt + ")";
                }

                public MapMedia(String str, String str2, String str3) {
                    Intrinsics.checkNotNullParameter(str2, "url");
                    this.type = str;
                    this.url = str2;
                    this.alt = str3;
                }

                public final String getType() {
                    return this.type;
                }

                public final String getUrl() {
                    return this.url;
                }

                public final String getAlt() {
                    return this.alt;
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Error;", "", "icon", "", "title", "alt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "getTitle", "getAlt", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Error {
                private final String alt;
                private final String icon;
                private final String title;

                public static /* synthetic */ Error copy$default(Error error, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = error.icon;
                    }
                    if ((i & 2) != 0) {
                        str2 = error.title;
                    }
                    if ((i & 4) != 0) {
                        str3 = error.alt;
                    }
                    return error.copy(str, str2, str3);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getIcon() {
                    return this.icon;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getAlt() {
                    return this.alt;
                }

                public final Error copy(String icon, String title, String alt) {
                    Intrinsics.checkNotNullParameter(icon, "icon");
                    Intrinsics.checkNotNullParameter(title, "title");
                    return new Error(icon, title, alt);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Error)) {
                        return false;
                    }
                    Error error = (Error) other;
                    return Intrinsics.areEqual(this.icon, error.icon) && Intrinsics.areEqual(this.title, error.title) && Intrinsics.areEqual(this.alt, error.alt);
                }

                public int hashCode() {
                    int iHashCode = ((this.icon.hashCode() * 31) + this.title.hashCode()) * 31;
                    String str = this.alt;
                    return iHashCode + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "Error(icon=" + this.icon + ", title=" + this.title + ", alt=" + this.alt + ")";
                }

                public Error(String str, String str2, String str3) {
                    Intrinsics.checkNotNullParameter(str, "icon");
                    Intrinsics.checkNotNullParameter(str2, "title");
                    this.icon = str;
                    this.title = str2;
                    this.alt = str3;
                }

                public final String getIcon() {
                    return this.icon;
                }

                public final String getTitle() {
                    return this.title;
                }

                public final String getAlt() {
                    return this.alt;
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Content;", "", OnBoardMetricsAnalyticsConstants.HEADER, "", "title", "subtitle", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Content {
                private final String header;
                private final String subtitle;
                private final String text;
                private final String title;

                public static /* synthetic */ Content copy$default(Content content, String str, String str2, String str3, String str4, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = content.header;
                    }
                    if ((i & 2) != 0) {
                        str2 = content.title;
                    }
                    if ((i & 4) != 0) {
                        str3 = content.subtitle;
                    }
                    if ((i & 8) != 0) {
                        str4 = content.text;
                    }
                    return content.copy(str, str2, str3, str4);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getHeader() {
                    return this.header;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getSubtitle() {
                    return this.subtitle;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getText() {
                    return this.text;
                }

                public final Content copy(String header, String title, String subtitle, String text) {
                    return new Content(header, title, subtitle, text);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Content)) {
                        return false;
                    }
                    Content content = (Content) other;
                    return Intrinsics.areEqual(this.header, content.header) && Intrinsics.areEqual(this.title, content.title) && Intrinsics.areEqual(this.subtitle, content.subtitle) && Intrinsics.areEqual(this.text, content.text);
                }

                public int hashCode() {
                    String str = this.header;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.title;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.subtitle;
                    int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.text;
                    return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
                }

                public String toString() {
                    return "Content(header=" + this.header + ", title=" + this.title + ", subtitle=" + this.subtitle + ", text=" + this.text + ")";
                }

                public Content(String str, String str2, String str3, String str4) {
                    this.header = str;
                    this.title = str2;
                    this.subtitle = str3;
                    this.text = str4;
                }

                public final String getHeader() {
                    return this.header;
                }

                public final String getTitle() {
                    return this.title;
                }

                public final String getSubtitle() {
                    return this.subtitle;
                }

                public final String getText() {
                    return this.text;
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$ContentAccessibility;", "", OnBoardMetricsAnalyticsConstants.HEADER, "", "title", "subtitle", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeader", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class ContentAccessibility {
                private final String header;
                private final String subtitle;
                private final String text;
                private final String title;

                public static /* synthetic */ ContentAccessibility copy$default(ContentAccessibility contentAccessibility, String str, String str2, String str3, String str4, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = contentAccessibility.header;
                    }
                    if ((i & 2) != 0) {
                        str2 = contentAccessibility.title;
                    }
                    if ((i & 4) != 0) {
                        str3 = contentAccessibility.subtitle;
                    }
                    if ((i & 8) != 0) {
                        str4 = contentAccessibility.text;
                    }
                    return contentAccessibility.copy(str, str2, str3, str4);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getHeader() {
                    return this.header;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getSubtitle() {
                    return this.subtitle;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getText() {
                    return this.text;
                }

                public final ContentAccessibility copy(String header, String title, String subtitle, String text) {
                    return new ContentAccessibility(header, title, subtitle, text);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ContentAccessibility)) {
                        return false;
                    }
                    ContentAccessibility contentAccessibility = (ContentAccessibility) other;
                    return Intrinsics.areEqual(this.header, contentAccessibility.header) && Intrinsics.areEqual(this.title, contentAccessibility.title) && Intrinsics.areEqual(this.subtitle, contentAccessibility.subtitle) && Intrinsics.areEqual(this.text, contentAccessibility.text);
                }

                public int hashCode() {
                    String str = this.header;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.title;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.subtitle;
                    int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.text;
                    return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
                }

                public String toString() {
                    return "ContentAccessibility(header=" + this.header + ", title=" + this.title + ", subtitle=" + this.subtitle + ", text=" + this.text + ")";
                }

                public ContentAccessibility(String str, String str2, String str3, String str4) {
                    this.header = str;
                    this.title = str2;
                    this.subtitle = str3;
                    this.text = str4;
                }

                public final String getHeader() {
                    return this.header;
                }

                public final String getTitle() {
                    return this.title;
                }

                public final String getSubtitle() {
                    return this.subtitle;
                }

                public final String getText() {
                    return this.text;
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Buttons;", "", "stepByStepButton", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Buttons$Button;", "continueButton", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Buttons$Button;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Buttons$Button;)V", "getStepByStepButton", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Buttons$Button;", "getContinueButton", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Button", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Buttons {
                private final Button continueButton;
                private final Button stepByStepButton;

                public static /* synthetic */ Buttons copy$default(Buttons buttons, Button button, Button button2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        button = buttons.stepByStepButton;
                    }
                    if ((i & 2) != 0) {
                        button2 = buttons.continueButton;
                    }
                    return buttons.copy(button, button2);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Button getStepByStepButton() {
                    return this.stepByStepButton;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final Button getContinueButton() {
                    return this.continueButton;
                }

                public final Buttons copy(Button stepByStepButton, Button continueButton) {
                    return new Buttons(stepByStepButton, continueButton);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Buttons)) {
                        return false;
                    }
                    Buttons buttons = (Buttons) other;
                    return Intrinsics.areEqual(this.stepByStepButton, buttons.stepByStepButton) && Intrinsics.areEqual(this.continueButton, buttons.continueButton);
                }

                public int hashCode() {
                    Button button = this.stepByStepButton;
                    int iHashCode = (button == null ? 0 : button.hashCode()) * 31;
                    Button button2 = this.continueButton;
                    return iHashCode + (button2 != null ? button2.hashCode() : 0);
                }

                public String toString() {
                    return "Buttons(stepByStepButton=" + this.stepByStepButton + ", continueButton=" + this.continueButton + ")";
                }

                public Buttons(Button button, Button button2) {
                    this.stepByStepButton = button;
                    this.continueButton = button2;
                }

                public final Button getStepByStepButton() {
                    return this.stepByStepButton;
                }

                public final Button getContinueButton() {
                    return this.continueButton;
                }

                /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
                @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$Buttons$Button;", "", AnalyticsConstants.EVENT_ID, "", "label", "alt", "mobileAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getId", "()Ljava/lang/String;", "getLabel", "getAlt", "getMobileAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
                public static final /* data */ class Button {
                    private final String alt;
                    private final String id;
                    private final String label;
                    private final Analytics mobileAnalytics;

                    public static /* synthetic */ Button copy$default(Button button, String str, String str2, String str3, Analytics analytics, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = button.id;
                        }
                        if ((i & 2) != 0) {
                            str2 = button.label;
                        }
                        if ((i & 4) != 0) {
                            str3 = button.alt;
                        }
                        if ((i & 8) != 0) {
                            analytics = button.mobileAnalytics;
                        }
                        return button.copy(str, str2, str3, analytics);
                    }

                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getId() {
                        return this.id;
                    }

                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getLabel() {
                        return this.label;
                    }

                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getAlt() {
                        return this.alt;
                    }

                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final Analytics getMobileAnalytics() {
                        return this.mobileAnalytics;
                    }

                    public final Button copy(String id, String label, String alt, Analytics mobileAnalytics) {
                        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
                        Intrinsics.checkNotNullParameter(mobileAnalytics, "mobileAnalytics");
                        return new Button(id, label, alt, mobileAnalytics);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof Button)) {
                            return false;
                        }
                        Button button = (Button) other;
                        return Intrinsics.areEqual(this.id, button.id) && Intrinsics.areEqual(this.label, button.label) && Intrinsics.areEqual(this.alt, button.alt) && Intrinsics.areEqual(this.mobileAnalytics, button.mobileAnalytics);
                    }

                    public int hashCode() {
                        int iHashCode = this.id.hashCode() * 31;
                        String str = this.label;
                        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                        String str2 = this.alt;
                        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.mobileAnalytics.hashCode();
                    }

                    public String toString() {
                        return "Button(id=" + this.id + ", label=" + this.label + ", alt=" + this.alt + ", mobileAnalytics=" + this.mobileAnalytics + ")";
                    }

                    public Button(String str, String str2, String str3, Analytics analytics) {
                        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.EVENT_ID);
                        Intrinsics.checkNotNullParameter(analytics, "mobileAnalytics");
                        this.id = str;
                        this.label = str2;
                        this.alt = str3;
                        this.mobileAnalytics = analytics;
                    }

                    public final String getId() {
                        return this.id;
                    }

                    public final String getLabel() {
                        return this.label;
                    }

                    public final String getAlt() {
                        return this.alt;
                    }

                    public final Analytics getMobileAnalytics() {
                        return this.mobileAnalytics;
                    }
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$MapScreen$FunctionalAnalytics;", "", "expandMapAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "collapseMapAnalytics", "mapErrorAnalytics", "<init>", "(Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getExpandMapAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getCollapseMapAnalytics", "getMapErrorAnalytics", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class FunctionalAnalytics {
                private final Analytics collapseMapAnalytics;
                private final Analytics expandMapAnalytics;
                private final Analytics mapErrorAnalytics;

                public static /* synthetic */ FunctionalAnalytics copy$default(FunctionalAnalytics functionalAnalytics, Analytics analytics, Analytics analytics2, Analytics analytics3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        analytics = functionalAnalytics.expandMapAnalytics;
                    }
                    if ((i & 2) != 0) {
                        analytics2 = functionalAnalytics.collapseMapAnalytics;
                    }
                    if ((i & 4) != 0) {
                        analytics3 = functionalAnalytics.mapErrorAnalytics;
                    }
                    return functionalAnalytics.copy(analytics, analytics2, analytics3);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Analytics getExpandMapAnalytics() {
                    return this.expandMapAnalytics;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final Analytics getCollapseMapAnalytics() {
                    return this.collapseMapAnalytics;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final Analytics getMapErrorAnalytics() {
                    return this.mapErrorAnalytics;
                }

                public final FunctionalAnalytics copy(Analytics expandMapAnalytics, Analytics collapseMapAnalytics, Analytics mapErrorAnalytics) {
                    Intrinsics.checkNotNullParameter(expandMapAnalytics, "expandMapAnalytics");
                    Intrinsics.checkNotNullParameter(collapseMapAnalytics, "collapseMapAnalytics");
                    Intrinsics.checkNotNullParameter(mapErrorAnalytics, "mapErrorAnalytics");
                    return new FunctionalAnalytics(expandMapAnalytics, collapseMapAnalytics, mapErrorAnalytics);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof FunctionalAnalytics)) {
                        return false;
                    }
                    FunctionalAnalytics functionalAnalytics = (FunctionalAnalytics) other;
                    return Intrinsics.areEqual(this.expandMapAnalytics, functionalAnalytics.expandMapAnalytics) && Intrinsics.areEqual(this.collapseMapAnalytics, functionalAnalytics.collapseMapAnalytics) && Intrinsics.areEqual(this.mapErrorAnalytics, functionalAnalytics.mapErrorAnalytics);
                }

                public int hashCode() {
                    return (((this.expandMapAnalytics.hashCode() * 31) + this.collapseMapAnalytics.hashCode()) * 31) + this.mapErrorAnalytics.hashCode();
                }

                public String toString() {
                    return "FunctionalAnalytics(expandMapAnalytics=" + this.expandMapAnalytics + ", collapseMapAnalytics=" + this.collapseMapAnalytics + ", mapErrorAnalytics=" + this.mapErrorAnalytics + ")";
                }

                public FunctionalAnalytics(Analytics analytics, Analytics analytics2, Analytics analytics3) {
                    Intrinsics.checkNotNullParameter(analytics, "expandMapAnalytics");
                    Intrinsics.checkNotNullParameter(analytics2, "collapseMapAnalytics");
                    Intrinsics.checkNotNullParameter(analytics3, "mapErrorAnalytics");
                    this.expandMapAnalytics = analytics;
                    this.collapseMapAnalytics = analytics2;
                    this.mapErrorAnalytics = analytics3;
                }

                public final Analytics getExpandMapAnalytics() {
                    return this.expandMapAnalytics;
                }

                public final Analytics getCollapseMapAnalytics() {
                    return this.collapseMapAnalytics;
                }

                public final Analytics getMapErrorAnalytics() {
                    return this.mapErrorAnalytics;
                }
            }
        }

        /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$Section;", "", "title", "", "steps", "", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$Section$Step;", "stepsAccessibility", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getSteps", "()Ljava/util/List;", "getStepsAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Step", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class Section {
            private final List<Step> steps;
            private final List<Step> stepsAccessibility;
            private final String title;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Section copy$default(Section section, String str, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = section.title;
                }
                if ((i & 2) != 0) {
                    list = section.steps;
                }
                if ((i & 4) != 0) {
                    list2 = section.stepsAccessibility;
                }
                return section.copy(str, list, list2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public final List<Step> component2() {
                return this.steps;
            }

            public final List<Step> component3() {
                return this.stepsAccessibility;
            }

            public final Section copy(String title, List<Step> steps, List<Step> stepsAccessibility) {
                return new Section(title, steps, stepsAccessibility);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Section)) {
                    return false;
                }
                Section section = (Section) other;
                return Intrinsics.areEqual(this.title, section.title) && Intrinsics.areEqual(this.steps, section.steps) && Intrinsics.areEqual(this.stepsAccessibility, section.stepsAccessibility);
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                List<Step> list = this.steps;
                int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
                List<Step> list2 = this.stepsAccessibility;
                return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
            }

            public String toString() {
                return "Section(title=" + this.title + ", steps=" + this.steps + ", stepsAccessibility=" + this.stepsAccessibility + ")";
            }

            public Section(String str, List<Step> list, List<Step> list2) {
                this.title = str;
                this.steps = list;
                this.stepsAccessibility = list2;
            }

            public final String getTitle() {
                return this.title;
            }

            public final List<Step> getSteps() {
                return this.steps;
            }

            public final List<Step> getStepsAccessibility() {
                return this.stepsAccessibility;
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$Section$Step;", "", "icon", "", "title", "subtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "getTitle", "getSubtitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Step {
                private final String icon;
                private final String subtitle;
                private final String title;

                public static /* synthetic */ Step copy$default(Step step, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = step.icon;
                    }
                    if ((i & 2) != 0) {
                        str2 = step.title;
                    }
                    if ((i & 4) != 0) {
                        str3 = step.subtitle;
                    }
                    return step.copy(str, str2, str3);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getIcon() {
                    return this.icon;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getSubtitle() {
                    return this.subtitle;
                }

                public final Step copy(String icon, String title, String subtitle) {
                    return new Step(icon, title, subtitle);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Step)) {
                        return false;
                    }
                    Step step = (Step) other;
                    return Intrinsics.areEqual(this.icon, step.icon) && Intrinsics.areEqual(this.title, step.title) && Intrinsics.areEqual(this.subtitle, step.subtitle);
                }

                public int hashCode() {
                    String str = this.icon;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.title;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.subtitle;
                    return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
                }

                public String toString() {
                    return "Step(icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ")";
                }

                public Step(String str, String str2, String str3) {
                    this.icon = str;
                    this.title = str2;
                    this.subtitle = str3;
                }

                public final String getIcon() {
                    return this.icon;
                }

                public final String getTitle() {
                    return this.title;
                }

                public final String getSubtitle() {
                    return this.subtitle;
                }
            }
        }

        /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
        @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0006345678Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u0010HÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003Jk\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u000202HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!¨\u00069"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen;", "", "heroImage", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$HeroImage;", "content", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Content;", "contentAccessibility", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$ContentAccessibility;", "instructions", "", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Instruction;", "buttons", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons;", "feedback", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$HeroImage;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Content;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$ContentAccessibility;Ljava/util/List;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getHeroImage", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$HeroImage;", "getContent", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Content;", "getContentAccessibility", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$ContentAccessibility;", "getInstructions", "()Ljava/util/List;", "getButtons", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons;", "getFeedback", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "HeroImage", "Content", "ContentAccessibility", "Instruction", "Buttons", "Feedback", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class CheckInScreen {
            private final Buttons buttons;
            private final Content content;
            private final ContentAccessibility contentAccessibility;
            private final Analytics dismissAnalytics;
            private final Feedback feedback;
            private final HeroImage heroImage;
            private final List<Instruction> instructions;
            private final Analytics stateAnalytics;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CheckInScreen copy$default(CheckInScreen checkInScreen, HeroImage heroImage, Content content, ContentAccessibility contentAccessibility, List list, Buttons buttons, Feedback feedback, Analytics analytics, Analytics analytics2, int i, Object obj) {
                if ((i & 1) != 0) {
                    heroImage = checkInScreen.heroImage;
                }
                if ((i & 2) != 0) {
                    content = checkInScreen.content;
                }
                if ((i & 4) != 0) {
                    contentAccessibility = checkInScreen.contentAccessibility;
                }
                if ((i & 8) != 0) {
                    list = checkInScreen.instructions;
                }
                if ((i & 16) != 0) {
                    buttons = checkInScreen.buttons;
                }
                if ((i & 32) != 0) {
                    feedback = checkInScreen.feedback;
                }
                if ((i & 64) != 0) {
                    analytics = checkInScreen.stateAnalytics;
                }
                if ((i & 128) != 0) {
                    analytics2 = checkInScreen.dismissAnalytics;
                }
                Analytics analytics3 = analytics;
                Analytics analytics4 = analytics2;
                Buttons buttons2 = buttons;
                Feedback feedback2 = feedback;
                return checkInScreen.copy(heroImage, content, contentAccessibility, list, buttons2, feedback2, analytics3, analytics4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final HeroImage getHeroImage() {
                return this.heroImage;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Content getContent() {
                return this.content;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final ContentAccessibility getContentAccessibility() {
                return this.contentAccessibility;
            }

            public final List<Instruction> component4() {
                return this.instructions;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final Buttons getButtons() {
                return this.buttons;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final Feedback getFeedback() {
                return this.feedback;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final Analytics getStateAnalytics() {
                return this.stateAnalytics;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final Analytics getDismissAnalytics() {
                return this.dismissAnalytics;
            }

            public final CheckInScreen copy(HeroImage heroImage, Content content, ContentAccessibility contentAccessibility, List<Instruction> instructions, Buttons buttons, Feedback feedback, Analytics stateAnalytics, Analytics dismissAnalytics) {
                Intrinsics.checkNotNullParameter(stateAnalytics, "stateAnalytics");
                Intrinsics.checkNotNullParameter(dismissAnalytics, "dismissAnalytics");
                return new CheckInScreen(heroImage, content, contentAccessibility, instructions, buttons, feedback, stateAnalytics, dismissAnalytics);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CheckInScreen)) {
                    return false;
                }
                CheckInScreen checkInScreen = (CheckInScreen) other;
                return Intrinsics.areEqual(this.heroImage, checkInScreen.heroImage) && Intrinsics.areEqual(this.content, checkInScreen.content) && Intrinsics.areEqual(this.contentAccessibility, checkInScreen.contentAccessibility) && Intrinsics.areEqual(this.instructions, checkInScreen.instructions) && Intrinsics.areEqual(this.buttons, checkInScreen.buttons) && Intrinsics.areEqual(this.feedback, checkInScreen.feedback) && Intrinsics.areEqual(this.stateAnalytics, checkInScreen.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, checkInScreen.dismissAnalytics);
            }

            public int hashCode() {
                HeroImage heroImage = this.heroImage;
                int iHashCode = (heroImage == null ? 0 : heroImage.hashCode()) * 31;
                Content content = this.content;
                int iHashCode2 = (iHashCode + (content == null ? 0 : content.hashCode())) * 31;
                ContentAccessibility contentAccessibility = this.contentAccessibility;
                int iHashCode3 = (iHashCode2 + (contentAccessibility == null ? 0 : contentAccessibility.hashCode())) * 31;
                List<Instruction> list = this.instructions;
                int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
                Buttons buttons = this.buttons;
                int iHashCode5 = (iHashCode4 + (buttons == null ? 0 : buttons.hashCode())) * 31;
                Feedback feedback = this.feedback;
                return ((((iHashCode5 + (feedback != null ? feedback.hashCode() : 0)) * 31) + this.stateAnalytics.hashCode()) * 31) + this.dismissAnalytics.hashCode();
            }

            public String toString() {
                return "CheckInScreen(heroImage=" + this.heroImage + ", content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", instructions=" + this.instructions + ", buttons=" + this.buttons + ", feedback=" + this.feedback + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ")";
            }

            public CheckInScreen(HeroImage heroImage, Content content, ContentAccessibility contentAccessibility, List<Instruction> list, Buttons buttons, Feedback feedback, Analytics analytics, Analytics analytics2) {
                Intrinsics.checkNotNullParameter(analytics, "stateAnalytics");
                Intrinsics.checkNotNullParameter(analytics2, "dismissAnalytics");
                this.heroImage = heroImage;
                this.content = content;
                this.contentAccessibility = contentAccessibility;
                this.instructions = list;
                this.buttons = buttons;
                this.feedback = feedback;
                this.stateAnalytics = analytics;
                this.dismissAnalytics = analytics2;
            }

            public /* synthetic */ CheckInScreen(HeroImage heroImage, Content content, ContentAccessibility contentAccessibility, List list, Buttons buttons, Feedback feedback, Analytics analytics, Analytics analytics2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : heroImage, content, contentAccessibility, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : buttons, (i & 32) != 0 ? null : feedback, analytics, analytics2);
            }

            public final HeroImage getHeroImage() {
                return this.heroImage;
            }

            public final Content getContent() {
                return this.content;
            }

            public final ContentAccessibility getContentAccessibility() {
                return this.contentAccessibility;
            }

            public final List<Instruction> getInstructions() {
                return this.instructions;
            }

            public final Buttons getButtons() {
                return this.buttons;
            }

            public final Feedback getFeedback() {
                return this.feedback;
            }

            public final Analytics getStateAnalytics() {
                return this.stateAnalytics;
            }

            public final Analytics getDismissAnalytics() {
                return this.dismissAnalytics;
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$HeroImage;", "", AnalyticsConstants.EVENT_ID, "", "url", "alt", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getUrl", "getAlt", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class HeroImage {
                private final String alt;
                private final String id;
                private final String title;
                private final String url;

                public static /* synthetic */ HeroImage copy$default(HeroImage heroImage, String str, String str2, String str3, String str4, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = heroImage.id;
                    }
                    if ((i & 2) != 0) {
                        str2 = heroImage.url;
                    }
                    if ((i & 4) != 0) {
                        str3 = heroImage.alt;
                    }
                    if ((i & 8) != 0) {
                        str4 = heroImage.title;
                    }
                    return heroImage.copy(str, str2, str3, str4);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getId() {
                    return this.id;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getUrl() {
                    return this.url;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getAlt() {
                    return this.alt;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                public final HeroImage copy(String id, String url, String alt, String title) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    return new HeroImage(id, url, alt, title);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof HeroImage)) {
                        return false;
                    }
                    HeroImage heroImage = (HeroImage) other;
                    return Intrinsics.areEqual(this.id, heroImage.id) && Intrinsics.areEqual(this.url, heroImage.url) && Intrinsics.areEqual(this.alt, heroImage.alt) && Intrinsics.areEqual(this.title, heroImage.title);
                }

                public int hashCode() {
                    String str = this.id;
                    int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.url.hashCode()) * 31;
                    String str2 = this.alt;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.title;
                    return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
                }

                public String toString() {
                    return "HeroImage(id=" + this.id + ", url=" + this.url + ", alt=" + this.alt + ", title=" + this.title + ")";
                }

                public HeroImage(String str, String str2, String str3, String str4) {
                    Intrinsics.checkNotNullParameter(str2, "url");
                    this.id = str;
                    this.url = str2;
                    this.alt = str3;
                    this.title = str4;
                }

                public final String getId() {
                    return this.id;
                }

                public final String getUrl() {
                    return this.url;
                }

                public final String getAlt() {
                    return this.alt;
                }

                public final String getTitle() {
                    return this.title;
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Content;", "", "title", "", "subtitle", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Content {
                private final String subtitle;
                private final String text;
                private final String title;

                public Content() {
                    this(null, null, null, 7, null);
                }

                public static /* synthetic */ Content copy$default(Content content, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = content.title;
                    }
                    if ((i & 2) != 0) {
                        str2 = content.subtitle;
                    }
                    if ((i & 4) != 0) {
                        str3 = content.text;
                    }
                    return content.copy(str, str2, str3);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getSubtitle() {
                    return this.subtitle;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getText() {
                    return this.text;
                }

                public final Content copy(String title, String subtitle, String text) {
                    return new Content(title, subtitle, text);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Content)) {
                        return false;
                    }
                    Content content = (Content) other;
                    return Intrinsics.areEqual(this.title, content.title) && Intrinsics.areEqual(this.subtitle, content.subtitle) && Intrinsics.areEqual(this.text, content.text);
                }

                public int hashCode() {
                    String str = this.title;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.subtitle;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.text;
                    return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
                }

                public String toString() {
                    return "Content(title=" + this.title + ", subtitle=" + this.subtitle + ", text=" + this.text + ")";
                }

                public Content(String str, String str2, String str3) {
                    this.title = str;
                    this.subtitle = str2;
                    this.text = str3;
                }

                public /* synthetic */ Content(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
                }

                public final String getTitle() {
                    return this.title;
                }

                public final String getSubtitle() {
                    return this.subtitle;
                }

                public final String getText() {
                    return this.text;
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$ContentAccessibility;", "", "title", "", "subtitle", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class ContentAccessibility {
                private final String subtitle;
                private final String text;
                private final String title;

                public ContentAccessibility() {
                    this(null, null, null, 7, null);
                }

                public static /* synthetic */ ContentAccessibility copy$default(ContentAccessibility contentAccessibility, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = contentAccessibility.title;
                    }
                    if ((i & 2) != 0) {
                        str2 = contentAccessibility.subtitle;
                    }
                    if ((i & 4) != 0) {
                        str3 = contentAccessibility.text;
                    }
                    return contentAccessibility.copy(str, str2, str3);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getSubtitle() {
                    return this.subtitle;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getText() {
                    return this.text;
                }

                public final ContentAccessibility copy(String title, String subtitle, String text) {
                    return new ContentAccessibility(title, subtitle, text);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ContentAccessibility)) {
                        return false;
                    }
                    ContentAccessibility contentAccessibility = (ContentAccessibility) other;
                    return Intrinsics.areEqual(this.title, contentAccessibility.title) && Intrinsics.areEqual(this.subtitle, contentAccessibility.subtitle) && Intrinsics.areEqual(this.text, contentAccessibility.text);
                }

                public int hashCode() {
                    String str = this.title;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.subtitle;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.text;
                    return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
                }

                public String toString() {
                    return "ContentAccessibility(title=" + this.title + ", subtitle=" + this.subtitle + ", text=" + this.text + ")";
                }

                public ContentAccessibility(String str, String str2, String str3) {
                    this.title = str;
                    this.subtitle = str2;
                    this.text = str3;
                }

                public /* synthetic */ ContentAccessibility(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
                }

                public final String getTitle() {
                    return this.title;
                }

                public final String getSubtitle() {
                    return this.subtitle;
                }

                public final String getText() {
                    return this.text;
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Instruction;", "", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Instruction {
                private final String text;

                public static /* synthetic */ Instruction copy$default(Instruction instruction, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = instruction.text;
                    }
                    return instruction.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getText() {
                    return this.text;
                }

                public final Instruction copy(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    return new Instruction(text);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Instruction) && Intrinsics.areEqual(this.text, ((Instruction) other).text);
                }

                public int hashCode() {
                    return this.text.hashCode();
                }

                public String toString() {
                    return "Instruction(text=" + this.text + ")";
                }

                public Instruction(String str) {
                    Intrinsics.checkNotNullParameter(str, "text");
                    this.text = str;
                }

                public final String getText() {
                    return this.text;
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001 BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons;", "", "confirmPartyButton", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons$Button;", "goToSettingsButton", "scanSignButton", "signScannedButton", "tryAgainButton", "doneButton", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons$Button;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons$Button;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons$Button;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons$Button;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons$Button;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons$Button;)V", "getConfirmPartyButton", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons$Button;", "getGoToSettingsButton", "getScanSignButton", "getSignScannedButton", "getTryAgainButton", "getDoneButton", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Button", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Buttons {
                private final Button confirmPartyButton;
                private final Button doneButton;
                private final Button goToSettingsButton;
                private final Button scanSignButton;
                private final Button signScannedButton;
                private final Button tryAgainButton;

                public static /* synthetic */ Buttons copy$default(Buttons buttons, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, int i, Object obj) {
                    if ((i & 1) != 0) {
                        button = buttons.confirmPartyButton;
                    }
                    if ((i & 2) != 0) {
                        button2 = buttons.goToSettingsButton;
                    }
                    if ((i & 4) != 0) {
                        button3 = buttons.scanSignButton;
                    }
                    if ((i & 8) != 0) {
                        button4 = buttons.signScannedButton;
                    }
                    if ((i & 16) != 0) {
                        button5 = buttons.tryAgainButton;
                    }
                    if ((i & 32) != 0) {
                        button6 = buttons.doneButton;
                    }
                    Button button7 = button5;
                    Button button8 = button6;
                    return buttons.copy(button, button2, button3, button4, button7, button8);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Button getConfirmPartyButton() {
                    return this.confirmPartyButton;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final Button getGoToSettingsButton() {
                    return this.goToSettingsButton;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final Button getScanSignButton() {
                    return this.scanSignButton;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final Button getSignScannedButton() {
                    return this.signScannedButton;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final Button getTryAgainButton() {
                    return this.tryAgainButton;
                }

                /* JADX INFO: renamed from: component6, reason: from getter */
                public final Button getDoneButton() {
                    return this.doneButton;
                }

                public final Buttons copy(Button confirmPartyButton, Button goToSettingsButton, Button scanSignButton, Button signScannedButton, Button tryAgainButton, Button doneButton) {
                    return new Buttons(confirmPartyButton, goToSettingsButton, scanSignButton, signScannedButton, tryAgainButton, doneButton);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Buttons)) {
                        return false;
                    }
                    Buttons buttons = (Buttons) other;
                    return Intrinsics.areEqual(this.confirmPartyButton, buttons.confirmPartyButton) && Intrinsics.areEqual(this.goToSettingsButton, buttons.goToSettingsButton) && Intrinsics.areEqual(this.scanSignButton, buttons.scanSignButton) && Intrinsics.areEqual(this.signScannedButton, buttons.signScannedButton) && Intrinsics.areEqual(this.tryAgainButton, buttons.tryAgainButton) && Intrinsics.areEqual(this.doneButton, buttons.doneButton);
                }

                public int hashCode() {
                    Button button = this.confirmPartyButton;
                    int iHashCode = (button == null ? 0 : button.hashCode()) * 31;
                    Button button2 = this.goToSettingsButton;
                    int iHashCode2 = (iHashCode + (button2 == null ? 0 : button2.hashCode())) * 31;
                    Button button3 = this.scanSignButton;
                    int iHashCode3 = (iHashCode2 + (button3 == null ? 0 : button3.hashCode())) * 31;
                    Button button4 = this.signScannedButton;
                    int iHashCode4 = (iHashCode3 + (button4 == null ? 0 : button4.hashCode())) * 31;
                    Button button5 = this.tryAgainButton;
                    int iHashCode5 = (iHashCode4 + (button5 == null ? 0 : button5.hashCode())) * 31;
                    Button button6 = this.doneButton;
                    return iHashCode5 + (button6 != null ? button6.hashCode() : 0);
                }

                public String toString() {
                    return "Buttons(confirmPartyButton=" + this.confirmPartyButton + ", goToSettingsButton=" + this.goToSettingsButton + ", scanSignButton=" + this.scanSignButton + ", signScannedButton=" + this.signScannedButton + ", tryAgainButton=" + this.tryAgainButton + ", doneButton=" + this.doneButton + ")";
                }

                public Buttons(Button button, Button button2, Button button3, Button button4, Button button5, Button button6) {
                    this.confirmPartyButton = button;
                    this.goToSettingsButton = button2;
                    this.scanSignButton = button3;
                    this.signScannedButton = button4;
                    this.tryAgainButton = button5;
                    this.doneButton = button6;
                }

                public final Button getConfirmPartyButton() {
                    return this.confirmPartyButton;
                }

                public final Button getGoToSettingsButton() {
                    return this.goToSettingsButton;
                }

                public final Button getScanSignButton() {
                    return this.scanSignButton;
                }

                public final Button getSignScannedButton() {
                    return this.signScannedButton;
                }

                public final Button getTryAgainButton() {
                    return this.tryAgainButton;
                }

                public final Button getDoneButton() {
                    return this.doneButton;
                }

                /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
                @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Buttons$Button;", "", AnalyticsConstants.EVENT_ID, "", "alt", "label", "mobileAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getId", "()Ljava/lang/String;", "getAlt", "getLabel", "getMobileAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
                public static final /* data */ class Button {
                    private final String alt;
                    private final String id;
                    private final String label;
                    private final Analytics mobileAnalytics;

                    public static /* synthetic */ Button copy$default(Button button, String str, String str2, String str3, Analytics analytics, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = button.id;
                        }
                        if ((i & 2) != 0) {
                            str2 = button.alt;
                        }
                        if ((i & 4) != 0) {
                            str3 = button.label;
                        }
                        if ((i & 8) != 0) {
                            analytics = button.mobileAnalytics;
                        }
                        return button.copy(str, str2, str3, analytics);
                    }

                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getId() {
                        return this.id;
                    }

                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getAlt() {
                        return this.alt;
                    }

                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getLabel() {
                        return this.label;
                    }

                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final Analytics getMobileAnalytics() {
                        return this.mobileAnalytics;
                    }

                    public final Button copy(String id, String alt, String label, Analytics mobileAnalytics) {
                        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
                        Intrinsics.checkNotNullParameter(label, "label");
                        Intrinsics.checkNotNullParameter(mobileAnalytics, "mobileAnalytics");
                        return new Button(id, alt, label, mobileAnalytics);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof Button)) {
                            return false;
                        }
                        Button button = (Button) other;
                        return Intrinsics.areEqual(this.id, button.id) && Intrinsics.areEqual(this.alt, button.alt) && Intrinsics.areEqual(this.label, button.label) && Intrinsics.areEqual(this.mobileAnalytics, button.mobileAnalytics);
                    }

                    public int hashCode() {
                        int iHashCode = this.id.hashCode() * 31;
                        String str = this.alt;
                        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.label.hashCode()) * 31) + this.mobileAnalytics.hashCode();
                    }

                    public String toString() {
                        return "Button(id=" + this.id + ", alt=" + this.alt + ", label=" + this.label + ", mobileAnalytics=" + this.mobileAnalytics + ")";
                    }

                    public Button(String str, String str2, String str3, Analytics analytics) {
                        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.EVENT_ID);
                        Intrinsics.checkNotNullParameter(str3, "label");
                        Intrinsics.checkNotNullParameter(analytics, "mobileAnalytics");
                        this.id = str;
                        this.alt = str2;
                        this.label = str3;
                        this.mobileAnalytics = analytics;
                    }

                    public final String getId() {
                        return this.id;
                    }

                    public final String getAlt() {
                        return this.alt;
                    }

                    public final String getLabel() {
                        return this.label;
                    }

                    public final Analytics getMobileAnalytics() {
                        return this.mobileAnalytics;
                    }
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback;", "", OnBoardMetricsAnalyticsConstants.MUSTER_SUCCESS_SCAN_RESULT, "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback$State;", AnalyticsConstants.WEB_FLOW_ERROR, "processing", "errorDrillClosed", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback$State;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback$State;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback$State;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback$State;)V", "getSuccess", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback$State;", "getError", "getProcessing", "getErrorDrillClosed", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "State", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Feedback {
                private final State error;
                private final State errorDrillClosed;
                private final State processing;
                private final State success;

                public Feedback() {
                    this(null, null, null, null, 15, null);
                }

                public static /* synthetic */ Feedback copy$default(Feedback feedback, State state, State state2, State state3, State state4, int i, Object obj) {
                    if ((i & 1) != 0) {
                        state = feedback.success;
                    }
                    if ((i & 2) != 0) {
                        state2 = feedback.error;
                    }
                    if ((i & 4) != 0) {
                        state3 = feedback.processing;
                    }
                    if ((i & 8) != 0) {
                        state4 = feedback.errorDrillClosed;
                    }
                    return feedback.copy(state, state2, state3, state4);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final State getSuccess() {
                    return this.success;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final State getError() {
                    return this.error;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final State getProcessing() {
                    return this.processing;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final State getErrorDrillClosed() {
                    return this.errorDrillClosed;
                }

                public final Feedback copy(State success, State error, State processing, State errorDrillClosed) {
                    return new Feedback(success, error, processing, errorDrillClosed);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Feedback)) {
                        return false;
                    }
                    Feedback feedback = (Feedback) other;
                    return Intrinsics.areEqual(this.success, feedback.success) && Intrinsics.areEqual(this.error, feedback.error) && Intrinsics.areEqual(this.processing, feedback.processing) && Intrinsics.areEqual(this.errorDrillClosed, feedback.errorDrillClosed);
                }

                public int hashCode() {
                    State state = this.success;
                    int iHashCode = (state == null ? 0 : state.hashCode()) * 31;
                    State state2 = this.error;
                    int iHashCode2 = (iHashCode + (state2 == null ? 0 : state2.hashCode())) * 31;
                    State state3 = this.processing;
                    int iHashCode3 = (iHashCode2 + (state3 == null ? 0 : state3.hashCode())) * 31;
                    State state4 = this.errorDrillClosed;
                    return iHashCode3 + (state4 != null ? state4.hashCode() : 0);
                }

                public String toString() {
                    return "Feedback(success=" + this.success + ", error=" + this.error + ", processing=" + this.processing + ", errorDrillClosed=" + this.errorDrillClosed + ")";
                }

                public Feedback(State state, State state2, State state3, State state4) {
                    this.success = state;
                    this.error = state2;
                    this.processing = state3;
                    this.errorDrillClosed = state4;
                }

                public /* synthetic */ Feedback(State state, State state2, State state3, State state4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : state, (i & 2) != 0 ? null : state2, (i & 4) != 0 ? null : state3, (i & 8) != 0 ? null : state4);
                }

                public final State getSuccess() {
                    return this.success;
                }

                public final State getError() {
                    return this.error;
                }

                public final State getProcessing() {
                    return this.processing;
                }

                public final State getErrorDrillClosed() {
                    return this.errorDrillClosed;
                }

                /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
                @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback$State;", "", "icon", "", "title", "subtitle", "alt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getAlt", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
                public static final /* data */ class State {
                    private final String alt;
                    private final String icon;
                    private final String subtitle;
                    private final String title;

                    public State() {
                        this(null, null, null, null, 15, null);
                    }

                    public static /* synthetic */ State copy$default(State state, String str, String str2, String str3, String str4, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = state.icon;
                        }
                        if ((i & 2) != 0) {
                            str2 = state.title;
                        }
                        if ((i & 4) != 0) {
                            str3 = state.subtitle;
                        }
                        if ((i & 8) != 0) {
                            str4 = state.alt;
                        }
                        return state.copy(str, str2, str3, str4);
                    }

                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getIcon() {
                        return this.icon;
                    }

                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getTitle() {
                        return this.title;
                    }

                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getSubtitle() {
                        return this.subtitle;
                    }

                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final String getAlt() {
                        return this.alt;
                    }

                    public final State copy(String icon, String title, String subtitle, String alt) {
                        return new State(icon, title, subtitle, alt);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof State)) {
                            return false;
                        }
                        State state = (State) other;
                        return Intrinsics.areEqual(this.icon, state.icon) && Intrinsics.areEqual(this.title, state.title) && Intrinsics.areEqual(this.subtitle, state.subtitle) && Intrinsics.areEqual(this.alt, state.alt);
                    }

                    public int hashCode() {
                        String str = this.icon;
                        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                        String str2 = this.title;
                        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                        String str3 = this.subtitle;
                        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                        String str4 = this.alt;
                        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
                    }

                    public String toString() {
                        return "State(icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", alt=" + this.alt + ")";
                    }

                    public State(String str, String str2, String str3, String str4) {
                        this.icon = str;
                        this.title = str2;
                        this.subtitle = str3;
                        this.alt = str4;
                    }

                    public /* synthetic */ State(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
                    }

                    public final String getIcon() {
                        return this.icon;
                    }

                    public final String getTitle() {
                        return this.title;
                    }

                    public final String getSubtitle() {
                        return this.subtitle;
                    }

                    public final String getAlt() {
                        return this.alt;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0003+,-BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J]\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen;", "", "viewFinderImage", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$ViewFinderImage;", "content", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$Content;", "contentAccessibility", "feedback", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "functionalAnalytics", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$FunctionalAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$ViewFinderImage;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$Content;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$Content;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$FunctionalAnalytics;)V", "getViewFinderImage", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$ViewFinderImage;", "getContent", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$Content;", "getContentAccessibility", "getFeedback", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen$Feedback;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "getFunctionalAnalytics", "()Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$FunctionalAnalytics;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ViewFinderImage", "Content", "FunctionalAnalytics", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class ScanSignScreen {
            private final Content content;
            private final Content contentAccessibility;
            private final Analytics dismissAnalytics;
            private final CheckInScreen.Feedback feedback;
            private final FunctionalAnalytics functionalAnalytics;
            private final Analytics stateAnalytics;
            private final ViewFinderImage viewFinderImage;

            public static /* synthetic */ ScanSignScreen copy$default(ScanSignScreen scanSignScreen, ViewFinderImage viewFinderImage, Content content, Content content2, CheckInScreen.Feedback feedback, Analytics analytics, Analytics analytics2, FunctionalAnalytics functionalAnalytics, int i, Object obj) {
                if ((i & 1) != 0) {
                    viewFinderImage = scanSignScreen.viewFinderImage;
                }
                if ((i & 2) != 0) {
                    content = scanSignScreen.content;
                }
                if ((i & 4) != 0) {
                    content2 = scanSignScreen.contentAccessibility;
                }
                if ((i & 8) != 0) {
                    feedback = scanSignScreen.feedback;
                }
                if ((i & 16) != 0) {
                    analytics = scanSignScreen.stateAnalytics;
                }
                if ((i & 32) != 0) {
                    analytics2 = scanSignScreen.dismissAnalytics;
                }
                if ((i & 64) != 0) {
                    functionalAnalytics = scanSignScreen.functionalAnalytics;
                }
                Analytics analytics3 = analytics2;
                FunctionalAnalytics functionalAnalytics2 = functionalAnalytics;
                Analytics analytics4 = analytics;
                Content content3 = content2;
                return scanSignScreen.copy(viewFinderImage, content, content3, feedback, analytics4, analytics3, functionalAnalytics2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ViewFinderImage getViewFinderImage() {
                return this.viewFinderImage;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Content getContent() {
                return this.content;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Content getContentAccessibility() {
                return this.contentAccessibility;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final CheckInScreen.Feedback getFeedback() {
                return this.feedback;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final Analytics getStateAnalytics() {
                return this.stateAnalytics;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final Analytics getDismissAnalytics() {
                return this.dismissAnalytics;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final FunctionalAnalytics getFunctionalAnalytics() {
                return this.functionalAnalytics;
            }

            public final ScanSignScreen copy(ViewFinderImage viewFinderImage, Content content, Content contentAccessibility, CheckInScreen.Feedback feedback, Analytics stateAnalytics, Analytics dismissAnalytics, FunctionalAnalytics functionalAnalytics) {
                return new ScanSignScreen(viewFinderImage, content, contentAccessibility, feedback, stateAnalytics, dismissAnalytics, functionalAnalytics);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScanSignScreen)) {
                    return false;
                }
                ScanSignScreen scanSignScreen = (ScanSignScreen) other;
                return Intrinsics.areEqual(this.viewFinderImage, scanSignScreen.viewFinderImage) && Intrinsics.areEqual(this.content, scanSignScreen.content) && Intrinsics.areEqual(this.contentAccessibility, scanSignScreen.contentAccessibility) && Intrinsics.areEqual(this.feedback, scanSignScreen.feedback) && Intrinsics.areEqual(this.stateAnalytics, scanSignScreen.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, scanSignScreen.dismissAnalytics) && Intrinsics.areEqual(this.functionalAnalytics, scanSignScreen.functionalAnalytics);
            }

            public int hashCode() {
                ViewFinderImage viewFinderImage = this.viewFinderImage;
                int iHashCode = (viewFinderImage == null ? 0 : viewFinderImage.hashCode()) * 31;
                Content content = this.content;
                int iHashCode2 = (iHashCode + (content == null ? 0 : content.hashCode())) * 31;
                Content content2 = this.contentAccessibility;
                int iHashCode3 = (iHashCode2 + (content2 == null ? 0 : content2.hashCode())) * 31;
                CheckInScreen.Feedback feedback = this.feedback;
                int iHashCode4 = (iHashCode3 + (feedback == null ? 0 : feedback.hashCode())) * 31;
                Analytics analytics = this.stateAnalytics;
                int iHashCode5 = (iHashCode4 + (analytics == null ? 0 : analytics.hashCode())) * 31;
                Analytics analytics2 = this.dismissAnalytics;
                int iHashCode6 = (iHashCode5 + (analytics2 == null ? 0 : analytics2.hashCode())) * 31;
                FunctionalAnalytics functionalAnalytics = this.functionalAnalytics;
                return iHashCode6 + (functionalAnalytics != null ? functionalAnalytics.hashCode() : 0);
            }

            public String toString() {
                return "ScanSignScreen(viewFinderImage=" + this.viewFinderImage + ", content=" + this.content + ", contentAccessibility=" + this.contentAccessibility + ", feedback=" + this.feedback + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ", functionalAnalytics=" + this.functionalAnalytics + ")";
            }

            public ScanSignScreen(ViewFinderImage viewFinderImage, Content content, Content content2, CheckInScreen.Feedback feedback, Analytics analytics, Analytics analytics2, FunctionalAnalytics functionalAnalytics) {
                this.viewFinderImage = viewFinderImage;
                this.content = content;
                this.contentAccessibility = content2;
                this.feedback = feedback;
                this.stateAnalytics = analytics;
                this.dismissAnalytics = analytics2;
                this.functionalAnalytics = functionalAnalytics;
            }

            public final ViewFinderImage getViewFinderImage() {
                return this.viewFinderImage;
            }

            public final Content getContent() {
                return this.content;
            }

            public final Content getContentAccessibility() {
                return this.contentAccessibility;
            }

            public final CheckInScreen.Feedback getFeedback() {
                return this.feedback;
            }

            public final Analytics getStateAnalytics() {
                return this.stateAnalytics;
            }

            public final Analytics getDismissAnalytics() {
                return this.dismissAnalytics;
            }

            public final FunctionalAnalytics getFunctionalAnalytics() {
                return this.functionalAnalytics;
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$ViewFinderImage;", "", AnalyticsConstants.EVENT_ID, "", "url", "alt", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getUrl", "getAlt", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class ViewFinderImage {
                private final String alt;
                private final String id;
                private final String title;
                private final String url;

                public static /* synthetic */ ViewFinderImage copy$default(ViewFinderImage viewFinderImage, String str, String str2, String str3, String str4, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = viewFinderImage.id;
                    }
                    if ((i & 2) != 0) {
                        str2 = viewFinderImage.url;
                    }
                    if ((i & 4) != 0) {
                        str3 = viewFinderImage.alt;
                    }
                    if ((i & 8) != 0) {
                        str4 = viewFinderImage.title;
                    }
                    return viewFinderImage.copy(str, str2, str3, str4);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getId() {
                    return this.id;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getUrl() {
                    return this.url;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getAlt() {
                    return this.alt;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                public final ViewFinderImage copy(String id, String url, String alt, String title) {
                    return new ViewFinderImage(id, url, alt, title);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ViewFinderImage)) {
                        return false;
                    }
                    ViewFinderImage viewFinderImage = (ViewFinderImage) other;
                    return Intrinsics.areEqual(this.id, viewFinderImage.id) && Intrinsics.areEqual(this.url, viewFinderImage.url) && Intrinsics.areEqual(this.alt, viewFinderImage.alt) && Intrinsics.areEqual(this.title, viewFinderImage.title);
                }

                public int hashCode() {
                    String str = this.id;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.url;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.alt;
                    int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.title;
                    return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
                }

                public String toString() {
                    return "ViewFinderImage(id=" + this.id + ", url=" + this.url + ", alt=" + this.alt + ", title=" + this.title + ")";
                }

                public ViewFinderImage(String str, String str2, String str3, String str4) {
                    this.id = str;
                    this.url = str2;
                    this.alt = str3;
                    this.title = str4;
                }

                public final String getId() {
                    return this.id;
                }

                public final String getUrl() {
                    return this.url;
                }

                public final String getAlt() {
                    return this.alt;
                }

                public final String getTitle() {
                    return this.title;
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$Content;", "", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class Content {
                private final String title;

                public static /* synthetic */ Content copy$default(Content content, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = content.title;
                    }
                    return content.copy(str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                public final Content copy(String title) {
                    return new Content(title);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Content) && Intrinsics.areEqual(this.title, ((Content) other).title);
                }

                public int hashCode() {
                    String str = this.title;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return "Content(title=" + this.title + ")";
                }

                public Content(String str) {
                    this.title = str;
                }

                public final String getTitle() {
                    return this.title;
                }
            }

            /* JADX INFO: compiled from: MusterDrillLandingPageResponse.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen$FunctionalAnalytics;", "", "successScanningAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "<init>", "(Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getSuccessScanningAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
            public static final /* data */ class FunctionalAnalytics {
                private final Analytics successScanningAnalytics;

                public static /* synthetic */ FunctionalAnalytics copy$default(FunctionalAnalytics functionalAnalytics, Analytics analytics, int i, Object obj) {
                    if ((i & 1) != 0) {
                        analytics = functionalAnalytics.successScanningAnalytics;
                    }
                    return functionalAnalytics.copy(analytics);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Analytics getSuccessScanningAnalytics() {
                    return this.successScanningAnalytics;
                }

                public final FunctionalAnalytics copy(Analytics successScanningAnalytics) {
                    return new FunctionalAnalytics(successScanningAnalytics);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof FunctionalAnalytics) && Intrinsics.areEqual(this.successScanningAnalytics, ((FunctionalAnalytics) other).successScanningAnalytics);
                }

                public int hashCode() {
                    Analytics analytics = this.successScanningAnalytics;
                    if (analytics == null) {
                        return 0;
                    }
                    return analytics.hashCode();
                }

                public String toString() {
                    return "FunctionalAnalytics(successScanningAnalytics=" + this.successScanningAnalytics + ")";
                }

                public FunctionalAnalytics(Analytics analytics) {
                    this.successScanningAnalytics = analytics;
                }

                public final Analytics getSuccessScanningAnalytics() {
                    return this.successScanningAnalytics;
                }
            }
        }
    }
}
