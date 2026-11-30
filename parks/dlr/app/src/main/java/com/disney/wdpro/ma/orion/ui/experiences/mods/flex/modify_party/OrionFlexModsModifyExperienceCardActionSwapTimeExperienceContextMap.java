package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party;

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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010%\n\u0000\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsModifyExperienceCardActionSwapTimeExperienceContextMap;", "", "linkType", "", "attractionName", "oneSourceId", "changeDetails", "searchWindowDays", "searchDate", "searchWindow", "searchTime", "parkName", "numOfSelectedGuests", "slist", "productString", "events", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLinkType", "()Ljava/lang/String;", "getAttractionName", "getOneSourceId", "getChangeDetails", "getSearchWindowDays", "getSearchDate", "getSearchWindow", "getSearchTime", "getParkName", "getNumOfSelectedGuests", "getSlist", "getProductString", "getEvents", "build", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsModifyExperienceCardActionSwapTimeExperienceContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsModifyExperienceCardActionSwapTimeExperienceContextMap.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_party/OrionFlexModsModifyExperienceCardActionSwapTimeExperienceContextMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
public final class OrionFlexModsModifyExperienceCardActionSwapTimeExperienceContextMap {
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

    @NotNull
    private final String slist;

    public OrionFlexModsModifyExperienceCardActionSwapTimeExperienceContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @Nullable String str12, @Nullable String str13) {
        Intrinsics.checkNotNullParameter(str, "linkType");
        Intrinsics.checkNotNullParameter(str2, "attractionName");
        Intrinsics.checkNotNullParameter(str3, "oneSourceId");
        Intrinsics.checkNotNullParameter(str4, "changeDetails");
        Intrinsics.checkNotNullParameter(str5, "searchWindowDays");
        Intrinsics.checkNotNullParameter(str6, "searchDate");
        Intrinsics.checkNotNullParameter(str7, "searchWindow");
        Intrinsics.checkNotNullParameter(str8, "searchTime");
        Intrinsics.checkNotNullParameter(str9, "parkName");
        Intrinsics.checkNotNullParameter(str10, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(str11, "slist");
        this.linkType = str;
        this.attractionName = str2;
        this.oneSourceId = str3;
        this.changeDetails = str4;
        this.searchWindowDays = str5;
        this.searchDate = str6;
        this.searchWindow = str7;
        this.searchTime = str8;
        this.parkName = str9;
        this.numOfSelectedGuests = str10;
        this.slist = str11;
        this.productString = str12;
        this.events = str13;
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusModify"), TuplesKt.to(OrionFlexModsReviewDetailsAnalyticsConstants.KEY_LINK_TYPE, this.linkType), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to("store", "Experience"), TuplesKt.to("change.detail", this.changeDetails), TuplesKt.to("search.windowdays", this.searchWindowDays), TuplesKt.to("search.date", this.searchDate), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime), TuplesKt.to("location", this.parkName), TuplesKt.to("search.partysize", this.numOfSelectedGuests), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist), TuplesKt.to("&&products", this.productString), TuplesKt.to("&&events", this.events), TuplesKt.to("flow.name", "Genie_Plus_Modification")});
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

    @NotNull
    public final String getSlist() {
        return this.slist;
    }
}
