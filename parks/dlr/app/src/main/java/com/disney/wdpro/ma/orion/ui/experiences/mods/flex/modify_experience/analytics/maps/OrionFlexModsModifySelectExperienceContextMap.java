package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics.maps;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.config.OrionFlexModsModifyExperienceNavData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÂ\u0003J\u0091\u0001\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/maps/OrionFlexModsModifySelectExperienceContextMap;", "", "friendlyExperienceName", "", "oneSourceId", "navData", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;", "searchDate", "searchTime", "searchWindow", "searchWindowDays", "location", "productString", "events", "partySize", "slist", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "build", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsModifySelectExperienceContextMap {
    public static final int $stable = 8;

    @Nullable
    private final String events;

    @Nullable
    private final String friendlyExperienceName;

    @Nullable
    private final String location;

    @NotNull
    private final OrionFlexModsModifyExperienceNavData navData;

    @Nullable
    private final String oneSourceId;

    @Nullable
    private final String partySize;

    @Nullable
    private final String productString;

    @NotNull
    private final String searchDate;

    @Nullable
    private final String searchTime;

    @Nullable
    private final String searchWindow;

    @NotNull
    private final String searchWindowDays;

    @NotNull
    private final String slist;

    public OrionFlexModsModifySelectExperienceContextMap(@Nullable String str, @Nullable String str2, @NotNull OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData, @NotNull String str3, @Nullable String str4, @Nullable String str5, @NotNull String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @NotNull String str11) {
        Intrinsics.checkNotNullParameter(orionFlexModsModifyExperienceNavData, "navData");
        Intrinsics.checkNotNullParameter(str3, "searchDate");
        Intrinsics.checkNotNullParameter(str6, "searchWindowDays");
        Intrinsics.checkNotNullParameter(str11, "slist");
        this.friendlyExperienceName = str;
        this.oneSourceId = str2;
        this.navData = orionFlexModsModifyExperienceNavData;
        this.searchDate = str3;
        this.searchTime = str4;
        this.searchWindow = str5;
        this.searchWindowDays = str6;
        this.location = str7;
        this.productString = str8;
        this.events = str9;
        this.partySize = str10;
        this.slist = str11;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getFriendlyExperienceName() {
        return this.friendlyExperienceName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    private final String getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    private final String getPartySize() {
        return this.partySize;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    private final String getSlist() {
        return this.slist;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getOneSourceId() {
        return this.oneSourceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final OrionFlexModsModifyExperienceNavData getNavData() {
        return this.navData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final String getSearchDate() {
        return this.searchDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final String getSearchTime() {
        return this.searchTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final String getSearchWindow() {
        return this.searchWindow;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    private final String getProductString() {
        return this.productString;
    }

    public static /* synthetic */ OrionFlexModsModifySelectExperienceContextMap copy$default(OrionFlexModsModifySelectExperienceContextMap orionFlexModsModifySelectExperienceContextMap, String str, String str2, OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFlexModsModifySelectExperienceContextMap.friendlyExperienceName;
        }
        if ((i & 2) != 0) {
            str2 = orionFlexModsModifySelectExperienceContextMap.oneSourceId;
        }
        if ((i & 4) != 0) {
            orionFlexModsModifyExperienceNavData = orionFlexModsModifySelectExperienceContextMap.navData;
        }
        if ((i & 8) != 0) {
            str3 = orionFlexModsModifySelectExperienceContextMap.searchDate;
        }
        if ((i & 16) != 0) {
            str4 = orionFlexModsModifySelectExperienceContextMap.searchTime;
        }
        if ((i & 32) != 0) {
            str5 = orionFlexModsModifySelectExperienceContextMap.searchWindow;
        }
        if ((i & 64) != 0) {
            str6 = orionFlexModsModifySelectExperienceContextMap.searchWindowDays;
        }
        if ((i & 128) != 0) {
            str7 = orionFlexModsModifySelectExperienceContextMap.location;
        }
        if ((i & 256) != 0) {
            str8 = orionFlexModsModifySelectExperienceContextMap.productString;
        }
        if ((i & 512) != 0) {
            str9 = orionFlexModsModifySelectExperienceContextMap.events;
        }
        if ((i & 1024) != 0) {
            str10 = orionFlexModsModifySelectExperienceContextMap.partySize;
        }
        if ((i & 2048) != 0) {
            str11 = orionFlexModsModifySelectExperienceContextMap.slist;
        }
        String str12 = str10;
        String str13 = str11;
        String str14 = str8;
        String str15 = str9;
        String str16 = str6;
        String str17 = str7;
        String str18 = str4;
        String str19 = str5;
        return orionFlexModsModifySelectExperienceContextMap.copy(str, str2, orionFlexModsModifyExperienceNavData, str3, str18, str19, str16, str17, str14, str15, str12, str13);
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("search.windowdays", this.searchWindowDays), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("flow.name", "Genie_Plus_Modification"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_S_LIST1, this.slist)});
        String str = this.friendlyExperienceName;
        if (str != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, str);
        }
        String str2 = this.oneSourceId;
        if (str2 != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, str2);
        }
        String str3 = this.searchTime;
        if (str3 != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, str3);
        }
        String str4 = this.location;
        if (str4 != null) {
            mapMutableMapOf.put("location", str4);
        }
        String str5 = this.partySize;
        if (str5 != null) {
            mapMutableMapOf.put("search.partysize", str5);
        }
        if (String.valueOf(this.events).length() > 0) {
            mapMutableMapOf.put("&&events", String.valueOf(this.events));
        }
        if (String.valueOf(this.productString).length() > 0) {
            mapMutableMapOf.put("&&products", String.valueOf(this.productString));
        }
        String str6 = this.searchWindow;
        if (str6 != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_SEARCH_WINDOW, str6);
        }
        return mapMutableMapOf;
    }

    @NotNull
    public final OrionFlexModsModifySelectExperienceContextMap copy(@Nullable String friendlyExperienceName, @Nullable String oneSourceId, @NotNull OrionFlexModsModifyExperienceNavData navData, @NotNull String searchDate, @Nullable String searchTime, @Nullable String searchWindow, @NotNull String searchWindowDays, @Nullable String location, @Nullable String productString, @Nullable String events, @Nullable String partySize, @NotNull String slist) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(searchWindowDays, "searchWindowDays");
        Intrinsics.checkNotNullParameter(slist, "slist");
        return new OrionFlexModsModifySelectExperienceContextMap(friendlyExperienceName, oneSourceId, navData, searchDate, searchTime, searchWindow, searchWindowDays, location, productString, events, partySize, slist);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexModsModifySelectExperienceContextMap)) {
            return false;
        }
        OrionFlexModsModifySelectExperienceContextMap orionFlexModsModifySelectExperienceContextMap = (OrionFlexModsModifySelectExperienceContextMap) other;
        return Intrinsics.areEqual(this.friendlyExperienceName, orionFlexModsModifySelectExperienceContextMap.friendlyExperienceName) && Intrinsics.areEqual(this.oneSourceId, orionFlexModsModifySelectExperienceContextMap.oneSourceId) && Intrinsics.areEqual(this.navData, orionFlexModsModifySelectExperienceContextMap.navData) && Intrinsics.areEqual(this.searchDate, orionFlexModsModifySelectExperienceContextMap.searchDate) && Intrinsics.areEqual(this.searchTime, orionFlexModsModifySelectExperienceContextMap.searchTime) && Intrinsics.areEqual(this.searchWindow, orionFlexModsModifySelectExperienceContextMap.searchWindow) && Intrinsics.areEqual(this.searchWindowDays, orionFlexModsModifySelectExperienceContextMap.searchWindowDays) && Intrinsics.areEqual(this.location, orionFlexModsModifySelectExperienceContextMap.location) && Intrinsics.areEqual(this.productString, orionFlexModsModifySelectExperienceContextMap.productString) && Intrinsics.areEqual(this.events, orionFlexModsModifySelectExperienceContextMap.events) && Intrinsics.areEqual(this.partySize, orionFlexModsModifySelectExperienceContextMap.partySize) && Intrinsics.areEqual(this.slist, orionFlexModsModifySelectExperienceContextMap.slist);
    }

    public int hashCode() {
        String str = this.friendlyExperienceName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.oneSourceId;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.navData.hashCode()) * 31) + this.searchDate.hashCode()) * 31;
        String str3 = this.searchTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.searchWindow;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.searchWindowDays.hashCode()) * 31;
        String str5 = this.location;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.productString;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.events;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.partySize;
        return ((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.slist.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsModifySelectExperienceContextMap(friendlyExperienceName=" + this.friendlyExperienceName + ", oneSourceId=" + this.oneSourceId + ", navData=" + this.navData + ", searchDate=" + this.searchDate + ", searchTime=" + this.searchTime + ", searchWindow=" + this.searchWindow + ", searchWindowDays=" + this.searchWindowDays + ", location=" + this.location + ", productString=" + this.productString + ", events=" + this.events + ", partySize=" + this.partySize + ", slist=" + this.slist + ")";
    }
}
