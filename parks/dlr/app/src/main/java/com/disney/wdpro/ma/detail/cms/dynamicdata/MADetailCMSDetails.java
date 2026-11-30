package com.disney.wdpro.ma.detail.cms.dynamicdata;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u001eHÆ\u0003JÍ\u0002\u0010Y\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÆ\u0001J\u0013\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010]\u001a\u00020^HÖ\u0001J\t\u0010_\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\"R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\"R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\"R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\"R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\"R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=¨\u0006`"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDetails;", "", "complimentaryParkresTitle", "", "parkPassHeading", "nonStandardDasTitle", "nonStandardTitle", "cancelButtonLabel", "cancelButtonLabelAccessibility", "mapButtonLabel", "locationButtonLabel", "locationButtonLabelAccessibility", "guestCount", "validStarting", "validThrough", "arriveBetween", "arrivalWindow", "validOn", "returnAt", "allDay", "findOut", "redeemCtaTitle", "partyTitleDas", "partyTitleSingle", "partyTitleMultiple", "otherInformationTitle", "otherInformationGroupAccessibilityTitle", "healthAdvisoryTitle", "healthAdvisoryMessage", "facets", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSFacets;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSFacets;)V", "getComplimentaryParkresTitle", "()Ljava/lang/String;", "getParkPassHeading", "getNonStandardDasTitle", "getNonStandardTitle", "getCancelButtonLabel", "getCancelButtonLabelAccessibility", "getMapButtonLabel", "getLocationButtonLabel", "getLocationButtonLabelAccessibility", "getGuestCount", "getValidStarting", "getValidThrough", "getArriveBetween", "getArrivalWindow", "getValidOn", "getReturnAt", "getAllDay", "getFindOut", "getRedeemCtaTitle", "getPartyTitleDas", "getPartyTitleSingle", "getPartyTitleMultiple", "getOtherInformationTitle", "getOtherInformationGroupAccessibilityTitle", "getHealthAdvisoryTitle", "getHealthAdvisoryMessage", "getFacets", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSFacets;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "ma-detail-cms_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MADetailCMSDetails {

    @Nullable
    private final String allDay;

    @Nullable
    private final String arrivalWindow;

    @Nullable
    private final String arriveBetween;

    @Nullable
    private final String cancelButtonLabel;

    @Nullable
    private final String cancelButtonLabelAccessibility;

    @Nullable
    private final String complimentaryParkresTitle;

    @Nullable
    private final MADetailCMSFacets facets;

    @Nullable
    private final String findOut;

    @Nullable
    private final String guestCount;

    @Nullable
    private final String healthAdvisoryMessage;

    @Nullable
    private final String healthAdvisoryTitle;

    @Nullable
    private final String locationButtonLabel;

    @Nullable
    private final String locationButtonLabelAccessibility;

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
    private final String parkPassHeading;

    @Nullable
    private final String partyTitleDas;

    @Nullable
    private final String partyTitleMultiple;

    @Nullable
    private final String partyTitleSingle;

    @Nullable
    private final String redeemCtaTitle;

    @Nullable
    private final String returnAt;

    @Nullable
    private final String validOn;

    @Nullable
    private final String validStarting;

    @Nullable
    private final String validThrough;

    public MADetailCMSDetails(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable MADetailCMSFacets mADetailCMSFacets) {
        this.complimentaryParkresTitle = str;
        this.parkPassHeading = str2;
        this.nonStandardDasTitle = str3;
        this.nonStandardTitle = str4;
        this.cancelButtonLabel = str5;
        this.cancelButtonLabelAccessibility = str6;
        this.mapButtonLabel = str7;
        this.locationButtonLabel = str8;
        this.locationButtonLabelAccessibility = str9;
        this.guestCount = str10;
        this.validStarting = str11;
        this.validThrough = str12;
        this.arriveBetween = str13;
        this.arrivalWindow = str14;
        this.validOn = str15;
        this.returnAt = str16;
        this.allDay = str17;
        this.findOut = str18;
        this.redeemCtaTitle = str19;
        this.partyTitleDas = str20;
        this.partyTitleSingle = str21;
        this.partyTitleMultiple = str22;
        this.otherInformationTitle = str23;
        this.otherInformationGroupAccessibilityTitle = str24;
        this.healthAdvisoryTitle = str25;
        this.healthAdvisoryMessage = str26;
        this.facets = mADetailCMSFacets;
    }

    public static /* synthetic */ MADetailCMSDetails copy$default(MADetailCMSDetails mADetailCMSDetails, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, MADetailCMSFacets mADetailCMSFacets, int i, Object obj) {
        MADetailCMSFacets mADetailCMSFacets2;
        String str27;
        String str28 = (i & 1) != 0 ? mADetailCMSDetails.complimentaryParkresTitle : str;
        String str29 = (i & 2) != 0 ? mADetailCMSDetails.parkPassHeading : str2;
        String str30 = (i & 4) != 0 ? mADetailCMSDetails.nonStandardDasTitle : str3;
        String str31 = (i & 8) != 0 ? mADetailCMSDetails.nonStandardTitle : str4;
        String str32 = (i & 16) != 0 ? mADetailCMSDetails.cancelButtonLabel : str5;
        String str33 = (i & 32) != 0 ? mADetailCMSDetails.cancelButtonLabelAccessibility : str6;
        String str34 = (i & 64) != 0 ? mADetailCMSDetails.mapButtonLabel : str7;
        String str35 = (i & 128) != 0 ? mADetailCMSDetails.locationButtonLabel : str8;
        String str36 = (i & 256) != 0 ? mADetailCMSDetails.locationButtonLabelAccessibility : str9;
        String str37 = (i & 512) != 0 ? mADetailCMSDetails.guestCount : str10;
        String str38 = (i & 1024) != 0 ? mADetailCMSDetails.validStarting : str11;
        String str39 = (i & 2048) != 0 ? mADetailCMSDetails.validThrough : str12;
        String str40 = (i & 4096) != 0 ? mADetailCMSDetails.arriveBetween : str13;
        String str41 = (i & 8192) != 0 ? mADetailCMSDetails.arrivalWindow : str14;
        String str42 = str28;
        String str43 = (i & 16384) != 0 ? mADetailCMSDetails.validOn : str15;
        String str44 = (i & 32768) != 0 ? mADetailCMSDetails.returnAt : str16;
        String str45 = (i & 65536) != 0 ? mADetailCMSDetails.allDay : str17;
        String str46 = (i & 131072) != 0 ? mADetailCMSDetails.findOut : str18;
        String str47 = (i & 262144) != 0 ? mADetailCMSDetails.redeemCtaTitle : str19;
        String str48 = (i & 524288) != 0 ? mADetailCMSDetails.partyTitleDas : str20;
        String str49 = (i & 1048576) != 0 ? mADetailCMSDetails.partyTitleSingle : str21;
        String str50 = (i & 2097152) != 0 ? mADetailCMSDetails.partyTitleMultiple : str22;
        String str51 = (i & 4194304) != 0 ? mADetailCMSDetails.otherInformationTitle : str23;
        String str52 = (i & 8388608) != 0 ? mADetailCMSDetails.otherInformationGroupAccessibilityTitle : str24;
        String str53 = (i & 16777216) != 0 ? mADetailCMSDetails.healthAdvisoryTitle : str25;
        String str54 = (i & 33554432) != 0 ? mADetailCMSDetails.healthAdvisoryMessage : str26;
        if ((i & 67108864) != 0) {
            str27 = str54;
            mADetailCMSFacets2 = mADetailCMSDetails.facets;
        } else {
            mADetailCMSFacets2 = mADetailCMSFacets;
            str27 = str54;
        }
        return mADetailCMSDetails.copy(str42, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str43, str44, str45, str46, str47, str48, str49, str50, str51, str52, str53, str27, mADetailCMSFacets2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComplimentaryParkresTitle() {
        return this.complimentaryParkresTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGuestCount() {
        return this.guestCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getValidStarting() {
        return this.validStarting;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getValidThrough() {
        return this.validThrough;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getArriveBetween() {
        return this.arriveBetween;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getArrivalWindow() {
        return this.arrivalWindow;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getValidOn() {
        return this.validOn;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getReturnAt() {
        return this.returnAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getAllDay() {
        return this.allDay;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getFindOut() {
        return this.findOut;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getRedeemCtaTitle() {
        return this.redeemCtaTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParkPassHeading() {
        return this.parkPassHeading;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPartyTitleDas() {
        return this.partyTitleDas;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getPartyTitleSingle() {
        return this.partyTitleSingle;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getPartyTitleMultiple() {
        return this.partyTitleMultiple;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getOtherInformationTitle() {
        return this.otherInformationTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getOtherInformationGroupAccessibilityTitle() {
        return this.otherInformationGroupAccessibilityTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getHealthAdvisoryTitle() {
        return this.healthAdvisoryTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getHealthAdvisoryMessage() {
        return this.healthAdvisoryMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final MADetailCMSFacets getFacets() {
        return this.facets;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNonStandardDasTitle() {
        return this.nonStandardDasTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNonStandardTitle() {
        return this.nonStandardTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCancelButtonLabel() {
        return this.cancelButtonLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCancelButtonLabelAccessibility() {
        return this.cancelButtonLabelAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMapButtonLabel() {
        return this.mapButtonLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLocationButtonLabel() {
        return this.locationButtonLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLocationButtonLabelAccessibility() {
        return this.locationButtonLabelAccessibility;
    }

    @NotNull
    public final MADetailCMSDetails copy(@Nullable String complimentaryParkresTitle, @Nullable String parkPassHeading, @Nullable String nonStandardDasTitle, @Nullable String nonStandardTitle, @Nullable String cancelButtonLabel, @Nullable String cancelButtonLabelAccessibility, @Nullable String mapButtonLabel, @Nullable String locationButtonLabel, @Nullable String locationButtonLabelAccessibility, @Nullable String guestCount, @Nullable String validStarting, @Nullable String validThrough, @Nullable String arriveBetween, @Nullable String arrivalWindow, @Nullable String validOn, @Nullable String returnAt, @Nullable String allDay, @Nullable String findOut, @Nullable String redeemCtaTitle, @Nullable String partyTitleDas, @Nullable String partyTitleSingle, @Nullable String partyTitleMultiple, @Nullable String otherInformationTitle, @Nullable String otherInformationGroupAccessibilityTitle, @Nullable String healthAdvisoryTitle, @Nullable String healthAdvisoryMessage, @Nullable MADetailCMSFacets facets) {
        return new MADetailCMSDetails(complimentaryParkresTitle, parkPassHeading, nonStandardDasTitle, nonStandardTitle, cancelButtonLabel, cancelButtonLabelAccessibility, mapButtonLabel, locationButtonLabel, locationButtonLabelAccessibility, guestCount, validStarting, validThrough, arriveBetween, arrivalWindow, validOn, returnAt, allDay, findOut, redeemCtaTitle, partyTitleDas, partyTitleSingle, partyTitleMultiple, otherInformationTitle, otherInformationGroupAccessibilityTitle, healthAdvisoryTitle, healthAdvisoryMessage, facets);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MADetailCMSDetails)) {
            return false;
        }
        MADetailCMSDetails mADetailCMSDetails = (MADetailCMSDetails) other;
        return Intrinsics.areEqual(this.complimentaryParkresTitle, mADetailCMSDetails.complimentaryParkresTitle) && Intrinsics.areEqual(this.parkPassHeading, mADetailCMSDetails.parkPassHeading) && Intrinsics.areEqual(this.nonStandardDasTitle, mADetailCMSDetails.nonStandardDasTitle) && Intrinsics.areEqual(this.nonStandardTitle, mADetailCMSDetails.nonStandardTitle) && Intrinsics.areEqual(this.cancelButtonLabel, mADetailCMSDetails.cancelButtonLabel) && Intrinsics.areEqual(this.cancelButtonLabelAccessibility, mADetailCMSDetails.cancelButtonLabelAccessibility) && Intrinsics.areEqual(this.mapButtonLabel, mADetailCMSDetails.mapButtonLabel) && Intrinsics.areEqual(this.locationButtonLabel, mADetailCMSDetails.locationButtonLabel) && Intrinsics.areEqual(this.locationButtonLabelAccessibility, mADetailCMSDetails.locationButtonLabelAccessibility) && Intrinsics.areEqual(this.guestCount, mADetailCMSDetails.guestCount) && Intrinsics.areEqual(this.validStarting, mADetailCMSDetails.validStarting) && Intrinsics.areEqual(this.validThrough, mADetailCMSDetails.validThrough) && Intrinsics.areEqual(this.arriveBetween, mADetailCMSDetails.arriveBetween) && Intrinsics.areEqual(this.arrivalWindow, mADetailCMSDetails.arrivalWindow) && Intrinsics.areEqual(this.validOn, mADetailCMSDetails.validOn) && Intrinsics.areEqual(this.returnAt, mADetailCMSDetails.returnAt) && Intrinsics.areEqual(this.allDay, mADetailCMSDetails.allDay) && Intrinsics.areEqual(this.findOut, mADetailCMSDetails.findOut) && Intrinsics.areEqual(this.redeemCtaTitle, mADetailCMSDetails.redeemCtaTitle) && Intrinsics.areEqual(this.partyTitleDas, mADetailCMSDetails.partyTitleDas) && Intrinsics.areEqual(this.partyTitleSingle, mADetailCMSDetails.partyTitleSingle) && Intrinsics.areEqual(this.partyTitleMultiple, mADetailCMSDetails.partyTitleMultiple) && Intrinsics.areEqual(this.otherInformationTitle, mADetailCMSDetails.otherInformationTitle) && Intrinsics.areEqual(this.otherInformationGroupAccessibilityTitle, mADetailCMSDetails.otherInformationGroupAccessibilityTitle) && Intrinsics.areEqual(this.healthAdvisoryTitle, mADetailCMSDetails.healthAdvisoryTitle) && Intrinsics.areEqual(this.healthAdvisoryMessage, mADetailCMSDetails.healthAdvisoryMessage) && Intrinsics.areEqual(this.facets, mADetailCMSDetails.facets);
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
    public final String getCancelButtonLabelAccessibility() {
        return this.cancelButtonLabelAccessibility;
    }

    @Nullable
    public final String getComplimentaryParkresTitle() {
        return this.complimentaryParkresTitle;
    }

    @Nullable
    public final MADetailCMSFacets getFacets() {
        return this.facets;
    }

    @Nullable
    public final String getFindOut() {
        return this.findOut;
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
    public final String getHealthAdvisoryTitle() {
        return this.healthAdvisoryTitle;
    }

    @Nullable
    public final String getLocationButtonLabel() {
        return this.locationButtonLabel;
    }

    @Nullable
    public final String getLocationButtonLabelAccessibility() {
        return this.locationButtonLabelAccessibility;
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
    public final String getParkPassHeading() {
        return this.parkPassHeading;
    }

    @Nullable
    public final String getPartyTitleDas() {
        return this.partyTitleDas;
    }

    @Nullable
    public final String getPartyTitleMultiple() {
        return this.partyTitleMultiple;
    }

    @Nullable
    public final String getPartyTitleSingle() {
        return this.partyTitleSingle;
    }

    @Nullable
    public final String getRedeemCtaTitle() {
        return this.redeemCtaTitle;
    }

    @Nullable
    public final String getReturnAt() {
        return this.returnAt;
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
        String str = this.complimentaryParkresTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.parkPassHeading;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nonStandardDasTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nonStandardTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cancelButtonLabel;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cancelButtonLabelAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.mapButtonLabel;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.locationButtonLabel;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.locationButtonLabelAccessibility;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.guestCount;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.validStarting;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.validThrough;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.arriveBetween;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.arrivalWindow;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.validOn;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.returnAt;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.allDay;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.findOut;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.redeemCtaTitle;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.partyTitleDas;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.partyTitleSingle;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.partyTitleMultiple;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.otherInformationTitle;
        int iHashCode23 = (iHashCode22 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.otherInformationGroupAccessibilityTitle;
        int iHashCode24 = (iHashCode23 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.healthAdvisoryTitle;
        int iHashCode25 = (iHashCode24 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.healthAdvisoryMessage;
        int iHashCode26 = (iHashCode25 + (str26 == null ? 0 : str26.hashCode())) * 31;
        MADetailCMSFacets mADetailCMSFacets = this.facets;
        return iHashCode26 + (mADetailCMSFacets != null ? mADetailCMSFacets.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MADetailCMSDetails(complimentaryParkresTitle=" + this.complimentaryParkresTitle + ", parkPassHeading=" + this.parkPassHeading + ", nonStandardDasTitle=" + this.nonStandardDasTitle + ", nonStandardTitle=" + this.nonStandardTitle + ", cancelButtonLabel=" + this.cancelButtonLabel + ", cancelButtonLabelAccessibility=" + this.cancelButtonLabelAccessibility + ", mapButtonLabel=" + this.mapButtonLabel + ", locationButtonLabel=" + this.locationButtonLabel + ", locationButtonLabelAccessibility=" + this.locationButtonLabelAccessibility + ", guestCount=" + this.guestCount + ", validStarting=" + this.validStarting + ", validThrough=" + this.validThrough + ", arriveBetween=" + this.arriveBetween + ", arrivalWindow=" + this.arrivalWindow + ", validOn=" + this.validOn + ", returnAt=" + this.returnAt + ", allDay=" + this.allDay + ", findOut=" + this.findOut + ", redeemCtaTitle=" + this.redeemCtaTitle + ", partyTitleDas=" + this.partyTitleDas + ", partyTitleSingle=" + this.partyTitleSingle + ", partyTitleMultiple=" + this.partyTitleMultiple + ", otherInformationTitle=" + this.otherInformationTitle + ", otherInformationGroupAccessibilityTitle=" + this.otherInformationGroupAccessibilityTitle + ", healthAdvisoryTitle=" + this.healthAdvisoryTitle + ", healthAdvisoryMessage=" + this.healthAdvisoryMessage + ", facets=" + this.facets + ")";
    }
}
