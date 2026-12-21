package com.go.disney.disneycruise.onboard.model;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.gson.JsonElement;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisneyUnchartedAdventureLearnMore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016¨\u0006%"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/DisneyUnchartedAdventureLearnMore;", "Ljava/io/Serializable;", "code", "", OnBoardMetricsAnalyticsConstants.SECTIONS, "Lcom/google/gson/JsonElement;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getSections", "()Lcom/google/gson/JsonElement;", "setSections", "(Lcom/google/gson/JsonElement;)V", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "setStateAnalytics", "(Lcom/go/disney/disneycruise/common/model/Analytics;)V", "getDismissAnalytics", "setDismissAnalytics", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DisneyUnchartedAdventureLearnMore implements Serializable {
    private String code;
    private Analytics dismissAnalytics;
    private JsonElement sections;
    private Analytics stateAnalytics;

    public static /* synthetic */ DisneyUnchartedAdventureLearnMore copy$default(DisneyUnchartedAdventureLearnMore disneyUnchartedAdventureLearnMore, String str, JsonElement jsonElement, Analytics analytics, Analytics analytics2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = disneyUnchartedAdventureLearnMore.code;
        }
        if ((i & 2) != 0) {
            jsonElement = disneyUnchartedAdventureLearnMore.sections;
        }
        if ((i & 4) != 0) {
            analytics = disneyUnchartedAdventureLearnMore.stateAnalytics;
        }
        if ((i & 8) != 0) {
            analytics2 = disneyUnchartedAdventureLearnMore.dismissAnalytics;
        }
        return disneyUnchartedAdventureLearnMore.copy(str, jsonElement, analytics, analytics2);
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

    public final DisneyUnchartedAdventureLearnMore copy(String code, JsonElement sections, Analytics stateAnalytics, Analytics dismissAnalytics) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new DisneyUnchartedAdventureLearnMore(code, sections, stateAnalytics, dismissAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisneyUnchartedAdventureLearnMore)) {
            return false;
        }
        DisneyUnchartedAdventureLearnMore disneyUnchartedAdventureLearnMore = (DisneyUnchartedAdventureLearnMore) other;
        return Intrinsics.areEqual(this.code, disneyUnchartedAdventureLearnMore.code) && Intrinsics.areEqual(this.sections, disneyUnchartedAdventureLearnMore.sections) && Intrinsics.areEqual(this.stateAnalytics, disneyUnchartedAdventureLearnMore.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, disneyUnchartedAdventureLearnMore.dismissAnalytics);
    }

    public int hashCode() {
        int iHashCode = this.code.hashCode() * 31;
        JsonElement jsonElement = this.sections;
        int iHashCode2 = (iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        Analytics analytics = this.stateAnalytics;
        int iHashCode3 = (iHashCode2 + (analytics == null ? 0 : analytics.hashCode())) * 31;
        Analytics analytics2 = this.dismissAnalytics;
        return iHashCode3 + (analytics2 != null ? analytics2.hashCode() : 0);
    }

    public String toString() {
        return "DisneyUnchartedAdventureLearnMore(code=" + this.code + ", sections=" + this.sections + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ")";
    }

    public DisneyUnchartedAdventureLearnMore(String str, JsonElement jsonElement, Analytics analytics, Analytics analytics2) {
        Intrinsics.checkNotNullParameter(str, "code");
        this.code = str;
        this.sections = jsonElement;
        this.stateAnalytics = analytics;
        this.dismissAnalytics = analytics2;
    }

    public final String getCode() {
        return this.code;
    }

    public final void setCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.code = str;
    }

    public final JsonElement getSections() {
        return this.sections;
    }

    public final void setSections(JsonElement jsonElement) {
        this.sections = jsonElement;
    }

    public final Analytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    public final void setStateAnalytics(Analytics analytics) {
        this.stateAnalytics = analytics;
    }

    public final Analytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final void setDismissAnalytics(Analytics analytics) {
        this.dismissAnalytics = analytics;
    }
}
