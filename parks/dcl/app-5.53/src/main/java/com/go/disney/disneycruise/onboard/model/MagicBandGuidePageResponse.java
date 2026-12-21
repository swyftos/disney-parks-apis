package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.sdui.templates.Template210;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.JsonElement;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBandGuidePageResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse;", "Ljava/io/Serializable;", "magicBandGuide", "Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse$Landing;", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse$Landing;)V", "getMagicBandGuide", "()Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse$Landing;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Landing", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MagicBandGuidePageResponse implements Serializable {
    private final Landing magicBandGuide;

    /* JADX WARN: Illegal instructions before constructor call */
    public MagicBandGuidePageResponse() {
        Landing landing = null;
        this(landing, 1, landing);
    }

    public static /* synthetic */ MagicBandGuidePageResponse copy$default(MagicBandGuidePageResponse magicBandGuidePageResponse, Landing landing, int i, Object obj) {
        if ((i & 1) != 0) {
            landing = magicBandGuidePageResponse.magicBandGuide;
        }
        return magicBandGuidePageResponse.copy(landing);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Landing getMagicBandGuide() {
        return this.magicBandGuide;
    }

    public final MagicBandGuidePageResponse copy(Landing magicBandGuide) {
        return new MagicBandGuidePageResponse(magicBandGuide);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MagicBandGuidePageResponse) && Intrinsics.areEqual(this.magicBandGuide, ((MagicBandGuidePageResponse) other).magicBandGuide);
    }

    public int hashCode() {
        Landing landing = this.magicBandGuide;
        if (landing == null) {
            return 0;
        }
        return landing.hashCode();
    }

    public String toString() {
        return "MagicBandGuidePageResponse(magicBandGuide=" + this.magicBandGuide + ")";
    }

    public MagicBandGuidePageResponse(Landing landing) {
        this.magicBandGuide = landing;
    }

    public /* synthetic */ MagicBandGuidePageResponse(Landing landing, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : landing);
    }

    public final Landing getMagicBandGuide() {
        return this.magicBandGuide;
    }

    /* JADX INFO: compiled from: MagicBandGuidePageResponse.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/MagicBandGuidePageResponse$Landing;", "", "code", "", OnBoardMetricsAnalyticsConstants.HEADER, "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", OnBoardMetricsAnalyticsConstants.SECTIONS, "Lcom/google/gson/JsonElement;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;Lcom/google/gson/JsonElement;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getCode", "()Ljava/lang/String;", "getHeader", "()Lcom/go/disney/disneycruise/common/model/sdui/templates/Template210;", "getSections", "()Lcom/google/gson/JsonElement;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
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
}
