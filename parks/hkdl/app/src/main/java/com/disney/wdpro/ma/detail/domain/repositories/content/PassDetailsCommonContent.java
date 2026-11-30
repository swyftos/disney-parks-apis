package com.disney.wdpro.ma.detail.domain.repositories.content;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\bm\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003¢\u0006\u0004\b&\u0010'J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003Jç\u0002\u0010o\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u0003HÆ\u0001J\u0013\u0010p\u001a\u00020q2\b\u0010r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010s\u001a\u00020tHÖ\u0001J\t\u0010u\u001a\u00020vHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010)R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010)R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010)R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010)R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010)R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010)R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010)R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010)R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010)R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010)R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010)R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010)R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010)R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010)R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010)R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010)R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010)R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010)R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010)R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010)R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010)R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010)¨\u0006w"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsCommonContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "multipleExperiences", "multipleParks", "validStarting", "validThrough", "forText", "experiencesRemainingTotal", "cancel", "getDirections", "thrillType", "guestsMustBe", "guestsCanBe", "ages", "findOnMap", "arriveBetween", "arrivalWindow", "showTime", "validOn", "accessibilityAndOtherInfoHeader", "accessibilityHeader", "healthWarningHeader", "healthWarningMessage", "operatingHours", "nextShowTime", "showtimes", "redeemCta", "offerTimeLabel", "offerTimeShowTimeLabel", "showTimeLabel", "extendedShowtimesLabel", "extendedHoursLabel", "earlyEntryLabel", "extendedEveningLabel", "specialTicketedEventLabel", "unknownResortGuest", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMultipleExperiences", "getMultipleParks", "getValidStarting", "getValidThrough", "getForText", "getExperiencesRemainingTotal", "getCancel", "getGetDirections", "getThrillType", "getGuestsMustBe", "getGuestsCanBe", "getAges", "getFindOnMap", "getArriveBetween", "getArrivalWindow", "getShowTime", "getValidOn", "getAccessibilityAndOtherInfoHeader", "getAccessibilityHeader", "getHealthWarningHeader", "getHealthWarningMessage", "getOperatingHours", "getNextShowTime", "getShowtimes", "getRedeemCta", "getOfferTimeLabel", "getOfferTimeShowTimeLabel", "getShowTimeLabel", "getExtendedShowtimesLabel", "getExtendedHoursLabel", "getEarlyEntryLabel", "getExtendedEveningLabel", "getSpecialTicketedEventLabel", "getUnknownResortGuest", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "ma-detail-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PassDetailsCommonContent {
    private final TextWithAccessibility accessibilityAndOtherInfoHeader;
    private final TextWithAccessibility accessibilityHeader;
    private final TextWithAccessibility ages;
    private final TextWithAccessibility arrivalWindow;
    private final TextWithAccessibility arriveBetween;
    private final TextWithAccessibility cancel;
    private final TextWithAccessibility earlyEntryLabel;
    private final TextWithAccessibility experiencesRemainingTotal;
    private final TextWithAccessibility extendedEveningLabel;
    private final TextWithAccessibility extendedHoursLabel;
    private final TextWithAccessibility extendedShowtimesLabel;
    private final TextWithAccessibility findOnMap;
    private final TextWithAccessibility forText;
    private final TextWithAccessibility getDirections;
    private final TextWithAccessibility guestsCanBe;
    private final TextWithAccessibility guestsMustBe;
    private final TextWithAccessibility healthWarningHeader;
    private final TextWithAccessibility healthWarningMessage;
    private final TextWithAccessibility multipleExperiences;
    private final TextWithAccessibility multipleParks;
    private final TextWithAccessibility nextShowTime;
    private final TextWithAccessibility offerTimeLabel;
    private final TextWithAccessibility offerTimeShowTimeLabel;
    private final TextWithAccessibility operatingHours;
    private final TextWithAccessibility redeemCta;
    private final TextWithAccessibility showTime;
    private final TextWithAccessibility showTimeLabel;
    private final TextWithAccessibility showtimes;
    private final TextWithAccessibility specialTicketedEventLabel;
    private final TextWithAccessibility thrillType;
    private final TextWithAccessibility title;
    private final TextWithAccessibility unknownResortGuest;
    private final TextWithAccessibility validOn;
    private final TextWithAccessibility validStarting;
    private final TextWithAccessibility validThrough;

    public PassDetailsCommonContent(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, TextWithAccessibility textWithAccessibility10, TextWithAccessibility textWithAccessibility11, TextWithAccessibility textWithAccessibility12, TextWithAccessibility textWithAccessibility13, TextWithAccessibility textWithAccessibility14, TextWithAccessibility textWithAccessibility15, TextWithAccessibility textWithAccessibility16, TextWithAccessibility textWithAccessibility17, TextWithAccessibility textWithAccessibility18, TextWithAccessibility textWithAccessibility19, TextWithAccessibility textWithAccessibility20, TextWithAccessibility textWithAccessibility21, TextWithAccessibility textWithAccessibility22, TextWithAccessibility textWithAccessibility23, TextWithAccessibility textWithAccessibility24, TextWithAccessibility textWithAccessibility25, TextWithAccessibility textWithAccessibility26, TextWithAccessibility textWithAccessibility27, TextWithAccessibility textWithAccessibility28, TextWithAccessibility textWithAccessibility29, TextWithAccessibility textWithAccessibility30, TextWithAccessibility textWithAccessibility31, TextWithAccessibility textWithAccessibility32, TextWithAccessibility textWithAccessibility33, TextWithAccessibility textWithAccessibility34, TextWithAccessibility textWithAccessibility35) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "multipleExperiences");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "multipleParks");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "validStarting");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "validThrough");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "forText");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "experiencesRemainingTotal");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "cancel");
        Intrinsics.checkNotNullParameter(textWithAccessibility9, "getDirections");
        Intrinsics.checkNotNullParameter(textWithAccessibility10, "thrillType");
        Intrinsics.checkNotNullParameter(textWithAccessibility11, "guestsMustBe");
        Intrinsics.checkNotNullParameter(textWithAccessibility12, "guestsCanBe");
        Intrinsics.checkNotNullParameter(textWithAccessibility13, "ages");
        Intrinsics.checkNotNullParameter(textWithAccessibility14, "findOnMap");
        Intrinsics.checkNotNullParameter(textWithAccessibility15, "arriveBetween");
        Intrinsics.checkNotNullParameter(textWithAccessibility16, "arrivalWindow");
        Intrinsics.checkNotNullParameter(textWithAccessibility17, "showTime");
        Intrinsics.checkNotNullParameter(textWithAccessibility18, "validOn");
        Intrinsics.checkNotNullParameter(textWithAccessibility19, "accessibilityAndOtherInfoHeader");
        Intrinsics.checkNotNullParameter(textWithAccessibility20, "accessibilityHeader");
        Intrinsics.checkNotNullParameter(textWithAccessibility21, "healthWarningHeader");
        Intrinsics.checkNotNullParameter(textWithAccessibility22, "healthWarningMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility23, "operatingHours");
        Intrinsics.checkNotNullParameter(textWithAccessibility24, "nextShowTime");
        Intrinsics.checkNotNullParameter(textWithAccessibility25, "showtimes");
        Intrinsics.checkNotNullParameter(textWithAccessibility26, "redeemCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility27, "offerTimeLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility28, "offerTimeShowTimeLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility29, "showTimeLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility30, "extendedShowtimesLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility31, "extendedHoursLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility32, "earlyEntryLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility33, "extendedEveningLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility34, "specialTicketedEventLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility35, "unknownResortGuest");
        this.title = textWithAccessibility;
        this.multipleExperiences = textWithAccessibility2;
        this.multipleParks = textWithAccessibility3;
        this.validStarting = textWithAccessibility4;
        this.validThrough = textWithAccessibility5;
        this.forText = textWithAccessibility6;
        this.experiencesRemainingTotal = textWithAccessibility7;
        this.cancel = textWithAccessibility8;
        this.getDirections = textWithAccessibility9;
        this.thrillType = textWithAccessibility10;
        this.guestsMustBe = textWithAccessibility11;
        this.guestsCanBe = textWithAccessibility12;
        this.ages = textWithAccessibility13;
        this.findOnMap = textWithAccessibility14;
        this.arriveBetween = textWithAccessibility15;
        this.arrivalWindow = textWithAccessibility16;
        this.showTime = textWithAccessibility17;
        this.validOn = textWithAccessibility18;
        this.accessibilityAndOtherInfoHeader = textWithAccessibility19;
        this.accessibilityHeader = textWithAccessibility20;
        this.healthWarningHeader = textWithAccessibility21;
        this.healthWarningMessage = textWithAccessibility22;
        this.operatingHours = textWithAccessibility23;
        this.nextShowTime = textWithAccessibility24;
        this.showtimes = textWithAccessibility25;
        this.redeemCta = textWithAccessibility26;
        this.offerTimeLabel = textWithAccessibility27;
        this.offerTimeShowTimeLabel = textWithAccessibility28;
        this.showTimeLabel = textWithAccessibility29;
        this.extendedShowtimesLabel = textWithAccessibility30;
        this.extendedHoursLabel = textWithAccessibility31;
        this.earlyEntryLabel = textWithAccessibility32;
        this.extendedEveningLabel = textWithAccessibility33;
        this.specialTicketedEventLabel = textWithAccessibility34;
        this.unknownResortGuest = textWithAccessibility35;
    }

    public static /* synthetic */ PassDetailsCommonContent copy$default(PassDetailsCommonContent passDetailsCommonContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, TextWithAccessibility textWithAccessibility10, TextWithAccessibility textWithAccessibility11, TextWithAccessibility textWithAccessibility12, TextWithAccessibility textWithAccessibility13, TextWithAccessibility textWithAccessibility14, TextWithAccessibility textWithAccessibility15, TextWithAccessibility textWithAccessibility16, TextWithAccessibility textWithAccessibility17, TextWithAccessibility textWithAccessibility18, TextWithAccessibility textWithAccessibility19, TextWithAccessibility textWithAccessibility20, TextWithAccessibility textWithAccessibility21, TextWithAccessibility textWithAccessibility22, TextWithAccessibility textWithAccessibility23, TextWithAccessibility textWithAccessibility24, TextWithAccessibility textWithAccessibility25, TextWithAccessibility textWithAccessibility26, TextWithAccessibility textWithAccessibility27, TextWithAccessibility textWithAccessibility28, TextWithAccessibility textWithAccessibility29, TextWithAccessibility textWithAccessibility30, TextWithAccessibility textWithAccessibility31, TextWithAccessibility textWithAccessibility32, TextWithAccessibility textWithAccessibility33, TextWithAccessibility textWithAccessibility34, TextWithAccessibility textWithAccessibility35, int i, int i2, Object obj) {
        TextWithAccessibility textWithAccessibility36;
        TextWithAccessibility textWithAccessibility37;
        TextWithAccessibility textWithAccessibility38 = (i & 1) != 0 ? passDetailsCommonContent.title : textWithAccessibility;
        TextWithAccessibility textWithAccessibility39 = (i & 2) != 0 ? passDetailsCommonContent.multipleExperiences : textWithAccessibility2;
        TextWithAccessibility textWithAccessibility40 = (i & 4) != 0 ? passDetailsCommonContent.multipleParks : textWithAccessibility3;
        TextWithAccessibility textWithAccessibility41 = (i & 8) != 0 ? passDetailsCommonContent.validStarting : textWithAccessibility4;
        TextWithAccessibility textWithAccessibility42 = (i & 16) != 0 ? passDetailsCommonContent.validThrough : textWithAccessibility5;
        TextWithAccessibility textWithAccessibility43 = (i & 32) != 0 ? passDetailsCommonContent.forText : textWithAccessibility6;
        TextWithAccessibility textWithAccessibility44 = (i & 64) != 0 ? passDetailsCommonContent.experiencesRemainingTotal : textWithAccessibility7;
        TextWithAccessibility textWithAccessibility45 = (i & 128) != 0 ? passDetailsCommonContent.cancel : textWithAccessibility8;
        TextWithAccessibility textWithAccessibility46 = (i & 256) != 0 ? passDetailsCommonContent.getDirections : textWithAccessibility9;
        TextWithAccessibility textWithAccessibility47 = (i & 512) != 0 ? passDetailsCommonContent.thrillType : textWithAccessibility10;
        TextWithAccessibility textWithAccessibility48 = (i & 1024) != 0 ? passDetailsCommonContent.guestsMustBe : textWithAccessibility11;
        TextWithAccessibility textWithAccessibility49 = (i & 2048) != 0 ? passDetailsCommonContent.guestsCanBe : textWithAccessibility12;
        TextWithAccessibility textWithAccessibility50 = (i & 4096) != 0 ? passDetailsCommonContent.ages : textWithAccessibility13;
        TextWithAccessibility textWithAccessibility51 = (i & 8192) != 0 ? passDetailsCommonContent.findOnMap : textWithAccessibility14;
        TextWithAccessibility textWithAccessibility52 = textWithAccessibility38;
        TextWithAccessibility textWithAccessibility53 = (i & 16384) != 0 ? passDetailsCommonContent.arriveBetween : textWithAccessibility15;
        TextWithAccessibility textWithAccessibility54 = (i & 32768) != 0 ? passDetailsCommonContent.arrivalWindow : textWithAccessibility16;
        TextWithAccessibility textWithAccessibility55 = (i & 65536) != 0 ? passDetailsCommonContent.showTime : textWithAccessibility17;
        TextWithAccessibility textWithAccessibility56 = (i & 131072) != 0 ? passDetailsCommonContent.validOn : textWithAccessibility18;
        TextWithAccessibility textWithAccessibility57 = (i & 262144) != 0 ? passDetailsCommonContent.accessibilityAndOtherInfoHeader : textWithAccessibility19;
        TextWithAccessibility textWithAccessibility58 = (i & 524288) != 0 ? passDetailsCommonContent.accessibilityHeader : textWithAccessibility20;
        TextWithAccessibility textWithAccessibility59 = (i & 1048576) != 0 ? passDetailsCommonContent.healthWarningHeader : textWithAccessibility21;
        TextWithAccessibility textWithAccessibility60 = (i & 2097152) != 0 ? passDetailsCommonContent.healthWarningMessage : textWithAccessibility22;
        TextWithAccessibility textWithAccessibility61 = (i & 4194304) != 0 ? passDetailsCommonContent.operatingHours : textWithAccessibility23;
        TextWithAccessibility textWithAccessibility62 = (i & 8388608) != 0 ? passDetailsCommonContent.nextShowTime : textWithAccessibility24;
        TextWithAccessibility textWithAccessibility63 = (i & 16777216) != 0 ? passDetailsCommonContent.showtimes : textWithAccessibility25;
        TextWithAccessibility textWithAccessibility64 = (i & 33554432) != 0 ? passDetailsCommonContent.redeemCta : textWithAccessibility26;
        TextWithAccessibility textWithAccessibility65 = (i & 67108864) != 0 ? passDetailsCommonContent.offerTimeLabel : textWithAccessibility27;
        TextWithAccessibility textWithAccessibility66 = (i & 134217728) != 0 ? passDetailsCommonContent.offerTimeShowTimeLabel : textWithAccessibility28;
        TextWithAccessibility textWithAccessibility67 = (i & 268435456) != 0 ? passDetailsCommonContent.showTimeLabel : textWithAccessibility29;
        TextWithAccessibility textWithAccessibility68 = (i & 536870912) != 0 ? passDetailsCommonContent.extendedShowtimesLabel : textWithAccessibility30;
        TextWithAccessibility textWithAccessibility69 = (i & 1073741824) != 0 ? passDetailsCommonContent.extendedHoursLabel : textWithAccessibility31;
        TextWithAccessibility textWithAccessibility70 = (i & Integer.MIN_VALUE) != 0 ? passDetailsCommonContent.earlyEntryLabel : textWithAccessibility32;
        TextWithAccessibility textWithAccessibility71 = (i2 & 1) != 0 ? passDetailsCommonContent.extendedEveningLabel : textWithAccessibility33;
        TextWithAccessibility textWithAccessibility72 = (i2 & 2) != 0 ? passDetailsCommonContent.specialTicketedEventLabel : textWithAccessibility34;
        if ((i2 & 4) != 0) {
            textWithAccessibility37 = textWithAccessibility72;
            textWithAccessibility36 = passDetailsCommonContent.unknownResortGuest;
        } else {
            textWithAccessibility36 = textWithAccessibility35;
            textWithAccessibility37 = textWithAccessibility72;
        }
        return passDetailsCommonContent.copy(textWithAccessibility52, textWithAccessibility39, textWithAccessibility40, textWithAccessibility41, textWithAccessibility42, textWithAccessibility43, textWithAccessibility44, textWithAccessibility45, textWithAccessibility46, textWithAccessibility47, textWithAccessibility48, textWithAccessibility49, textWithAccessibility50, textWithAccessibility51, textWithAccessibility53, textWithAccessibility54, textWithAccessibility55, textWithAccessibility56, textWithAccessibility57, textWithAccessibility58, textWithAccessibility59, textWithAccessibility60, textWithAccessibility61, textWithAccessibility62, textWithAccessibility63, textWithAccessibility64, textWithAccessibility65, textWithAccessibility66, textWithAccessibility67, textWithAccessibility68, textWithAccessibility69, textWithAccessibility70, textWithAccessibility71, textWithAccessibility37, textWithAccessibility36);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getThrillType() {
        return this.thrillType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TextWithAccessibility getGuestsMustBe() {
        return this.guestsMustBe;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TextWithAccessibility getGuestsCanBe() {
        return this.guestsCanBe;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TextWithAccessibility getAges() {
        return this.ages;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TextWithAccessibility getFindOnMap() {
        return this.findOnMap;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final TextWithAccessibility getArriveBetween() {
        return this.arriveBetween;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final TextWithAccessibility getArrivalWindow() {
        return this.arrivalWindow;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final TextWithAccessibility getShowTime() {
        return this.showTime;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final TextWithAccessibility getValidOn() {
        return this.validOn;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final TextWithAccessibility getAccessibilityAndOtherInfoHeader() {
        return this.accessibilityAndOtherInfoHeader;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getMultipleExperiences() {
        return this.multipleExperiences;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final TextWithAccessibility getAccessibilityHeader() {
        return this.accessibilityHeader;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final TextWithAccessibility getHealthWarningHeader() {
        return this.healthWarningHeader;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final TextWithAccessibility getHealthWarningMessage() {
        return this.healthWarningMessage;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final TextWithAccessibility getOperatingHours() {
        return this.operatingHours;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final TextWithAccessibility getNextShowTime() {
        return this.nextShowTime;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final TextWithAccessibility getShowtimes() {
        return this.showtimes;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final TextWithAccessibility getRedeemCta() {
        return this.redeemCta;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final TextWithAccessibility getOfferTimeLabel() {
        return this.offerTimeLabel;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final TextWithAccessibility getOfferTimeShowTimeLabel() {
        return this.offerTimeShowTimeLabel;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final TextWithAccessibility getShowTimeLabel() {
        return this.showTimeLabel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getMultipleParks() {
        return this.multipleParks;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final TextWithAccessibility getExtendedShowtimesLabel() {
        return this.extendedShowtimesLabel;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final TextWithAccessibility getExtendedHoursLabel() {
        return this.extendedHoursLabel;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final TextWithAccessibility getEarlyEntryLabel() {
        return this.earlyEntryLabel;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final TextWithAccessibility getExtendedEveningLabel() {
        return this.extendedEveningLabel;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final TextWithAccessibility getSpecialTicketedEventLabel() {
        return this.specialTicketedEventLabel;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final TextWithAccessibility getUnknownResortGuest() {
        return this.unknownResortGuest;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getValidStarting() {
        return this.validStarting;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getValidThrough() {
        return this.validThrough;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getForText() {
        return this.forText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getExperiencesRemainingTotal() {
        return this.experiencesRemainingTotal;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getCancel() {
        return this.cancel;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getGetDirections() {
        return this.getDirections;
    }

    public final PassDetailsCommonContent copy(TextWithAccessibility title, TextWithAccessibility multipleExperiences, TextWithAccessibility multipleParks, TextWithAccessibility validStarting, TextWithAccessibility validThrough, TextWithAccessibility forText, TextWithAccessibility experiencesRemainingTotal, TextWithAccessibility cancel, TextWithAccessibility getDirections, TextWithAccessibility thrillType, TextWithAccessibility guestsMustBe, TextWithAccessibility guestsCanBe, TextWithAccessibility ages, TextWithAccessibility findOnMap, TextWithAccessibility arriveBetween, TextWithAccessibility arrivalWindow, TextWithAccessibility showTime, TextWithAccessibility validOn, TextWithAccessibility accessibilityAndOtherInfoHeader, TextWithAccessibility accessibilityHeader, TextWithAccessibility healthWarningHeader, TextWithAccessibility healthWarningMessage, TextWithAccessibility operatingHours, TextWithAccessibility nextShowTime, TextWithAccessibility showtimes, TextWithAccessibility redeemCta, TextWithAccessibility offerTimeLabel, TextWithAccessibility offerTimeShowTimeLabel, TextWithAccessibility showTimeLabel, TextWithAccessibility extendedShowtimesLabel, TextWithAccessibility extendedHoursLabel, TextWithAccessibility earlyEntryLabel, TextWithAccessibility extendedEveningLabel, TextWithAccessibility specialTicketedEventLabel, TextWithAccessibility unknownResortGuest) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(multipleExperiences, "multipleExperiences");
        Intrinsics.checkNotNullParameter(multipleParks, "multipleParks");
        Intrinsics.checkNotNullParameter(validStarting, "validStarting");
        Intrinsics.checkNotNullParameter(validThrough, "validThrough");
        Intrinsics.checkNotNullParameter(forText, "forText");
        Intrinsics.checkNotNullParameter(experiencesRemainingTotal, "experiencesRemainingTotal");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(getDirections, "getDirections");
        Intrinsics.checkNotNullParameter(thrillType, "thrillType");
        Intrinsics.checkNotNullParameter(guestsMustBe, "guestsMustBe");
        Intrinsics.checkNotNullParameter(guestsCanBe, "guestsCanBe");
        Intrinsics.checkNotNullParameter(ages, "ages");
        Intrinsics.checkNotNullParameter(findOnMap, "findOnMap");
        Intrinsics.checkNotNullParameter(arriveBetween, "arriveBetween");
        Intrinsics.checkNotNullParameter(arrivalWindow, "arrivalWindow");
        Intrinsics.checkNotNullParameter(showTime, "showTime");
        Intrinsics.checkNotNullParameter(validOn, "validOn");
        Intrinsics.checkNotNullParameter(accessibilityAndOtherInfoHeader, "accessibilityAndOtherInfoHeader");
        Intrinsics.checkNotNullParameter(accessibilityHeader, "accessibilityHeader");
        Intrinsics.checkNotNullParameter(healthWarningHeader, "healthWarningHeader");
        Intrinsics.checkNotNullParameter(healthWarningMessage, "healthWarningMessage");
        Intrinsics.checkNotNullParameter(operatingHours, "operatingHours");
        Intrinsics.checkNotNullParameter(nextShowTime, "nextShowTime");
        Intrinsics.checkNotNullParameter(showtimes, "showtimes");
        Intrinsics.checkNotNullParameter(redeemCta, "redeemCta");
        Intrinsics.checkNotNullParameter(offerTimeLabel, "offerTimeLabel");
        Intrinsics.checkNotNullParameter(offerTimeShowTimeLabel, "offerTimeShowTimeLabel");
        Intrinsics.checkNotNullParameter(showTimeLabel, "showTimeLabel");
        Intrinsics.checkNotNullParameter(extendedShowtimesLabel, "extendedShowtimesLabel");
        Intrinsics.checkNotNullParameter(extendedHoursLabel, "extendedHoursLabel");
        Intrinsics.checkNotNullParameter(earlyEntryLabel, "earlyEntryLabel");
        Intrinsics.checkNotNullParameter(extendedEveningLabel, "extendedEveningLabel");
        Intrinsics.checkNotNullParameter(specialTicketedEventLabel, "specialTicketedEventLabel");
        Intrinsics.checkNotNullParameter(unknownResortGuest, "unknownResortGuest");
        return new PassDetailsCommonContent(title, multipleExperiences, multipleParks, validStarting, validThrough, forText, experiencesRemainingTotal, cancel, getDirections, thrillType, guestsMustBe, guestsCanBe, ages, findOnMap, arriveBetween, arrivalWindow, showTime, validOn, accessibilityAndOtherInfoHeader, accessibilityHeader, healthWarningHeader, healthWarningMessage, operatingHours, nextShowTime, showtimes, redeemCta, offerTimeLabel, offerTimeShowTimeLabel, showTimeLabel, extendedShowtimesLabel, extendedHoursLabel, earlyEntryLabel, extendedEveningLabel, specialTicketedEventLabel, unknownResortGuest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PassDetailsCommonContent)) {
            return false;
        }
        PassDetailsCommonContent passDetailsCommonContent = (PassDetailsCommonContent) other;
        return Intrinsics.areEqual(this.title, passDetailsCommonContent.title) && Intrinsics.areEqual(this.multipleExperiences, passDetailsCommonContent.multipleExperiences) && Intrinsics.areEqual(this.multipleParks, passDetailsCommonContent.multipleParks) && Intrinsics.areEqual(this.validStarting, passDetailsCommonContent.validStarting) && Intrinsics.areEqual(this.validThrough, passDetailsCommonContent.validThrough) && Intrinsics.areEqual(this.forText, passDetailsCommonContent.forText) && Intrinsics.areEqual(this.experiencesRemainingTotal, passDetailsCommonContent.experiencesRemainingTotal) && Intrinsics.areEqual(this.cancel, passDetailsCommonContent.cancel) && Intrinsics.areEqual(this.getDirections, passDetailsCommonContent.getDirections) && Intrinsics.areEqual(this.thrillType, passDetailsCommonContent.thrillType) && Intrinsics.areEqual(this.guestsMustBe, passDetailsCommonContent.guestsMustBe) && Intrinsics.areEqual(this.guestsCanBe, passDetailsCommonContent.guestsCanBe) && Intrinsics.areEqual(this.ages, passDetailsCommonContent.ages) && Intrinsics.areEqual(this.findOnMap, passDetailsCommonContent.findOnMap) && Intrinsics.areEqual(this.arriveBetween, passDetailsCommonContent.arriveBetween) && Intrinsics.areEqual(this.arrivalWindow, passDetailsCommonContent.arrivalWindow) && Intrinsics.areEqual(this.showTime, passDetailsCommonContent.showTime) && Intrinsics.areEqual(this.validOn, passDetailsCommonContent.validOn) && Intrinsics.areEqual(this.accessibilityAndOtherInfoHeader, passDetailsCommonContent.accessibilityAndOtherInfoHeader) && Intrinsics.areEqual(this.accessibilityHeader, passDetailsCommonContent.accessibilityHeader) && Intrinsics.areEqual(this.healthWarningHeader, passDetailsCommonContent.healthWarningHeader) && Intrinsics.areEqual(this.healthWarningMessage, passDetailsCommonContent.healthWarningMessage) && Intrinsics.areEqual(this.operatingHours, passDetailsCommonContent.operatingHours) && Intrinsics.areEqual(this.nextShowTime, passDetailsCommonContent.nextShowTime) && Intrinsics.areEqual(this.showtimes, passDetailsCommonContent.showtimes) && Intrinsics.areEqual(this.redeemCta, passDetailsCommonContent.redeemCta) && Intrinsics.areEqual(this.offerTimeLabel, passDetailsCommonContent.offerTimeLabel) && Intrinsics.areEqual(this.offerTimeShowTimeLabel, passDetailsCommonContent.offerTimeShowTimeLabel) && Intrinsics.areEqual(this.showTimeLabel, passDetailsCommonContent.showTimeLabel) && Intrinsics.areEqual(this.extendedShowtimesLabel, passDetailsCommonContent.extendedShowtimesLabel) && Intrinsics.areEqual(this.extendedHoursLabel, passDetailsCommonContent.extendedHoursLabel) && Intrinsics.areEqual(this.earlyEntryLabel, passDetailsCommonContent.earlyEntryLabel) && Intrinsics.areEqual(this.extendedEveningLabel, passDetailsCommonContent.extendedEveningLabel) && Intrinsics.areEqual(this.specialTicketedEventLabel, passDetailsCommonContent.specialTicketedEventLabel) && Intrinsics.areEqual(this.unknownResortGuest, passDetailsCommonContent.unknownResortGuest);
    }

    public final TextWithAccessibility getAccessibilityAndOtherInfoHeader() {
        return this.accessibilityAndOtherInfoHeader;
    }

    public final TextWithAccessibility getAccessibilityHeader() {
        return this.accessibilityHeader;
    }

    public final TextWithAccessibility getAges() {
        return this.ages;
    }

    public final TextWithAccessibility getArrivalWindow() {
        return this.arrivalWindow;
    }

    public final TextWithAccessibility getArriveBetween() {
        return this.arriveBetween;
    }

    public final TextWithAccessibility getCancel() {
        return this.cancel;
    }

    public final TextWithAccessibility getEarlyEntryLabel() {
        return this.earlyEntryLabel;
    }

    public final TextWithAccessibility getExperiencesRemainingTotal() {
        return this.experiencesRemainingTotal;
    }

    public final TextWithAccessibility getExtendedEveningLabel() {
        return this.extendedEveningLabel;
    }

    public final TextWithAccessibility getExtendedHoursLabel() {
        return this.extendedHoursLabel;
    }

    public final TextWithAccessibility getExtendedShowtimesLabel() {
        return this.extendedShowtimesLabel;
    }

    public final TextWithAccessibility getFindOnMap() {
        return this.findOnMap;
    }

    public final TextWithAccessibility getForText() {
        return this.forText;
    }

    public final TextWithAccessibility getGetDirections() {
        return this.getDirections;
    }

    public final TextWithAccessibility getGuestsCanBe() {
        return this.guestsCanBe;
    }

    public final TextWithAccessibility getGuestsMustBe() {
        return this.guestsMustBe;
    }

    public final TextWithAccessibility getHealthWarningHeader() {
        return this.healthWarningHeader;
    }

    public final TextWithAccessibility getHealthWarningMessage() {
        return this.healthWarningMessage;
    }

    public final TextWithAccessibility getMultipleExperiences() {
        return this.multipleExperiences;
    }

    public final TextWithAccessibility getMultipleParks() {
        return this.multipleParks;
    }

    public final TextWithAccessibility getNextShowTime() {
        return this.nextShowTime;
    }

    public final TextWithAccessibility getOfferTimeLabel() {
        return this.offerTimeLabel;
    }

    public final TextWithAccessibility getOfferTimeShowTimeLabel() {
        return this.offerTimeShowTimeLabel;
    }

    public final TextWithAccessibility getOperatingHours() {
        return this.operatingHours;
    }

    public final TextWithAccessibility getRedeemCta() {
        return this.redeemCta;
    }

    public final TextWithAccessibility getShowTime() {
        return this.showTime;
    }

    public final TextWithAccessibility getShowTimeLabel() {
        return this.showTimeLabel;
    }

    public final TextWithAccessibility getShowtimes() {
        return this.showtimes;
    }

    public final TextWithAccessibility getSpecialTicketedEventLabel() {
        return this.specialTicketedEventLabel;
    }

    public final TextWithAccessibility getThrillType() {
        return this.thrillType;
    }

    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public final TextWithAccessibility getUnknownResortGuest() {
        return this.unknownResortGuest;
    }

    public final TextWithAccessibility getValidOn() {
        return this.validOn;
    }

    public final TextWithAccessibility getValidStarting() {
        return this.validStarting;
    }

    public final TextWithAccessibility getValidThrough() {
        return this.validThrough;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.title.hashCode() * 31) + this.multipleExperiences.hashCode()) * 31) + this.multipleParks.hashCode()) * 31) + this.validStarting.hashCode()) * 31) + this.validThrough.hashCode()) * 31) + this.forText.hashCode()) * 31) + this.experiencesRemainingTotal.hashCode()) * 31) + this.cancel.hashCode()) * 31) + this.getDirections.hashCode()) * 31) + this.thrillType.hashCode()) * 31) + this.guestsMustBe.hashCode()) * 31) + this.guestsCanBe.hashCode()) * 31) + this.ages.hashCode()) * 31) + this.findOnMap.hashCode()) * 31) + this.arriveBetween.hashCode()) * 31) + this.arrivalWindow.hashCode()) * 31) + this.showTime.hashCode()) * 31) + this.validOn.hashCode()) * 31) + this.accessibilityAndOtherInfoHeader.hashCode()) * 31) + this.accessibilityHeader.hashCode()) * 31) + this.healthWarningHeader.hashCode()) * 31) + this.healthWarningMessage.hashCode()) * 31) + this.operatingHours.hashCode()) * 31) + this.nextShowTime.hashCode()) * 31) + this.showtimes.hashCode()) * 31) + this.redeemCta.hashCode()) * 31) + this.offerTimeLabel.hashCode()) * 31) + this.offerTimeShowTimeLabel.hashCode()) * 31) + this.showTimeLabel.hashCode()) * 31) + this.extendedShowtimesLabel.hashCode()) * 31) + this.extendedHoursLabel.hashCode()) * 31) + this.earlyEntryLabel.hashCode()) * 31) + this.extendedEveningLabel.hashCode()) * 31) + this.specialTicketedEventLabel.hashCode()) * 31) + this.unknownResortGuest.hashCode();
    }

    public String toString() {
        return "PassDetailsCommonContent(title=" + this.title + ", multipleExperiences=" + this.multipleExperiences + ", multipleParks=" + this.multipleParks + ", validStarting=" + this.validStarting + ", validThrough=" + this.validThrough + ", forText=" + this.forText + ", experiencesRemainingTotal=" + this.experiencesRemainingTotal + ", cancel=" + this.cancel + ", getDirections=" + this.getDirections + ", thrillType=" + this.thrillType + ", guestsMustBe=" + this.guestsMustBe + ", guestsCanBe=" + this.guestsCanBe + ", ages=" + this.ages + ", findOnMap=" + this.findOnMap + ", arriveBetween=" + this.arriveBetween + ", arrivalWindow=" + this.arrivalWindow + ", showTime=" + this.showTime + ", validOn=" + this.validOn + ", accessibilityAndOtherInfoHeader=" + this.accessibilityAndOtherInfoHeader + ", accessibilityHeader=" + this.accessibilityHeader + ", healthWarningHeader=" + this.healthWarningHeader + ", healthWarningMessage=" + this.healthWarningMessage + ", operatingHours=" + this.operatingHours + ", nextShowTime=" + this.nextShowTime + ", showtimes=" + this.showtimes + ", redeemCta=" + this.redeemCta + ", offerTimeLabel=" + this.offerTimeLabel + ", offerTimeShowTimeLabel=" + this.offerTimeShowTimeLabel + ", showTimeLabel=" + this.showTimeLabel + ", extendedShowtimesLabel=" + this.extendedShowtimesLabel + ", extendedHoursLabel=" + this.extendedHoursLabel + ", earlyEntryLabel=" + this.earlyEntryLabel + ", extendedEveningLabel=" + this.extendedEveningLabel + ", specialTicketedEventLabel=" + this.specialTicketedEventLabel + ", unknownResortGuest=" + this.unknownResortGuest + ")";
    }

    public /* synthetic */ PassDetailsCommonContent(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, TextWithAccessibility textWithAccessibility10, TextWithAccessibility textWithAccessibility11, TextWithAccessibility textWithAccessibility12, TextWithAccessibility textWithAccessibility13, TextWithAccessibility textWithAccessibility14, TextWithAccessibility textWithAccessibility15, TextWithAccessibility textWithAccessibility16, TextWithAccessibility textWithAccessibility17, TextWithAccessibility textWithAccessibility18, TextWithAccessibility textWithAccessibility19, TextWithAccessibility textWithAccessibility20, TextWithAccessibility textWithAccessibility21, TextWithAccessibility textWithAccessibility22, TextWithAccessibility textWithAccessibility23, TextWithAccessibility textWithAccessibility24, TextWithAccessibility textWithAccessibility25, TextWithAccessibility textWithAccessibility26, TextWithAccessibility textWithAccessibility27, TextWithAccessibility textWithAccessibility28, TextWithAccessibility textWithAccessibility29, TextWithAccessibility textWithAccessibility30, TextWithAccessibility textWithAccessibility31, TextWithAccessibility textWithAccessibility32, TextWithAccessibility textWithAccessibility33, TextWithAccessibility textWithAccessibility34, TextWithAccessibility textWithAccessibility35, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibility5, textWithAccessibility6, textWithAccessibility7, textWithAccessibility8, textWithAccessibility9, textWithAccessibility10, textWithAccessibility11, textWithAccessibility12, textWithAccessibility13, textWithAccessibility14, textWithAccessibility15, textWithAccessibility16, textWithAccessibility17, textWithAccessibility18, textWithAccessibility19, textWithAccessibility20, textWithAccessibility21, textWithAccessibility22, textWithAccessibility23, textWithAccessibility24, textWithAccessibility25, (i & 33554432) != 0 ? TextWithAccessibility.Companion.empty() : textWithAccessibility26, textWithAccessibility27, textWithAccessibility28, textWithAccessibility29, textWithAccessibility30, textWithAccessibility31, textWithAccessibility32, textWithAccessibility33, textWithAccessibility34, textWithAccessibility35);
    }
}
