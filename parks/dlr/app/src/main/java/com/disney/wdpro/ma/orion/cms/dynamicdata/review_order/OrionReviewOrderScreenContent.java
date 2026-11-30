package com.disney.wdpro.ma.orion.cms.dynamicdata.review_order;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionIneligibleMessageHandler;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionPartyIneligibleReason;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionYourPartySection;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.couchbase.extensions.MACouchbaseStringExtensions;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b9\u0018\u0000 o2\u00020\u00012\u00020\u0002:\u0001oBë\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010\"\u001a\u00020\u0013\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020(0'¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00062\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\u00062\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\u00020\u00062\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010?\u001a\u0004\bB\u0010AR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010C\u001a\u0004\bF\u0010ER\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010C\u001a\u0004\bG\u0010ER\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010C\u001a\u0004\b1\u0010ER\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010C\u001a\u0004\bH\u0010ER\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010?\u001a\u0004\bI\u0010AR\u0017\u0010\r\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\bJ\u0010AR\u0017\u0010\u000e\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010?\u001a\u0004\bK\u0010AR\u0017\u0010\u000f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010?\u001a\u0004\bL\u0010AR\u0017\u0010\u0010\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010?\u001a\u0004\bM\u0010AR\u0017\u0010\u0011\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\bN\u0010AR\u0017\u0010\u0012\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010?\u001a\u0004\bO\u0010AR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010V\u001a\u0004\bW\u0010XR\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010Y\u001a\u0004\bZ\u0010[R\u0017\u0010\u001b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010?\u001a\u0004\b\\\u0010AR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010]\u001a\u0004\b^\u0010_R\u0017\u0010\u001e\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010?\u001a\u0004\b`\u0010AR\u0017\u0010\u001f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010?\u001a\u0004\ba\u0010AR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010b\u001a\u0004\bc\u0010dR\u0017\u0010\"\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\"\u0010P\u001a\u0004\be\u0010RR\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010f\u001a\u0004\bg\u0010hR\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010i\u001a\u0004\bj\u0010kR&\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020(0'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010l\u001a\u0004\bm\u0010n¨\u0006p"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderScreenContent;", "Lcom/disney/wdpro/ma/support/couchbase/extensions/MACouchbaseStringExtensions;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionIneligibleMessageHandler;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "productType", "", "heightRequirementAccessibility", "operationalDateToday", "totalPriceAccessibility", "validDateText", "pricePerGuestText", "arriveBetween", "flexProductType", "productGroup", "individualLightningLaneProductTitle", "geniePlusPurchaseProductTitle", "geniePlusLightningLaneProductTitle", "includedWithGenie", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "flexBookingAfterPurchase", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionImportantDetailsLink;", "importantDetailsLink", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferTime;", "offerTime", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "otherOffersSection", "partySectionTitle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "yourPartySection", "legalDisclaimer", "continueButton", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "offerNotAvailableError", "failedToLoadAnythingError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionExperienceSoldOutError;", "soldOutError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionReviewOrderErrorBanners;", "errorBanners", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionPartyIneligibleReason;", "ineligibleReasons", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionImportantDetailsLink;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferTime;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionExperienceSoldOutError;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionReviewOrderErrorBanners;Ljava/util/Map;)V", "totalPrice", "getTotalPriceText", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/time/LocalDate;", "date", "getValidDateText", "(Ljava/time/LocalDate;)Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "time", "getValidDateWithTodayText", "(Ljava/time/LocalDate;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "", "guestCount", "pricePerGuest", "getPerGuestPriceText", "(ILjava/lang/String;)Ljava/lang/String;", "facilityHeight", "getHeightRequirementText", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getProductType", "Ljava/lang/String;", "getHeightRequirementAccessibility", "()Ljava/lang/String;", "getOperationalDateToday", "getTotalPriceAccessibility", "getPricePerGuestText", "getArriveBetween", "getFlexProductType", "getProductGroup", "getIndividualLightningLaneProductTitle", "getGeniePlusPurchaseProductTitle", "getGeniePlusLightningLaneProductTitle", "getIncludedWithGenie", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getFlexBookingAfterPurchase", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionImportantDetailsLink;", "getImportantDetailsLink", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionImportantDetailsLink;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferTime;", "getOfferTime", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferTime;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "getOtherOffersSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCommonContent$OrionOtherPlansSection;", "getPartySectionTitle", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "getYourPartySection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "getLegalDisclaimer", "getContinueButton", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "getOfferNotAvailableError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "getFailedToLoadAnythingError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionExperienceSoldOutError;", "getSoldOutError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionExperienceSoldOutError;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionReviewOrderErrorBanners;", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionReviewOrderErrorBanners;", "Ljava/util/Map;", "getIneligibleReasons", "()Ljava/util/Map;", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionReviewOrderScreenContent implements MACouchbaseStringExtensions, OrionIneligibleMessageHandler {

    @NotNull
    public static final String HEIGHT_REQUIREMENT_PLACEHOLDER = "{height}";

    @NotNull
    public static final String PARTY_COUNT_PLACEHOLDER = "{partyCount}";

    @NotNull
    public static final String PARTY_PLACEHOLDER = "{party}";

    @NotNull
    private static final String TIME = "{time}";

    @NotNull
    private final TextWithAccessibility arriveBetween;

    @NotNull
    private final TextWithAccessibility continueButton;

    @NotNull
    private final OrionReviewOrderContent.OrionReviewOrderErrorBanners errorBanners;

    @NotNull
    private final OrionTextWithIcon failedToLoadAnythingError;

    @NotNull
    private final OrionTextWithIcon flexBookingAfterPurchase;

    @NotNull
    private final TextWithAccessibility flexProductType;

    @NotNull
    private final TextWithAccessibility geniePlusLightningLaneProductTitle;

    @NotNull
    private final TextWithAccessibility geniePlusPurchaseProductTitle;

    @NotNull
    private final String heightRequirementAccessibility;

    @NotNull
    private final OrionReviewOrderContent.OrionImportantDetailsLink importantDetailsLink;

    @NotNull
    private final TextWithAccessibility includedWithGenie;

    @NotNull
    private final TextWithAccessibility individualLightningLaneProductTitle;

    @NotNull
    private final Map<String, OrionPartyIneligibleReason> ineligibleReasons;

    @NotNull
    private final TextWithAccessibility legalDisclaimer;

    @NotNull
    private final OrionReviewOrderContent.OrionOfferNotAvailableDialog offerNotAvailableError;

    @NotNull
    private final OrionReviewOrderContent.OrionOfferTime offerTime;

    @NotNull
    private final String operationalDateToday;

    @NotNull
    private final OrionCommonContent.OrionOtherPlansSection otherOffersSection;

    @NotNull
    private final TextWithAccessibility partySectionTitle;

    @NotNull
    private final String pricePerGuestText;

    @NotNull
    private final TextWithAccessibility productGroup;

    @NotNull
    private final TextWithAccessibility productType;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final OrionReviewOrderContent.OrionExperienceSoldOutError soldOutError;

    @NotNull
    private final String totalPriceAccessibility;

    @NotNull
    private final String validDateText;

    @NotNull
    private final OrionYourPartySection yourPartySection;

    public OrionReviewOrderScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull TextWithAccessibility textWithAccessibility9, @NotNull OrionTextWithIcon orionTextWithIcon, @NotNull OrionReviewOrderContent.OrionImportantDetailsLink orionImportantDetailsLink, @NotNull OrionReviewOrderContent.OrionOfferTime orionOfferTime, @NotNull OrionCommonContent.OrionOtherPlansSection orionOtherPlansSection, @NotNull TextWithAccessibility textWithAccessibility10, @NotNull OrionYourPartySection orionYourPartySection, @NotNull TextWithAccessibility textWithAccessibility11, @NotNull TextWithAccessibility textWithAccessibility12, @NotNull OrionReviewOrderContent.OrionOfferNotAvailableDialog orionOfferNotAvailableDialog, @NotNull OrionTextWithIcon orionTextWithIcon2, @NotNull OrionReviewOrderContent.OrionExperienceSoldOutError orionExperienceSoldOutError, @NotNull OrionReviewOrderContent.OrionReviewOrderErrorBanners orionReviewOrderErrorBanners, @NotNull Map<String, OrionPartyIneligibleReason> map) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "productType");
        Intrinsics.checkNotNullParameter(str, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(str2, "operationalDateToday");
        Intrinsics.checkNotNullParameter(str3, "totalPriceAccessibility");
        Intrinsics.checkNotNullParameter(str4, "validDateText");
        Intrinsics.checkNotNullParameter(str5, "pricePerGuestText");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "arriveBetween");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "flexProductType");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "productGroup");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "individualLightningLaneProductTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "geniePlusPurchaseProductTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "geniePlusLightningLaneProductTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility9, "includedWithGenie");
        Intrinsics.checkNotNullParameter(orionTextWithIcon, "flexBookingAfterPurchase");
        Intrinsics.checkNotNullParameter(orionImportantDetailsLink, "importantDetailsLink");
        Intrinsics.checkNotNullParameter(orionOfferTime, "offerTime");
        Intrinsics.checkNotNullParameter(orionOtherPlansSection, "otherOffersSection");
        Intrinsics.checkNotNullParameter(textWithAccessibility10, "partySectionTitle");
        Intrinsics.checkNotNullParameter(orionYourPartySection, "yourPartySection");
        Intrinsics.checkNotNullParameter(textWithAccessibility11, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(textWithAccessibility12, "continueButton");
        Intrinsics.checkNotNullParameter(orionOfferNotAvailableDialog, "offerNotAvailableError");
        Intrinsics.checkNotNullParameter(orionTextWithIcon2, "failedToLoadAnythingError");
        Intrinsics.checkNotNullParameter(orionExperienceSoldOutError, "soldOutError");
        Intrinsics.checkNotNullParameter(orionReviewOrderErrorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(map, "ineligibleReasons");
        this.screenTitle = textWithAccessibility;
        this.productType = textWithAccessibility2;
        this.heightRequirementAccessibility = str;
        this.operationalDateToday = str2;
        this.totalPriceAccessibility = str3;
        this.validDateText = str4;
        this.pricePerGuestText = str5;
        this.arriveBetween = textWithAccessibility3;
        this.flexProductType = textWithAccessibility4;
        this.productGroup = textWithAccessibility5;
        this.individualLightningLaneProductTitle = textWithAccessibility6;
        this.geniePlusPurchaseProductTitle = textWithAccessibility7;
        this.geniePlusLightningLaneProductTitle = textWithAccessibility8;
        this.includedWithGenie = textWithAccessibility9;
        this.flexBookingAfterPurchase = orionTextWithIcon;
        this.importantDetailsLink = orionImportantDetailsLink;
        this.offerTime = orionOfferTime;
        this.otherOffersSection = orionOtherPlansSection;
        this.partySectionTitle = textWithAccessibility10;
        this.yourPartySection = orionYourPartySection;
        this.legalDisclaimer = textWithAccessibility11;
        this.continueButton = textWithAccessibility12;
        this.offerNotAvailableError = orionOfferNotAvailableDialog;
        this.failedToLoadAnythingError = orionTextWithIcon2;
        this.soldOutError = orionExperienceSoldOutError;
        this.errorBanners = orionReviewOrderErrorBanners;
        this.ineligibleReasons = map;
    }

    @NotNull
    public final TextWithAccessibility getArriveBetween() {
        return this.arriveBetween;
    }

    @NotNull
    public final TextWithAccessibility getContinueButton() {
        return this.continueButton;
    }

    @NotNull
    public final OrionReviewOrderContent.OrionReviewOrderErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    public final OrionTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @NotNull
    public final OrionTextWithIcon getFlexBookingAfterPurchase() {
        return this.flexBookingAfterPurchase;
    }

    @NotNull
    public final TextWithAccessibility getFlexProductType() {
        return this.flexProductType;
    }

    @NotNull
    public final TextWithAccessibility getGeniePlusLightningLaneProductTitle() {
        return this.geniePlusLightningLaneProductTitle;
    }

    @NotNull
    public final TextWithAccessibility getGeniePlusPurchaseProductTitle() {
        return this.geniePlusPurchaseProductTitle;
    }

    @NotNull
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    public final String getHeightRequirementText(@NotNull String facilityHeight) {
        Intrinsics.checkNotNullParameter(facilityHeight, "facilityHeight");
        return StringsKt.replace$default(this.heightRequirementAccessibility, "{height}", facilityHeight, false, 4, (Object) null);
    }

    @NotNull
    public final OrionReviewOrderContent.OrionImportantDetailsLink getImportantDetailsLink() {
        return this.importantDetailsLink;
    }

    @NotNull
    public final TextWithAccessibility getIncludedWithGenie() {
        return this.includedWithGenie;
    }

    @NotNull
    public final TextWithAccessibility getIndividualLightningLaneProductTitle() {
        return this.individualLightningLaneProductTitle;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionIneligibleMessageHandler
    @NotNull
    public /* bridge */ TextWithAccessibility getIneligibleMessage(@NotNull o oVar, @Nullable String str, @Nullable String str2) {
        return super.getIneligibleMessage(oVar, str, str2);
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionIneligibleMessageHandler
    @NotNull
    public Map<String, OrionPartyIneligibleReason> getIneligibleReasons() {
        return this.ineligibleReasons;
    }

    @NotNull
    public final TextWithAccessibility getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @NotNull
    public final OrionReviewOrderContent.OrionOfferNotAvailableDialog getOfferNotAvailableError() {
        return this.offerNotAvailableError;
    }

    @NotNull
    public final OrionReviewOrderContent.OrionOfferTime getOfferTime() {
        return this.offerTime;
    }

    @NotNull
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    public final OrionCommonContent.OrionOtherPlansSection getOtherOffersSection() {
        return this.otherOffersSection;
    }

    @NotNull
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    public final String getPerGuestPriceText(int guestCount, @Nullable String pricePerGuest) {
        String strReplace$default;
        return (pricePerGuest == null || (strReplace$default = StringsKt.replace$default(MACouchbaseStringExtensions.replacePlurals$default(this, StringsKt.replace$default(this.pricePerGuestText, "{guestCount}", String.valueOf(guestCount), false, 4, (Object) null), guestCount, (String) null, 2, (Object) null), "{price}", pricePerGuest, false, 4, (Object) null)) == null) ? "" : strReplace$default;
    }

    @NotNull
    public final String getPricePerGuestText() {
        return this.pricePerGuestText;
    }

    @NotNull
    public final TextWithAccessibility getProductGroup() {
        return this.productGroup;
    }

    @NotNull
    public final TextWithAccessibility getProductType() {
        return this.productType;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final OrionReviewOrderContent.OrionExperienceSoldOutError getSoldOutError() {
        return this.soldOutError;
    }

    @NotNull
    public final String getTotalPriceAccessibility() {
        return this.totalPriceAccessibility;
    }

    @NotNull
    public final TextWithAccessibility getTotalPriceText(@Nullable String totalPrice) {
        return TextWithAccessibility.Companion.toAccessibilityText(totalPrice, StringsKt.replace$default(this.totalPriceAccessibility, "{price}", totalPrice == null ? "" : totalPrice, false, 4, (Object) null));
    }

    @NotNull
    public final String getValidDateText() {
        return this.validDateText;
    }

    @NotNull
    public final String getValidDateWithTodayText(@Nullable LocalDate date, @NotNull x time) {
        Intrinsics.checkNotNullParameter(time, "time");
        if (date != null) {
            String str = Intrinsics.areEqual(TimeExtensionsKt.toLocalDate(time), date) ? this.operationalDateToday : "";
            String strReplace$default = StringsKt.replace$default(this.validDateText, "{date}", str + ", " + date.format(DateTimeFormatterPatterns.INSTANCE.getMonthLongDayYearPattern()), false, 4, (Object) null);
            if (strReplace$default != null) {
                return strReplace$default;
            }
        }
        return "";
    }

    @NotNull
    public final OrionYourPartySection getYourPartySection() {
        return this.yourPartySection;
    }

    @NotNull
    public /* bridge */ String replacePlurals(@NotNull String str, int i, @NotNull String str2) {
        return super.replacePlurals(str, i, str2);
    }

    @NotNull
    public final String getValidDateText(@Nullable LocalDate date) {
        if (date == null) {
            return "";
        }
        String str = date.format(DateTimeFormatterPatterns.INSTANCE.getMonthLongDayYearPattern());
        String str2 = this.validDateText;
        Intrinsics.checkNotNull(str);
        String strReplace$default = StringsKt.replace$default(str2, "{date}", str, false, 4, (Object) null);
        return strReplace$default == null ? "" : strReplace$default;
    }
}
