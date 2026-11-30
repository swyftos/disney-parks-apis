package com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.OrionFlexModsReviewDetailsAnalyticsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/maps/OrionBookedExperienceHalfStackItemPressedContextMap;", "", "attractionName", "", "parkName", "searchDate", "searchWindowDays", "searchTime", "searchWindow", "waitTime", "clickedContent", "oneSourceId", "viewType", "userAlert", "slist", "productString", "events", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttractionName", "()Ljava/lang/String;", "getParkName", "getSearchDate", "getSearchWindowDays", "getSearchTime", "getSearchWindow", "getWaitTime", "getClickedContent", "getOneSourceId", "getViewType", "getUserAlert", "getSlist", "getProductString", "getEvents", "build", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionBookedExperienceHalfStackItemPressedContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBookedExperienceHalfStackItemPressedContextMap.kt\ncom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/maps/OrionBookedExperienceHalfStackItemPressedContextMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
public final class OrionBookedExperienceHalfStackItemPressedContextMap {
    public static final int $stable = 0;

    @NotNull
    private final String attractionName;

    @NotNull
    private final String clickedContent;

    @NotNull
    private final String events;

    @NotNull
    private final String oneSourceId;

    @NotNull
    private final String parkName;

    @NotNull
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

    @NotNull
    private final String userAlert;

    @NotNull
    private final String viewType;

    @NotNull
    private final String waitTime;

    public OrionBookedExperienceHalfStackItemPressedContextMap(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14) {
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(str3, "searchDate");
        Intrinsics.checkNotNullParameter(str4, "searchWindowDays");
        Intrinsics.checkNotNullParameter(str5, "searchTime");
        Intrinsics.checkNotNullParameter(str6, "searchWindow");
        Intrinsics.checkNotNullParameter(str7, "waitTime");
        Intrinsics.checkNotNullParameter(str8, "clickedContent");
        Intrinsics.checkNotNullParameter(str9, "oneSourceId");
        Intrinsics.checkNotNullParameter(str10, "viewType");
        Intrinsics.checkNotNullParameter(str11, "userAlert");
        Intrinsics.checkNotNullParameter(str12, "slist");
        Intrinsics.checkNotNullParameter(str13, "productString");
        Intrinsics.checkNotNullParameter(str14, "events");
        this.attractionName = str;
        this.parkName = str2;
        this.searchDate = str3;
        this.searchWindowDays = str4;
        this.searchTime = str5;
        this.searchWindow = str6;
        this.waitTime = str7;
        this.clickedContent = str8;
        this.oneSourceId = str9;
        this.viewType = str10;
        this.userAlert = str11;
        this.slist = str12;
        this.productString = str13;
        this.events = str14;
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, this.attractionName), TuplesKt.to("location", this.parkName), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("search.windowdays", this.searchWindowDays), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, this.searchTime), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, this.searchWindow), TuplesKt.to(OrionExperienceAnalyticsConstants.KEY_WAIT_TIME, this.waitTime), TuplesKt.to(OrionFlexModsReviewDetailsAnalyticsConstants.KEY_LINK_TYPE, this.clickedContent), TuplesKt.to("view.type", this.viewType), TuplesKt.to("user.alert", this.userAlert), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist), TuplesKt.to("&&products", this.productString), TuplesKt.to("&&events", this.events), TuplesKt.to("flow.name", "Genie_TipBoard")});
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
    public final String getClickedContent() {
        return this.clickedContent;
    }

    @NotNull
    public final String getEvents() {
        return this.events;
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

    @NotNull
    public final String getUserAlert() {
        return this.userAlert;
    }

    @NotNull
    public final String getViewType() {
        return this.viewType;
    }

    @NotNull
    public final String getWaitTime() {
        return this.waitTime;
    }
}
