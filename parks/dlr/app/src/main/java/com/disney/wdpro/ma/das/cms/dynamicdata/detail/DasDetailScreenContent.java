package com.disney.wdpro.ma.das.cms.dynamicdata.detail;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\bO\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÓ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\u0087\u0002\u0010S\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u0003HÆ\u0001J\u0013\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010W\u001a\u00020XHÖ\u0001J\t\u0010Y\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010 R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010 R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010 R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010 R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010 ¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/detail/DasDetailScreenContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "nonStandardDasTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "experienceTypeTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "validOnLabel", "returnTimeLabel", "returnBetweenLabel", "arriveBetweenLabel", "validStartingLabel", "allDayLabel", "showtimeLabel", "cancelButtonLabel", "locationButtonLabel", "partySectionTitle", "otherInformationTitle", "healthAdvisoryMessage", "operatingHoursTitle", "thrillTypeTitle", "heightTitle", "agesTitle", "nextShowtimeLabel", "showtimesLabel", "norgiExpandedAccessibility", "norgiCollapsedAccessibility", "currentUserSuffix", "requiredGuestQualifier", "ticketRedemptionInfo", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNonStandardDasTitle", "()Ljava/lang/String;", "getExperienceTypeTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getValidOnLabel", "getReturnTimeLabel", "getReturnBetweenLabel", "getArriveBetweenLabel", "getValidStartingLabel", "getAllDayLabel", "getShowtimeLabel", "getCancelButtonLabel", "getLocationButtonLabel", "getPartySectionTitle", "getOtherInformationTitle", "getHealthAdvisoryMessage", "getOperatingHoursTitle", "getThrillTypeTitle", "getHeightTitle", "getAgesTitle", "getNextShowtimeLabel", "getShowtimesLabel", "getNorgiExpandedAccessibility", "getNorgiCollapsedAccessibility", "getCurrentUserSuffix", "getRequiredGuestQualifier", "getTicketRedemptionInfo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasDetailScreenContent {

    @NotNull
    private final String agesTitle;

    @NotNull
    private final String allDayLabel;

    @NotNull
    private final String arriveBetweenLabel;

    @NotNull
    private final TextWithAccessibility cancelButtonLabel;

    @NotNull
    private final String currentUserSuffix;

    @NotNull
    private final TextWithAccessibility experienceTypeTitle;

    @NotNull
    private final String healthAdvisoryMessage;

    @NotNull
    private final String heightTitle;

    @NotNull
    private final TextWithAccessibility locationButtonLabel;

    @Nullable
    private final String nextShowtimeLabel;

    @NotNull
    private final String nonStandardDasTitle;

    @NotNull
    private final String norgiCollapsedAccessibility;

    @NotNull
    private final String norgiExpandedAccessibility;

    @NotNull
    private final String operatingHoursTitle;

    @NotNull
    private final String otherInformationTitle;

    @NotNull
    private final TextWithAccessibility partySectionTitle;

    @NotNull
    private final String requiredGuestQualifier;

    @NotNull
    private final String returnBetweenLabel;

    @NotNull
    private final String returnTimeLabel;

    @NotNull
    private final String showtimeLabel;

    @Nullable
    private final String showtimesLabel;

    @NotNull
    private final String thrillTypeTitle;

    @NotNull
    private final String ticketRedemptionInfo;

    @NotNull
    private final String validOnLabel;

    @NotNull
    private final String validStartingLabel;

    public DasDetailScreenContent(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @Nullable String str15, @Nullable String str16, @NotNull String str17, @NotNull String str18, @NotNull String str19, @NotNull String str20, @NotNull String str21) {
        Intrinsics.checkNotNullParameter(str, "nonStandardDasTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "experienceTypeTitle");
        Intrinsics.checkNotNullParameter(str2, "validOnLabel");
        Intrinsics.checkNotNullParameter(str3, "returnTimeLabel");
        Intrinsics.checkNotNullParameter(str4, "returnBetweenLabel");
        Intrinsics.checkNotNullParameter(str5, "arriveBetweenLabel");
        Intrinsics.checkNotNullParameter(str6, "validStartingLabel");
        Intrinsics.checkNotNullParameter(str7, "allDayLabel");
        Intrinsics.checkNotNullParameter(str8, "showtimeLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "cancelButtonLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "locationButtonLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "partySectionTitle");
        Intrinsics.checkNotNullParameter(str9, "otherInformationTitle");
        Intrinsics.checkNotNullParameter(str10, "healthAdvisoryMessage");
        Intrinsics.checkNotNullParameter(str11, "operatingHoursTitle");
        Intrinsics.checkNotNullParameter(str12, "thrillTypeTitle");
        Intrinsics.checkNotNullParameter(str13, "heightTitle");
        Intrinsics.checkNotNullParameter(str14, "agesTitle");
        Intrinsics.checkNotNullParameter(str17, "norgiExpandedAccessibility");
        Intrinsics.checkNotNullParameter(str18, "norgiCollapsedAccessibility");
        Intrinsics.checkNotNullParameter(str19, "currentUserSuffix");
        Intrinsics.checkNotNullParameter(str20, "requiredGuestQualifier");
        Intrinsics.checkNotNullParameter(str21, "ticketRedemptionInfo");
        this.nonStandardDasTitle = str;
        this.experienceTypeTitle = textWithAccessibility;
        this.validOnLabel = str2;
        this.returnTimeLabel = str3;
        this.returnBetweenLabel = str4;
        this.arriveBetweenLabel = str5;
        this.validStartingLabel = str6;
        this.allDayLabel = str7;
        this.showtimeLabel = str8;
        this.cancelButtonLabel = textWithAccessibility2;
        this.locationButtonLabel = textWithAccessibility3;
        this.partySectionTitle = textWithAccessibility4;
        this.otherInformationTitle = str9;
        this.healthAdvisoryMessage = str10;
        this.operatingHoursTitle = str11;
        this.thrillTypeTitle = str12;
        this.heightTitle = str13;
        this.agesTitle = str14;
        this.nextShowtimeLabel = str15;
        this.showtimesLabel = str16;
        this.norgiExpandedAccessibility = str17;
        this.norgiCollapsedAccessibility = str18;
        this.currentUserSuffix = str19;
        this.requiredGuestQualifier = str20;
        this.ticketRedemptionInfo = str21;
    }

    public static /* synthetic */ DasDetailScreenContent copy$default(DasDetailScreenContent dasDetailScreenContent, String str, TextWithAccessibility textWithAccessibility, String str2, String str3, String str4, String str5, String str6, String str7, String str8, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, int i, Object obj) {
        String str22;
        String str23;
        String str24 = (i & 1) != 0 ? dasDetailScreenContent.nonStandardDasTitle : str;
        TextWithAccessibility textWithAccessibility5 = (i & 2) != 0 ? dasDetailScreenContent.experienceTypeTitle : textWithAccessibility;
        String str25 = (i & 4) != 0 ? dasDetailScreenContent.validOnLabel : str2;
        String str26 = (i & 8) != 0 ? dasDetailScreenContent.returnTimeLabel : str3;
        String str27 = (i & 16) != 0 ? dasDetailScreenContent.returnBetweenLabel : str4;
        String str28 = (i & 32) != 0 ? dasDetailScreenContent.arriveBetweenLabel : str5;
        String str29 = (i & 64) != 0 ? dasDetailScreenContent.validStartingLabel : str6;
        String str30 = (i & Barcode.ITF) != 0 ? dasDetailScreenContent.allDayLabel : str7;
        String str31 = (i & Barcode.QR_CODE) != 0 ? dasDetailScreenContent.showtimeLabel : str8;
        TextWithAccessibility textWithAccessibility6 = (i & Barcode.UPC_A) != 0 ? dasDetailScreenContent.cancelButtonLabel : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility7 = (i & Barcode.UPC_E) != 0 ? dasDetailScreenContent.locationButtonLabel : textWithAccessibility3;
        TextWithAccessibility textWithAccessibility8 = (i & Barcode.PDF417) != 0 ? dasDetailScreenContent.partySectionTitle : textWithAccessibility4;
        String str32 = (i & Barcode.AZTEC) != 0 ? dasDetailScreenContent.otherInformationTitle : str9;
        String str33 = (i & 8192) != 0 ? dasDetailScreenContent.healthAdvisoryMessage : str10;
        String str34 = str24;
        String str35 = (i & 16384) != 0 ? dasDetailScreenContent.operatingHoursTitle : str11;
        String str36 = (i & 32768) != 0 ? dasDetailScreenContent.thrillTypeTitle : str12;
        String str37 = (i & 65536) != 0 ? dasDetailScreenContent.heightTitle : str13;
        String str38 = (i & 131072) != 0 ? dasDetailScreenContent.agesTitle : str14;
        String str39 = (i & 262144) != 0 ? dasDetailScreenContent.nextShowtimeLabel : str15;
        String str40 = (i & 524288) != 0 ? dasDetailScreenContent.showtimesLabel : str16;
        String str41 = (i & 1048576) != 0 ? dasDetailScreenContent.norgiExpandedAccessibility : str17;
        String str42 = (i & 2097152) != 0 ? dasDetailScreenContent.norgiCollapsedAccessibility : str18;
        String str43 = (i & 4194304) != 0 ? dasDetailScreenContent.currentUserSuffix : str19;
        String str44 = (i & 8388608) != 0 ? dasDetailScreenContent.requiredGuestQualifier : str20;
        if ((i & 16777216) != 0) {
            str23 = str44;
            str22 = dasDetailScreenContent.ticketRedemptionInfo;
        } else {
            str22 = str21;
            str23 = str44;
        }
        return dasDetailScreenContent.copy(str34, textWithAccessibility5, str25, str26, str27, str28, str29, str30, str31, textWithAccessibility6, textWithAccessibility7, textWithAccessibility8, str32, str33, str35, str36, str37, str38, str39, str40, str41, str42, str43, str23, str22);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNonStandardDasTitle() {
        return this.nonStandardDasTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getCancelButtonLabel() {
        return this.cancelButtonLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TextWithAccessibility getLocationButtonLabel() {
        return this.locationButtonLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOtherInformationTitle() {
        return this.otherInformationTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getHealthAdvisoryMessage() {
        return this.healthAdvisoryMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getOperatingHoursTitle() {
        return this.operatingHoursTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getThrillTypeTitle() {
        return this.thrillTypeTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getHeightTitle() {
        return this.heightTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getAgesTitle() {
        return this.agesTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getNextShowtimeLabel() {
        return this.nextShowtimeLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getExperienceTypeTitle() {
        return this.experienceTypeTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getShowtimesLabel() {
        return this.showtimesLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getNorgiExpandedAccessibility() {
        return this.norgiExpandedAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getNorgiCollapsedAccessibility() {
        return this.norgiCollapsedAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getRequiredGuestQualifier() {
        return this.requiredGuestQualifier;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getTicketRedemptionInfo() {
        return this.ticketRedemptionInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValidOnLabel() {
        return this.validOnLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReturnTimeLabel() {
        return this.returnTimeLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReturnBetweenLabel() {
        return this.returnBetweenLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getArriveBetweenLabel() {
        return this.arriveBetweenLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getValidStartingLabel() {
        return this.validStartingLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAllDayLabel() {
        return this.allDayLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getShowtimeLabel() {
        return this.showtimeLabel;
    }

    @NotNull
    public final DasDetailScreenContent copy(@NotNull String nonStandardDasTitle, @NotNull TextWithAccessibility experienceTypeTitle, @NotNull String validOnLabel, @NotNull String returnTimeLabel, @NotNull String returnBetweenLabel, @NotNull String arriveBetweenLabel, @NotNull String validStartingLabel, @NotNull String allDayLabel, @NotNull String showtimeLabel, @NotNull TextWithAccessibility cancelButtonLabel, @NotNull TextWithAccessibility locationButtonLabel, @NotNull TextWithAccessibility partySectionTitle, @NotNull String otherInformationTitle, @NotNull String healthAdvisoryMessage, @NotNull String operatingHoursTitle, @NotNull String thrillTypeTitle, @NotNull String heightTitle, @NotNull String agesTitle, @Nullable String nextShowtimeLabel, @Nullable String showtimesLabel, @NotNull String norgiExpandedAccessibility, @NotNull String norgiCollapsedAccessibility, @NotNull String currentUserSuffix, @NotNull String requiredGuestQualifier, @NotNull String ticketRedemptionInfo) {
        Intrinsics.checkNotNullParameter(nonStandardDasTitle, "nonStandardDasTitle");
        Intrinsics.checkNotNullParameter(experienceTypeTitle, "experienceTypeTitle");
        Intrinsics.checkNotNullParameter(validOnLabel, "validOnLabel");
        Intrinsics.checkNotNullParameter(returnTimeLabel, "returnTimeLabel");
        Intrinsics.checkNotNullParameter(returnBetweenLabel, "returnBetweenLabel");
        Intrinsics.checkNotNullParameter(arriveBetweenLabel, "arriveBetweenLabel");
        Intrinsics.checkNotNullParameter(validStartingLabel, "validStartingLabel");
        Intrinsics.checkNotNullParameter(allDayLabel, "allDayLabel");
        Intrinsics.checkNotNullParameter(showtimeLabel, "showtimeLabel");
        Intrinsics.checkNotNullParameter(cancelButtonLabel, "cancelButtonLabel");
        Intrinsics.checkNotNullParameter(locationButtonLabel, "locationButtonLabel");
        Intrinsics.checkNotNullParameter(partySectionTitle, "partySectionTitle");
        Intrinsics.checkNotNullParameter(otherInformationTitle, "otherInformationTitle");
        Intrinsics.checkNotNullParameter(healthAdvisoryMessage, "healthAdvisoryMessage");
        Intrinsics.checkNotNullParameter(operatingHoursTitle, "operatingHoursTitle");
        Intrinsics.checkNotNullParameter(thrillTypeTitle, "thrillTypeTitle");
        Intrinsics.checkNotNullParameter(heightTitle, "heightTitle");
        Intrinsics.checkNotNullParameter(agesTitle, "agesTitle");
        Intrinsics.checkNotNullParameter(norgiExpandedAccessibility, "norgiExpandedAccessibility");
        Intrinsics.checkNotNullParameter(norgiCollapsedAccessibility, "norgiCollapsedAccessibility");
        Intrinsics.checkNotNullParameter(currentUserSuffix, "currentUserSuffix");
        Intrinsics.checkNotNullParameter(requiredGuestQualifier, "requiredGuestQualifier");
        Intrinsics.checkNotNullParameter(ticketRedemptionInfo, "ticketRedemptionInfo");
        return new DasDetailScreenContent(nonStandardDasTitle, experienceTypeTitle, validOnLabel, returnTimeLabel, returnBetweenLabel, arriveBetweenLabel, validStartingLabel, allDayLabel, showtimeLabel, cancelButtonLabel, locationButtonLabel, partySectionTitle, otherInformationTitle, healthAdvisoryMessage, operatingHoursTitle, thrillTypeTitle, heightTitle, agesTitle, nextShowtimeLabel, showtimesLabel, norgiExpandedAccessibility, norgiCollapsedAccessibility, currentUserSuffix, requiredGuestQualifier, ticketRedemptionInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasDetailScreenContent)) {
            return false;
        }
        DasDetailScreenContent dasDetailScreenContent = (DasDetailScreenContent) other;
        return Intrinsics.areEqual(this.nonStandardDasTitle, dasDetailScreenContent.nonStandardDasTitle) && Intrinsics.areEqual(this.experienceTypeTitle, dasDetailScreenContent.experienceTypeTitle) && Intrinsics.areEqual(this.validOnLabel, dasDetailScreenContent.validOnLabel) && Intrinsics.areEqual(this.returnTimeLabel, dasDetailScreenContent.returnTimeLabel) && Intrinsics.areEqual(this.returnBetweenLabel, dasDetailScreenContent.returnBetweenLabel) && Intrinsics.areEqual(this.arriveBetweenLabel, dasDetailScreenContent.arriveBetweenLabel) && Intrinsics.areEqual(this.validStartingLabel, dasDetailScreenContent.validStartingLabel) && Intrinsics.areEqual(this.allDayLabel, dasDetailScreenContent.allDayLabel) && Intrinsics.areEqual(this.showtimeLabel, dasDetailScreenContent.showtimeLabel) && Intrinsics.areEqual(this.cancelButtonLabel, dasDetailScreenContent.cancelButtonLabel) && Intrinsics.areEqual(this.locationButtonLabel, dasDetailScreenContent.locationButtonLabel) && Intrinsics.areEqual(this.partySectionTitle, dasDetailScreenContent.partySectionTitle) && Intrinsics.areEqual(this.otherInformationTitle, dasDetailScreenContent.otherInformationTitle) && Intrinsics.areEqual(this.healthAdvisoryMessage, dasDetailScreenContent.healthAdvisoryMessage) && Intrinsics.areEqual(this.operatingHoursTitle, dasDetailScreenContent.operatingHoursTitle) && Intrinsics.areEqual(this.thrillTypeTitle, dasDetailScreenContent.thrillTypeTitle) && Intrinsics.areEqual(this.heightTitle, dasDetailScreenContent.heightTitle) && Intrinsics.areEqual(this.agesTitle, dasDetailScreenContent.agesTitle) && Intrinsics.areEqual(this.nextShowtimeLabel, dasDetailScreenContent.nextShowtimeLabel) && Intrinsics.areEqual(this.showtimesLabel, dasDetailScreenContent.showtimesLabel) && Intrinsics.areEqual(this.norgiExpandedAccessibility, dasDetailScreenContent.norgiExpandedAccessibility) && Intrinsics.areEqual(this.norgiCollapsedAccessibility, dasDetailScreenContent.norgiCollapsedAccessibility) && Intrinsics.areEqual(this.currentUserSuffix, dasDetailScreenContent.currentUserSuffix) && Intrinsics.areEqual(this.requiredGuestQualifier, dasDetailScreenContent.requiredGuestQualifier) && Intrinsics.areEqual(this.ticketRedemptionInfo, dasDetailScreenContent.ticketRedemptionInfo);
    }

    @NotNull
    public final String getAgesTitle() {
        return this.agesTitle;
    }

    @NotNull
    public final String getAllDayLabel() {
        return this.allDayLabel;
    }

    @NotNull
    public final String getArriveBetweenLabel() {
        return this.arriveBetweenLabel;
    }

    @NotNull
    public final TextWithAccessibility getCancelButtonLabel() {
        return this.cancelButtonLabel;
    }

    @NotNull
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @NotNull
    public final TextWithAccessibility getExperienceTypeTitle() {
        return this.experienceTypeTitle;
    }

    @NotNull
    public final String getHealthAdvisoryMessage() {
        return this.healthAdvisoryMessage;
    }

    @NotNull
    public final String getHeightTitle() {
        return this.heightTitle;
    }

    @NotNull
    public final TextWithAccessibility getLocationButtonLabel() {
        return this.locationButtonLabel;
    }

    @Nullable
    public final String getNextShowtimeLabel() {
        return this.nextShowtimeLabel;
    }

    @NotNull
    public final String getNonStandardDasTitle() {
        return this.nonStandardDasTitle;
    }

    @NotNull
    public final String getNorgiCollapsedAccessibility() {
        return this.norgiCollapsedAccessibility;
    }

    @NotNull
    public final String getNorgiExpandedAccessibility() {
        return this.norgiExpandedAccessibility;
    }

    @NotNull
    public final String getOperatingHoursTitle() {
        return this.operatingHoursTitle;
    }

    @NotNull
    public final String getOtherInformationTitle() {
        return this.otherInformationTitle;
    }

    @NotNull
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    public final String getRequiredGuestQualifier() {
        return this.requiredGuestQualifier;
    }

    @NotNull
    public final String getReturnBetweenLabel() {
        return this.returnBetweenLabel;
    }

    @NotNull
    public final String getReturnTimeLabel() {
        return this.returnTimeLabel;
    }

    @NotNull
    public final String getShowtimeLabel() {
        return this.showtimeLabel;
    }

    @Nullable
    public final String getShowtimesLabel() {
        return this.showtimesLabel;
    }

    @NotNull
    public final String getThrillTypeTitle() {
        return this.thrillTypeTitle;
    }

    @NotNull
    public final String getTicketRedemptionInfo() {
        return this.ticketRedemptionInfo;
    }

    @NotNull
    public final String getValidOnLabel() {
        return this.validOnLabel;
    }

    @NotNull
    public final String getValidStartingLabel() {
        return this.validStartingLabel;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((this.nonStandardDasTitle.hashCode() * 31) + this.experienceTypeTitle.hashCode()) * 31) + this.validOnLabel.hashCode()) * 31) + this.returnTimeLabel.hashCode()) * 31) + this.returnBetweenLabel.hashCode()) * 31) + this.arriveBetweenLabel.hashCode()) * 31) + this.validStartingLabel.hashCode()) * 31) + this.allDayLabel.hashCode()) * 31) + this.showtimeLabel.hashCode()) * 31) + this.cancelButtonLabel.hashCode()) * 31) + this.locationButtonLabel.hashCode()) * 31) + this.partySectionTitle.hashCode()) * 31) + this.otherInformationTitle.hashCode()) * 31) + this.healthAdvisoryMessage.hashCode()) * 31) + this.operatingHoursTitle.hashCode()) * 31) + this.thrillTypeTitle.hashCode()) * 31) + this.heightTitle.hashCode()) * 31) + this.agesTitle.hashCode()) * 31;
        String str = this.nextShowtimeLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.showtimesLabel;
        return ((((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.norgiExpandedAccessibility.hashCode()) * 31) + this.norgiCollapsedAccessibility.hashCode()) * 31) + this.currentUserSuffix.hashCode()) * 31) + this.requiredGuestQualifier.hashCode()) * 31) + this.ticketRedemptionInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasDetailScreenContent(nonStandardDasTitle=" + this.nonStandardDasTitle + ", experienceTypeTitle=" + this.experienceTypeTitle + ", validOnLabel=" + this.validOnLabel + ", returnTimeLabel=" + this.returnTimeLabel + ", returnBetweenLabel=" + this.returnBetweenLabel + ", arriveBetweenLabel=" + this.arriveBetweenLabel + ", validStartingLabel=" + this.validStartingLabel + ", allDayLabel=" + this.allDayLabel + ", showtimeLabel=" + this.showtimeLabel + ", cancelButtonLabel=" + this.cancelButtonLabel + ", locationButtonLabel=" + this.locationButtonLabel + ", partySectionTitle=" + this.partySectionTitle + ", otherInformationTitle=" + this.otherInformationTitle + ", healthAdvisoryMessage=" + this.healthAdvisoryMessage + ", operatingHoursTitle=" + this.operatingHoursTitle + ", thrillTypeTitle=" + this.thrillTypeTitle + ", heightTitle=" + this.heightTitle + ", agesTitle=" + this.agesTitle + ", nextShowtimeLabel=" + this.nextShowtimeLabel + ", showtimesLabel=" + this.showtimesLabel + ", norgiExpandedAccessibility=" + this.norgiExpandedAccessibility + ", norgiCollapsedAccessibility=" + this.norgiCollapsedAccessibility + ", currentUserSuffix=" + this.currentUserSuffix + ", requiredGuestQualifier=" + this.requiredGuestQualifier + ", ticketRedemptionInfo=" + this.ticketRedemptionInfo + ")";
    }
}
