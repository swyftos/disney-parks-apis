package com.disney.wdpro.ma.orion.ui.experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/maps/OrionExperienceNoExperiencesContextMap;", "", "searchDate", "", "bookingWindow", "onboarded", "parkName", "searchResults", "windowDays", "pageVariant", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSearchDate", "()Ljava/lang/String;", "getBookingWindow", "getOnboarded", "getParkName", "getSearchResults", "getWindowDays", "getPageVariant", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExperienceNoExperiencesContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String bookingWindow;

    @NotNull
    private final String onboarded;

    @NotNull
    private final String pageVariant;

    @NotNull
    private final String parkName;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchResults;

    @NotNull
    private final String windowDays;

    public OrionExperienceNoExperiencesContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, "searchDate");
        Intrinsics.checkNotNullParameter(str2, "bookingWindow");
        Intrinsics.checkNotNullParameter(str3, "onboarded");
        Intrinsics.checkNotNullParameter(str4, "parkName");
        Intrinsics.checkNotNullParameter(str5, "searchResults");
        Intrinsics.checkNotNullParameter(str6, "windowDays");
        Intrinsics.checkNotNullParameter(str7, "pageVariant");
        this.searchDate = str;
        this.bookingWindow = str2;
        this.onboarded = str3;
        this.parkName = str4;
        this.searchResults = str5;
        this.windowDays = str6;
        this.pageVariant = str7;
    }

    public static /* synthetic */ OrionExperienceNoExperiencesContextMap copy$default(OrionExperienceNoExperiencesContextMap orionExperienceNoExperiencesContextMap, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionExperienceNoExperiencesContextMap.searchDate;
        }
        if ((i & 2) != 0) {
            str2 = orionExperienceNoExperiencesContextMap.bookingWindow;
        }
        if ((i & 4) != 0) {
            str3 = orionExperienceNoExperiencesContextMap.onboarded;
        }
        if ((i & 8) != 0) {
            str4 = orionExperienceNoExperiencesContextMap.parkName;
        }
        if ((i & 16) != 0) {
            str5 = orionExperienceNoExperiencesContextMap.searchResults;
        }
        if ((i & 32) != 0) {
            str6 = orionExperienceNoExperiencesContextMap.windowDays;
        }
        if ((i & 64) != 0) {
            str7 = orionExperienceNoExperiencesContextMap.pageVariant;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return orionExperienceNoExperiencesContextMap.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @NotNull
    public final Map<String, String> build() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("search.date", this.searchDate), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_BOOKING_WINDOW, this.bookingWindow), TuplesKt.to("store", "Experience"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, this.onboarded), TuplesKt.to("search.results", this.searchResults), TuplesKt.to("search.windowdays", this.windowDays), TuplesKt.to("flow.name", "Genie_TipBoard"), TuplesKt.to("page.variant", this.pageVariant), TuplesKt.to("location", this.parkName)});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBookingWindow() {
        return this.bookingWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOnboarded() {
        return this.onboarded;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSearchResults() {
        return this.searchResults;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getWindowDays() {
        return this.windowDays;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPageVariant() {
        return this.pageVariant;
    }

    @NotNull
    public final OrionExperienceNoExperiencesContextMap copy(@NotNull String searchDate, @NotNull String bookingWindow, @NotNull String onboarded, @NotNull String parkName, @NotNull String searchResults, @NotNull String windowDays, @NotNull String pageVariant) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        Intrinsics.checkNotNullParameter(onboarded, "onboarded");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchResults, "searchResults");
        Intrinsics.checkNotNullParameter(windowDays, "windowDays");
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        return new OrionExperienceNoExperiencesContextMap(searchDate, bookingWindow, onboarded, parkName, searchResults, windowDays, pageVariant);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExperienceNoExperiencesContextMap)) {
            return false;
        }
        OrionExperienceNoExperiencesContextMap orionExperienceNoExperiencesContextMap = (OrionExperienceNoExperiencesContextMap) other;
        return Intrinsics.areEqual(this.searchDate, orionExperienceNoExperiencesContextMap.searchDate) && Intrinsics.areEqual(this.bookingWindow, orionExperienceNoExperiencesContextMap.bookingWindow) && Intrinsics.areEqual(this.onboarded, orionExperienceNoExperiencesContextMap.onboarded) && Intrinsics.areEqual(this.parkName, orionExperienceNoExperiencesContextMap.parkName) && Intrinsics.areEqual(this.searchResults, orionExperienceNoExperiencesContextMap.searchResults) && Intrinsics.areEqual(this.windowDays, orionExperienceNoExperiencesContextMap.windowDays) && Intrinsics.areEqual(this.pageVariant, orionExperienceNoExperiencesContextMap.pageVariant);
    }

    @NotNull
    public final String getBookingWindow() {
        return this.bookingWindow;
    }

    @NotNull
    public final String getOnboarded() {
        return this.onboarded;
    }

    @NotNull
    public final String getPageVariant() {
        return this.pageVariant;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final String getSearchResults() {
        return this.searchResults;
    }

    @NotNull
    public final String getWindowDays() {
        return this.windowDays;
    }

    public int hashCode() {
        return (((((((((((this.searchDate.hashCode() * 31) + this.bookingWindow.hashCode()) * 31) + this.onboarded.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.searchResults.hashCode()) * 31) + this.windowDays.hashCode()) * 31) + this.pageVariant.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionExperienceNoExperiencesContextMap(searchDate=" + this.searchDate + ", bookingWindow=" + this.bookingWindow + ", onboarded=" + this.onboarded + ", parkName=" + this.parkName + ", searchResults=" + this.searchResults + ", windowDays=" + this.windowDays + ", pageVariant=" + this.pageVariant + ")";
    }
}
