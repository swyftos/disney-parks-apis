package com.disney.wdpro.itinerary_cache.couchbase;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/OnBoardingCTA;", "Ljava/io/Serializable;", "headerText", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "actionLinkText", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeaderText", "()Ljava/lang/String;", "getActionLinkText", "getValue", "component1", "component2", "component3", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OnBoardingCTA implements Serializable {

    @Nullable
    private final String actionLinkText;

    @Nullable
    private final String headerText;

    @Nullable
    private final String value;

    public OnBoardingCTA() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ OnBoardingCTA copy$default(OnBoardingCTA onBoardingCTA, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onBoardingCTA.headerText;
        }
        if ((i & 2) != 0) {
            str2 = onBoardingCTA.actionLinkText;
        }
        if ((i & 4) != 0) {
            str3 = onBoardingCTA.value;
        }
        return onBoardingCTA.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionLinkText() {
        return this.actionLinkText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final OnBoardingCTA copy(@Nullable String headerText, @Nullable String actionLinkText, @Nullable String value) {
        return new OnBoardingCTA(headerText, actionLinkText, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnBoardingCTA)) {
            return false;
        }
        OnBoardingCTA onBoardingCTA = (OnBoardingCTA) other;
        return Intrinsics.areEqual(this.headerText, onBoardingCTA.headerText) && Intrinsics.areEqual(this.actionLinkText, onBoardingCTA.actionLinkText) && Intrinsics.areEqual(this.value, onBoardingCTA.value);
    }

    @Nullable
    public final String getActionLinkText() {
        return this.actionLinkText;
    }

    @Nullable
    public final String getHeaderText() {
        return this.headerText;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.headerText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.actionLinkText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.value;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OnBoardingCTA(headerText=" + this.headerText + ", actionLinkText=" + this.actionLinkText + ", value=" + this.value + ")";
    }

    public OnBoardingCTA(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.headerText = str;
        this.actionLinkText = str2;
        this.value = str3;
    }

    public /* synthetic */ OnBoardingCTA(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Looking for Today's Plans?" : str, (i & 2) != 0 ? "View Genie Itinerary" : str2, (i & 4) != 0 ? MyPlansDScribeConstants.PARTY_ONBOARDED : str3);
    }
}
