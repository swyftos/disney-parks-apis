package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001HBÅ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jí\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020FHÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001aR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001aR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001a¨\u0006I"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/DetailsContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "allDay", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "arrivalWindow", "arriveBetween", "cancelButtonLabel", "complimentaryParkresTitle", "facets", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DetailsContent$Facets;", "guestCount", "healthAdvisoryMessage", "locationButtonLabel", "mapButtonLabel", "nonStandardDasTitle", "nonStandardTitle", "otherInformationGroupAccessibilityTitle", "otherInformationTitle", "partyTitleMultiple", "redeemCtaTitle", "validOn", "validStarting", "validThrough", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/DetailsContent$Facets;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAllDay", "()Ljava/lang/String;", "getArrivalWindow", "getArriveBetween", "getCancelButtonLabel", "getComplimentaryParkresTitle", "getFacets", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/DetailsContent$Facets;", "getGuestCount", "getHealthAdvisoryMessage", "getLocationButtonLabel", "getMapButtonLabel", "getNonStandardDasTitle", "getNonStandardTitle", "getOtherInformationGroupAccessibilityTitle", "getOtherInformationTitle", "getPartyTitleMultiple", "getRedeemCtaTitle", "getValidOn", "getValidStarting", "getValidThrough", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "Facets", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DetailsContent {

    @Nullable
    private final String allDay;

    @Nullable
    private final String arrivalWindow;

    @Nullable
    private final String arriveBetween;

    @Nullable
    private final String cancelButtonLabel;

    @Nullable
    private final String complimentaryParkresTitle;

    @Nullable
    private final Facets facets;

    @Nullable
    private final String guestCount;

    @Nullable
    private final String healthAdvisoryMessage;

    @Nullable
    private final String locationButtonLabel;

    @Nullable
    private final String mapButtonLabel;

    @Nullable
    private final String nonStandardDasTitle;

    @Nullable
    private final String nonStandardTitle;

    @Nullable
    private final String otherInformationGroupAccessibilityTitle;

    @Nullable
    private final String otherInformationTitle;

    @Nullable
    private final String partyTitleMultiple;

    @Nullable
    private final String redeemCtaTitle;

    @Nullable
    private final String validOn;

    @Nullable
    private final String validStarting;

    @Nullable
    private final String validThrough;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/DetailsContent$Facets;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "agesTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestsCanBeTitle", "guestsMustBeTitle", "operatingHoursTitle", "thrillTypeTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAgesTitle", "()Ljava/lang/String;", "getGuestsCanBeTitle", "getGuestsMustBeTitle", "getOperatingHoursTitle", "getThrillTypeTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Facets {

        @Nullable
        private final String agesTitle;

        @Nullable
        private final String guestsCanBeTitle;

        @Nullable
        private final String guestsMustBeTitle;

        @Nullable
        private final String operatingHoursTitle;

        @Nullable
        private final String thrillTypeTitle;

        public Facets(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.agesTitle = str;
            this.guestsCanBeTitle = str2;
            this.guestsMustBeTitle = str3;
            this.operatingHoursTitle = str4;
            this.thrillTypeTitle = str5;
        }

        public static /* synthetic */ Facets copy$default(Facets facets, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = facets.agesTitle;
            }
            if ((i & 2) != 0) {
                str2 = facets.guestsCanBeTitle;
            }
            if ((i & 4) != 0) {
                str3 = facets.guestsMustBeTitle;
            }
            if ((i & 8) != 0) {
                str4 = facets.operatingHoursTitle;
            }
            if ((i & 16) != 0) {
                str5 = facets.thrillTypeTitle;
            }
            String str6 = str5;
            String str7 = str3;
            return facets.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAgesTitle() {
            return this.agesTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGuestsCanBeTitle() {
            return this.guestsCanBeTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGuestsMustBeTitle() {
            return this.guestsMustBeTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOperatingHoursTitle() {
            return this.operatingHoursTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getThrillTypeTitle() {
            return this.thrillTypeTitle;
        }

        @NotNull
        public final Facets copy(@Nullable String agesTitle, @Nullable String guestsCanBeTitle, @Nullable String guestsMustBeTitle, @Nullable String operatingHoursTitle, @Nullable String thrillTypeTitle) {
            return new Facets(agesTitle, guestsCanBeTitle, guestsMustBeTitle, operatingHoursTitle, thrillTypeTitle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Facets)) {
                return false;
            }
            Facets facets = (Facets) other;
            return Intrinsics.areEqual(this.agesTitle, facets.agesTitle) && Intrinsics.areEqual(this.guestsCanBeTitle, facets.guestsCanBeTitle) && Intrinsics.areEqual(this.guestsMustBeTitle, facets.guestsMustBeTitle) && Intrinsics.areEqual(this.operatingHoursTitle, facets.operatingHoursTitle) && Intrinsics.areEqual(this.thrillTypeTitle, facets.thrillTypeTitle);
        }

        @Nullable
        public final String getAgesTitle() {
            return this.agesTitle;
        }

        @Nullable
        public final String getGuestsCanBeTitle() {
            return this.guestsCanBeTitle;
        }

        @Nullable
        public final String getGuestsMustBeTitle() {
            return this.guestsMustBeTitle;
        }

        @Nullable
        public final String getOperatingHoursTitle() {
            return this.operatingHoursTitle;
        }

        @Nullable
        public final String getThrillTypeTitle() {
            return this.thrillTypeTitle;
        }

        public int hashCode() {
            String str = this.agesTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.guestsCanBeTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.guestsMustBeTitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.operatingHoursTitle;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.thrillTypeTitle;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Facets(agesTitle=" + this.agesTitle + ", guestsCanBeTitle=" + this.guestsCanBeTitle + ", guestsMustBeTitle=" + this.guestsMustBeTitle + ", operatingHoursTitle=" + this.operatingHoursTitle + ", thrillTypeTitle=" + this.thrillTypeTitle + ")";
        }
    }

    public DetailsContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Facets facets, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18) {
        this.allDay = str;
        this.arrivalWindow = str2;
        this.arriveBetween = str3;
        this.cancelButtonLabel = str4;
        this.complimentaryParkresTitle = str5;
        this.facets = facets;
        this.guestCount = str6;
        this.healthAdvisoryMessage = str7;
        this.locationButtonLabel = str8;
        this.mapButtonLabel = str9;
        this.nonStandardDasTitle = str10;
        this.nonStandardTitle = str11;
        this.otherInformationGroupAccessibilityTitle = str12;
        this.otherInformationTitle = str13;
        this.partyTitleMultiple = str14;
        this.redeemCtaTitle = str15;
        this.validOn = str16;
        this.validStarting = str17;
        this.validThrough = str18;
    }

    public static /* synthetic */ DetailsContent copy$default(DetailsContent detailsContent, String str, String str2, String str3, String str4, String str5, Facets facets, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, int i, Object obj) {
        String str19;
        String str20;
        String str21 = (i & 1) != 0 ? detailsContent.allDay : str;
        String str22 = (i & 2) != 0 ? detailsContent.arrivalWindow : str2;
        String str23 = (i & 4) != 0 ? detailsContent.arriveBetween : str3;
        String str24 = (i & 8) != 0 ? detailsContent.cancelButtonLabel : str4;
        String str25 = (i & 16) != 0 ? detailsContent.complimentaryParkresTitle : str5;
        Facets facets2 = (i & 32) != 0 ? detailsContent.facets : facets;
        String str26 = (i & 64) != 0 ? detailsContent.guestCount : str6;
        String str27 = (i & Barcode.ITF) != 0 ? detailsContent.healthAdvisoryMessage : str7;
        String str28 = (i & Barcode.QR_CODE) != 0 ? detailsContent.locationButtonLabel : str8;
        String str29 = (i & Barcode.UPC_A) != 0 ? detailsContent.mapButtonLabel : str9;
        String str30 = (i & Barcode.UPC_E) != 0 ? detailsContent.nonStandardDasTitle : str10;
        String str31 = (i & Barcode.PDF417) != 0 ? detailsContent.nonStandardTitle : str11;
        String str32 = (i & Barcode.AZTEC) != 0 ? detailsContent.otherInformationGroupAccessibilityTitle : str12;
        String str33 = (i & 8192) != 0 ? detailsContent.otherInformationTitle : str13;
        String str34 = str21;
        String str35 = (i & 16384) != 0 ? detailsContent.partyTitleMultiple : str14;
        String str36 = (i & 32768) != 0 ? detailsContent.redeemCtaTitle : str15;
        String str37 = (i & 65536) != 0 ? detailsContent.validOn : str16;
        String str38 = (i & 131072) != 0 ? detailsContent.validStarting : str17;
        if ((i & 262144) != 0) {
            str20 = str38;
            str19 = detailsContent.validThrough;
        } else {
            str19 = str18;
            str20 = str38;
        }
        return detailsContent.copy(str34, str22, str23, str24, str25, facets2, str26, str27, str28, str29, str30, str31, str32, str33, str35, str36, str37, str20, str19);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAllDay() {
        return this.allDay;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMapButtonLabel() {
        return this.mapButtonLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNonStandardDasTitle() {
        return this.nonStandardDasTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNonStandardTitle() {
        return this.nonStandardTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOtherInformationGroupAccessibilityTitle() {
        return this.otherInformationGroupAccessibilityTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getOtherInformationTitle() {
        return this.otherInformationTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPartyTitleMultiple() {
        return this.partyTitleMultiple;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRedeemCtaTitle() {
        return this.redeemCtaTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getValidOn() {
        return this.validOn;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getValidStarting() {
        return this.validStarting;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getValidThrough() {
        return this.validThrough;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArrivalWindow() {
        return this.arrivalWindow;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getArriveBetween() {
        return this.arriveBetween;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCancelButtonLabel() {
        return this.cancelButtonLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getComplimentaryParkresTitle() {
        return this.complimentaryParkresTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Facets getFacets() {
        return this.facets;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGuestCount() {
        return this.guestCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getHealthAdvisoryMessage() {
        return this.healthAdvisoryMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLocationButtonLabel() {
        return this.locationButtonLabel;
    }

    @NotNull
    public final DetailsContent copy(@Nullable String allDay, @Nullable String arrivalWindow, @Nullable String arriveBetween, @Nullable String cancelButtonLabel, @Nullable String complimentaryParkresTitle, @Nullable Facets facets, @Nullable String guestCount, @Nullable String healthAdvisoryMessage, @Nullable String locationButtonLabel, @Nullable String mapButtonLabel, @Nullable String nonStandardDasTitle, @Nullable String nonStandardTitle, @Nullable String otherInformationGroupAccessibilityTitle, @Nullable String otherInformationTitle, @Nullable String partyTitleMultiple, @Nullable String redeemCtaTitle, @Nullable String validOn, @Nullable String validStarting, @Nullable String validThrough) {
        return new DetailsContent(allDay, arrivalWindow, arriveBetween, cancelButtonLabel, complimentaryParkresTitle, facets, guestCount, healthAdvisoryMessage, locationButtonLabel, mapButtonLabel, nonStandardDasTitle, nonStandardTitle, otherInformationGroupAccessibilityTitle, otherInformationTitle, partyTitleMultiple, redeemCtaTitle, validOn, validStarting, validThrough);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailsContent)) {
            return false;
        }
        DetailsContent detailsContent = (DetailsContent) other;
        return Intrinsics.areEqual(this.allDay, detailsContent.allDay) && Intrinsics.areEqual(this.arrivalWindow, detailsContent.arrivalWindow) && Intrinsics.areEqual(this.arriveBetween, detailsContent.arriveBetween) && Intrinsics.areEqual(this.cancelButtonLabel, detailsContent.cancelButtonLabel) && Intrinsics.areEqual(this.complimentaryParkresTitle, detailsContent.complimentaryParkresTitle) && Intrinsics.areEqual(this.facets, detailsContent.facets) && Intrinsics.areEqual(this.guestCount, detailsContent.guestCount) && Intrinsics.areEqual(this.healthAdvisoryMessage, detailsContent.healthAdvisoryMessage) && Intrinsics.areEqual(this.locationButtonLabel, detailsContent.locationButtonLabel) && Intrinsics.areEqual(this.mapButtonLabel, detailsContent.mapButtonLabel) && Intrinsics.areEqual(this.nonStandardDasTitle, detailsContent.nonStandardDasTitle) && Intrinsics.areEqual(this.nonStandardTitle, detailsContent.nonStandardTitle) && Intrinsics.areEqual(this.otherInformationGroupAccessibilityTitle, detailsContent.otherInformationGroupAccessibilityTitle) && Intrinsics.areEqual(this.otherInformationTitle, detailsContent.otherInformationTitle) && Intrinsics.areEqual(this.partyTitleMultiple, detailsContent.partyTitleMultiple) && Intrinsics.areEqual(this.redeemCtaTitle, detailsContent.redeemCtaTitle) && Intrinsics.areEqual(this.validOn, detailsContent.validOn) && Intrinsics.areEqual(this.validStarting, detailsContent.validStarting) && Intrinsics.areEqual(this.validThrough, detailsContent.validThrough);
    }

    @Nullable
    public final String getAllDay() {
        return this.allDay;
    }

    @Nullable
    public final String getArrivalWindow() {
        return this.arrivalWindow;
    }

    @Nullable
    public final String getArriveBetween() {
        return this.arriveBetween;
    }

    @Nullable
    public final String getCancelButtonLabel() {
        return this.cancelButtonLabel;
    }

    @Nullable
    public final String getComplimentaryParkresTitle() {
        return this.complimentaryParkresTitle;
    }

    @Nullable
    public final Facets getFacets() {
        return this.facets;
    }

    @Nullable
    public final String getGuestCount() {
        return this.guestCount;
    }

    @Nullable
    public final String getHealthAdvisoryMessage() {
        return this.healthAdvisoryMessage;
    }

    @Nullable
    public final String getLocationButtonLabel() {
        return this.locationButtonLabel;
    }

    @Nullable
    public final String getMapButtonLabel() {
        return this.mapButtonLabel;
    }

    @Nullable
    public final String getNonStandardDasTitle() {
        return this.nonStandardDasTitle;
    }

    @Nullable
    public final String getNonStandardTitle() {
        return this.nonStandardTitle;
    }

    @Nullable
    public final String getOtherInformationGroupAccessibilityTitle() {
        return this.otherInformationGroupAccessibilityTitle;
    }

    @Nullable
    public final String getOtherInformationTitle() {
        return this.otherInformationTitle;
    }

    @Nullable
    public final String getPartyTitleMultiple() {
        return this.partyTitleMultiple;
    }

    @Nullable
    public final String getRedeemCtaTitle() {
        return this.redeemCtaTitle;
    }

    @Nullable
    public final String getValidOn() {
        return this.validOn;
    }

    @Nullable
    public final String getValidStarting() {
        return this.validStarting;
    }

    @Nullable
    public final String getValidThrough() {
        return this.validThrough;
    }

    public int hashCode() {
        String str = this.allDay;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.arrivalWindow;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.arriveBetween;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cancelButtonLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.complimentaryParkresTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Facets facets = this.facets;
        int iHashCode6 = (iHashCode5 + (facets == null ? 0 : facets.hashCode())) * 31;
        String str6 = this.guestCount;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.healthAdvisoryMessage;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.locationButtonLabel;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mapButtonLabel;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.nonStandardDasTitle;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.nonStandardTitle;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.otherInformationGroupAccessibilityTitle;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.otherInformationTitle;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.partyTitleMultiple;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.redeemCtaTitle;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.validOn;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.validStarting;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.validThrough;
        return iHashCode18 + (str18 != null ? str18.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DetailsContent(allDay=" + this.allDay + ", arrivalWindow=" + this.arrivalWindow + ", arriveBetween=" + this.arriveBetween + ", cancelButtonLabel=" + this.cancelButtonLabel + ", complimentaryParkresTitle=" + this.complimentaryParkresTitle + ", facets=" + this.facets + ", guestCount=" + this.guestCount + ", healthAdvisoryMessage=" + this.healthAdvisoryMessage + ", locationButtonLabel=" + this.locationButtonLabel + ", mapButtonLabel=" + this.mapButtonLabel + ", nonStandardDasTitle=" + this.nonStandardDasTitle + ", nonStandardTitle=" + this.nonStandardTitle + ", otherInformationGroupAccessibilityTitle=" + this.otherInformationGroupAccessibilityTitle + ", otherInformationTitle=" + this.otherInformationTitle + ", partyTitleMultiple=" + this.partyTitleMultiple + ", redeemCtaTitle=" + this.redeemCtaTitle + ", validOn=" + this.validOn + ", validStarting=" + this.validStarting + ", validThrough=" + this.validThrough + ")";
    }
}
