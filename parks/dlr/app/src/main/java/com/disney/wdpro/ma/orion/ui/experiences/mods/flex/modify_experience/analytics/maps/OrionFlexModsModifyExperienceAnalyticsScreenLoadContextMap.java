package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.OrionFlexModsReviewDetailsAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010%\n\u0000\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/maps/OrionFlexModsModifyExperienceAnalyticsScreenLoadContextMap;", "", "attractionName", "", "oneSourceId", "searchWindowDays", "searchDate", "searchWindow", "searchTime", "parkName", "linkType", "numOfSelectedGuests", "partyEligibility", "productString", "events", "changeDetails", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttractionName", "()Ljava/lang/String;", "getOneSourceId", "getSearchWindowDays", "getSearchDate", "getSearchWindow", "getSearchTime", "getParkName", "getLinkType", "getNumOfSelectedGuests", "getPartyEligibility", "getProductString", "getEvents", "getChangeDetails", "build", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsModifyExperienceAnalyticsScreenLoadContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsModifyExperienceAnalyticsScreenLoadContextMap.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/maps/OrionFlexModsModifyExperienceAnalyticsScreenLoadContextMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
public final class OrionFlexModsModifyExperienceAnalyticsScreenLoadContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String attractionName;

    @NotNull
    private final String changeDetails;

    @Nullable
    private final String events;

    @NotNull
    private final String linkType;

    @NotNull
    private final String numOfSelectedGuests;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String parkName;

    @NotNull
    private final String partyEligibility;

    @Nullable
    private final String productString;

    @NotNull
    private final String searchDate;

    @NotNull
    private final String searchTime;

    @NotNull
    private final String searchWindow;

    @NotNull
    private final String searchWindowDays;

    public OrionFlexModsModifyExperienceAnalyticsScreenLoadContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @Nullable String str11, @Nullable String str12, @NotNull String str13) {
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "oneSourceId");
        Intrinsics.checkNotNullParameter(str3, "searchWindowDays");
        Intrinsics.checkNotNullParameter(str4, "searchDate");
        Intrinsics.checkNotNullParameter(str5, "searchWindow");
        Intrinsics.checkNotNullParameter(str6, "searchTime");
        Intrinsics.checkNotNullParameter(str7, "parkName");
        Intrinsics.checkNotNullParameter(str8, "linkType");
        Intrinsics.checkNotNullParameter(str9, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(str10, "partyEligibility");
        Intrinsics.checkNotNullParameter(str13, "changeDetails");
        this.attractionName = str;
        this.oneSourceId = str2;
        this.searchWindowDays = str3;
        this.searchDate = str4;
        this.searchWindow = str5;
        this.searchTime = str6;
        this.parkName = str7;
        this.linkType = str8;
        this.numOfSelectedGuests = str9;
        this.partyEligibility = str10;
        this.productString = str11;
        this.events = str12;
        this.changeDetails = str13;
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to("location", this.parkName), TuplesKt.to("store", "Experience"), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("search.windowdays", this.searchWindowDays), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionFlexModsReviewDetailsAnalyticsConstants.KEY_LINK_TYPE, this.linkType), TuplesKt.to("&&products", this.productString), TuplesKt.to("&&events", this.events), TuplesKt.to("flow.name", "Genie_Plus_Modification"), TuplesKt.to("store", "Experience"), TuplesKt.to("search.partysize", this.numOfSelectedGuests), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, this.partyEligibility), TuplesKt.to("change.detail", this.changeDetails)});
        String str = this.oneSourceId;
        if (str.length() <= 0) {
            str = null;
        }
        if (str != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, str);
        }
        return mapMutableMapOf;
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final String getChangeDetails() {
        return this.changeDetails;
    }

    @Nullable
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final String getLinkType() {
        return this.linkType;
    }

    @NotNull
    public final String getNumOfSelectedGuests() {
        return this.numOfSelectedGuests;
    }

    @NotNull
    public final String getOneSourceId() {
        return this.oneSourceId;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final String getPartyEligibility() {
        return this.partyEligibility;
    }

    @Nullable
    public final String getProductString() {
        return this.productString;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final String getSearchTime() {
        return this.searchTime;
    }

    @NotNull
    public final String getSearchWindow() {
        return this.searchWindow;
    }

    @NotNull
    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }
}
