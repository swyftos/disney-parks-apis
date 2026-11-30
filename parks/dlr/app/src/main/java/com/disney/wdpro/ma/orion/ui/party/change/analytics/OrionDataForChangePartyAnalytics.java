package com.disney.wdpro.ma.orion.ui.party.change.analytics;

import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.constants.OrionChoosePartyAnalyticsConstants;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\n\u000b\fB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;", "", "pageName", "", "productCategory", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPageName", "()Ljava/lang/String;", "getProductCategory", "OrionGeniePurchaseDataForChangePartyAnalytics", "OrionFlexDataForChangePartyAnalytics", "OrionIndividualDataForChangePartyAnalytics", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics$OrionFlexDataForChangePartyAnalytics;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics$OrionGeniePurchaseDataForChangePartyAnalytics;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics$OrionIndividualDataForChangePartyAnalytics;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionDataForChangePartyAnalytics {
    public static final int $stable = 0;

    @NotNull
    private final String pageName;

    @NotNull
    private final String productCategory;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics$OrionFlexDataForChangePartyAnalytics;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "", "searchDate", "Ljava/time/LocalDate;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", "parkName", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAttractionName", "()Ljava/lang/String;", "getSearchDate", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getParkName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexDataForChangePartyAnalytics extends OrionDataForChangePartyAnalytics {
        public static final int $stable = 8;

        @NotNull
        private final String attractionName;

        @NotNull
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final String parkName;

        @Nullable
        private final LocalDate searchDate;

        @Nullable
        private final LocalTime startTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrionFlexDataForChangePartyAnalytics(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @Nullable LocalDate localDate, @Nullable LocalTime localTime, @NotNull String str2) {
            super("tools/experience/genieplus/reserve/confirmyourparty", "gplus", null);
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(str, "attractionName");
            Intrinsics.checkNotNullParameter(str2, "parkName");
            this.facilityInfo = orionFacilityInfo;
            this.attractionName = str;
            this.searchDate = localDate;
            this.startTime = localTime;
            this.parkName = str2;
        }

        public static /* synthetic */ OrionFlexDataForChangePartyAnalytics copy$default(OrionFlexDataForChangePartyAnalytics orionFlexDataForChangePartyAnalytics, OrionFacilityInfo orionFacilityInfo, String str, LocalDate localDate, LocalTime localTime, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFacilityInfo = orionFlexDataForChangePartyAnalytics.facilityInfo;
            }
            if ((i & 2) != 0) {
                str = orionFlexDataForChangePartyAnalytics.attractionName;
            }
            if ((i & 4) != 0) {
                localDate = orionFlexDataForChangePartyAnalytics.searchDate;
            }
            if ((i & 8) != 0) {
                localTime = orionFlexDataForChangePartyAnalytics.startTime;
            }
            if ((i & 16) != 0) {
                str2 = orionFlexDataForChangePartyAnalytics.parkName;
            }
            String str3 = str2;
            LocalDate localDate2 = localDate;
            return orionFlexDataForChangePartyAnalytics.copy(orionFacilityInfo, str, localDate2, localTime, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAttractionName() {
            return this.attractionName;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalDate getSearchDate() {
            return this.searchDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final OrionFlexDataForChangePartyAnalytics copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @Nullable LocalDate searchDate, @Nullable LocalTime startTime, @NotNull String parkName) {
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(attractionName, "attractionName");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            return new OrionFlexDataForChangePartyAnalytics(facilityInfo, attractionName, searchDate, startTime, parkName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexDataForChangePartyAnalytics)) {
                return false;
            }
            OrionFlexDataForChangePartyAnalytics orionFlexDataForChangePartyAnalytics = (OrionFlexDataForChangePartyAnalytics) other;
            return Intrinsics.areEqual(this.facilityInfo, orionFlexDataForChangePartyAnalytics.facilityInfo) && Intrinsics.areEqual(this.attractionName, orionFlexDataForChangePartyAnalytics.attractionName) && Intrinsics.areEqual(this.searchDate, orionFlexDataForChangePartyAnalytics.searchDate) && Intrinsics.areEqual(this.startTime, orionFlexDataForChangePartyAnalytics.startTime) && Intrinsics.areEqual(this.parkName, orionFlexDataForChangePartyAnalytics.parkName);
        }

        @NotNull
        public final String getAttractionName() {
            return this.attractionName;
        }

        @NotNull
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @Nullable
        public final LocalDate getSearchDate() {
            return this.searchDate;
        }

        @Nullable
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        public int hashCode() {
            int iHashCode = ((this.facilityInfo.hashCode() * 31) + this.attractionName.hashCode()) * 31;
            LocalDate localDate = this.searchDate;
            int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
            LocalTime localTime = this.startTime;
            return ((iHashCode2 + (localTime != null ? localTime.hashCode() : 0)) * 31) + this.parkName.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionFlexDataForChangePartyAnalytics(facilityInfo=" + this.facilityInfo + ", attractionName=" + this.attractionName + ", searchDate=" + this.searchDate + ", startTime=" + this.startTime + ", parkName=" + this.parkName + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics$OrionGeniePurchaseDataForChangePartyAnalytics;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;", "searchDate", "Ljava/time/LocalDate;", "<init>", "(Ljava/time/LocalDate;)V", "getSearchDate", "()Ljava/time/LocalDate;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePurchaseDataForChangePartyAnalytics extends OrionDataForChangePartyAnalytics {
        public static final int $stable = 8;

        @Nullable
        private final LocalDate searchDate;

        public OrionGeniePurchaseDataForChangePartyAnalytics(@Nullable LocalDate localDate) {
            super("commerce/experience/geniepluspurchase/confirmyourparty", "gplus", null);
            this.searchDate = localDate;
        }

        public static /* synthetic */ OrionGeniePurchaseDataForChangePartyAnalytics copy$default(OrionGeniePurchaseDataForChangePartyAnalytics orionGeniePurchaseDataForChangePartyAnalytics, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = orionGeniePurchaseDataForChangePartyAnalytics.searchDate;
            }
            return orionGeniePurchaseDataForChangePartyAnalytics.copy(localDate);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDate getSearchDate() {
            return this.searchDate;
        }

        @NotNull
        public final OrionGeniePurchaseDataForChangePartyAnalytics copy(@Nullable LocalDate searchDate) {
            return new OrionGeniePurchaseDataForChangePartyAnalytics(searchDate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrionGeniePurchaseDataForChangePartyAnalytics) && Intrinsics.areEqual(this.searchDate, ((OrionGeniePurchaseDataForChangePartyAnalytics) other).searchDate);
        }

        @Nullable
        public final LocalDate getSearchDate() {
            return this.searchDate;
        }

        public int hashCode() {
            LocalDate localDate = this.searchDate;
            if (localDate == null) {
                return 0;
            }
            return localDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionGeniePurchaseDataForChangePartyAnalytics(searchDate=" + this.searchDate + ")";
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics$OrionIndividualDataForChangePartyAnalytics;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "searchDate", "Ljava/time/LocalDate;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", "parkName", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getSearchDate", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getParkName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionIndividualDataForChangePartyAnalytics extends OrionDataForChangePartyAnalytics {
        public static final int $stable = 8;

        @NotNull
        private final OrionFacilityInfo facilityInfo;

        @NotNull
        private final String parkName;

        @Nullable
        private final LocalDate searchDate;

        @Nullable
        private final LocalTime startTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrionIndividualDataForChangePartyAnalytics(@NotNull OrionFacilityInfo orionFacilityInfo, @Nullable LocalDate localDate, @Nullable LocalTime localTime, @NotNull String str) {
            super(OrionChoosePartyAnalyticsConstants.VALUE_EA_SELECT_PARTY_PAGE_NAME, "EA", null);
            Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(str, "parkName");
            this.facilityInfo = orionFacilityInfo;
            this.searchDate = localDate;
            this.startTime = localTime;
            this.parkName = str;
        }

        public static /* synthetic */ OrionIndividualDataForChangePartyAnalytics copy$default(OrionIndividualDataForChangePartyAnalytics orionIndividualDataForChangePartyAnalytics, OrionFacilityInfo orionFacilityInfo, LocalDate localDate, LocalTime localTime, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                orionFacilityInfo = orionIndividualDataForChangePartyAnalytics.facilityInfo;
            }
            if ((i & 2) != 0) {
                localDate = orionIndividualDataForChangePartyAnalytics.searchDate;
            }
            if ((i & 4) != 0) {
                localTime = orionIndividualDataForChangePartyAnalytics.startTime;
            }
            if ((i & 8) != 0) {
                str = orionIndividualDataForChangePartyAnalytics.parkName;
            }
            return orionIndividualDataForChangePartyAnalytics.copy(orionFacilityInfo, localDate, localTime, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDate getSearchDate() {
            return this.searchDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        @NotNull
        public final OrionIndividualDataForChangePartyAnalytics copy(@NotNull OrionFacilityInfo facilityInfo, @Nullable LocalDate searchDate, @Nullable LocalTime startTime, @NotNull String parkName) {
            Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            return new OrionIndividualDataForChangePartyAnalytics(facilityInfo, searchDate, startTime, parkName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionIndividualDataForChangePartyAnalytics)) {
                return false;
            }
            OrionIndividualDataForChangePartyAnalytics orionIndividualDataForChangePartyAnalytics = (OrionIndividualDataForChangePartyAnalytics) other;
            return Intrinsics.areEqual(this.facilityInfo, orionIndividualDataForChangePartyAnalytics.facilityInfo) && Intrinsics.areEqual(this.searchDate, orionIndividualDataForChangePartyAnalytics.searchDate) && Intrinsics.areEqual(this.startTime, orionIndividualDataForChangePartyAnalytics.startTime) && Intrinsics.areEqual(this.parkName, orionIndividualDataForChangePartyAnalytics.parkName);
        }

        @NotNull
        public final OrionFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final String getParkName() {
            return this.parkName;
        }

        @Nullable
        public final LocalDate getSearchDate() {
            return this.searchDate;
        }

        @Nullable
        public final LocalTime getStartTime() {
            return this.startTime;
        }

        public int hashCode() {
            int iHashCode = this.facilityInfo.hashCode() * 31;
            LocalDate localDate = this.searchDate;
            int iHashCode2 = (iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31;
            LocalTime localTime = this.startTime;
            return ((iHashCode2 + (localTime != null ? localTime.hashCode() : 0)) * 31) + this.parkName.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionIndividualDataForChangePartyAnalytics(facilityInfo=" + this.facilityInfo + ", searchDate=" + this.searchDate + ", startTime=" + this.startTime + ", parkName=" + this.parkName + ")";
        }
    }

    public /* synthetic */ OrionDataForChangePartyAnalytics(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    public final String getProductCategory() {
        return this.productCategory;
    }

    private OrionDataForChangePartyAnalytics(String str, String str2) {
        this.pageName = str;
        this.productCategory = str2;
    }
}
