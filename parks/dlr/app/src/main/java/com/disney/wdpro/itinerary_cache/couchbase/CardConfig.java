package com.disney.wdpro.itinerary_cache.couchbase;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.analytics.LSEventsConstantsKt;
import com.google.android.gms.vision.barcode.Barcode;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002/0Bu\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fBS\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u00061"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;", "Ljava/io/Serializable;", "type", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "subtype", "header", "detailText", "headerIcon", "Lcom/disney/wdpro/itinerary_cache/couchbase/CBMedia;", "cardIcon", "dateLabel", "subHeader", "icon", "ctaType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/itinerary_cache/couchbase/CBMedia;Lcom/disney/wdpro/itinerary_cache/couchbase/CBMedia;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/itinerary_cache/couchbase/CBMedia;Lcom/disney/wdpro/itinerary_cache/couchbase/CBMedia;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getSubtype", "getHeader", "getDetailText", "getHeaderIcon", "()Lcom/disney/wdpro/itinerary_cache/couchbase/CBMedia;", "getCardIcon", "getDateLabel", "getSubHeader", "getIcon", "getCtaType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", LSEventsConstantsKt.TYPE, "SubType", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CardConfig implements Serializable {

    @Nullable
    private final CBMedia cardIcon;

    @Nullable
    private final String ctaType;

    @Nullable
    private final String dateLabel;

    @Nullable
    private final String detailText;

    @Nullable
    private final String header;

    @Nullable
    private final CBMedia headerIcon;

    @Nullable
    private final String icon;

    @Nullable
    private final String subHeader;

    @Nullable
    private final String subtype;

    @Nullable
    private final String type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig$SubType;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "STANDARD", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "NON_STANDARD", "PARK_PASS", "LRT", "RDS", "TRUNCATED", "QUICK_SERVICE", "ATTRACTION", "PARK_PASS_TO_CLOSE", "PARK_PASS_FROM_OPEN", "PARK_PASS_OTHER", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SubType {

        @NotNull
        public static final String ATTRACTION = "ATTRACTION";

        @NotNull
        public static final SubType INSTANCE = new SubType();

        @NotNull
        public static final String LRT = "LRT";

        @NotNull
        public static final String NON_STANDARD = "NON_STANDARD";

        @NotNull
        public static final String PARK_PASS = "PARK_PASS";

        @NotNull
        public static final String PARK_PASS_FROM_OPEN = "PARK_PASS_FROM_OPEN";

        @NotNull
        public static final String PARK_PASS_OTHER = "PARK_PASS_OTHER";

        @NotNull
        public static final String PARK_PASS_TO_CLOSE = "PARK_PASS_TO_CLOSE";

        @NotNull
        public static final String QUICK_SERVICE = "QUICK_SERVICE";

        @NotNull
        public static final String RDS = "RDS";

        @NotNull
        public static final String STANDARD = "STANDARD";

        @NotNull
        public static final String TRUNCATED = "TRUNCATED";

        private SubType() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig$Type;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", MyPlansDScribeConstants.EXPERIENCE_ACCESS, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "DAS", "FDS", "DINING", "RESORT", "PERSONAL_SCHEDULE", "ACTIVITY", "NON_BOOKABLE", Type.WATER_PARK_EXTRA, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Type {

        @NotNull
        public static final String ACTIVITY = "ACTIVITY";

        @NotNull
        public static final String DAS = "DAS";

        @NotNull
        public static final String DINING = "DINING";

        @NotNull
        public static final String EXPERIENCE_ACCESS = "FASTPASS";

        @NotNull
        public static final String FDS = "FDS";

        @NotNull
        public static final Type INSTANCE = new Type();

        @NotNull
        public static final String NON_BOOKABLE = "NON_BOOKABLE";

        @NotNull
        public static final String PERSONAL_SCHEDULE = "PERSONAL_SCHEDULE";

        @NotNull
        public static final String RESORT = "RESORT";

        @NotNull
        public static final String WATER_PARK_EXTRA = "WATER_PARK_EXTRA";

        private Type() {
        }
    }

    public CardConfig(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable CBMedia cBMedia, @Nullable CBMedia cBMedia2, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.type = str;
        this.subtype = str2;
        this.header = str3;
        this.detailText = str4;
        this.headerIcon = cBMedia;
        this.cardIcon = cBMedia2;
        this.dateLabel = str5;
        this.subHeader = str6;
        this.icon = str7;
        this.ctaType = str8;
    }

    public static /* synthetic */ CardConfig copy$default(CardConfig cardConfig, String str, String str2, String str3, String str4, CBMedia cBMedia, CBMedia cBMedia2, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cardConfig.type;
        }
        if ((i & 2) != 0) {
            str2 = cardConfig.subtype;
        }
        if ((i & 4) != 0) {
            str3 = cardConfig.header;
        }
        if ((i & 8) != 0) {
            str4 = cardConfig.detailText;
        }
        if ((i & 16) != 0) {
            cBMedia = cardConfig.headerIcon;
        }
        if ((i & 32) != 0) {
            cBMedia2 = cardConfig.cardIcon;
        }
        if ((i & 64) != 0) {
            str5 = cardConfig.dateLabel;
        }
        if ((i & Barcode.ITF) != 0) {
            str6 = cardConfig.subHeader;
        }
        if ((i & Barcode.QR_CODE) != 0) {
            str7 = cardConfig.icon;
        }
        if ((i & Barcode.UPC_A) != 0) {
            str8 = cardConfig.ctaType;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        CBMedia cBMedia3 = cBMedia;
        CBMedia cBMedia4 = cBMedia2;
        return cardConfig.copy(str, str2, str3, str4, cBMedia3, cBMedia4, str11, str12, str9, str10);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCtaType() {
        return this.ctaType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtype() {
        return this.subtype;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDetailText() {
        return this.detailText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBMedia getHeaderIcon() {
        return this.headerIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CBMedia getCardIcon() {
        return this.cardIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDateLabel() {
        return this.dateLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final CardConfig copy(@Nullable String type, @Nullable String subtype, @Nullable String header, @Nullable String detailText, @Nullable CBMedia headerIcon, @Nullable CBMedia cardIcon, @Nullable String dateLabel, @Nullable String subHeader, @Nullable String icon, @Nullable String ctaType) {
        return new CardConfig(type, subtype, header, detailText, headerIcon, cardIcon, dateLabel, subHeader, icon, ctaType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardConfig)) {
            return false;
        }
        CardConfig cardConfig = (CardConfig) other;
        return Intrinsics.areEqual(this.type, cardConfig.type) && Intrinsics.areEqual(this.subtype, cardConfig.subtype) && Intrinsics.areEqual(this.header, cardConfig.header) && Intrinsics.areEqual(this.detailText, cardConfig.detailText) && Intrinsics.areEqual(this.headerIcon, cardConfig.headerIcon) && Intrinsics.areEqual(this.cardIcon, cardConfig.cardIcon) && Intrinsics.areEqual(this.dateLabel, cardConfig.dateLabel) && Intrinsics.areEqual(this.subHeader, cardConfig.subHeader) && Intrinsics.areEqual(this.icon, cardConfig.icon) && Intrinsics.areEqual(this.ctaType, cardConfig.ctaType);
    }

    @Nullable
    public final CBMedia getCardIcon() {
        return this.cardIcon;
    }

    @Nullable
    public final String getCtaType() {
        return this.ctaType;
    }

    @Nullable
    public final String getDateLabel() {
        return this.dateLabel;
    }

    @Nullable
    public final String getDetailText() {
        return this.detailText;
    }

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final CBMedia getHeaderIcon() {
        return this.headerIcon;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getSubHeader() {
        return this.subHeader;
    }

    @Nullable
    public final String getSubtype() {
        return this.subtype;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtype;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.header;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.detailText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CBMedia cBMedia = this.headerIcon;
        int iHashCode5 = (iHashCode4 + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        CBMedia cBMedia2 = this.cardIcon;
        int iHashCode6 = (iHashCode5 + (cBMedia2 == null ? 0 : cBMedia2.hashCode())) * 31;
        String str5 = this.dateLabel;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subHeader;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.icon;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ctaType;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CardConfig(type=" + this.type + ", subtype=" + this.subtype + ", header=" + this.header + ", detailText=" + this.detailText + ", headerIcon=" + this.headerIcon + ", cardIcon=" + this.cardIcon + ", dateLabel=" + this.dateLabel + ", subHeader=" + this.subHeader + ", icon=" + this.icon + ", ctaType=" + this.ctaType + ")";
    }

    public /* synthetic */ CardConfig(String str, String str2, String str3, String str4, CBMedia cBMedia, CBMedia cBMedia2, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, cBMedia, cBMedia2, (i & 64) != 0 ? null : str5, (i & Barcode.ITF) != 0 ? null : str6, (i & Barcode.QR_CODE) != 0 ? null : str7, (i & Barcode.UPC_A) != 0 ? null : str8);
    }

    public /* synthetic */ CardConfig(String str, String str2, String str3, String str4, CBMedia cBMedia, CBMedia cBMedia2, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, cBMedia, cBMedia2, (i & 64) != 0 ? null : str5);
    }

    public CardConfig(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable CBMedia cBMedia, @Nullable CBMedia cBMedia2, @Nullable String str5) {
        this(str, str2, str3, str4, cBMedia, cBMedia2, str5, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD);
    }
}
