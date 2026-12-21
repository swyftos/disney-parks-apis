package com.go.disney.disneycruise.onboard.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenericResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/GenericResponse;", "", "code", "", OnBoardMetricsAnalyticsConstants.SECTIONS, "Lcom/google/gson/JsonElement;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getCode", "()Ljava/lang/String;", "getSections", "()Lcom/google/gson/JsonElement;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class GenericResponse {
    private final String code;
    private final Analytics dismissAnalytics;
    private final JsonElement sections;
    private final Analytics stateAnalytics;

    public static /* synthetic */ GenericResponse copy$default(GenericResponse genericResponse, String str, JsonElement jsonElement, Analytics analytics, Analytics analytics2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = genericResponse.code;
        }
        if ((i & 2) != 0) {
            jsonElement = genericResponse.sections;
        }
        if ((i & 4) != 0) {
            analytics = genericResponse.stateAnalytics;
        }
        if ((i & 8) != 0) {
            analytics2 = genericResponse.dismissAnalytics;
        }
        return genericResponse.copy(str, jsonElement, analytics, analytics2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getSections() {
        return this.sections;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Analytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Analytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final GenericResponse copy(String code, JsonElement sections, Analytics stateAnalytics, Analytics dismissAnalytics) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(stateAnalytics, "stateAnalytics");
        Intrinsics.checkNotNullParameter(dismissAnalytics, "dismissAnalytics");
        return new GenericResponse(code, sections, stateAnalytics, dismissAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenericResponse)) {
            return false;
        }
        GenericResponse genericResponse = (GenericResponse) other;
        return Intrinsics.areEqual(this.code, genericResponse.code) && Intrinsics.areEqual(this.sections, genericResponse.sections) && Intrinsics.areEqual(this.stateAnalytics, genericResponse.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, genericResponse.dismissAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.code.hashCode() * 31;
        JsonElement jsonElement = this.sections;
        return ((((iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31) + this.stateAnalytics.hashCode()) * 31) + this.dismissAnalytics.hashCode();
    }

    public String toString() {
        return "GenericResponse(code=" + this.code + ", sections=" + this.sections + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ")";
    }

    public GenericResponse(String str, JsonElement jsonElement, Analytics analytics, Analytics analytics2) {
        Intrinsics.checkNotNullParameter(str, "code");
        Intrinsics.checkNotNullParameter(analytics, "stateAnalytics");
        Intrinsics.checkNotNullParameter(analytics2, "dismissAnalytics");
        this.code = str;
        this.sections = jsonElement;
        this.stateAnalytics = analytics;
        this.dismissAnalytics = analytics2;
    }

    public final String getCode() {
        return this.code;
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
